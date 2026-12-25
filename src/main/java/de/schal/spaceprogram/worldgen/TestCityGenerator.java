package de.schal.spaceprogram.worldgen;

import net.fabricmc.fabric.api.event.lifecycle.v1.ServerChunkEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.datafixer.DataFixTypes;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.SpawnReason;
import net.minecraft.entity.passive.VillagerEntity;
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
 * Compact test town generated one chunk per server tick; kept deliberately small for mobile testing.
 * It intentionally avoids traffic entities and large structures so basic
 * world, NPC, chunk-loading and block-placement tests stay lightweight.
 */
public final class TestCityGenerator {
    public static final int CITY_CENTER_OFFSET = 160;
    public static final int CITY_SIZE = 96;
    private static final int HALF_SIZE = CITY_SIZE / 2;
    private static final String STATE_ID = "schal_space_program_test_city";
    private static final ArrayDeque<ChunkPos> PENDING_CHUNKS = new ArrayDeque<>();
    private static final Set<Long> QUEUED_CHUNKS = new HashSet<>();

    private TestCityGenerator() {}

    public static void register() {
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
            TestCityState state = world.getPersistentStateManager()
                    .getOrCreate(TestCityState.TYPE);
            if (!state.isGenerated(key) && QUEUED_CHUNKS.add(key)) {
                ChunkPos centreChunk = new ChunkPos(Math.floorDiv(centerX, 16),
                        Math.floorDiv(centerZ, 16));
                if (chunk.getPos().equals(centreChunk)) {
                    PENDING_CHUNKS.addFirst(chunk.getPos());
                } else {
                    PENDING_CHUNKS.addLast(chunk.getPos());
                }
            }
        });

        ServerTickEvents.END_SERVER_TICK.register(server -> {
            ServerWorld world = server.getOverworld();
            ChunkPos next = PENDING_CHUNKS.pollFirst();
            if (next == null) return;

            long key = next.toLong();
            QUEUED_CHUNKS.remove(key);
            if (!world.isChunkLoaded(next.x, next.z)) return;

            TestCityState state = world.getPersistentStateManager()
                    .getOrCreate(TestCityState.TYPE, STATE_ID);
            if (state.isGenerated(key)) return;

            int centerX = world.getSpawnPoint().getPos().getX() + CITY_CENTER_OFFSET;
            int centerZ = world.getSpawnPoint().getPos().getZ();
            int baseY = world.getTopY(Heightmap.Type.WORLD_SURFACE, centerX, centerZ);
            int minX = next.getStartX();
            int minZ = next.getStartZ();
            generateChunk(world, minX, minZ, centerX, centerZ, baseY);
            spawnResidents(world, minX, minZ, minX + 15, minZ + 15,
                    centerX, centerZ, baseY);
            state.markGenerated(key);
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

                place(world, pos, x, baseY - 1, z, Blocks.SMOOTH_STONE);
                place(world, pos, x, baseY, z, Blocks.GRASS_BLOCK);
                for (int y = baseY + 1; y <= baseY + 16; y++) {
                    pos.set(x, y, z);
                    if (!world.getBlockState(pos).isAir()) {
                        world.setBlockState(pos, Blocks.AIR.getDefaultState(), Block.NOTIFY_ALL);
                    }
                }

                boolean mainRoad = Math.abs(dx) <= 2 || Math.abs(dz) <= 2;
                boolean sidewalk = (Math.abs(dx) >= 3 && Math.abs(dx) <= 4)
                        || (Math.abs(dz) >= 3 && Math.abs(dz) <= 4);
                if (mainRoad) {
                    place(world, pos, x, baseY, z, Blocks.GRAY_CONCRETE);
                    if (Math.abs(dx) == 2 || Math.abs(dz) == 2) {
                        place(world, pos, x, baseY + 1, z, Blocks.WHITE_CONCRETE);
                    }
                } else if (sidewalk) {
                    place(world, pos, x, baseY, z, Blocks.SMOOTH_STONE);
                }

                if (Math.abs(dx) <= 8 && Math.abs(dz) <= 8
                        && !mainRoad && !sidewalk) {
                    place(world, pos, x, baseY, z, Blocks.LIGHT_GRAY_CONCRETE);
                }

                buildBuilding(world, pos, x, z, dx, dz, baseY,
                        -34, -18, -30, -12, 7,
                        Blocks.WHITE_CONCRETE, Blocks.LIGHT_BLUE_STAINED_GLASS,
                        Blocks.BLUE_CONCRETE);
                buildBuilding(world, pos, x, z, dx, dz, baseY,
                        18, 34, -30, -12, 7,
                        Blocks.SMOOTH_SANDSTONE, Blocks.ORANGE_STAINED_GLASS,
                        Blocks.ORANGE_CONCRETE);
                buildBuilding(world, pos, x, z, dx, dz, baseY,
                        -34, -18, 12, 30, 8,
                        Blocks.LIGHT_GRAY_CONCRETE, Blocks.CYAN_STAINED_GLASS,
                        Blocks.CYAN_CONCRETE);
                buildBuilding(world, pos, x, z, dx, dz, baseY,
                        18, 34, 12, 30, 11,
                        Blocks.WHITE_CONCRETE, Blocks.LIGHT_BLUE_STAINED_GLASS,
                        Blocks.LIGHT_BLUE_CONCRETE);
                buildBuilding(world, pos, x, z, dx, dz, baseY,
                        -7, 7, 35, 44, 6,
                        Blocks.GRAY_CONCRETE, Blocks.BLUE_STAINED_GLASS,
                        Blocks.BLUE_CONCRETE);
            }
        }
    }

    private static void buildBuilding(ServerWorld world, BlockPos.Mutable pos,
                                      int x, int z, int dx, int dz, int baseY,
                                      int minX, int maxX, int minZ, int maxZ, int height,
                                      Block wall, Block glass, Block roof) {
        if (dx < minX || dx > maxX || dz < minZ || dz > maxZ) return;

        boolean edge = dx == minX || dx == maxX || dz == minZ || dz == maxZ;
        boolean doorway = dx == (minX + maxX) / 2 && dz == maxZ;
        if (edge) {
            for (int y = 1; y < height; y++) {
                if (doorway && y <= 2) continue;
                boolean window = (y == 2 || y == 4)
                        && Math.floorMod(dx + dz, 3) == 0;
                place(world, pos, x, baseY + y, z,
                        window ? glass : wall);
            }
        } else if (dz > minZ && dz < maxZ && dx > minX && dx < maxX) {
            place(world, pos, x, baseY, z, Blocks.SMOOTH_STONE);
        }

        place(world, pos, x, baseY + height, z, roof);
    }

    private static void spawnResidents(ServerWorld world, int minX, int minZ,
                                        int maxX, int maxZ,
                                        int centerX, int centerZ, int baseY) {
        spawnResident(world, minX, minZ, maxX, maxZ,
                centerX - 26, centerZ - 11, baseY, "Teststadt | Laden");
        spawnResident(world, minX, minZ, maxX, maxZ,
                centerX + 26, centerZ - 11, baseY, "Teststadt | Café");
        spawnResident(world, minX, minZ, maxX, maxZ,
                centerX - 26, centerZ + 31, baseY, "Teststadt | Klinik");
        spawnResident(world, minX, minZ, maxX, maxZ,
                centerX, centerZ + 45, baseY, "Teststadt | Frachtbüro");
    }

    private static void spawnResident(ServerWorld world, int minX, int minZ,
                                      int maxX, int maxZ, int x, int z,
                                      int baseY, String name) {
        if (x < minX || x > maxX || z < minZ || z > maxZ) return;
        VillagerEntity villager = EntityType.VILLAGER.create(world, SpawnReason.CHUNK_GENERATION);
        if (villager == null) return;
        villager.refreshPositionAndAngles(x + 0.5D, baseY + 1.0D, z + 0.5D,
                0.0F, 0.0F);
        villager.setCustomName(Text.literal(name));
        villager.setCustomNameVisible(true);
        world.spawnEntity(villager);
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

    private static final class TestCityState extends PersistentState {
        private static final Codec<TestCityState> CODEC = Codec.PASSTHROUGH.xmap(
                dynamic -> TestCityState.fromNbt((NbtCompound) dynamic.convert(NbtOps.INSTANCE).getValue(), null),
                state -> new Dynamic<>(NbtOps.INSTANCE, state.writeNbt(new NbtCompound(), null))
        );
        private static final PersistentStateType<TestCityState> TYPE =
                new PersistentStateType<>("schal_space_program_test_city", TestCityState::new, CODEC, DataFixTypes.LEVEL);
        private final Set<Long> generatedChunks = new HashSet<>();

        private static TestCityState fromNbt(NbtCompound nbt,
                                             RegistryWrapper.WrapperLookup registries) {
            TestCityState state = new TestCityState();
            for (long value : nbt.getLongArray("generated_chunks").orElse(new long[0])) {
                state.generatedChunks.add(value);
            }
            return state;
        }

        private boolean isGenerated(long key) {
            return generatedChunks.contains(key);
        }

        private void markGenerated(long key) {
            if (generatedChunks.add(key)) markDirty();
        }

        public NbtCompound writeNbt(NbtCompound nbt,
                                    RegistryWrapper.WrapperLookup registries) {
            nbt.putLongArray("generated_chunks",
                    generatedChunks.stream().mapToLong(Long::longValue).toArray());
            return nbt;
        }
    }
}
