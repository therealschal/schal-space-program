package de.schal.spaceprogram.entity;

import de.schal.spaceprogram.SchalSpaceProgram;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.SpawnGroup;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.util.Identifier;

public final class ModEntities {
    public static final EntityType<PassengerShuttleEntity> PASSENGER_SHUTTLE = Registry.register(
            Registries.ENTITY_TYPE,
            Identifier.of(SchalSpaceProgram.MOD_ID, "passenger_shuttle"),
            EntityType.Builder.create(PassengerShuttleEntity::new, SpawnGroup.MISC)
                    .dimensions(14.0F, 5.0F)
                    .maxTrackingRange(128)
                    .trackingTickInterval(3)
                    .build(RegistryKey.of(RegistryKeys.ENTITY_TYPE, Identifier.of(SchalSpaceProgram.MOD_ID, "passenger_shuttle")))
    );

    private ModEntities() {
    }

    public static void register() {
        SchalSpaceProgram.LOGGER.info("Registering Schal Space Program entities.");
    }
}
