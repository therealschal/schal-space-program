package de.schal.spaceprogram;

import de.schal.spaceprogram.block.ModBlocks;
import de.schal.spaceprogram.command.CreditCommands;
import de.schal.spaceprogram.command.CitizenCommands;
import de.schal.spaceprogram.data.CitizenSimulation;
import de.schal.spaceprogram.screen.ModScreenHandlers;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.item.ItemGroups;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class SchalSpaceProgram implements ModInitializer {
    public static final String MOD_ID = "schal_space_program";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitialize() {
        ModBlocks.register();
        ModScreenHandlers.register();
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.FUNCTIONAL).register(
                entries -> entries.add(ModBlocks.JOB_TERMINAL_ITEM)
        );
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.NATURAL).register(
                entries -> {
                    entries.add(ModBlocks.LUNAR_REGOLITH_ITEM);
                    entries.add(ModBlocks.MOON_STONE_ITEM);
                }
        );
        CreditCommands.register();
        CitizenCommands.register();
        CitizenSimulation.register();
        LOGGER.info("Schal Space Program initialised.");
    }
}
