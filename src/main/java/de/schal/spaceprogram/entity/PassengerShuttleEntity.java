package de.schal.spaceprogram.entity;

import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.data.DataTracker;
import net.minecraft.entity.data.TrackedData;
import net.minecraft.entity.data.TrackedDataHandlerRegistry;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.listener.ClientPlayPacketListener;
import net.minecraft.server.network.EntityTrackerEntry;
import net.minecraft.network.packet.s2c.play.EntitySpawnS2CPacket;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.world.World;

public final class PassengerShuttleEntity extends Entity {
    private static final TrackedData<Integer> ANIMATION_TICK =
            DataTracker.registerData(PassengerShuttleEntity.class, TrackedDataHandlerRegistry.INTEGER);
    private double landingStartY;
    private double landingTargetY;
    private boolean landingStarted;

    public PassengerShuttleEntity(EntityType<? extends PassengerShuttleEntity> type, World world) {
        super(type, world);
        this.setNoGravity(true);
    }

    public void beginLanding(double targetY) {
        this.landingStartY = this.getY();
        this.landingTargetY = targetY;
        this.landingStarted = true;
    }

    public int getAnimationTick() {
        return this.dataTracker.get(ANIMATION_TICK);
    }

    @Override
    protected void initDataTracker(DataTracker.Builder builder) {
        builder.add(ANIMATION_TICK, 0);
    }

    @Override
    protected void readCustomDataFromNbt(NbtCompound nbt) {
        this.landingStartY = nbt.getDouble("LandingStartY");
        this.landingTargetY = nbt.getDouble("LandingTargetY");
        this.landingStarted = nbt.getBoolean("LandingStarted");
    }

    @Override
    protected void writeCustomDataToNbt(NbtCompound nbt) {
        nbt.putDouble("LandingStartY", this.landingStartY);
        nbt.putDouble("LandingTargetY", this.landingTargetY);
        nbt.putBoolean("LandingStarted", this.landingStarted);
    }

    @Override
    public Packet<ClientPlayPacketListener> createSpawnPacket(EntityTrackerEntry entityTrackerEntry) {
        return new EntitySpawnS2CPacket(this, entityTrackerEntry);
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
        if (!this.getWorld().isClient && this.landingStarted) {
            int tick = Math.min(this.getAnimationTick() + 1, 100);
            this.dataTracker.set(ANIMATION_TICK, tick);
            if (tick <= 60) {
                double progress = tick / 60.0D;
                double y = this.landingStartY + (this.landingTargetY - this.landingStartY) * progress;
                this.setPosition(this.getX(), y, this.getZ());
            }
        }
        this.setVelocity(0.0, 0.0, 0.0);
    }
}
