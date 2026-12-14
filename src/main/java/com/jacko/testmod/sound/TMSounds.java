package com.jacko.testmod.sound;

import com.jacko.testmod.TMCommon;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.sounds.SoundEvent;

public class TMSounds {
	public static final SoundEvent HOT_TATER_THROW = register("entity.hot_tater.throw");
    
    private static SoundEvent register(final String id) {
        return register(TMCommon.id(id));
    }

    private static SoundEvent register(final Identifier id) {
        return register(id, id);
    }

    private static SoundEvent register(final Identifier id, final Identifier soundId) {
        return Registry.register(BuiltInRegistries.SOUND_EVENT, id, SoundEvent.createVariableRangeEvent(soundId));
    }

    public static void init() {
        TMCommon.LOGGER.info("Initializing sound events...");
    }
}
