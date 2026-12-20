package de.schal.spaceprogram.item;

import de.schal.spaceprogram.entity.ModEntities;
import de.schal.spaceprogram.entity.PassengerShuttleEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Hand;
import net.minecraft.util.TypedActionResult;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;

/**
 * Calls a passenger shuttle to a point a short distance in front of the player.
 * The initial test version spawns it stationary; approach flight is a later stage.
 */
public final class ShuttleCallItem extends Item {
    public ShuttleCallItem(Settings settings) {
        super(settings);
    }

    @Override
    public TypedActionResult<ItemStack> use(World world, PlayerEntity user, Hand hand) {
        ItemStack stack = user.getStackInHand(hand);
        if (!world.isClient) {
            Vec3d look = user.getRotationVec(1.0F);
            double x = user.getX() + look.x * 10.0D;
            double y = user.getY() + 2.0D;
            double z = user.getZ() + look.z * 10.0D;

            PassengerShuttleEntity shuttle = new PassengerShuttleEntity(ModEntities.PASSENGER_SHUTTLE, world);
            shuttle.refreshPositionAndAngles(x, y, z, user.getYaw(), 0.0F);
            world.spawnEntity(shuttle);
        }
        return TypedActionResult.success(stack, world.isClient);
    }
}
