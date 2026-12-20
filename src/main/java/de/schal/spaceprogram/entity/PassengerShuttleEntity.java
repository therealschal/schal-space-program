package de.schal.spaceprogram.entity;

import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.data.DataTracker;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.s2c.play.EntitySpawnS2CPacket;
import net.minecraft.server.network.EntityTrackerEntry;
import net.minecraft.network.listener.ClientPlayPacketListener;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.world.World;

/**
 * First stationary, visible version of the passenger shuttle.
 * Flight and boarding behaviour will be added in later stages.
 */
public final class PassengerShuttleEntity extends Entity {
    public PassengerShuttleEntity(EntityType<? extends PassengerShuttleEntity> type, World world) {
        super(type, world);
        this.setNoGravity(true);
    }

    @Override
    protected void initDataTracker(DataTracker.Builder builder) {
        // No synchronized state is needed for the static model preview yet.
    }

    @Override
    protected void readCustomDataFromNbt(NbtCompound nbt) {
        // No custom persistent data in the model-preview stage.
    }

    @Override
    protected void writeCustomDataToNbt(NbtCompound nbt) {
        // No custom persistent data in the model-preview stage.
    }

    @Override
    public Packet<ClientPlayPacketListener> createSpawnPacket(EntityTrackerEntry entityTrackerEntry) {
        return new EntitySpawnS2CPacket(this);
    }

    @Override
    public boolean isPushable() {
        return false;
    }

    @Override
    public boolean canHit() {
        return true;
    }

    @Override
    public void tick() {
        super.tick();
        this.setVelocity(0.0, 0.0, 0.0);
    }
}
