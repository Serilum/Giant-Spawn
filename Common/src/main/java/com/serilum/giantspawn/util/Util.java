package com.serilum.giantspawn.util;

import com.serilum.giantspawn.config.ConfigHandler;
import net.minecraft.world.entity.LivingEntity;

public class Util {
	public static int getGiantClusterRadius() {
		if (!ConfigHandler.preventGiantClusters) {
			return 0;
		}

		return ConfigHandler.giantClusterRadius;
	}

	public static boolean isGiantCloseEnoughToScareVillager(LivingEntity villager, LivingEntity giant) {
		double fleeDistance = 16.0;
		return giant.distanceToSqr(villager) <= fleeDistance * fleeDistance;
	}
}
