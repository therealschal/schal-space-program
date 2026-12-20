package de.schal.spaceprogram.client;

import de.schal.spaceprogram.render.MoonSkyRenderer;
import de.schal.spaceprogram.screen.JobTerminalScreen;
import de.schal.spaceprogram.screen.ModScreenHandlers;
import net.fabricmc.api.ClientModInitializer;
import net.minecraft.client.gui.screen.ingame.HandledScreens;

public final class SchalSpaceProgramClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        HandledScreens.register(ModScreenHandlers.JOB_TERMINAL, JobTerminalScreen::new);
        MoonSkyRenderer.initialize();
    }
}
