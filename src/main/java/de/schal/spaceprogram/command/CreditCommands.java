package de.schal.spaceprogram.command;

import com.mojang.brigadier.arguments.IntegerArgumentType;
import de.schal.spaceprogram.data.PlayerDataState;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.command.CommandManager;
import net.minecraft.text.Text;

import static net.minecraft.server.command.CommandManager.argument;
import static net.minecraft.server.command.CommandManager.literal;

public final class CreditCommands {
    private CreditCommands() {}

    public static void register() {
        CommandRegistrationCallback.EVENT.register((dispatcher, registryAccess, environment) ->
                dispatcher.register(literal("credits")
                        .executes(context -> {
                            ServerPlayerEntity player = context.getSource().getPlayerOrThrow();
                            int balance = PlayerDataState.get(player).getCredits(player.getUuid());
                            context.getSource().sendFeedback(
                                    () -> Text.translatable("command.schal_space_program.balance", balance), false);
                            return balance;
                        })
                        .then(literal("add").requires(CommandManager.requirePermissionLevel(CommandManager.GAMEMASTERS_CHECK))
                                .then(argument("amount", IntegerArgumentType.integer(1, 1_000_000))
                                        .executes(context -> {
                                            ServerPlayerEntity player = context.getSource().getPlayerOrThrow();
                                            int amount = IntegerArgumentType.getInteger(context, "amount");
                                            PlayerDataState data = PlayerDataState.get(player);
                                            data.addCredits(player.getUuid(), amount);
                                            context.getSource().sendFeedback(
                                                    () -> Text.translatable("command.schal_space_program.added",
                                                            amount, data.getCredits(player.getUuid())), true);
                                            return amount;
                                        }))))
        );
    }
}
