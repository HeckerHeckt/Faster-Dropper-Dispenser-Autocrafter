package com.example.blockspeedmod.command;

import com.example.blockspeedmod.config.WorldConfig;
import com.example.blockspeedmod.config.WorldConfigManager;
import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.IntegerArgumentType;
import com.mojang.brigadier.context.CommandContext;
import net.minecraft.server.command.CommandManager;
import net.minecraft.server.command.ServerCommandSource;
import net.minecraft.text.Text;

/**
 * Registers the three speed-configuration commands:
 * <ul>
 *   <li>/dropperAmount &lt;int&gt;</li>
 *   <li>/dispenserAmount &lt;int&gt;</li>
 *   <li>/autocrafterAmount &lt;int&gt;</li>
 * </ul>
 * No operator level is required so they work in singleplayer without cheats
 * overhead (the server always has op-level 4 for the local player).
 */
public class BlockSpeedCommands {

    public static void register(CommandDispatcher<ServerCommandSource> dispatcher) {

        // /dropperAmount <amount>
        dispatcher.register(
            CommandManager.literal("dropperAmount")
                .then(CommandManager.argument("amount", IntegerArgumentType.integer(1))
                    .executes(ctx -> setDropperAmount(ctx,
                            IntegerArgumentType.getInteger(ctx, "amount"))))
        );

        // /dispenserAmount <amount>
        dispatcher.register(
            CommandManager.literal("dispenserAmount")
                .then(CommandManager.argument("amount", IntegerArgumentType.integer(1))
                    .executes(ctx -> setDispenserAmount(ctx,
                            IntegerArgumentType.getInteger(ctx, "amount"))))
        );

        // /autocrafterAmount <amount>
        dispatcher.register(
            CommandManager.literal("autocrafterAmount")
                .then(CommandManager.argument("amount", IntegerArgumentType.integer(1))
                    .executes(ctx -> setAutocrafterAmount(ctx,
                            IntegerArgumentType.getInteger(ctx, "amount"))))
        );
    }

    // ---------------------------------------------------------------

    private static int setDropperAmount(CommandContext<ServerCommandSource> ctx, int amount) {
        WorldConfig config = WorldConfigManager.getConfig();
        config.setDropperAmount(amount);
        WorldConfigManager.saveConfig(ctx.getSource().getServer());
        ctx.getSource().sendFeedback(
            () -> Text.literal("§aDropper items per tick set to: §e" + config.getDropperAmount()),
            true
        );
        return amount;
    }

    private static int setDispenserAmount(CommandContext<ServerCommandSource> ctx, int amount) {
        WorldConfig config = WorldConfigManager.getConfig();
        config.setDispenserAmount(amount);
        WorldConfigManager.saveConfig(ctx.getSource().getServer());
        ctx.getSource().sendFeedback(
            () -> Text.literal("§aDispenser items per pulse set to: §e" + config.getDispenserAmount()),
            true
        );
        return amount;
    }

    private static int setAutocrafterAmount(CommandContext<ServerCommandSource> ctx, int amount) {
        WorldConfig config = WorldConfigManager.getConfig();
        config.setAutocrafterAmount(amount);
        WorldConfigManager.saveConfig(ctx.getSource().getServer());
        ctx.getSource().sendFeedback(
            () -> Text.literal("§aAutocrafter crafts per tick set to: §e" + config.getAutocrafterAmount()),
            true
        );
        return amount;
    }
}
