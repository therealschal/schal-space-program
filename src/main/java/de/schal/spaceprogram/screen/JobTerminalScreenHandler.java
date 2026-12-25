package de.schal.spaceprogram.screen;

import de.schal.spaceprogram.data.PlayerDataState;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.text.Text;

public final class JobTerminalScreenHandler extends ScreenHandler {
    public JobTerminalScreenHandler(int syncId, PlayerInventory inventory) {
        super(ModScreenHandlers.JOB_TERMINAL, syncId);
    }

    @Override
    public boolean onButtonClick(PlayerEntity player, int id) {
        if (player.getEntityWorld().isClient() || !(player instanceof ServerPlayerEntity serverPlayer)) return false;
        PlayerDataState data = PlayerDataState.get(serverPlayer);
        switch (id) {
            case 0 -> {
                data.setJob(serverPlayer.getUuid(), "cargo");
                serverPlayer.sendMessage(Text.translatable("message.schal_space_program.job_cargo"), false);
            }
            case 1 -> {
                data.setJob(serverPlayer.getUuid(), "mechanic");
                serverPlayer.sendMessage(Text.translatable("message.schal_space_program.job_mechanic"), false);
            }
            case 2 -> {
                data.setJob(serverPlayer.getUuid(), "bounty_hunter");
                serverPlayer.sendMessage(Text.translatable("message.schal_space_program.job_bounty"), false);
            }
            case 3 -> {
                data.setJob(serverPlayer.getUuid(), "medic");
                serverPlayer.sendMessage(Text.translatable("message.schal_space_program.job_medic"), false);
            }
            case 4 -> {
                if (!"cargo".equals(data.getJob(serverPlayer.getUuid()))) {
                    serverPlayer.sendMessage(Text.translatable("message.schal_space_program.choose_cargo_first"), false);
                    return true;
                }
                int stage = data.getCargoOrderStage(serverPlayer.getUuid());
                if (stage == 0) {
                    data.setCargoOrderStage(serverPlayer.getUuid(), 1);
                    serverPlayer.sendMessage(Text.translatable("message.schal_space_program.order_accepted"), false);
                } else if (stage == 1) {
                    data.addCredits(serverPlayer.getUuid(), 100);
                    data.addJobXp(serverPlayer.getUuid(), 25);
                    data.setCargoOrderStage(serverPlayer.getUuid(), 2);
                    serverPlayer.sendMessage(Text.translatable("message.schal_space_program.order_completed"), false);
                } else {
                    data.setCargoOrderStage(serverPlayer.getUuid(), 0);
                    serverPlayer.sendMessage(Text.translatable("message.schal_space_program.order_ready"), false);
                }
            }
            default -> { return false; }
        }
        return true;
    }

    @Override
    public ItemStack quickMove(PlayerEntity player, int slot) { return ItemStack.EMPTY; }

    @Override
    public boolean canUse(PlayerEntity player) { return true; }
}
