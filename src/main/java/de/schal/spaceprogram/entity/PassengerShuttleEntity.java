package de.schal.spaceprogram.entity;

import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.data.DataTracker;
import net.minecraft.entity.data.TrackedData;
import net.minecraft.entity.data.TrackedDataHandlerRegistry;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.storage.ReadView;
import net.minecraft.storage.WriteView;
import net.minecraft.network.listener.ClientPlayPacketListener;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.s2c.play.EntitySpawnS2CPacket;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.network.EntityTrackerEntry;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.Heightmap;
import net.minecraft.world.World;
import net.minecraft.text.Text;

import java.util.List;

public final class PassengerShuttleEntity extends Entity {
    private static final TrackedData<Integer> ANIMATION_TICK =
            DataTracker.registerData(PassengerShuttleEntity.class, TrackedDataHandlerRegistry.INTEGER);
    private static final TrackedData<Integer> FLIGHT_PHASE =
            DataTracker.registerData(PassengerShuttleEntity.class, TrackedDataHandlerRegistry.INTEGER);
    private static final TrackedData<Integer> NPC_SHIP_CLASS =
            DataTracker.registerData(PassengerShuttleEntity.class, TrackedDataHandlerRegistry.INTEGER);

    public static final int NPC_FIGHTER = 0;
    public static final int NPC_LARGE_PASSENGER = 1;
    public static final int NPC_CARGO = 2;

    private static final int PHASE_LANDING = 0;
    private static final int PHASE_LANDED = 1;
    private static final int PHASE_TAKEOFF = 2;
    private static final RegistryKey<World> MOON_WORLD_KEY =
            RegistryKey.of(RegistryKeys.WORLD, Identifier.of("schal_space_program", "moon"));

    private double landingStartY;
    private double landingTargetY;
    private double takeoffStartY;
    private boolean landingStarted;
    private boolean hadPassengers;
    private boolean departureArmed;
    private String requestedDestination = "";
    private double npcStartX;
    private double npcStartY;
    private double npcStartZ;
    private double npcEndX;
    private double npcEndY;
    private double npcEndZ;
    private int npcRouteDuration = 2400;

    public PassengerShuttleEntity(EntityType<?> type, World world) {
        super(type, world);
        this.setNoGravity(true);
    }

    public void beginLanding(double targetY) {
        this.landingStartY = this.getY();
        this.landingTargetY = targetY;
        this.landingStarted = true;
        this.dataTracker.set(FLIGHT_PHASE, PHASE_LANDING);
        this.dataTracker.set(ANIMATION_TICK, 0);
    }

    public void beginNpcPatrol(double endX, double endY, double endZ, int durationTicks) {
        this.npcStartX = this.getX();
        this.npcStartY = this.getY();
        this.npcStartZ = this.getZ();
        this.npcEndX = endX;
        this.npcEndY = endY;
        this.npcEndZ = endZ;
        this.npcRouteDuration = Math.max(200, durationTicks);
        this.dataTracker.set(FLIGHT_PHASE, 3);
        this.dataTracker.set(ANIMATION_TICK, 0);
        this.setNoGravity(true);
    }

    public int getAnimationTick() {
        return this.dataTracker.get(ANIMATION_TICK);
    }

    public int getFlightPhase() {
        return this.dataTracker.get(FLIGHT_PHASE);
    }

    public void setNpcShipClass(int shipClass) {
        this.dataTracker.set(NPC_SHIP_CLASS, Math.max(NPC_FIGHTER, Math.min(NPC_CARGO, shipClass)));
    }

    public int getNpcShipClass() {
        return this.dataTracker.get(NPC_SHIP_CLASS);
    }

    @Override
    protected void initDataTracker(DataTracker.Builder builder) {
        builder.add(ANIMATION_TICK, 0);
        builder.add(FLIGHT_PHASE, PHASE_LANDING);
        builder.add(NPC_SHIP_CLASS, NPC_LARGE_PASSENGER);
    }

