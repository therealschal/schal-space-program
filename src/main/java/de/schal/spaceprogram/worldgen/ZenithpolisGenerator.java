package de.schal.spaceprogram.worldgen;

import de.schal.spaceprogram.entity.ModEntities;
import de.schal.spaceprogram.entity.PassengerShuttleEntity;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerChunkEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.RailBlock;
import net.minecraft.block.enums.RailShape;
import net.minecraft.datafixer.DataFixTypes;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.SpawnReason;
import net.minecraft.entity.passive.VillagerEntity;
import net.minecraft.entity.vehicle.MinecartEntity;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.text.Text;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.world.Heightmap;
import net.minecraft.world.PersistentState;
import net.minecraft.world.PersistentStateType;
import net.minecraft.nbt.NbtOps;
import com.mojang.serialization.Codec;
import com.mojang.serialization.Dynamic;

import java.util.ArrayDeque;
import java.util.HashSet;
import java.util.Set;

/**
 * Chunk-at-a-time first-pass city generator for Zenithpolis.
 * The city centre is offset from world spawn; generated chunks are recorded so
 * revisiting the city never rebuilds player-modified areas.
 */
public final class ZenithpolisGenerator {
    public static final int CITY_CENTER_OFFSET = 350;
    public static final int CITY_SIZE = 384;
    private static final int HALF_SIZE = CITY_SIZE / 2;
    private static final String STATE_ID = "schal_space_program_zenithpolis";
    private static final ArrayDeque<ChunkPos> PENDING_CHUNKS = new ArrayDeque<>();
    private static final Set<Long> QUEUED_CHUNKS = new HashSet<>();

    private ZenithpolisGenerator() {}

    public static void register() {
        // Never build an entire city chunk inside CHUNK_LOAD: that callback runs on
        // the server thread and can stall chunk delivery on mobile devices.
        ServerChunkEvents.CHUNK_LOAD.register((world, chunk) -> {
            if (world.isClient() || world != world.getServer().getOverworld()) return;

            BlockPos spawn = world.getSpawnPoint().getPos();
            int centerX = spawn.getX() + CITY_CENTER_OFFSET;
            int centerZ = spawn.getZ();
            int minX = chunk.getPos().getStartX();
            int minZ = chunk.getPos().getStartZ();
            int maxX = minX + 15;
            int maxZ = minZ + 15;

            if (maxX < centerX - HALF_SIZE || minX > centerX + HALF_SIZE
                    || maxZ < centerZ - HALF_SIZE || minZ > centerZ + HALF_SIZE) return;

            long key = chunk.getPos().toLong();
            ZenithpolisState state = world.getPersistentStateManager()
                    .getOrCreate(ZenithpolisState.TYPE);
            if (!state.isGenerated(key) && QUEUED_CHUNKS.add(key)) {
                ChunkPos cityCenterChunk = new ChunkPos(Math.floorDiv(centerX, 16),
                        Math.floorDiv(centerZ, 16));
                if (chunk.getPos().equals(cityCenterChunk)) {
                    // Generate the destination chunk first so teleporting players
                    // do not arrive in an empty city while the queue catches up.
                    PENDING_CHUNKS.addFirst(chunk.getPos());
                } else {
                    PENDING_CHUNKS.addLast(chunk.getPos());
                }
            }
        });

        // Build at most one city chunk per server tick. Minecraft can continue
        // loading/rendering chunks instead of freezing while hundreds of blocks
        // are placed synchronously during teleportation.
        ServerTickEvents.END_SERVER_TICK.register(server -> {
            ServerWorld world = server.getOverworld();
            ChunkPos next = PENDING_CHUNKS.pollFirst();
            if (next == null) return;
            long key = next.toLong();
            QUEUED_CHUNKS.remove(key);
            if (!world.isChunkLoaded(next.x, next.z)) return;

            ZenithpolisState state = world.getPersistentStateManager()
                    .getOrCreate(ZenithpolisState.TYPE, STATE_ID);
            if (state.isGenerated(key)) return;

            int centerX = world.getSpawnPoint().getPos().getX() + CITY_CENTER_OFFSET;
            int centerZ = world.getSpawnPoint().getPos().getZ();
            int minX = next.getStartX();
            int minZ = next.getStartZ();
            int maxX = minX + 15;
            int maxZ = minZ + 15;
            int baseY = world.getTopY(Heightmap.Type.WORLD_SURFACE, centerX, centerZ);

            generateChunk(world, minX, minZ, centerX, centerZ, baseY);
            spawnShopkeepersForChunk(world, minX, minZ, maxX, maxZ, centerX, centerZ, baseY);
            state.markGenerated(key);

            if (!state.isTrafficSpawned()
                    && centerX >= minX && centerX <= maxX
                    && centerZ >= minZ && centerZ <= maxZ) {
                spawnNpcShuttles(world, centerX, centerZ,
                        world.getTopY(Heightmap.Type.WORLD_SURFACE, centerX, centerZ));
                state.markTrafficSpawned();
            }
        });
    }

