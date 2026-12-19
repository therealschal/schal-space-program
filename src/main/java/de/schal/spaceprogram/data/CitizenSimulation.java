package de.schal.spaceprogram.data;

import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.minecraft.server.MinecraftServer;

/**
 * Low-cost offline-style simulation for citizen data.
 * Visible entities and expensive AI are intentionally not part of this scheduler.
 */
public final class CitizenSimulation {
    private static final int INTERVAL_TICKS = 100;
    private static final int MAX_CITIZENS_PER_PASS = 8;
    private static int ticksUntilPass;

    private CitizenSimulation() {}

    public static void register() {
        ServerTickEvents.END_SERVER_TICK.register(CitizenSimulation::onServerTick);
    }

    private static void onServerTick(MinecraftServer server) {
        if (++ticksUntilPass < INTERVAL_TICKS) return;
        ticksUntilPass = 0;

        CitizenState state = CitizenState.get(server);
        state.simulateBatch(
                server.getOverworld().getTime(),
                server.getOverworld().getTimeOfDay(),
                MAX_CITIZENS_PER_PASS
        );
    }
}
