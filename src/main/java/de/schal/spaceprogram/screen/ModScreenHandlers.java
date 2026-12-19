package de.schal.spaceprogram.screen;

import de.schal.spaceprogram.SchalSpaceProgram;
import net.fabricmc.fabric.api.screenhandler.v1.ScreenHandlerRegistry;
import net.minecraft.screen.ScreenHandlerType;
import net.minecraft.util.Identifier;

public final class ModScreenHandlers {
    public static final ScreenHandlerType<JobTerminalScreenHandler> JOB_TERMINAL =
            ScreenHandlerRegistry.registerSimple(
                    Identifier.of(SchalSpaceProgram.MOD_ID, "job_terminal"),
                    JobTerminalScreenHandler::new
            );

    private ModScreenHandlers() {}

    public static void register() {
        SchalSpaceProgram.LOGGER.info("Registering screen handlers.");
    }
}