    private static void generateChunk(ServerWorld world, int startX, int startZ,
                                       int centerX, int centerZ, int baseY) {
        BlockPos.Mutable pos = new BlockPos.Mutable();
        for (int x = startX; x < startX + 16; x++) {
            for (int z = startZ; z < startZ + 16; z++) {
                int dx = x - centerX;
                int dz = z - centerZ;
                if (Math.abs(dx) > HALF_SIZE || Math.abs(dz) > HALF_SIZE) continue;

                // Level the city plot and remove trees/terrain above the chosen build plane.
                place(world, pos, x, baseY - 1, z, Blocks.SMOOTH_STONE);
                place(world, pos, x, baseY, z, Blocks.GRASS_BLOCK);
                for (int y = baseY + 1; y <= baseY + 38; y++) {
                    pos.set(x, y, z);
                    if (!world.getBlockState(pos).isAir()) {
                        world.setBlockState(pos, Blocks.AIR.getDefaultState(), Block.NOTIFY_ALL);
                    }
                }

                // City street grid: broad avenues, side streets and sidewalks.
                int roadX = Math.floorMod(dx + 32, 64) - 32;
                int roadZ = Math.floorMod(dz + 32, 64) - 32;
                boolean avenue = Math.abs(roadX) <= 4 || Math.abs(roadZ) <= 4;
                boolean sidewalk = (Math.abs(roadX) >= 5 && Math.abs(roadX) <= 7)
                        || (Math.abs(roadZ) >= 5 && Math.abs(roadZ) <= 7);
                if (avenue) {
                    place(world, pos, x, baseY, z, Blocks.GRAY_CONCRETE);
                    if (Math.abs(roadX) == 4 || Math.abs(roadZ) == 4) {
                        place(world, pos, x, baseY + 1, z, Blocks.WHITE_CONCRETE);
                    }
                    if ((Math.abs(roadX) <= 1 && Math.abs(roadZ) > 5)
                            || (Math.abs(roadZ) <= 1 && Math.abs(roadX) > 5)) {
                        if (Math.floorMod(x + z, 12) < 4) {
                            place(world, pos, x, baseY + 1, z, Blocks.YELLOW_CONCRETE);
                        }
                    }
                } else if (sidewalk) {
                    place(world, pos, x, baseY, z, Blocks.SMOOTH_STONE);
                }

                // East-west tram corridor through the downtown core.
                if (dz == 0 && dx >= -180 && dx <= 180) {
                    place(world, pos, x, baseY + 1, z,
                            Blocks.RAIL.getDefaultState().with(RailBlock.SHAPE, RailShape.EAST_WEST));
                }

                // Regional railway leaves Zenithpolis on its eastern side toward Schal Industries.
                if (dz == -100 && dx >= 150 && dx <= HALF_SIZE) {
                    place(world, pos, x, baseY, z, Blocks.SMOOTH_STONE);
                    place(world, pos, x, baseY + 1, z,
                            Blocks.RAIL.getDefaultState().with(RailBlock.SHAPE, RailShape.EAST_WEST));
                    if (Math.floorMod(dx, 10) == 0) {
                        place(world, pos, x, baseY + 2, z - 3, Blocks.SEA_LANTERN);
                    }
                }

                // Central plaza, station, shops, civic buildings and residential towers.
                buildRect(world, pos, x, z, dx, dz, baseY,
                        -55, -5, -55, -5, 27,
                        Blocks.WHITE_CONCRETE, Blocks.LIGHT_BLUE_STAINED_GLASS,
                        Blocks.BLUE_CONCRETE, Blocks.GOLD_BLOCK, true);
                buildRect(world, pos, x, z, dx, dz, baseY,
                        -120, -76, -55, -15, 14,
                        Blocks.WHITE_CONCRETE, Blocks.GREEN_STAINED_GLASS,
                        Blocks.LIME_CONCRETE, Blocks.GREEN_CONCRETE, false);
                buildRect(world, pos, x, z, dx, dz, baseY,
                        -120, -76, 15, 55, 12,
                        Blocks.BROWN_TERRACOTTA, Blocks.ORANGE_STAINED_GLASS,
                        Blocks.SPRUCE_PLANKS, Blocks.ORANGE_CONCRETE, false);
                buildRect(world, pos, x, z, dx, dz, baseY,
                        15, 55, -55, -15, 16,
                        Blocks.WHITE_CONCRETE, Blocks.CYAN_STAINED_GLASS,
                        Blocks.LIGHT_BLUE_CONCRETE, Blocks.CYAN_CONCRETE, false);
                buildRect(world, pos, x, z, dx, dz, baseY,
                        76, 120, -55, -15, 13,
                        Blocks.WHITE_CONCRETE, Blocks.PINK_STAINED_GLASS,
                        Blocks.MAGENTA_CONCRETE, Blocks.PINK_CONCRETE, false);
                buildRect(world, pos, x, z, dx, dz, baseY,
                        76, 125, 15, 65, 30,
                        Blocks.SMOOTH_QUARTZ, Blocks.LIGHT_BLUE_STAINED_GLASS,
                        Blocks.WHITE_CONCRETE, Blocks.BLUE_CONCRETE, false);
                buildRect(world, pos, x, z, dx, dz, baseY,
                        -120, -76, 76, 120, 15,
                        Blocks.LIGHT_GRAY_CONCRETE, Blocks.BLUE_STAINED_GLASS,
                        Blocks.BLUE_CONCRETE, Blocks.CYAN_CONCRETE, false);
                buildRect(world, pos, x, z, dx, dz, baseY,
                        -55, -15, 76, 125, 24,
                        Blocks.WHITE_CONCRETE, Blocks.BLUE_STAINED_GLASS,
                        Blocks.LIGHT_BLUE_CONCRETE, Blocks.BLUE_CONCRETE, false);

                // Residential towers around the commercial centre.
                buildRect(world, pos, x, z, dx, dz, baseY,
                        -160, -128, -55, -8, 36,
                        Blocks.LIGHT_GRAY_CONCRETE, Blocks.LIGHT_BLUE_STAINED_GLASS,
                        Blocks.GRAY_CONCRETE, Blocks.BLUE_CONCRETE, false);
                buildRect(world, pos, x, z, dx, dz, baseY,
                        128, 160, -55, -8, 40,
                        Blocks.WHITE_CONCRETE, Blocks.CYAN_STAINED_GLASS,
                        Blocks.BLUE_CONCRETE, Blocks.LIGHT_BLUE_CONCRETE, false);
                buildRect(world, pos, x, z, dx, dz, baseY,
                        -160, -128, 16, 65, 32,
                        Blocks.WHITE_CONCRETE, Blocks.LIGHT_BLUE_STAINED_GLASS,
                        Blocks.LIGHT_GRAY_CONCRETE, Blocks.BLUE_CONCRETE, false);
                buildRect(world, pos, x, z, dx, dz, baseY,
                        128, 160, 76, 125, 35,
                        Blocks.LIGHT_GRAY_CONCRETE, Blocks.BLUE_STAINED_GLASS,
                        Blocks.WHITE_CONCRETE, Blocks.CYAN_CONCRETE, false);

                // Regional rail station at the eastern edge of the city.
                buildRect(world, pos, x, z, dx, dz, baseY,
                        145, 190, -140, -112, 12,
                        Blocks.WHITE_CONCRETE, Blocks.LIGHT_BLUE_STAINED_GLASS,
                        Blocks.BLUE_CONCRETE, Blocks.CYAN_CONCRETE, false);
                if (dx >= 150 && dx <= 190 && dz >= -108 && dz <= -92) {
                    place(world, pos, x, baseY, z, Blocks.SMOOTH_STONE);
                    if (dz == -100) {
                        place(world, pos, x, baseY + 1, z,
                                Blocks.RAIL.getDefaultState().with(RailBlock.SHAPE, RailShape.EAST_WEST));
                    }
                }

                // Metro entrance: a compact blue-and-white pavilion at the plaza's southern side.
                buildRect(world, pos, x, z, dx, dz, baseY,
                        15, 45, 76, 100, 7,
                        Blocks.WHITE_CONCRETE, Blocks.CYAN_STAINED_GLASS,
                        Blocks.BLUE_CONCRETE, Blocks.LIGHT_BLUE_CONCRETE, false);
            }
        }
    }

