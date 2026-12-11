/*
 * MCA Fresh Animations: NPC Extension - Expressive animations for MCA Reborn NPCs
 * Copyright (C) 2026 asoldev
 *
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 */
package com.mcafreshanims;

import net.fabricmc.api.ClientModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class MCAFreshAnimations implements ClientModInitializer {
    public static final String MOD_ID = "mcafreshanims";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitializeClient() {
        LOGGER.info("MCA Fresh Animations: NPC Extension initialized (GPL-3.0).");
    }
}
