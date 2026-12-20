package de.schal.spaceprogram;

import de.schal.spaceprogram.block.ModBlocks;
import de.schal.spaceprogram.command.CreditCommands;
import de.schal.spaceprogram.command.CitizenCommands;
import de.schal.spaceprogram.data.CitizenSimulation;
import de.schal.spaceprogram.entity.ModEntities;
import de.schal.spaceprogram.item.ModItems;
import de.schal.spaceprogram.screen.ModScreenHandlers;
import de.schal.spaceprogram.worldgen.MoonChunkGenerator;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;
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
        ModEntities.register();
        ModItems.register();
        Registry.register(Registries.CHUNK_GENERATOR,
                Identifier.of(MOD_ID, "moon"), MoonChunkGenerator.CODEC);
        ModScreenHandlers.register();
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.FUNCTIONAL).register(
                entries -> {
                    entries.add(ModBlocks.JOB_TERMINAL_ITEM);
                    entries.add(ModItems.SHUTTLE_CALL);
                }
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