    @Override
    protected void readCustomData(ReadView nbt) {
        this.landingStartY = nbt.getDouble("LandingStartY", 0.0D);
        this.landingTargetY = nbt.getDouble("LandingTargetY", 0.0D);
        this.takeoffStartY = nbt.getDouble("TakeoffStartY", 0.0D);
        this.landingStarted = nbt.getBoolean("LandingStarted", false);
        this.hadPassengers = nbt.getBoolean("HadPassengers", false);
        this.departureArmed = nbt.getBoolean("DepartureArmed", false);
        this.requestedDestination = nbt.getString("RequestedDestination", "");
        this.npcStartX = nbt.getDouble("NpcStartX", 0.0D);
        this.npcStartY = nbt.getDouble("NpcStartY", 0.0D);
        this.npcStartZ = nbt.getDouble("NpcStartZ", 0.0D);
        this.npcEndX = nbt.getDouble("NpcEndX", 0.0D);
        this.npcEndY = nbt.getDouble("NpcEndY", 0.0D);
        this.npcEndZ = nbt.getDouble("NpcEndZ", 0.0D);
        this.npcRouteDuration = Math.max(200, nbt.getInt("NpcRouteDuration", 0));
        this.dataTracker.set(ANIMATION_TICK, nbt.getInt("AnimationTick", 0));
        this.dataTracker.set(FLIGHT_PHASE, nbt.getInt("FlightPhase", 0));
        this.dataTracker.set(NPC_SHIP_CLASS, nbt.getInt("NpcShipClass", 0));
    }

    @Override
    protected void writeCustomData(WriteView nbt) {
        nbt.putDouble("LandingStartY", this.landingStartY);
        nbt.putDouble("LandingTargetY", this.landingTargetY);
        nbt.putDouble("TakeoffStartY", this.takeoffStartY);
        nbt.putBoolean("LandingStarted", this.landingStarted);
        nbt.putBoolean("HadPassengers", this.hadPassengers);
        nbt.putBoolean("DepartureArmed", this.departureArmed);
        nbt.putString("RequestedDestination", this.requestedDestination);
        nbt.putDouble("NpcStartX", this.npcStartX);
        nbt.putDouble("NpcStartY", this.npcStartY);
        nbt.putDouble("NpcStartZ", this.npcStartZ);
        nbt.putDouble("NpcEndX", this.npcEndX);
        nbt.putDouble("NpcEndY", this.npcEndY);
        nbt.putDouble("NpcEndZ", this.npcEndZ);
        nbt.putInt("NpcRouteDuration", this.npcRouteDuration);
        nbt.putInt("AnimationTick", this.getAnimationTick());
        nbt.putInt("FlightPhase", this.getFlightPhase());
        nbt.putInt("NpcShipClass", this.getNpcShipClass());
    }

    @Override
    public Packet<ClientPlayPacketListener> createSpawnPacket(EntityTrackerEntry entityTrackerEntry) {
        return new EntitySpawnS2CPacket(this, entityTrackerEntry);
    }

    @Override
    public ActionResult interact(PlayerEntity player, Hand hand) {
        // The client opens the destination menu. The server waits for the
        // validated route request instead of boarding immediately.
        return this.getFlightPhase() == PHASE_LANDED
                ? ActionResult.SUCCESS : ActionResult.PASS;
    }

    public boolean requestRoute(ServerPlayerEntity player, String destination) {
        if (this.getEntityWorld().isClient() || this.getFlightPhase() != PHASE_LANDED
                || player.hasVehicle() || this.squaredDistanceTo(player) > 64.0D
                || (!"moon".equals(destination) && !"station".equals(destination))) {
            return false;
        }
        RegistryKey<World> target = "moon".equals(destination)
                ? MOON_WORLD_KEY
                : RegistryKey.of(RegistryKeys.WORLD, Identifier.of("schal_space_program", "space"));
        if (this.getEntityWorld().getRegistryKey().equals(target)) return false;
        // Validate the target before boarding so a missing dimension can never
        // leave the player attached to a shuttle that climbs forever.
        MinecraftServer server = ((ServerWorld) this.getEntityWorld()).getServer();
        if (server == null || server.getWorld(target) == null) {
            player.sendMessage(Text.literal("Ziel nicht verfügbar. Die Dimension wurde nicht geladen."), false);
            return false;
        }
        if (!player.startRiding(this)) return false;
        this.requestedDestination = destination;
        this.departureArmed = true;
        this.dataTracker.set(ANIMATION_TICK, 0);
        return true;
    }

    @Override
    protected boolean canAddPassenger(Entity passenger) {
        int phase = this.getFlightPhase();
        // Moon arrivals transfer passengers while the shuttle is still descending.
        return (phase == PHASE_LANDING || phase == PHASE_LANDED)
                && this.getPassengerList().size() < 15;
    }

