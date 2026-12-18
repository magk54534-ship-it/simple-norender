package com.simplenorender.mixin;
import com.simplenorender.SimpleNoRenderConfig;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.FireworkEntityRenderer;
import net.minecraft.client.renderer.entity.state.FireworkRocketRenderState;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
@Mixin(FireworkEntityRenderer.class)
public class FireworkMixin {
    @Inject(method = "submit(Lnet/minecraft/client/renderer/entity/state/FireworkRocketRenderState;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;Lnet/minecraft/client/renderer/state/level/CameraRenderState;)V",
            at = @At("HEAD"), cancellable = true)
    private void simplenorender$rocket(FireworkRocketRenderState state, PoseStack pose,
                                       SubmitNodeCollector collector, CameraRenderState camera, CallbackInfo ci) {
        if (!SimpleNoRenderConfig.show_fireworkRocket) ci.cancel();
    }
}
