/*
 * MCA Fresh Animations: NPC Extension - Expressive animations for MCA Reborn NPCs
 * Copyright (C) 2026 asoldev
 *
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 */
package com.mcafreshanims.client;

import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.client.model.geom.ModelPart;

import java.lang.reflect.Field;
import java.lang.reflect.Method;

public final class EmfCompat {
    private static final boolean EMF_LOADED = FabricLoader.getInstance().isModLoaded("entity_model_features");
    private static Class<?> emfModelPartClass;
    private static Method getRootMethod;
    private static Field containsCustomAnimsField;
    private static boolean reflectionFailed;

    private EmfCompat() {
    }

    /**
     * Returns true if EMF is installed and already driving custom animations on this model part.
     */
    public static boolean isEmfAnimating(ModelPart part) {
        if (!EMF_LOADED || reflectionFailed || part == null) {
            return false;
        }
        try {
            if (emfModelPartClass == null) {
                emfModelPartClass = Class.forName("traben.entity_model_features.models.parts.EMFModelPart");
                getRootMethod = emfModelPartClass.getMethod("getRoot");
            }
            if (!emfModelPartClass.isInstance(part)) {
                return false;
            }
            Object root = getRootMethod.invoke(part);
            if (root == null) {
                return false;
            }
            if (containsCustomAnimsField == null) {
                containsCustomAnimsField = root.getClass().getField("containsCustomAnims");
            }
            return containsCustomAnimsField.getBoolean(root);
        } catch (Throwable ignored) {
            reflectionFailed = true;
            return false;
        }
    }
}
