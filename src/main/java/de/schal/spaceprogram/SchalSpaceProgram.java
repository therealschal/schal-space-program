package de.schal.spaceprogram;

import de.schal.spaceprogram.block.ModBlocks;
import de.schal.spaceprogram.command.CreditCommands;
import de.schal.spaceprogram.command.CitizenCommands;
import de.schal.spaceprogram.data.CitizenSimulation;
import de.schal.spaceprogram.entity.ModEntities;
import de.schal.spaceprogram.item.ModItems;
import de.schal.spaceprogram.screen.ModScreenHandlers;
import de.schal.spaceprogram.worldgen.MoonChunkGenerator;
import de.schal.spaceprogram.worldgen.SpaceChunkGenerator;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.item.ItemGroups;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.util.Identifier;
import net.minecraft.world.World;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class SchalSpaceProgram implements ModInitializer {
    public static final String MOD_ID = "schal_space_program";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);
    private static final RegistryKey<World> MOON_WORLD = RegistryKey.of(
            RegistryKeys.WORLD, Identifier.of(MOD_ID, "moon"));

    @Override
    public void onInitialize() {
        ModBlocks.register();
        ModEntities.register();
        ModItems.register();
        Registry.register(Registries.CHUNK_GENERATOR,
                Identifier.of(MOD_ID, "moon"), MoonChunkGenerator.CODEC);
        Registry.register(Registries.CHUNK_GENERATOR,
                Identifier.of(MOD_ID, "space"), SpaceChunkGenerator.CODEC);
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

        // The Moon has no atmosphere or weather. Keep its world weather clear
        // without changing the Overworld or any other dimension.
        ServerTickEvents.END_WORLD_TICK.register(world -> {
            if (MOON_WORLD.equals(world.getRegistryKey())) {
                world.setWeather(12_000, 0, false, false);
            }
        });

        LOGGER.info("Schal Space Program initialised.");
    }
}
