package com.jacko.testmod.item.alchemy;

import com.jacko.testmod.TMCommon;

import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.item.alchemy.Potion;

public class TMPotions {
    public static final Holder<Potion> TATER = register(
        TMPotionIds.TATER,
        new Potion("tater",
            new MobEffectInstance(MobEffects.INSTANT_HEALTH, 1),
            new MobEffectInstance(MobEffects.REGENERATION, 100)
        )
    );
    
    private static Holder<Potion> register(final ResourceKey<Potion> key, final Potion potion) {
        return Registry.registerForHolder(BuiltInRegistries.POTION, key, potion);
    }

    public static void init() {
        TMCommon.LOGGER.info("Initializing potions...");
    }
}
