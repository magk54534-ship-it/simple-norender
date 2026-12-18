package com.simplenorender.mixin;
import com.simplenorender.SimpleNoRenderConfig;
import net.minecraft.client.particle.Particle;
import net.minecraft.client.particle.ParticleEngine;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.resources.Identifier;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import java.util.Set;
@Mixin(ParticleEngine.class)
public class ParticleMixin {
    private static boolean simplenorender$hidden(String id) {
        if (!SimpleNoRenderConfig.show_particles) return true;
        if (!SimpleNoRenderConfig.show_potionParticles && Set.of("effect","ambient_entity_effect","instant_effect","witch","entity_effect").contains(id)) return true;
        if (!SimpleNoRenderConfig.show_fireworkParticles && id.equals("firework")) return true;
        if (!SimpleNoRenderConfig.show_explosionParticles && Set.of("explosion","explosion_emitter","sonic_boom","gust","gust_emitter_large","gust_emitter_small","small_gust").contains(id)) return true;
        if (!SimpleNoRenderConfig.show_blockParticles && Set.of("block","block_marker","falling_dust","dust_pillar","block_crumble","dust_plume").contains(id)) return true;
        if (!SimpleNoRenderConfig.show_itemParticles && Set.of("item","item_snowball","item_slime","item_cobweb").contains(id)) return true;
        if (!SimpleNoRenderConfig.show_smokeParticles && id.contains("smoke")) return true;
        if (!SimpleNoRenderConfig.show_waterParticles && Set.of("bubble","bubble_pop","bubble_column_up","current_down","splash","rain","underwater","nautilus","dolphin","fishing").contains(id)) return true;
        if (!SimpleNoRenderConfig.show_portalParticles && Set.of("portal","reverse_portal").contains(id)) return true;
        if (!SimpleNoRenderConfig.show_enchantParticles && Set.of("enchant","enchanted_hit","crit","magic_crit","sweep_attack","enchanted_hit").contains(id)) return true;
        if (!SimpleNoRenderConfig.show_heartParticles && Set.of("heart","damage_indicator","angry_villager","happy_villager").contains(id)) return true;
        if (!SimpleNoRenderConfig.show_noteParticles && id.equals("note")) return true;
        if (!SimpleNoRenderConfig.show_totemParticles && id.equals("totem_of_undying")) return true;
        if (!SimpleNoRenderConfig.show_soulParticles && Set.of("soul","soul_fire_flame","sculk_charge","sculk_charge_pop","sculk_soul","shriek","vibration").contains(id)) return true;
        if (!SimpleNoRenderConfig.show_ashParticles && Set.of("ash","white_ash","crimson_spore","warped_spore","spore_blossom_air","falling_spore_blossom").contains(id)) return true;
        if (!SimpleNoRenderConfig.show_glowParticles && Set.of("glow","glow_squid_ink","electric_spark","wax_on","wax_off","scrape","ominous_spawning","trial_spawner_detection","trial_spawner_detection_ominous","vault_connection","raid_omen","trial_omen").contains(id)) return true;
        if (!SimpleNoRenderConfig.show_trailParticles && Set.of("trail","ominous_spawning").contains(id)) return true;
        if (!SimpleNoRenderConfig.show_dripParticles && id.contains("drip")) return true;
        if (!SimpleNoRenderConfig.show_flameParticles && Set.of("flame","small_flame","lava","infested","dragon_breath","end_rod","firefly").contains(id)) return true;
        if (!SimpleNoRenderConfig.show_snowParticles && Set.of("snowflake","gust","snowball").contains(id)) return true;
        return false;
    }
    @Inject(method = "createParticle", at = @At("HEAD"), cancellable = true)
    private void simplenorender$create(ParticleOptions options, double x, double y, double z,
                                       double dx, double dy, double dz, CallbackInfoReturnable<Particle> cir) {
        Identifier key = BuiltInRegistries.PARTICLE_TYPE.getKey(options.getType());
        String id = key == null ? "" : key.getPath();
        if (simplenorender$hidden(id)) cir.setReturnValue(null);
    }
}
