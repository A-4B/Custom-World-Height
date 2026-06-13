package com.custom_world_height.hindustani_gamer_fardin;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import net.fabricmc.loader.api.FabricLoader;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

public class CustomWorldHeightConfig {
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private static final File CONFIG_FILE = new File(FabricLoader.getInstance().getConfigDir().toFile(), "custom-world-height.json");

    public Map<String, Integer> dimensionHeights = new HashMap<>();

    public static CustomWorldHeightConfig load() {
        if (CONFIG_FILE.exists()) {
            try (FileReader reader = new FileReader(CONFIG_FILE)) {
                return GSON.fromJson(reader, CustomWorldHeightConfig.class);
            } catch (IOException e) {
                CustomWorldHeight.LOGGER.error("Failed to load config", e);
            }
        }
        return new CustomWorldHeightConfig();
    }

    public void save() {
        try (FileWriter writer = new FileWriter(CONFIG_FILE)) {
            GSON.toJson(this, writer);
        } catch (IOException e) {
            CustomWorldHeight.LOGGER.error("Failed to save config", e);
        }
    }

    public Integer getHeight(String dimensionKey) {
        return dimensionHeights.get(dimensionKey);
    }

    public void setHeight(String dimensionKey, int height) {
        dimensionHeights.put(dimensionKey, height);
        save();
    }
}
