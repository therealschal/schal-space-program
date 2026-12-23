package de.schal.spaceprogram.screen;

import de.schal.spaceprogram.SchalSpaceProgram;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.resource.featuretoggle.FeatureFlags;
import net.minecraft.screen.ScreenHandlerType;
import net.minecraft.util.Identifier;

public final class ModScreenHandlers {
    public static final ScreenHandlerType<JobTerminalScreenHandler> JOB_TERMINAL = Registry.register(
            Registries.SCREEN_HANDLER,
            Identifier.of(SchalSpaceProgram.MOD_ID, "job_terminal"),
            new ScreenHandlerType<>(JobTerminalScreenHandler::new, FeatureFlags.VANILLA_FEATURES)
    );
    public static final ScreenHandlerType<HomeLaptopScreenHandler> HOME_LAPTOP = Registry.register(
            Registries.SCREEN_HANDLER,
            Identifier.of(SchalSpaceProgram.MOD_ID, "home_laptop"),
            new ScreenHandlerType<>(HomeLaptopScreenHandler::new, FeatureFlags.VANILLA_FEATURES)
    );

    private ModScreenHandlers() {}

    public static void register() {
        SchalSpaceProgram.LOGGER.info("Registering screen handlers.");
    }
}
