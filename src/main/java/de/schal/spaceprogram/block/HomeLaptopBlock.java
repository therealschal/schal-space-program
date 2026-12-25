package de.schal.spaceprogram.block;

import de.schal.spaceprogram.screen.HomeLaptopScreenHandler;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemPlacementContext;
import net.minecraft.item.ItemStack;
import net.minecraft.screen.NamedScreenHandlerFactory;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.state.StateManager;
import net.minecraft.state.property.BooleanProperty;
import net.minecraft.state.property.EnumProperty;
import net.minecraft.state.property.Properties;
import net.minecraft.util.ActionResult;
import net.minecraft.util.BlockMirror;
import net.minecraft.util.BlockRotation;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public final class HomeLaptopBlock extends Block {
    public static final EnumProperty<net.minecraft.util.math.Direction> FACING = Properties.HORIZONTAL_FACING;
    public static final BooleanProperty OPEN = BooleanProperty.of("open");

    public HomeLaptopBlock(Settings settings) {
        super(settings);
        setDefaultState(getStateManager().getDefaultState()
                .with(FACING, net.minecraft.util.math.Direction.NORTH)
                .with(OPEN, false));
    }

    @Override
    protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
        builder.add(FACING, OPEN);
    }

    @Override
    public BlockState rotate(BlockState state, BlockRotation rotation) {
        return state.with(FACING, rotation.rotate(state.get(FACING)));
    }

    @Override
    public BlockState mirror(BlockState state, BlockMirror mirror) {
        return state.rotate(mirror.getRotation(state.get(FACING)));
    }

    @Override
    public BlockState getPlacementState(ItemPlacementContext ctx) {
        return getDefaultState().with(FACING, ctx.getHorizontalPlayerFacing().getOpposite());
    }

    @Override
    public ActionResult onUse(BlockState state, World world, BlockPos pos,
                              PlayerEntity player, BlockHitResult hit) {
        if (world.isClient()) return ActionResult.SUCCESS;

        boolean isOpen = state.get(OPEN);
        if (!isOpen && !player.isSneaking()) {
            world.setBlockState(pos, state.with(OPEN, true), 3);
            player.sendMessage(net.minecraft.text.Text.translatable("message.schal_space_program.laptop_opened"), true);
            return ActionResult.SUCCESS;
        }

        if (isOpen && player.isSneaking()) {
            world.setBlockState(pos, state.with(OPEN, false), 3);
            player.sendMessage(net.minecraft.text.Text.translatable("message.schal_space_program.laptop_closed"), true);
            return ActionResult.SUCCESS;
        }

        if (!isOpen) {
            ItemStack laptop = new ItemStack(this);
            if (player.getInventory().insertStack(laptop)) {
                world.removeBlock(pos, false);
                player.sendMessage(net.minecraft.text.Text.translatable("message.schal_space_program.laptop_picked_up"), true);
            } else {
                player.sendMessage(net.minecraft.text.Text.translatable("message.schal_space_program.inventory_full"), true);
            }
            return ActionResult.SUCCESS;
        }

        player.openHandledScreen(new NamedScreenHandlerFactory() {
            @Override
            public net.minecraft.text.Text getDisplayName() {
                return net.minecraft.text.Text.translatable("block.schal_space_program.home_laptop");
            }

            @Override
            public ScreenHandler createMenu(int syncId,
                    net.minecraft.entity.player.PlayerInventory inventory, PlayerEntity playerEntity) {
                return new HomeLaptopScreenHandler(syncId, inventory);
            }
        });
        return ActionResult.SUCCESS;
    }
}
