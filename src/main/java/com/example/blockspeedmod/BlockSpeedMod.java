package com.example.blockspeedmod;

import com.example.blockspeedmod.command.BlockSpeedCommands;
import com.example.blockspeedmod.config.WorldConfigManager;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerWorldEvents;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class BlockSpeedMod implements ModInitializer {

    public static final String MOD_ID = "blockspeedmod";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitialize() {
        LOGGER.info("BlockSpeedMod initializing...");

        // Register commands
        CommandRegistrationCallback.EVENT.register((dispatcher, registryAccess, environment) ->
                BlockSpeedCommands.register(dispatcher));

        // Load config when world loads
        ServerWorldEvents.LOAD.register((server, world) -> {
            if (world.getRegistryKey() == net.minecraft.world.World.OVERWORLD) {
                WorldConfigManager.loadConfig(server);
            }
        });

        // Save config when world saves/unloads
        ServerWorldEvents.UNLOAD.register((server, world) -> {
            if (world.getRegistryKey() == net.minecraft.world.World.OVERWORLD) {
                WorldConfigManager.saveConfig(server);
            }
        });

        LOGGER.info("BlockSpeedMod initialized.");
    }
}
