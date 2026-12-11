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

import net.minecraft.client.model.geom.ModelPart;
import net.neoforged.fml.ModList;
import traben.entity_model_features.models.parts.EMFModelPart;

public final class EmfCompat {
    private static final boolean EMF_LOADED = ModList.get().isLoaded("entity_model_features");

    private EmfCompat() {
    }

    /**
     * Returns true if EMF is installed and already driving custom animations on this model part.
     */
    public static boolean isEmfAnimating(ModelPart part) {
        if (!EMF_LOADED) {
            return false;
        }
        return EmfCheck.hasCustomAnims(part);
    }

    private static final class EmfCheck {
        private static boolean hasCustomAnims(ModelPart part) {
            if (part instanceof EMFModelPart emfPart) {
                var root = emfPart.getRoot();
                return root != null && root.containsCustomAnims;
            }
            return false;
        }
    }
}