    private static void buildRect(ServerWorld world, BlockPos.Mutable pos, int x, int z,
                                  int dx, int dz, int baseY,
                                  int minX, int maxX, int minZ, int maxZ, int height,
                                  Block wall, Block glass, Block roof, Block accent,
                                  boolean bank) {
        if (dx < minX || dx > maxX || dz < minZ || dz > maxZ) return;
        boolean edge = dx == minX || dx == maxX || dz == minZ || dz == maxZ;
        boolean entrance = dx == (minX + maxX) / 2 && dz == maxZ;
        if (edge) {
            for (int y = 1; y < height; y++) {
                if (entrance && y <= 2) continue;
                boolean window = y % 5 != 0 && (Math.floorMod(dx + dz, 8) <= 3);
                place(world, pos, x, baseY + y, z,
                        window ? glass : (y == height - 1 ? accent : wall));
            }
        }
        place(world, pos, x, baseY + height, z,
                (Math.floorMod(dx - minX, 10) == 0 && Math.floorMod(dz - minZ, 10) == 0)
                        ? Blocks.SEA_LANTERN : roof);

        if (bank && dz == maxZ && dx >= minX + 18 && dx <= minX + 20) {
            // A bright white block-letter B on the Bank of Zenith's blue entrance panel.
            int letterX = dx - (minX + 18);
            boolean[][] b = {
                    {true, true, false},
                    {true, false, true},
                    {true, true, false},
                    {true, false, true},
                    {true, true, false}
            };
            for (int row = 0; row < b.length; row++) {
                if (b[row][letterX]) {
                    place(world, pos, x, baseY + 16 + row, z, Blocks.WHITE_CONCRETE);
                }
            }
        }
    }

