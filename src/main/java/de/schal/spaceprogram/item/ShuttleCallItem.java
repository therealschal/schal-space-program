package de.schal.spaceprogram.item;

import de.schal.spaceprogram.entity.ModEntities;
import de.schal.spaceprogram.entity.PassengerShuttleEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Hand;
import net.minecraft.util.TypedActionResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.Heightmap;
import net.minecraft.world.World;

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
            double z = user.getZ() + look.z * 10.0D;
            // Summon at the terrain surface, not at the player's Y level.
            // This prevents the shuttle from appearing underground when called
            // from caves, tunnels, or lower terrain.
            int surfaceY = world.getTopY(
                    Heightmap.Type.MOTION_BLOCKING_NO_LEAVES,
                    BlockPos.ofFloored(x, user.getY(), z).getX(),
                    BlockPos.ofFloored(x, user.getY(), z).getZ()
            );
            double targetY = surfaceY - 0.55D;
            PassengerShuttleEntity shuttle = new PassengerShuttleEntity(ModEntities.PASSENGER_SHUTTLE, world);
            shuttle.refreshPositionAndAngles(x, targetY + 12.0D, z, user.getYaw(), 0.0F);
            shuttle.beginLanding(targetY);
            world.spawnEntity(shuttle);
        }
        return TypedActionResult.success(stack, world.isClient);
    }
}
