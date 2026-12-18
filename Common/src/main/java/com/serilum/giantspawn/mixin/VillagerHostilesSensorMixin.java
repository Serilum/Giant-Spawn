package com.serilum.giantspawn.mixin;

import com.serilum.giantspawn.config.ConfigHandler;
import com.serilum.giantspawn.util.Util;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.sensing.VillagerHostilesSensor;
import net.minecraft.world.entity.monster.Giant;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value = VillagerHostilesSensor.class, priority = 1001)
public class VillagerHostilesSensorMixin {
	@Inject(method = "isMatchingEntity(Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/world/entity/LivingEntity;Lnet/minecraft/world/entity/LivingEntity;)Z", at = @At(value = "HEAD"), cancellable = true)
	protected void isMatchingEntity(ServerLevel level, LivingEntity body, LivingEntity mob, CallbackInfoReturnable<Boolean> cir) {
		if (!ConfigHandler.villagersFleeFromGiants) {
			return;
		}

		if (!(mob instanceof Giant)) {
			return;
		}

		cir.setReturnValue(Util.isGiantCloseEnoughToScareVillager(body, mob));
	}
}
