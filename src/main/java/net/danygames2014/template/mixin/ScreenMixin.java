package net.danygames2014.template.mixin;

import net.minecraft.client.gui.screen.Screen;
import net.modificationstation.stationapi.api.client.resource.ReloadScreenManager;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Screen.class)
public class ScreenMixin {
    @Inject(method = "onKeyboardEvent", at = @At("HEAD"), cancellable = true)
    public void cancelInputWhenLoading(CallbackInfo ci) {
        if(ReloadScreenManager.getCurrentReload().isPresent()) {
            ci.cancel();
        }
    }
}
