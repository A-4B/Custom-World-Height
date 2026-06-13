package com.custom_world_height.hindustani_gamer_fardin;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class CustomWorldHeight implements ModInitializer {
    public static final String MOD_ID = "custom-world-height";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);
    public static CustomWorldHeightConfig config;

    @Override
    public void onInitialize() {
        config = CustomWorldHeightConfig.load();
        
        CommandRegistrationCallback.EVENT.register((dispatcher, registryAccess, environment) -> {
            CustomWorldHeightCommand.register(dispatcher, registryAccess, environment);
        });
        
        LOGGER.info("Custom World Height mod initialized!");
    }
}
