package com.simplenorender;
import com.terraformersmc.modmenu.api.ConfigScreenFactory;
import com.terraformersmc.modmenu.api.ModMenuApi;
import me.shedaniel.clothconfig2.api.*;
import net.minecraft.network.chat.Component;
public class ModMenuIntegration implements ModMenuApi {
    @Override public ConfigScreenFactory<?> getModConfigScreenFactory() {
        return parent -> {
            ConfigBuilder builder = ConfigBuilder.create().setParentScreen(parent)
                .setTitle(Component.translatable("simplenorender.config.title"))
                .setSavingRunnable(SimpleNoRenderConfig::save);
            ConfigEntryBuilder e = builder.entryBuilder();
            ConfigCategory text = builder.getOrCreateCategory(Component.translatable("simplenorender.config.text"));
            ConfigCategory hud = builder.getOrCreateCategory(Component.translatable("simplenorender.config.hud"));
            ConfigCategory overlay = builder.getOrCreateCategory(Component.translatable("simplenorender.config.overlay"));
            text.addEntry(e.startBooleanToggle(Component.translatable("simplenorender.config.title"), SimpleNoRenderConfig.show_title).setDefaultValue(false).setSaveConsumer(v -> SimpleNoRenderConfig.show_title = v).build());
            text.addEntry(e.startBooleanToggle(Component.translatable("simplenorender.config.subtitle"), SimpleNoRenderConfig.show_subtitle).setDefaultValue(false).setSaveConsumer(v -> SimpleNoRenderConfig.show_subtitle = v).build());
            text.addEntry(e.startBooleanToggle(Component.translatable("simplenorender.config.actionbar"), SimpleNoRenderConfig.show_actionbar).setDefaultValue(true).setSaveConsumer(v -> SimpleNoRenderConfig.show_actionbar = v).build());
            text.addEntry(e.startBooleanToggle(Component.translatable("simplenorender.config.chat"), SimpleNoRenderConfig.show_chat).setDefaultValue(true).setSaveConsumer(v -> SimpleNoRenderConfig.show_chat = v).build());
            text.addEntry(e.startBooleanToggle(Component.translatable("simplenorender.config.scoreboard"), SimpleNoRenderConfig.show_scoreboard).setDefaultValue(true).setSaveConsumer(v -> SimpleNoRenderConfig.show_scoreboard = v).build());
            text.addEntry(e.startBooleanToggle(Component.translatable("simplenorender.config.tabList"), SimpleNoRenderConfig.show_tabList).setDefaultValue(true).setSaveConsumer(v -> SimpleNoRenderConfig.show_tabList = v).build());
            hud.addEntry(e.startBooleanToggle(Component.translatable("simplenorender.config.bossBar"), SimpleNoRenderConfig.show_bossBar).setDefaultValue(true).setSaveConsumer(v -> SimpleNoRenderConfig.show_bossBar = v).build());
            hud.addEntry(e.startBooleanToggle(Component.translatable("simplenorender.config.crosshair"), SimpleNoRenderConfig.show_crosshair).setDefaultValue(true).setSaveConsumer(v -> SimpleNoRenderConfig.show_crosshair = v).build());
            hud.addEntry(e.startBooleanToggle(Component.translatable("simplenorender.config.hotbar"), SimpleNoRenderConfig.show_hotbar).setDefaultValue(true).setSaveConsumer(v -> SimpleNoRenderConfig.show_hotbar = v).build());
            hud.addEntry(e.startBooleanToggle(Component.translatable("simplenorender.config.health"), SimpleNoRenderConfig.show_health).setDefaultValue(true).setSaveConsumer(v -> SimpleNoRenderConfig.show_health = v).build());
            hud.addEntry(e.startBooleanToggle(Component.translatable("simplenorender.config.armor"), SimpleNoRenderConfig.show_armor).setDefaultValue(true).setSaveConsumer(v -> SimpleNoRenderConfig.show_armor = v).build());
            hud.addEntry(e.startBooleanToggle(Component.translatable("simplenorender.config.food"), SimpleNoRenderConfig.show_food).setDefaultValue(true).setSaveConsumer(v -> SimpleNoRenderConfig.show_food = v).build());
            hud.addEntry(e.startBooleanToggle(Component.translatable("simplenorender.config.airBubbles"), SimpleNoRenderConfig.show_airBubbles).setDefaultValue(true).setSaveConsumer(v -> SimpleNoRenderConfig.show_airBubbles = v).build());
            hud.addEntry(e.startBooleanToggle(Component.translatable("simplenorender.config.vehicleHealth"), SimpleNoRenderConfig.show_vehicleHealth).setDefaultValue(true).setSaveConsumer(v -> SimpleNoRenderConfig.show_vehicleHealth = v).build());
            hud.addEntry(e.startBooleanToggle(Component.translatable("simplenorender.config.effects"), SimpleNoRenderConfig.show_effects).setDefaultValue(true).setSaveConsumer(v -> SimpleNoRenderConfig.show_effects = v).build());
            hud.addEntry(e.startBooleanToggle(Component.translatable("simplenorender.config.selectedItemName"), SimpleNoRenderConfig.show_selectedItemName).setDefaultValue(true).setSaveConsumer(v -> SimpleNoRenderConfig.show_selectedItemName = v).build());
            overlay.addEntry(e.startBooleanToggle(Component.translatable("simplenorender.config.cameraOverlays"), SimpleNoRenderConfig.show_cameraOverlays).setDefaultValue(true).setSaveConsumer(v -> SimpleNoRenderConfig.show_cameraOverlays = v).build());
            overlay.addEntry(e.startBooleanToggle(Component.translatable("simplenorender.config.sleepOverlay"), SimpleNoRenderConfig.show_sleepOverlay).setDefaultValue(true).setSaveConsumer(v -> SimpleNoRenderConfig.show_sleepOverlay = v).build());
            overlay.addEntry(e.startBooleanToggle(Component.translatable("simplenorender.config.captions"), SimpleNoRenderConfig.show_captions).setDefaultValue(true).setSaveConsumer(v -> SimpleNoRenderConfig.show_captions = v).build());
            overlay.addEntry(e.startBooleanToggle(Component.translatable("simplenorender.config.debug"), SimpleNoRenderConfig.show_debug).setDefaultValue(true).setSaveConsumer(v -> SimpleNoRenderConfig.show_debug = v).build());
            overlay.addEntry(e.startBooleanToggle(Component.translatable("simplenorender.config.toasts"), SimpleNoRenderConfig.show_toasts).setDefaultValue(true).setSaveConsumer(v -> SimpleNoRenderConfig.show_toasts = v).build());
            overlay.addEntry(e.startBooleanToggle(Component.translatable("simplenorender.config.savingIndicator"), SimpleNoRenderConfig.show_savingIndicator).setDefaultValue(true).setSaveConsumer(v -> SimpleNoRenderConfig.show_savingIndicator = v).build());
            overlay.addEntry(e.startBooleanToggle(Component.translatable("simplenorender.config.demoOverlay"), SimpleNoRenderConfig.show_demoOverlay).setDefaultValue(true).setSaveConsumer(v -> SimpleNoRenderConfig.show_demoOverlay = v).build());
            overlay.addEntry(e.startBooleanToggle(Component.translatable("simplenorender.config.nowPlaying"), SimpleNoRenderConfig.show_nowPlaying).setDefaultValue(true).setSaveConsumer(v -> SimpleNoRenderConfig.show_nowPlaying = v).build());
            ConfigCategory world = builder.getOrCreateCategory(Component.translatable("simplenorender.config.world"));
            ConfigCategory particle = builder.getOrCreateCategory(Component.translatable("simplenorender.config.particle"));
            world.addEntry(e.startBooleanToggle(Component.translatable("simplenorender.config.fog"), SimpleNoRenderConfig.show_fog).setDefaultValue(true).setSaveConsumer(v -> SimpleNoRenderConfig.show_fog = v).build());
            world.addEntry(e.startBooleanToggle(Component.translatable("simplenorender.config.netherFog"), SimpleNoRenderConfig.show_netherFog).setDefaultValue(true).setSaveConsumer(v -> SimpleNoRenderConfig.show_netherFog = v).build());
            world.addEntry(e.startBooleanToggle(Component.translatable("simplenorender.config.waterFog"), SimpleNoRenderConfig.show_waterFog).setDefaultValue(true).setSaveConsumer(v -> SimpleNoRenderConfig.show_waterFog = v).build());
            world.addEntry(e.startBooleanToggle(Component.translatable("simplenorender.config.lavaFog"), SimpleNoRenderConfig.show_lavaFog).setDefaultValue(true).setSaveConsumer(v -> SimpleNoRenderConfig.show_lavaFog = v).build());
            world.addEntry(e.startBooleanToggle(Component.translatable("simplenorender.config.powderSnowFog"), SimpleNoRenderConfig.show_powderSnowFog).setDefaultValue(true).setSaveConsumer(v -> SimpleNoRenderConfig.show_powderSnowFog = v).build());
            world.addEntry(e.startBooleanToggle(Component.translatable("simplenorender.config.blindnessFog"), SimpleNoRenderConfig.show_blindnessFog).setDefaultValue(true).setSaveConsumer(v -> SimpleNoRenderConfig.show_blindnessFog = v).build());
            world.addEntry(e.startBooleanToggle(Component.translatable("simplenorender.config.darknessFog"), SimpleNoRenderConfig.show_darknessFog).setDefaultValue(true).setSaveConsumer(v -> SimpleNoRenderConfig.show_darknessFog = v).build());
            world.addEntry(e.startBooleanToggle(Component.translatable("simplenorender.config.weather"), SimpleNoRenderConfig.show_weather).setDefaultValue(true).setSaveConsumer(v -> SimpleNoRenderConfig.show_weather = v).build());
            world.addEntry(e.startBooleanToggle(Component.translatable("simplenorender.config.clouds"), SimpleNoRenderConfig.show_clouds).setDefaultValue(true).setSaveConsumer(v -> SimpleNoRenderConfig.show_clouds = v).build());
            world.addEntry(e.startBooleanToggle(Component.translatable("simplenorender.config.sky"), SimpleNoRenderConfig.show_sky).setDefaultValue(true).setSaveConsumer(v -> SimpleNoRenderConfig.show_sky = v).build());
            world.addEntry(e.startBooleanToggle(Component.translatable("simplenorender.config.sunMoonStars"), SimpleNoRenderConfig.show_sunMoonStars).setDefaultValue(true).setSaveConsumer(v -> SimpleNoRenderConfig.show_sunMoonStars = v).build());
            world.addEntry(e.startBooleanToggle(Component.translatable("simplenorender.config.stars"), SimpleNoRenderConfig.show_stars).setDefaultValue(true).setSaveConsumer(v -> SimpleNoRenderConfig.show_stars = v).build());
            world.addEntry(e.startBooleanToggle(Component.translatable("simplenorender.config.sunriseSunset"), SimpleNoRenderConfig.show_sunriseSunset).setDefaultValue(true).setSaveConsumer(v -> SimpleNoRenderConfig.show_sunriseSunset = v).build());
            world.addEntry(e.startBooleanToggle(Component.translatable("simplenorender.config.nauseaOverlay"), SimpleNoRenderConfig.show_nauseaOverlay).setDefaultValue(true).setSaveConsumer(v -> SimpleNoRenderConfig.show_nauseaOverlay = v).build());
            world.addEntry(e.startBooleanToggle(Component.translatable("simplenorender.config.portalOverlay"), SimpleNoRenderConfig.show_portalOverlay).setDefaultValue(true).setSaveConsumer(v -> SimpleNoRenderConfig.show_portalOverlay = v).build());
            world.addEntry(e.startBooleanToggle(Component.translatable("simplenorender.config.vignette"), SimpleNoRenderConfig.show_vignette).setDefaultValue(true).setSaveConsumer(v -> SimpleNoRenderConfig.show_vignette = v).build());
            world.addEntry(e.startBooleanToggle(Component.translatable("simplenorender.config.spyglassOverlay"), SimpleNoRenderConfig.show_spyglassOverlay).setDefaultValue(true).setSaveConsumer(v -> SimpleNoRenderConfig.show_spyglassOverlay = v).build());
            world.addEntry(e.startBooleanToggle(Component.translatable("simplenorender.config.fireworkRocket"), SimpleNoRenderConfig.show_fireworkRocket).setDefaultValue(true).setSaveConsumer(v -> SimpleNoRenderConfig.show_fireworkRocket = v).build());
            particle.addEntry(e.startBooleanToggle(Component.translatable("simplenorender.config.particles"), SimpleNoRenderConfig.show_particles).setDefaultValue(true).setSaveConsumer(v -> SimpleNoRenderConfig.show_particles = v).build());
            particle.addEntry(e.startBooleanToggle(Component.translatable("simplenorender.config.potionParticles"), SimpleNoRenderConfig.show_potionParticles).setDefaultValue(true).setSaveConsumer(v -> SimpleNoRenderConfig.show_potionParticles = v).build());
            particle.addEntry(e.startBooleanToggle(Component.translatable("simplenorender.config.fireworkParticles"), SimpleNoRenderConfig.show_fireworkParticles).setDefaultValue(true).setSaveConsumer(v -> SimpleNoRenderConfig.show_fireworkParticles = v).build());
            particle.addEntry(e.startBooleanToggle(Component.translatable("simplenorender.config.explosionParticles"), SimpleNoRenderConfig.show_explosionParticles).setDefaultValue(true).setSaveConsumer(v -> SimpleNoRenderConfig.show_explosionParticles = v).build());
            particle.addEntry(e.startBooleanToggle(Component.translatable("simplenorender.config.blockParticles"), SimpleNoRenderConfig.show_blockParticles).setDefaultValue(true).setSaveConsumer(v -> SimpleNoRenderConfig.show_blockParticles = v).build());
            particle.addEntry(e.startBooleanToggle(Component.translatable("simplenorender.config.itemParticles"), SimpleNoRenderConfig.show_itemParticles).setDefaultValue(true).setSaveConsumer(v -> SimpleNoRenderConfig.show_itemParticles = v).build());
            particle.addEntry(e.startBooleanToggle(Component.translatable("simplenorender.config.smokeParticles"), SimpleNoRenderConfig.show_smokeParticles).setDefaultValue(true).setSaveConsumer(v -> SimpleNoRenderConfig.show_smokeParticles = v).build());
            particle.addEntry(e.startBooleanToggle(Component.translatable("simplenorender.config.waterParticles"), SimpleNoRenderConfig.show_waterParticles).setDefaultValue(true).setSaveConsumer(v -> SimpleNoRenderConfig.show_waterParticles = v).build());
            particle.addEntry(e.startBooleanToggle(Component.translatable("simplenorender.config.portalParticles"), SimpleNoRenderConfig.show_portalParticles).setDefaultValue(true).setSaveConsumer(v -> SimpleNoRenderConfig.show_portalParticles = v).build());
            particle.addEntry(e.startBooleanToggle(Component.translatable("simplenorender.config.enchantParticles"), SimpleNoRenderConfig.show_enchantParticles).setDefaultValue(true).setSaveConsumer(v -> SimpleNoRenderConfig.show_enchantParticles = v).build());
            particle.addEntry(e.startBooleanToggle(Component.translatable("simplenorender.config.heartParticles"), SimpleNoRenderConfig.show_heartParticles).setDefaultValue(true).setSaveConsumer(v -> SimpleNoRenderConfig.show_heartParticles = v).build());
            particle.addEntry(e.startBooleanToggle(Component.translatable("simplenorender.config.noteParticles"), SimpleNoRenderConfig.show_noteParticles).setDefaultValue(true).setSaveConsumer(v -> SimpleNoRenderConfig.show_noteParticles = v).build());
            particle.addEntry(e.startBooleanToggle(Component.translatable("simplenorender.config.totemParticles"), SimpleNoRenderConfig.show_totemParticles).setDefaultValue(true).setSaveConsumer(v -> SimpleNoRenderConfig.show_totemParticles = v).build());
            particle.addEntry(e.startBooleanToggle(Component.translatable("simplenorender.config.soulParticles"), SimpleNoRenderConfig.show_soulParticles).setDefaultValue(true).setSaveConsumer(v -> SimpleNoRenderConfig.show_soulParticles = v).build());
            particle.addEntry(e.startBooleanToggle(Component.translatable("simplenorender.config.ashParticles"), SimpleNoRenderConfig.show_ashParticles).setDefaultValue(true).setSaveConsumer(v -> SimpleNoRenderConfig.show_ashParticles = v).build());
            particle.addEntry(e.startBooleanToggle(Component.translatable("simplenorender.config.glowParticles"), SimpleNoRenderConfig.show_glowParticles).setDefaultValue(true).setSaveConsumer(v -> SimpleNoRenderConfig.show_glowParticles = v).build());
            particle.addEntry(e.startBooleanToggle(Component.translatable("simplenorender.config.trailParticles"), SimpleNoRenderConfig.show_trailParticles).setDefaultValue(true).setSaveConsumer(v -> SimpleNoRenderConfig.show_trailParticles = v).build());
            particle.addEntry(e.startBooleanToggle(Component.translatable("simplenorender.config.dripParticles"), SimpleNoRenderConfig.show_dripParticles).setDefaultValue(true).setSaveConsumer(v -> SimpleNoRenderConfig.show_dripParticles = v).build());
            particle.addEntry(e.startBooleanToggle(Component.translatable("simplenorender.config.flameParticles"), SimpleNoRenderConfig.show_flameParticles).setDefaultValue(true).setSaveConsumer(v -> SimpleNoRenderConfig.show_flameParticles = v).build());
            particle.addEntry(e.startBooleanToggle(Component.translatable("simplenorender.config.snowParticles"), SimpleNoRenderConfig.show_snowParticles).setDefaultValue(true).setSaveConsumer(v -> SimpleNoRenderConfig.show_snowParticles = v).build());
            ConfigCategory chat = builder.getOrCreateCategory(Component.translatable("simplenorender.config.chat"));
            chat.addEntry(e.startBooleanToggle(Component.translatable("simplenorender.config.chatFilter"), SimpleNoRenderConfig.chatFilter)
                .setDefaultValue(true).setSaveConsumer(v -> SimpleNoRenderConfig.chatFilter = v).build());
            chat.addEntry(e.startStrList(Component.translatable("simplenorender.config.blockedWords"), SimpleNoRenderConfig.blockedWords)
                .setDefaultValue(java.util.List.of("캐시","후원","스토어","cash","혜택","서버 추천","마인리스트"))
                .setSaveConsumer(v -> SimpleNoRenderConfig.blockedWords = new java.util.ArrayList<>(v)).build());
            return builder.build();
        };
    }
}
