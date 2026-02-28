package com.example.blockspeedmod.config;

import com.example.blockspeedmod.BlockSpeedMod;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import net.minecraft.server.MinecraftServer;

import java.io.IOException;
import java.io.Reader;
import java.io.Writer;
import java.nio.file.Files;
import java.nio.file.Path;

/**
 * Manages loading and saving the per-world {@link WorldConfig}.
 * The config file is stored inside the world's save directory:
 * {@code <world>/blockspeedmod/config.json}
 */
public class WorldConfigManager {

    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private static final String CONFIG_DIR  = "blockspeedmod";
    private static final String CONFIG_FILE = "config.json";

    /** The currently active config (one per server/world session). */
    private static WorldConfig activeConfig = new WorldConfig();

    // ---------------------------------------------------------------
    // Public API
    // ---------------------------------------------------------------

    public static WorldConfig getConfig() {
        return activeConfig;
    }

    /**
     * Load the config from the world save directory.
     * Called when the overworld is loaded.
     */
    public static void loadConfig(MinecraftServer server) {
        Path configPath = getConfigPath(server);
        if (Files.exists(configPath)) {
            try (Reader reader = Files.newBufferedReader(configPath)) {
                activeConfig = GSON.fromJson(reader, WorldConfig.class);
                if (activeConfig == null) {
                    activeConfig = new WorldConfig();
                }
                BlockSpeedMod.LOGGER.info("BlockSpeedMod: config loaded from {}", configPath);
            } catch (IOException e) {
                BlockSpeedMod.LOGGER.error("BlockSpeedMod: failed to load config", e);
                activeConfig = new WorldConfig();
            }
        } else {
            // First time – use defaults and persist them
            activeConfig = new WorldConfig();
            saveConfig(server);
            BlockSpeedMod.LOGGER.info("BlockSpeedMod: created default config at {}", configPath);
        }
    }

    /**
     * Persist the current config to disk.
     * Called on world unload and after each command.
     */
    public static void saveConfig(MinecraftServer server) {
        Path configPath = getConfigPath(server);
        try {
            Files.createDirectories(configPath.getParent());
            try (Writer writer = Files.newBufferedWriter(configPath)) {
                GSON.toJson(activeConfig, writer);
            }
            BlockSpeedMod.LOGGER.info("BlockSpeedMod: config saved to {}", configPath);
        } catch (IOException e) {
            BlockSpeedMod.LOGGER.error("BlockSpeedMod: failed to save config", e);
        }
    }

    // ---------------------------------------------------------------
    // Helpers
    // ---------------------------------------------------------------

    private static Path getConfigPath(MinecraftServer server) {
        // getSavePath returns the world's root directory
        return server.getSavePath(net.minecraft.util.WorldSavePath.ROOT)
                .resolve(CONFIG_DIR)
                .resolve(CONFIG_FILE);
    }
}