    @Override
    public Vec3d getPassengerRidingPos(Entity passenger) {
        return new Vec3d(this.getX(), this.getY() + 0.72D, this.getZ());
    }

    @Override
    public boolean damage(ServerWorld world, DamageSource source, float amount) {
        return false;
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
        if (this.getEntityWorld().isClient()) {
            return;
        }

        int phase = this.getFlightPhase();
        int tick = this.getAnimationTick();

        if (phase == PHASE_LANDING && this.landingStarted) {
            tick = Math.min(tick + 1, 100);
            this.dataTracker.set(ANIMATION_TICK, tick);
            double progress = Math.min(tick / 100.0D, 1.0D);
            // Fast initial descent, then gradually slow before touchdown.
            double easedDescent = 1.0D - Math.pow(1.0D - progress, 3.0D);
            this.setPosition(this.getX(),
                    this.landingStartY + (this.landingTargetY - this.landingStartY) * easedDescent,
                    this.getZ());

            // Keep the cabin level during descent; tilting the entity also tilts passengers.
            this.setPitch(0.0F);
            if (tick >= 100) {
                this.setPitch(0.0F);
                this.dataTracker.set(FLIGHT_PHASE, PHASE_LANDED);
                this.dataTracker.set(ANIMATION_TICK, 100);
                this.landingStarted = false;
            }
        } else if (phase == PHASE_LANDED) {
            if (this.departureArmed && !this.getPassengerList().isEmpty()) {
                // A summoned shuttle departs shortly after the passengers board.
                tick++;
                if (tick >= 40) {
                    this.takeoffStartY = this.getY();
                    this.dataTracker.set(FLIGHT_PHASE, PHASE_TAKEOFF);
                    this.dataTracker.set(ANIMATION_TICK, 0);
                } else {
                    this.dataTracker.set(ANIMATION_TICK, tick);
                }
            } else if (this.getPassengerList().isEmpty()) {
                // Boarding a landed shuttle arms a fresh trip.
                this.dataTracker.set(ANIMATION_TICK, 0);
            }
        } else if (phase == PHASE_TAKEOFF) {
            tick++;
            this.dataTracker.set(ANIMATION_TICK, tick);
            if (tick <= 20) {
                // Lift straight up first, keeping the shuttle level.
                double liftProgress = tick / 20.0D;
                double liftEase = liftProgress * liftProgress * (3.0D - 2.0D * liftProgress);
                this.setPosition(this.getX(), this.takeoffStartY + 4.0D * liftEase, this.getZ());
                this.setPitch(0.0F);
            } else {
                // Rotate nose-up, then accelerate into the sky.
                double turnProgress = Math.max(0.0D, Math.min(1.0D, (tick - 20.0D) / 25.0D));
                double turnEase = turnProgress * turnProgress * (3.0D - 2.0D * turnProgress);
                this.setPitch((float) (32.0D * turnEase));
                double climbProgress = Math.max(0.0D, (tick - 20.0D) / 80.0D);
                this.setPosition(this.getX(), this.takeoffStartY + 4.0D + 76.0D * climbProgress * climbProgress, this.getZ());
            }
            if (tick >= 100) {
                this.travelToOtherWorld();
            }
        } else if (phase == 3) {
            tick++;
            if (tick >= this.npcRouteDuration) {
                double oldStartX = this.npcStartX;
                double oldStartY = this.npcStartY;
                double oldStartZ = this.npcStartZ;
                this.npcStartX = this.npcEndX;
                this.npcStartY = this.npcEndY;
                this.npcStartZ = this.npcEndZ;
                this.npcEndX = oldStartX;
                this.npcEndY = oldStartY;
                this.npcEndZ = oldStartZ;
                tick = 0;
            }
            this.dataTracker.set(ANIMATION_TICK, tick);
            double progress = tick / (double) this.npcRouteDuration;
            double eased = progress * progress * (3.0D - 2.0D * progress);
            double nextX = this.npcStartX + (this.npcEndX - this.npcStartX) * eased;
            double nextY = this.npcStartY + (this.npcEndY - this.npcStartY) * eased;
            double nextZ = this.npcStartZ + (this.npcEndZ - this.npcStartZ) * eased;
            double dx = this.npcEndX - this.npcStartX;
            double dz = this.npcEndZ - this.npcStartZ;
            this.setYaw((float) Math.toDegrees(Math.atan2(-dx, dz)));
            this.setPitch((float) Math.toDegrees(Math.atan2(this.npcEndY - this.npcStartY,
                    Math.max(0.001D, Math.sqrt(dx * dx + dz * dz)))));
            this.setPosition(nextX, nextY, nextZ);
        }
        this.setVelocity(0.0D, 0.0D, 0.0D);
    }

