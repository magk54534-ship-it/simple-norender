package com.simplenorender.mixin;
import com.simplenorender.SimpleNoRenderConfig;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.Hud;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
@Mixin(Hud.class)
public class HudMixin {
    @Inject(method = "setTitle", at = @At("HEAD"), cancellable = true)
    private void simplenorender$setTitle(Component component, CallbackInfo ci) { if (!SimpleNoRenderConfig.show_title) ci.cancel(); }
    @Inject(method = "setSubtitle", at = @At("HEAD"), cancellable = true)
    private void simplenorender$setSubtitle(Component component, CallbackInfo ci) { if (!SimpleNoRenderConfig.show_subtitle) ci.cancel(); }
    @Inject(method = "extractOverlayMessage", at = @At("HEAD"), cancellable = true)
    private void simplenorender$extractOverlayMessage(GuiGraphicsExtractor g, DeltaTracker d, CallbackInfo ci) { if (!SimpleNoRenderConfig.show_actionbar) ci.cancel(); }
    @Inject(method = "extractChat", at = @At("HEAD"), cancellable = true)
    private void simplenorender$extractChat(GuiGraphicsExtractor g, DeltaTracker d, CallbackInfo ci) { if (!SimpleNoRenderConfig.show_chat) ci.cancel(); }
    @Inject(method = "extractScoreboardSidebar", at = @At("HEAD"), cancellable = true)
    private void simplenorender$extractScoreboardSidebar(GuiGraphicsExtractor g, DeltaTracker d, CallbackInfo ci) { if (!SimpleNoRenderConfig.show_scoreboard) ci.cancel(); }
    @Inject(method = "extractTabList", at = @At("HEAD"), cancellable = true)
    private void simplenorender$extractTabList(GuiGraphicsExtractor g, DeltaTracker d, CallbackInfo ci) { if (!SimpleNoRenderConfig.show_tabList) ci.cancel(); }
    @Inject(method = "extractBossOverlay", at = @At("HEAD"), cancellable = true)
    private void simplenorender$extractBossOverlay(GuiGraphicsExtractor g, DeltaTracker d, CallbackInfo ci) { if (!SimpleNoRenderConfig.show_bossBar) ci.cancel(); }
    @Inject(method = "extractCrosshair", at = @At("HEAD"), cancellable = true)
    private void simplenorender$extractCrosshair(GuiGraphicsExtractor g, DeltaTracker d, CallbackInfo ci) { if (!SimpleNoRenderConfig.show_crosshair) ci.cancel(); }
    @Inject(method = "extractItemHotbar", at = @At("HEAD"), cancellable = true)
    private void simplenorender$extractItemHotbar(GuiGraphicsExtractor g, DeltaTracker d, CallbackInfo ci) { if (!SimpleNoRenderConfig.show_hotbar) ci.cancel(); }
    @Inject(method = "extractPlayerHealth", at = @At("HEAD"), cancellable = true)
    private void simplenorender$extractPlayerHealth(GuiGraphicsExtractor g, CallbackInfo ci) { if (!SimpleNoRenderConfig.show_health) ci.cancel(); }
    @Inject(method = "extractFood", at = @At("HEAD"), cancellable = true)
    private void simplenorender$extractFood(GuiGraphicsExtractor g, Player p, int a, int b, CallbackInfo ci) { if (!SimpleNoRenderConfig.show_food) ci.cancel(); }
    @Inject(method = "extractAirBubbles", at = @At("HEAD"), cancellable = true)
    private void simplenorender$extractAirBubbles(GuiGraphicsExtractor g, Player p, int a, int b, int c, CallbackInfo ci) { if (!SimpleNoRenderConfig.show_airBubbles) ci.cancel(); }
    @Inject(method = "extractVehicleHealth", at = @At("HEAD"), cancellable = true)
    private void simplenorender$extractVehicleHealth(GuiGraphicsExtractor g, CallbackInfo ci) { if (!SimpleNoRenderConfig.show_vehicleHealth) ci.cancel(); }
    @Inject(method = "extractEffects", at = @At("HEAD"), cancellable = true)
    private void simplenorender$extractEffects(GuiGraphicsExtractor g, DeltaTracker d, CallbackInfo ci) { if (!SimpleNoRenderConfig.show_effects) ci.cancel(); }
    @Inject(method = "extractSelectedItemName", at = @At("HEAD"), cancellable = true)
    private void simplenorender$extractSelectedItemName(GuiGraphicsExtractor g, CallbackInfo ci) { if (!SimpleNoRenderConfig.show_selectedItemName) ci.cancel(); }
    @Inject(method = "extractCameraOverlays", at = @At("HEAD"), cancellable = true)
    private void simplenorender$extractCameraOverlays(GuiGraphicsExtractor g, DeltaTracker d, CallbackInfo ci) { if (!SimpleNoRenderConfig.show_cameraOverlays) ci.cancel(); }
    @Inject(method = "extractSleepOverlay", at = @At("HEAD"), cancellable = true)
    private void simplenorender$extractSleepOverlay(GuiGraphicsExtractor g, DeltaTracker d, CallbackInfo ci) { if (!SimpleNoRenderConfig.show_sleepOverlay) ci.cancel(); }
    @Inject(method = "extractSubtitleOverlay", at = @At("HEAD"), cancellable = true)
    private void simplenorender$extractSubtitleOverlay(GuiGraphicsExtractor g, boolean b, CallbackInfo ci) { if (!SimpleNoRenderConfig.show_captions) ci.cancel(); }
    @Inject(method = "extractDebugOverlay", at = @At("HEAD"), cancellable = true)
    private void simplenorender$extractDebugOverlay(GuiGraphicsExtractor g, CallbackInfo ci) { if (!SimpleNoRenderConfig.show_debug) ci.cancel(); }
    @Inject(method = "extractSavingIndicator", at = @At("HEAD"), cancellable = true)
    private void simplenorender$extractSavingIndicator(GuiGraphicsExtractor g, DeltaTracker d, CallbackInfo ci) { if (!SimpleNoRenderConfig.show_savingIndicator) ci.cancel(); }
    @Inject(method = "extractDemoOverlay", at = @At("HEAD"), cancellable = true)
    private void simplenorender$extractDemoOverlay(GuiGraphicsExtractor g, DeltaTracker d, CallbackInfo ci) { if (!SimpleNoRenderConfig.show_demoOverlay) ci.cancel(); }
    @Inject(method = "setNowPlaying", at = @At("HEAD"), cancellable = true)
    private void simplenorender$setNowPlaying(Component component, CallbackInfo ci) { if (!SimpleNoRenderConfig.show_nowPlaying) ci.cancel(); }
    @Inject(method = "extractArmor", at = @At("HEAD"), cancellable = true)
    private static void simplenorender$extractArmor(GuiGraphicsExtractor g, Player p, int a, int b, int c, int d, CallbackInfo ci) {
        if (!SimpleNoRenderConfig.show_armor) ci.cancel();
    }
}
