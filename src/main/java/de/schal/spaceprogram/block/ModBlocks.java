package de.schal.spaceprogram.block;

import de.schal.spaceprogram.SchalSpaceProgram;
import de.schal.spaceprogram.screen.JobTerminalScreenHandler;
import net.minecraft.block.AbstractBlock;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.screen.NamedScreenHandlerFactory;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.text.Text;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Identifier;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public final class ModBlocks {
    public static final Block LUNAR_REGOLITH = Registry.register(
            Registries.BLOCK, Identifier.of(SchalSpaceProgram.MOD_ID, "lunar_regolith"),
            new Block(AbstractBlock.Settings.copy(net.minecraft.block.Blocks.STONE).strength(1.8F))
    );
    public static final Item LUNAR_REGOLITH_ITEM = Registry.register(
            Registries.ITEM, Identifier.of(SchalSpaceProgram.MOD_ID, "lunar_regolith"),
            new BlockItem(LUNAR_REGOLITH, new Item.Settings())
    );

    public static final Block MOON_STONE = Registry.register(
            Registries.BLOCK, Identifier.of(SchalSpaceProgram.MOD_ID, "moon_stone"),
            new Block(AbstractBlock.Settings.copy(net.minecraft.block.Blocks.DEEPSLATE).strength(2.6F))
    );
    public static final Item MOON_STONE_ITEM = Registry.register(
            Registries.ITEM, Identifier.of(SchalSpaceProgram.MOD_ID, "moon_stone"),
            new BlockItem(MOON_STONE, new Item.Settings())
    );

    public static final JobTerminalBlock JOB_TERMINAL = Registry.register(
            Registries.BLOCK, Identifier.of(SchalSpaceProgram.MOD_ID, "job_terminal"),
            new JobTerminalBlock(AbstractBlock.Settings.copy(net.minecraft.block.Blocks.IRON_BLOCK).strength(3.5F))
    );
    public static final Item JOB_TERMINAL_ITEM = Registry.register(
            Registries.ITEM, Identifier.of(SchalSpaceProgram.MOD_ID, "job_terminal"),
            new BlockItem(JOB_TERMINAL, new Item.Settings())
    );

    public static final HomeLaptopBlock HOME_LAPTOP = Registry.register(
            Registries.BLOCK, Identifier.of(SchalSpaceProgram.MOD_ID, "home_laptop"),
            new HomeLaptopBlock(AbstractBlock.Settings.copy(net.minecraft.block.Blocks.IRON_BLOCK)
                    .strength(2.0F).nonOpaque())
    );
    public static final Item HOME_LAPTOP_ITEM = Registry.register(
            Registries.ITEM, Identifier.of(SchalSpaceProgram.MOD_ID, "home_laptop"),
            new BlockItem(HOME_LAPTOP, new Item.Settings())
    );


    public static final Block WIFI_ROUTER = Registry.register(
            Registries.BLOCK, Identifier.of(SchalSpaceProgram.MOD_ID, "wifi_router"),
            new Block(AbstractBlock.Settings.copy(net.minecraft.block.Blocks.IRON_BLOCK)
                    .strength(2.5F).nonOpaque())
    );
    public static final Item WIFI_ROUTER_ITEM = Registry.register(
            Registries.ITEM, Identifier.of(SchalSpaceProgram.MOD_ID, "wifi_router"),
            new BlockItem(WIFI_ROUTER, new Item.Settings())
    );

    private ModBlocks() {}
    public static void register() {
        SchalSpaceProgram.LOGGER.info("Registering blocks for " + SchalSpaceProgram.MOD_ID);
    }

    public static final class JobTerminalBlock extends Block {
        public JobTerminalBlock(Settings settings) { super(settings); }

        @Override
        public ActionResult onUse(BlockState state, World world, BlockPos pos,
                                  PlayerEntity player, BlockHitResult hit) {
            if (!world.isClient()) {
                player.openHandledScreen(new NamedScreenHandlerFactory() {
                    @Override
                    public Text getDisplayName() {
                        return Text.translatable("block.schal_space_program.job_terminal");
                    }
                    @Override
                    public ScreenHandler createMenu(int syncId,
                            net.minecraft.entity.player.PlayerInventory inventory, PlayerEntity playerEntity) {
                        return new JobTerminalScreenHandler(syncId, inventory);
                    }
                });
            }
            return ActionResult.SUCCESS;
        }
    }
}
