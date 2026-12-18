package com.simplenorender.mixin;
import com.simplenorender.SimpleNoRenderConfig;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.toasts.ToastManager;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
@Mixin(ToastManager.class)
public class ToastMixin {
    @Inject(method = "extractRenderState", at = @At("HEAD"), cancellable = true)
    private void simplenorender$toasts(GuiGraphicsExtractor g, CallbackInfo ci) {
        if (!SimpleNoRenderConfig.show_toasts) ci.cancel();
    }
}