    private static void spawnShopkeepersForChunk(ServerWorld world, int minX, int minZ,
                                                  int maxX, int maxZ,
                                                  int centerX, int centerZ, int baseY) {
        spawnVillagerIfInside(world, minX, minZ, maxX, maxZ, centerX - 30, centerZ - 4,
                baseY, "Bank of Zenith | Berater");
        spawnVillagerIfInside(world, minX, minZ, maxX, maxZ, centerX - 98, centerZ - 14,
                baseY, "Zenith Market | Verkäufer");
        spawnVillagerIfInside(world, minX, minZ, maxX, maxZ, centerX - 98, centerZ + 56,
                baseY, "Bluebird Café | Barista");
        spawnVillagerIfInside(world, minX, minZ, maxX, maxZ, centerX + 35, centerZ - 14,
                baseY, "Zenith Tech | Techniker");
        spawnVillagerIfInside(world, minX, minZ, maxX, maxZ, centerX + 96, centerZ - 14,
                baseY, "Zenith Fashion | Verkäufer");
        spawnVillagerIfInside(world, minX, minZ, maxX, maxZ, centerX + 100, centerZ + 66,
                baseY, "Zenith Grand Hotel | Empfang");
        spawnVillagerIfInside(world, minX, minZ, maxX, maxZ, centerX - 98, centerZ + 121,
                baseY, "Schal Auto Service | Mechaniker");
    }

    private static void spawnVillagerIfInside(ServerWorld world, int minX, int minZ,
                                               int maxX, int maxZ, int x, int z,
                                               int baseY, String name) {
        if (x < minX || x > maxX || z < minZ || z > maxZ) return;
        VillagerEntity villager = EntityType.VILLAGER.create(world, SpawnReason.CHUNK_GENERATION);
        if (villager == null) return;
        villager.refreshPositionAndAngles(x + 0.5D, baseY + 1.0D, z + 0.5D, 0.0F, 0.0F);
        villager.setCustomName(Text.literal(name));
        villager.setCustomNameVisible(true);
        world.spawnEntity(villager);
    }

