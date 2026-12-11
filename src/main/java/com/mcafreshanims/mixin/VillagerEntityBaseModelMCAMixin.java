/*
 * MCA Fresh Animations: NPC Extension - Expressive animations for MCA Reborn NPCs
 * Copyright (C) 2026 asoldev
 *
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 */
package com.mcafreshanims.mixin;

import com.mcafreshanims.client.FreshNpcAnimator;
import net.conczin.mca.client.model.VillagerEntityBaseModelMCA;
import net.conczin.mca.entity.VillagerLike;
import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(VillagerEntityBaseModelMCA.class)
public abstract class VillagerEntityBaseModelMCAMixin<T extends LivingEntity & VillagerLike<T>> {
    @Inject(method = "setupAnim(Lnet/minecraft/world/entity/LivingEntity;FFFFF)V", at = @At("TAIL"))
    private void mcafreshanims$applyFreshAnimations(
            T villager,
            float limbAngle,
            float limbDistance,
            float animationProgress,
            float headYaw,
            float headPitch,
            CallbackInfo ci
    ) {
        FreshNpcAnimator.animate(
                (VillagerEntityBaseModelMCA<T>) (Object) this,
                villager,
                limbAngle,
                limbDistance,
                animationProgress,
                headYaw,
                headPitch
        );
    }
}
