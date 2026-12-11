package com.jacko.testmod.entity.gold_golem;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.animal.golem.IronGolem;
import net.minecraft.world.level.Level;

public class GoldGolem extends IronGolem {
	public GoldGolem(EntityType<? extends IronGolem> type, Level level) {
		super(type, level);
	}
}
