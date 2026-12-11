/*
 * MCA Fresh Animations: NPC Extension - Expressive animations for MCA Reborn NPCs
 * Copyright (C) 2026
 *
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 */
package com.mcafreshanims;

import com.mojang.logging.LogUtils;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.fml.common.Mod;
import org.slf4j.Logger;

@Mod(value = MCAFreshAnimations.MOD_ID, dist = Dist.CLIENT)
public final class MCAFreshAnimations {
    public static final String MOD_ID = "mcafreshanims";
    public static final Logger LOGGER = LogUtils.getLogger();

    public MCAFreshAnimations() {
        LOGGER.info("MCA Fresh Animations: NPC Extension initialized (GPL-3.0).");
    }
}
