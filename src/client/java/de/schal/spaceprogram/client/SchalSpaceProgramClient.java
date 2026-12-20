package de.schal.spaceprogram.client;

import de.schal.spaceprogram.entity.ModEntities;
import de.schal.spaceprogram.render.MoonSkyRenderer;
import de.schal.spaceprogram.render.PassengerShuttleRenderer;
import de.schal.spaceprogram.screen.JobTerminalScreen;
import de.schal.spaceprogram.screen.ModScreenHandlers;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.DimensionRenderingRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;
import net.minecraft.client.gui.screen.ingame.HandledScreens;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.util.Identifier;
import net.minecraft.world.World;

public final class SchalSpaceProgramClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        HandledScreens.register(ModScreenHandlers.JOB_TERMINAL, JobTerminalScreen::new);
        EntityRendererRegistry.register(ModEntities.PASSENGER_SHUTTLE, PassengerShuttleRenderer::new);
        MoonSkyRenderer.initialize();

        RegistryKey<World> moonWorld = RegistryKey.of(
                RegistryKeys.WORLD,
                Identifier.of("schal_space_program", "moon")
        );

        // The Moon has no atmosphere: suppress vanilla cloud and weather visuals.
        DimensionRenderingRegistry.registerCloudRenderer(moonWorld, context -> {
        });
        DimensionRenderingRegistry.registerWeatherRenderer(moonWorld, context -> {
        });
    }
}
