package com.simplenorender.mixin;
import com.simplenorender.SimpleNoRenderConfig;
import net.minecraft.client.Camera;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.Hud;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.CloudRenderer;
import net.minecraft.client.renderer.SkyRenderer;
import net.minecraft.client.renderer.WeatherEffectRenderer;
import net.minecraft.client.renderer.fog.FogData;
import net.minecraft.client.renderer.fog.FogRenderer;
import net.minecraft.client.renderer.state.level.SkyRenderState;
import net.minecraft.client.renderer.state.level.WeatherRenderState;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.material.FogType;
import net.minecraft.world.phys.Vec3;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.renderpearl.api.buffers.GpuBufferSlice;
import com.mojang.renderpearl.api.commands.RenderPass;
import net.minecraft.client.CloudStatus;
import net.minecraft.world.level.MoonPhase;
import org.joml.Vector4fc;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(FogRenderer.class)
class FogMixin {
    @Inject(method = "setupFog", at = @At("RETURN"))
    private void simplenorender$fog(Camera camera, int renderDistance, DeltaTracker delta, float partial, ClientLevel level,
                                    CallbackInfoReturnable<FogData> cir) {
        boolean hide = !SimpleNoRenderConfig.show_fog;
        FogType type = camera.getFluidInCamera();
        if (type == FogType.WATER && !SimpleNoRenderConfig.show_waterFog) hide = true;
        if (type == FogType.LAVA && !SimpleNoRenderConfig.show_lavaFog) hide = true;
        if (type == FogType.POWDER_SNOW && !SimpleNoRenderConfig.show_powderSnowFog) hide = true;
        if (level != null && level.dimension().identifier().getPath().equals("the_nether")
                && !SimpleNoRenderConfig.show_netherFog) hide = true;
        Entity e = camera.entity();
        if (e instanceof LivingEntity living) {
            if (living.hasEffect(MobEffects.BLINDNESS) && !SimpleNoRenderConfig.show_blindnessFog) hide = true;
            if (living.hasEffect(MobEffects.DARKNESS) && !SimpleNoRenderConfig.show_darknessFog) hide = true;
        }
        if (hide) {
            FogData data = cir.getReturnValue();
            float far = 1000000.0f;
            data.environmentalStart = far; data.environmentalEnd = far;
            data.renderDistanceStart = far; data.renderDistanceEnd = far;
            data.skyEnd = far; data.cloudEnd = far;
        }
    }
}

@Mixin(WeatherEffectRenderer.class)
class WeatherMixin {
    @Inject(method = "extractRenderState", at = @At("HEAD"), cancellable = true)
    private void simplenorender$weather(ClientLevel level, float partial, Vec3 pos, WeatherRenderState state, CallbackInfo ci) {
        if (!SimpleNoRenderConfig.show_weather) ci.cancel();
    }
}

@Mixin(CloudRenderer.class)
class CloudMixin {
    @Inject(method = "render(Lnet/minecraft/client/CloudStatus;Lcom/mojang/renderpearl/api/commands/RenderPass;)V",
            at = @At("HEAD"), cancellable = true)
    private void simplenorender$clouds(CloudStatus status, RenderPass pass, CallbackInfo ci) {
        if (!SimpleNoRenderConfig.show_clouds) ci.cancel();
    }
}

@Mixin(SkyRenderer.class)
class SkyMixin {
    @Inject(method = "render", at = @At("HEAD"), cancellable = true)
    private void simplenorender$sky(GpuBufferSlice slice, SkyRenderState state, CallbackInfo ci) {
        if (!SimpleNoRenderConfig.show_sky) ci.cancel();
    }
    @Inject(method = "renderSunMoonAndStars", at = @At("HEAD"), cancellable = true)
    private void simplenorender$sunMoonStars(RenderPass pass, PoseStack pose, float a, float b, float c,
                                             MoonPhase phase, float d, float e, CallbackInfo ci) {
        if (!SimpleNoRenderConfig.show_sunMoonStars) ci.cancel();
    }
    @Inject(method = "renderStars", at = @At("HEAD"), cancellable = true)
    private void simplenorender$stars(RenderPass pass, float alpha, PoseStack pose, CallbackInfo ci) {
        if (!SimpleNoRenderConfig.show_stars) ci.cancel();
    }
    @Inject(method = "renderSunriseAndSunset", at = @At("HEAD"), cancellable = true)
    private void simplenorender$sunrise(RenderPass pass, PoseStack pose, float a, Vector4fc color, CallbackInfo ci) {
        if (!SimpleNoRenderConfig.show_sunriseSunset) ci.cancel();
    }
}

@Mixin(Hud.class)
class EffectOverlayMixin {
    @Inject(method = "extractConfusionOverlay", at = @At("HEAD"), cancellable = true)
    private void simplenorender$nausea(GuiGraphicsExtractor g, float alpha, CallbackInfo ci) {
        if (!SimpleNoRenderConfig.show_nauseaOverlay) ci.cancel();
    }
    @Inject(method = "extractPortalOverlay", at = @At("HEAD"), cancellable = true)
    private void simplenorender$portal(GuiGraphicsExtractor g, float alpha, CallbackInfo ci) {
        if (!SimpleNoRenderConfig.show_portalOverlay) ci.cancel();
    }
    @Inject(method = "extractVignette", at = @At("HEAD"), cancellable = true)
    private void simplenorender$vignette(GuiGraphicsExtractor g, Entity entity, CallbackInfo ci) {
        if (!SimpleNoRenderConfig.show_vignette) ci.cancel();
    }
    @Inject(method = "extractSpyglassOverlay", at = @At("HEAD"), cancellable = true)
    private void simplenorender$spyglass(GuiGraphicsExtractor g, float scale, CallbackInfo ci) {
        if (!SimpleNoRenderConfig.show_spyglassOverlay) ci.cancel();
    }
}
