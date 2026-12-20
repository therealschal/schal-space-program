package de.schal.spaceprogram.item;

import de.schal.spaceprogram.SchalSpaceProgram;
import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public final class ModItems {
    public static final Item SHUTTLE_CALL = Registry.register(
            Registries.ITEM,
            Identifier.of(SchalSpaceProgram.MOD_ID, "shuttle_call"),
            new ShuttleCallItem(new Item.Settings().maxCount(1))
    );

    private ModItems() {
    }

    public static void register() {
        SchalSpaceProgram.LOGGER.info("Registering Schal Space Program items.");
    }
}