    private static void spawnNpcShuttles(ServerWorld world, int centerX, int centerZ, int baseY) {
        for (int i = 0; i < 3; i++) {
            PassengerShuttleEntity shuttle = ModEntities.PASSENGER_SHUTTLE.create(world, SpawnReason.CHUNK_GENERATION);
            if (shuttle == null) continue;
            double altitude = baseY + 72.0D + i * 12.0D;
            shuttle.refreshPositionAndAngles(centerX + 0.5D, altitude, centerZ + 0.5D,
                    90.0F, 0.0F);
            shuttle.setNpcShipClass(i);
            shuttle.setCustomName(Text.literal(switch (i) {
                case 0 -> "Zenith Defense | Fighter";
                case 1 -> "Zenith Air Transit | Large Passenger";
                default -> "Zenith Logistics | Cargo";
            }));
            shuttle.setCustomNameVisible(false);
            shuttle.beginNpcPatrol(centerX + 150.0D, altitude, centerZ + 0.5D,
                    1200 + i * 180);
            world.spawnEntity(shuttle);
        }

        MinecartEntity tram = EntityType.MINECART.create(world, SpawnReason.CHUNK_GENERATION);
        if (tram != null) {
            tram.refreshPositionAndAngles(centerX + 0.5D, baseY + 1.0D, centerZ + 0.5D,
                    90.0F, 0.0F);
            tram.setCustomName(Text.literal("Zenith Tram 01"));
            tram.setCustomNameVisible(true);
            world.spawnEntity(tram);
            tram.setVelocity(0.32D, 0.0D, 0.0D);
        }
    }

    private static void place(ServerWorld world, BlockPos.Mutable pos,
                              int x, int y, int z, Block block) {
        place(world, pos, x, y, z, block.getDefaultState());
    }

    private static void place(ServerWorld world, BlockPos.Mutable pos,
                              int x, int y, int z, BlockState state) {
        if (y >= world.getBottomY() && y < (world.getBottomY() + world.getHeight())) {
            pos.set(x, y, z);
            world.setBlockState(pos, state, Block.NOTIFY_ALL);
        }
    }

    private static final class ZenithpolisState extends PersistentState {
        private static final Codec<ZenithpolisState> CODEC = Codec.PASSTHROUGH.xmap(
                dynamic -> ZenithpolisState.fromNbt((NbtCompound) dynamic.convert(NbtOps.INSTANCE).getValue(), null),
                state -> new Dynamic<>(NbtOps.INSTANCE, state.writeNbt(new NbtCompound(), null))
        );
        private static final PersistentStateType<ZenithpolisState> TYPE =
                new PersistentStateType<>("schal_space_program_zenithpolis", ZenithpolisState::new, CODEC, DataFixTypes.LEVEL);
        private final Set<Long> generatedChunks = new HashSet<>();
        private boolean trafficSpawned;

        private static ZenithpolisState fromNbt(NbtCompound nbt,
                                                 RegistryWrapper.WrapperLookup registries) {
            ZenithpolisState state = new ZenithpolisState();
            for (long value : nbt.getLongArray("generated_chunks").orElse(new long[0])) {
                state.generatedChunks.add(value);
            }
            state.trafficSpawned = nbt.getBoolean("traffic_spawned").orElse(false);
            return state;
        }

        private boolean isGenerated(long key) {
            return generatedChunks.contains(key);
        }

        private void markGenerated(long key) {
            if (generatedChunks.add(key)) markDirty();
        }

        private boolean isTrafficSpawned() {
            return trafficSpawned;
        }

        private void markTrafficSpawned() {
            trafficSpawned = true;
            markDirty();
        }

        public NbtCompound writeNbt(NbtCompound nbt,
                                    RegistryWrapper.WrapperLookup registries) {
            long[] values = new long[generatedChunks.size()];
            int index = 0;
            for (long value : generatedChunks) values[index++] = value;
            nbt.putLongArray("generated_chunks", values);
            nbt.putBoolean("traffic_spawned", trafficSpawned);
            return nbt;
        }
    }
}
