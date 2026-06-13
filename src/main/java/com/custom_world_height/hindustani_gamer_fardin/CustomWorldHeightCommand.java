package com.custom_world_height.hindustani_gamer_fardin;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.IntegerArgumentType;
import com.mojang.brigadier.arguments.StringArgumentType;
import net.minecraft.command.CommandRegistryAccess;
import net.minecraft.server.command.CommandManager;
import net.minecraft.server.command.ServerCommandSource;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;

public class CustomWorldHeightCommand {
    public static void register(CommandDispatcher<ServerCommandSource> dispatcher, CommandRegistryAccess registryAccess, CommandManager.RegistrationEnvironment environment) {
        dispatcher.register(CommandManager.literal("customworldheight")
                .requires(source -> source.hasPermissionLevel(2))
                .then(CommandManager.argument("height", IntegerArgumentType.integer(64, 4096))
                        .then(CommandManager.argument("dimension", StringArgumentType.word())
                                .executes(context -> {
                                    int height = IntegerArgumentType.getInteger(context, "height");
                                    String dimensionArg = StringArgumentType.getString(context, "dimension");
                                    String dimensionKey = "minecraft:" + dimensionArg;

                                    CustomWorldHeight.config.setHeight(dimensionKey, height);
                                    context.getSource().sendFeedback(() -> Text.literal("§e[Custom World Height] §aSet " + dimensionKey + " height limit to " + height + "! §c§lIMPORTANT: You MUST quit and restart Minecraft BEFORE loading any worlds! Using an existing world will cause crashes!"), true);

                                    return 1;
                                })
                        )
                        .executes(context -> {
                            int height = IntegerArgumentType.getInteger(context, "height");
                            Identifier dimensionId = context.getSource().getWorld().getRegistryKey().getValue();
                            String dimensionKey = dimensionId.toString();

                            CustomWorldHeight.config.setHeight(dimensionKey, height);
                            context.getSource().sendFeedback(() -> Text.literal("§e[Custom World Height] §aSet " + dimensionKey + " height limit to " + height + "! §c§lIMPORTANT: You MUST quit and restart Minecraft BEFORE loading any worlds! Using an existing world will cause crashes!"), true);

                            return 1;
                        })
                )
        );
    }
}
