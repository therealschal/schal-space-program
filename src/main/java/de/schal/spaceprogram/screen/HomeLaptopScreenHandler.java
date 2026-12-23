package de.schal.spaceprogram.screen;

import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.screen.ScreenHandler;

public final class HomeLaptopScreenHandler extends ScreenHandler {
    public HomeLaptopScreenHandler(int syncId, PlayerInventory inventory) {
        super(ModScreenHandlers.HOME_LAPTOP, syncId);
    }

    @Override
    public ItemStack quickMove(PlayerEntity player, int slot) {
        return ItemStack.EMPTY;
    }

    @Override
    public boolean canUse(PlayerEntity player) {
        return true;
    }
}