    private void travelToOtherWorld() {
        MinecraftServer server = ((ServerWorld) this.getEntityWorld()).getServer();
        if (server == null || !(this.getEntityWorld() instanceof ServerWorld source)) {
            return;
        }

        RegistryKey<World> destinationKey;
        if ("moon".equals(this.requestedDestination)) {
            destinationKey = MOON_WORLD_KEY;
        } else if ("station".equals(this.requestedDestination)) {
            destinationKey = RegistryKey.of(RegistryKeys.WORLD,
                    Identifier.of("schal_space_program", "space"));
        } else {
            // Backward-compatible fallback for shuttles saved before route selection.
            destinationKey = source.getRegistryKey() == World.OVERWORLD
                    ? MOON_WORLD_KEY : World.OVERWORLD;
        }

        ServerWorld destination = server.getWorld(destinationKey);
        if (destination == null) {
            // Recover passengers instead of retrying at high altitude forever.
            for (Entity passenger : List.copyOf(this.getPassengerList())) {
                passenger.stopRiding();
                if (passenger instanceof ServerPlayerEntity player) {
                    player.teleport(source, this.getX(), source.getTopY(
                            Heightmap.Type.MOTION_BLOCKING_NO_LEAVES,
                            BlockPos.ofFloored(this.getX(), this.getY(), this.getZ()).getX(),
                            BlockPos.ofFloored(this.getX(), this.getY(), this.getZ()).getZ()) + 1.0D,
                            this.getZ(), java.util.Set.of(), this.getYaw(), 0.0F, false);
                    player.sendMessage(Text.literal("Flug abgebrochen: Ziel-Dimension nicht verfügbar."), false);
                }
            }
            this.discard();
            return;
        }

        double x = this.getX();
        double z = this.getZ();
        double landingY;
        if ("station".equals(this.requestedDestination)) {
            // ASTRAL SPACE HUB's east hangar floor is at Y=94, X=149, Z=0.
            x = 149.5D;
            z = 0.5D;
            landingY = 94.5D;
        } else {
            int blockX = BlockPos.ofFloored(x, 0.0D, z).getX();
            int blockZ = BlockPos.ofFloored(x, 0.0D, z).getZ();
            // Ensure the destination terrain chunk exists before querying its height.
            destination.getChunk(blockX >> 4, blockZ >> 4);
            int surfaceY = destination.getTopY(
                    Heightmap.Type.MOTION_BLOCKING_NO_LEAVES, blockX, blockZ);
            landingY = surfaceY;
        }
        double arrivalY = landingY + 42.0D;

        PassengerShuttleEntity arrival = new PassengerShuttleEntity(this.getType(), destination);
        arrival.refreshPositionAndAngles(x, arrivalY, z, this.getYaw(), 0.0F);
        arrival.beginLanding(landingY);
        if (!destination.spawnEntity(arrival)) {
            for (Entity passenger : List.copyOf(this.getPassengerList())) {
                passenger.stopRiding();
                if (passenger instanceof ServerPlayerEntity player) {
                    player.teleport(source, this.getX(), this.getY() + 2.0D, this.getZ(),
                            java.util.Set.of(), this.getYaw(), 0.0F, false);
                    player.sendMessage(Text.literal("Flug abgebrochen: Shuttle konnte nicht erstellt werden."), false);
                }
            }
            this.discard();
            return;
        }

        List<Entity> passengers = List.copyOf(this.getPassengerList());
        for (Entity passenger : passengers) {
            passenger.stopRiding();
            if (passenger instanceof ServerPlayerEntity player) {
                player.teleport(destination, x, arrivalY, z, java.util.Set.of(), this.getYaw(), 0.0F, false);
                if (!player.startRiding(arrival)) {
                    player.teleport(destination, x + 2.0D, landingY + 1.0D, z,
                            java.util.Set.of(), this.getYaw(), 0.0F, false);
                }
            }
        }
        this.discard();
    }
}
