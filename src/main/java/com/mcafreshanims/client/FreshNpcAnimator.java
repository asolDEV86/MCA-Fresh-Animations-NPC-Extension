/*
 * MCA Fresh Animations: NPC Extension - Expressive animations for MCA Reborn NPCs
 * Copyright (C) 2026
 *
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 */
package com.mcafreshanims.client;

import net.conczin.mca.client.model.VillagerPlayerModel;
import net.conczin.mca.entity.VillagerLike;
import net.conczin.mca.entity.ai.relationship.AgeState;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.entity.LivingEntity;

public final class FreshNpcAnimator {
    private FreshNpcAnimator() {
    }

    public static <T extends LivingEntity & VillagerLike<T>> void animate(
            VillagerPlayerModel<T> model,
            T entity,
            float limbSwing,
            float limbSwingAmount,
            float ageInTicks,
            float netHeadYaw,
            float headPitch
    ) {
        // Defer to EMF if the user has an active custom player.jem animation pack.
        if (EmfCompat.isEmfAnimating(model.head)) {
            return;
        }

        if (entity.isSleeping()) {
            return;
        }

        boolean isBaby = entity.getAgeState() == AgeState.BABY;
        boolean isPanicking = entity.getVillagerBrain().isPanicking();
        float clampedMove = Mth.clamp(limbSwingAmount, 0.0f, 1.0f);
        float idleWeight = Mth.clamp(1.0f - clampedMove * 3.5f, 0.0f, 1.0f);
        float moveWeight = Mth.clamp(clampedMove * 1.4f, 0.0f, 1.0f);

        // 1. Idle breathing & subtle organic sway
        if (idleWeight > 0.001f) {
            float breath = Mth.sin(ageInTicks * 0.085f);
            float slowSway = Mth.sin(ageInTicks * 0.045f);

            model.body.xRot += breath * 0.022f * idleWeight;
            model.body.y += breath * 0.16f * idleWeight;
            model.head.y += breath * 0.16f * idleWeight;
            model.head.zRot += slowSway * 0.028f * idleWeight;

            if (!isPanicking) {
                if (model.leftArmPose == HumanoidModel.ArmPose.EMPTY) {
                    model.leftArm.y += breath * 0.20f * idleWeight;
                    model.leftArm.zRot -= (0.045f + breath * 0.022f) * idleWeight;
                }
                if (model.rightArmPose == HumanoidModel.ArmPose.EMPTY) {
                    model.rightArm.y += breath * 0.20f * idleWeight;
                    model.rightArm.zRot += (0.045f + breath * 0.022f) * idleWeight;
                }
            }
        }

        // 2. Dynamic walk / sprint motion
        if (moveWeight > 0.001f && !model.riding && !entity.isVisuallySwimming()) {
            float stride = limbSwing * 0.6662f;
            float sprintFactor = entity.isSprinting() ? 1.0f : 0.0f;
            float babyScale = isBaby ? 0.55f : 1.0f;

            // Vertical bounce at double stride frequency
            float bob = -Math.abs(Mth.cos(stride)) * (0.80f + 0.55f * sprintFactor) * moveWeight * babyScale;
            model.body.y += bob;
            model.head.y += bob * 0.85f;
            model.leftArm.y += bob * 0.90f;
            model.rightArm.y += bob * 0.90f;

            // Forward torso lean
            float lean = (0.055f + 0.135f * sprintFactor) * moveWeight;
            model.body.xRot += lean;

            // Torso counter-twist & head stabilization
            float twist = Mth.cos(stride) * (0.075f + 0.06f * sprintFactor) * moveWeight;
            model.body.yRot += twist;
            model.head.yRot -= twist * 0.45f;

            // Expressive head tilt & subtle nod
            model.head.zRot += Mth.sin(stride) * (0.032f + 0.025f * sprintFactor) * moveWeight;
            model.head.xRot += Mth.cos(stride * 2.0f) * 0.028f * moveWeight;

            // Expressive arm swing & shoulder roll
            if (!isPanicking) {
                float armBoost = 0.16f * (1.0f + 0.4f * sprintFactor) * moveWeight;
                if (model.leftArmPose == HumanoidModel.ArmPose.EMPTY) {
                    model.leftArm.zRot -= 0.055f * moveWeight;
                    model.leftArm.xRot += Mth.cos(stride) * armBoost;
                }
                if (model.rightArmPose == HumanoidModel.ArmPose.EMPTY) {
                    model.rightArm.zRot += 0.055f * moveWeight;
                    model.rightArm.xRot -= Mth.cos(stride) * armBoost;
                }
            }
        }

        // 3. Swimming undulation
        if (entity.isVisuallySwimming()) {
            float swimWave = Mth.sin(ageInTicks * 0.25f);
            model.body.xRot += swimWave * 0.06f;
            model.head.xRot -= swimWave * 0.05f;
        }

        // 4. Attack / work swing torso follow-through
        if (model.attackTime > 0.0f) {
            float swing = Mth.sin(Mth.sqrt(model.attackTime) * Mth.TWO_PI);
            float dir = entity.getMainArm() == HumanoidArm.RIGHT ? -1.0f : 1.0f;
            model.body.yRot += swing * 0.22f * dir;
            model.head.yRot -= swing * 0.10f * dir;
        }

        // 5. Hurt flinch
        if (entity.hurtTime > 0) {
            float hurtRatio = Mth.clamp(entity.hurtTime / 10.0f, 0.0f, 1.0f);
            model.head.xRot -= hurtRatio * 0.20f;
            model.body.xRot -= hurtRatio * 0.12f;
        }

        // Keep hat and player wear layers aligned with animated bones
        model.hat.copyFrom(model.head);
        model.jacket.copyFrom(model.body);
        model.leftSleeve.copyFrom(model.leftArm);
        model.rightSleeve.copyFrom(model.rightArm);
        model.leftPants.copyFrom(model.leftLeg);
        model.rightPants.copyFrom(model.rightLeg);
    }
}
