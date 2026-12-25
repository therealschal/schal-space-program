package de.schal.spaceprogram.worldgen;

import net.fabricmc.fabric.api.event.lifecycle.v1.ServerChunkEvents;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.enums.RailShape;
import net.minecraft.block.RailBlock;
import net.minecraft.datafixer.DataFixTypes;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.Heightmap;
import net.minecraft.world.PersistentState;
import net.minecraft.world.PersistentStateType;
import net.minecraft.nbt.NbtOps;
import com.mojang.serialization.Codec;
import com.mojang.serialization.Dynamic;

import java.util.HashSet;
import java.util.Set;

/**
 * One-time, chunk-at-a-time generator for the Schal Industries headquarters campus.
 * TestCity is generated near the Overworld spawn. The existing campus location is
 * kept stable so previously generated Schal Industries builds are not duplicated.
 */
public final class SchalIndustriesGenerator {
    private static final String STATE_ID = "schal_space_program_industries_campus";
    private static final int CAMPUS_SIZE_X = 320;
    private static final int CAMPUS_SIZE_Z = 280;
    private static final int CITY_HALF_SIZE = TestCityGenerator.CITY_SIZE / 2;
    private static final int DESIRED_GAP = 250;
    private static final int CAMPUS_CENTER_OFFSET = 952;

    private SchalIndustriesGenerator() {}

    public static void register() {
        ServerChunkEvents.CHUNK_LOAD.register((world, chunk) -> {
            if (world.isClient() || world != world.getServer().getOverworld()) return;

            BlockPos spawn = world.getSpawnPoint().getPos();
            int centerX = spawn.getX() + CAMPUS_CENTER_OFFSET;
            int centerZ = spawn.getZ();

            int chunkMinX = chunk.getPos().getStartX();
            int chunkMinZ = chunk.getPos().getStartZ();
            int chunkMaxX = chunkMinX + 15;
            int chunkMaxZ = chunkMinZ + 15;

            // Include the campus and the regional-rail approach leading back toward the city.
            if (chunkMaxX < centerX - 410 || chunkMinX > centerX + 160
                    || chunkMaxZ < centerZ - 145 || chunkMinZ > centerZ + 145) return;

            CampusState state = world.getPersistentStateManager()
                    .getOrCreate(CampusState.TYPE);
            long key = chunk.getPos().toLong();
            if (state.isGenerated(key)) return;

            int baseY = world.getTopY(Heightmap.Type.WORLD_SURFACE,
                    centerX - (CAMPUS_CENTER_OFFSET - TestCityGenerator.CITY_CENTER_OFFSET), centerZ);
            generateChunk(world, chunkMinX, chunkMinZ, centerX, centerZ, baseY);
            state.markGenerated(key);
        });
    }

    private static void generateChunk(ServerWorld world, int startX, int startZ,
                                      int centerX, int centerZ, int baseY) {
        BlockPos.Mutable pos = new BlockPos.Mutable();
        int maxX = startX + 16;
        int maxZ = startZ + 16;

        for (int x = startX; x < maxX; x++) {
            for (int z = startZ; z < maxZ; z++) {
                int dx = x - centerX;
                int dz = z - centerZ;

                boolean campus = Math.abs(dx) <= CAMPUS_SIZE_X / 2
                        && Math.abs(dz) <= CAMPUS_SIZE_Z / 2;
                boolean railApproach = dx >= -410 && dx <= -150
                        && dz >= -103 && dz <= -99;
                if (!campus && !railApproach) continue;

                // Prepare a level construction pad while preserving terrain below it.
                pos.set(x, baseY - 1, z);
                world.setBlockState(pos, Blocks.SMOOTH_STONE.getDefaultState(), Block.NOTIFY_ALL);
                pos.set(x, baseY, z);
                world.setBlockState(pos, Blocks.LIGHT_GRAY_CONCRETE.getDefaultState(), Block.NOTIFY_ALL);
                for (int y = baseY + 1; y <= baseY + 64; y++) {
                    pos.set(x, y, z);
                    if (!world.getBlockState(pos).isAir()) {
                        world.setBlockState(pos, Blocks.AIR.getDefaultState(), Block.NOTIFY_ALL);
                    }
                }

                if (railApproach) {
                    place(world, pos, x, baseY + 1, z, Blocks.RAIL.getDefaultState().with(RailBlock.SHAPE, RailShape.EAST_WEST));
                    if (Math.floorMod(dx, 8) == 0) {
                        place(world, pos, x, baseY + 2, z - 2, Blocks.SEA_LANTERN);
                    }
                    continue;
                }

                // Main access boulevard and landscaped campus perimeter.
                if (Math.abs(dx) <= 5 && dz >= -140 && dz <= 140) {
                    place(world, pos, x, baseY, z, Math.floorMod(dx, 5) == 0
                            ? Blocks.BLUE_CONCRETE : Blocks.GRAY_CONCRETE);
                    if (Math.abs(dx) == 5 && Math.floorMod(dz, 12) == 0) {
                        place(world, pos, x, baseY + 1, z, Blocks.SEA_LANTERN);
                    }
                }
                if ((Math.abs(dx) == 158 || Math.abs(dz) == 138)
                        && Math.abs(dx) <= 158 && Math.abs(dz) <= 138) {
                    place(world, pos, x, baseY + 1, z, Blocks.LIGHT_BLUE_CONCRETE);
                }

                // Central headquarters tower: 49 x 49 footprint, 58 blocks tall.
                if (inside(dx, dz, -24, 24, -24, 24)) {
                    tower(world, pos, x, z, dx, dz, baseY);
                }

                // Research and development centre, west side.
                if (inside(dx, dz, -140, -55, 25, 105)) {
                    building(world, pos, x, z, dx + 97, dz - 65, baseY, 18,
                            Blocks.WHITE_CONCRETE, Blocks.LIGHT_BLUE_STAINED_GLASS);
                }

                // Large spacecraft hangar, east side.
                if (inside(dx, dz, 45, 150, 25, 125)) {
                    hangar(world, pos, x, z, dx, dz, baseY);
                }

                // Logistics and dispatch centre, south-east.
                if (inside(dx, dz, 48, 145, -118, -38)) {
                    building(world, pos, x, z, dx - 96, dz + 78, baseY, 16,
                            Blocks.LIGHT_GRAY_CONCRETE, Blocks.BLUE_STAINED_GLASS);
                    if (Math.floorMod(dx + dz, 13) == 0 && baseY + 17 < (world.getBottomY() + world.getHeight()) - 1) {
                        place(world, pos, x, baseY + 17, z, Blocks.SEA_LANTERN);
                    }
                }

                // Regional station on the north-west edge of the campus.
                if (inside(dx, dz, -150, -72, -130, -78)) {
                    if (dz >= -112 && dz <= -96) {
                        place(world, pos, x, baseY, z, Blocks.SMOOTH_STONE);
                        if (Math.abs(dz + 100) <= 1) {
                            place(world, pos, x, baseY + 1, z, Blocks.RAIL.getDefaultState().with(RailBlock.SHAPE, RailShape.EAST_WEST));
                        }
                    }
                    if (dx == -150 || dx == -72) {
                        place(world, pos, x, baseY + 2, z, Blocks.BLUE_CONCRETE);
                    }
                    if (dz == -130 || dz == -78) {
                        place(world, pos, x, baseY + 2, z, Blocks.WHITE_CONCRETE);
                    }
                    if (dz == -129 && dx >= -148 && dx <= -74) {
                        place(world, pos, x, baseY + 3, z, Blocks.GLASS);
                    }
                }

                // Arrival plaza in front of the main tower.
                if (Math.abs(dx) <= 42 && dz >= -85 && dz <= -35) {
                    if (Math.floorMod(dx + dz, 9) == 0) {
                        place(world, pos, x, baseY + 1, z, Blocks.LIGHT_BLUE_CONCRETE);
                    }
                    if ((Math.abs(dx) == 40 || dz == -84) && Math.floorMod(dx + dz, 5) == 0) {
                        place(world, pos, x, baseY + 1, z, Blocks.SEA_LANTERN);
                    }
                }

                // Two dedicated surface landing pads, kept clear of the main buildings.
                if (isLandingPad(dx, dz)) {
                    landingPad(world, pos, x, z, dx, dz, baseY);
                }
            }
        }
    }

    private static boolean isLandingPad(int dx, int dz) {
        return inside(dx, dz, -50, -20, -130, -100)
                || inside(dx, dz, -50, -20, 100, 130);
    }

    private static void landingPad(ServerWorld world, BlockPos.Mutable pos,
                                   int x, int z, int dx, int dz, int baseY) {
        int centerZ = dz < 0 ? -115 : 115;
        int localX = dx + 35;
        int localZ = dz - centerZ;
        int ax = Math.abs(localX);
        int az = Math.abs(localZ);

        // A 31 x 31 reinforced pad with a cyan perimeter and a clear central H.
        if (ax == 15 || az == 15) {
            place(world, pos, x, baseY, z, Blocks.CYAN_CONCRETE);
        } else if (ax <= 14 && az <= 14) {
            Block surface = ((ax == 4 && az <= 6)
                    || (az == 0 && ax <= 4))
                    ? Blocks.WHITE_CONCRETE : Blocks.SMOOTH_STONE;
            place(world, pos, x, baseY, z, surface);
        }

        // Low-profile approach lights at the four corners.
        if ((ax == 13 || ax == 14) && (az == 13 || az == 14)) {
            place(world, pos, x, baseY + 1, z, Blocks.SEA_LANTERN);
        }

        // Numbered cyan guide stripes on the approach side.
        if (localZ == -10 && ax >= 7 && ax <= 11) {
            place(world, pos, x, baseY, z, Blocks.LIGHT_BLUE_CONCRETE);
        }
    }

    private static void tower(ServerWorld world, BlockPos.Mutable pos, int x, int z,
                              int dx, int dz, int baseY) {
        int ax = Math.abs(dx);
        int az = Math.abs(dz);
        for (int y = 0; y <= 58; y++) {
            boolean corner = ax >= 22 && az >= 22;
            boolean facade = ax == 24 || az == 24;
            if (y == 0 || y == 8 || y == 16 || y == 24 || y == 32 || y == 40 || y == 48 || y == 58) {
                if (ax <= 24 && az <= 24) {
                    place(world, pos, x, baseY + y, z, y == 58 ? Blocks.BLUE_CONCRETE : Blocks.SMOOTH_QUARTZ);
                }
            } else if (facade && y < 55) {
                place(world, pos, x, baseY + y, z,
                        corner || Math.floorMod(y, 8) == 0
                                ? Blocks.BLUE_CONCRETE : Blocks.LIGHT_BLUE_STAINED_GLASS);
            } else if (y == 56 && ax <= 24 && az <= 24) {
                place(world, pos, x, baseY + y, z, Blocks.SEA_LANTERN);
            }
        }
        // Tall illuminated company-sign panel on the front facade.
        if (dz == -24 && ax <= 12) {
            for (int y = 30; y <= 38; y++) {
                place(world, pos, x, baseY + y, z,
                        (ax == 0 || y == 30 || y == 38) ? Blocks.WHITE_CONCRETE : Blocks.CYAN_CONCRETE);
            }
        }
    }

    private static void building(ServerWorld world, BlockPos.Mutable pos, int x, int z,
                                 int localX, int localZ, int baseY, int height,
                                 Block wall, Block glass) {
        boolean edge = Math.abs(localX) == 42 || Math.abs(localZ) == 40;
        if (edge) {
            for (int y = 1; y < height; y++) {
                boolean windowBand = y % 5 != 0;
                place(world, pos, x, baseY + y, z,
                        windowBand ? glass : wall);
            }
        }
        // Flat roof with a regular skylight pattern.
        place(world, pos, x, baseY + height, z,
                Math.floorMod(localX, 12) == 0 && Math.floorMod(localZ, 12) == 0
                        ? Blocks.SEA_LANTERN : wall);
        if (Math.abs(localX) <= 42 && Math.abs(localZ) <= 40 && height > 0) {
            if (localX == 0 && localZ == 0) {
                place(world, pos, x, baseY + 1, z, Blocks.QUARTZ_BLOCK);
            }
        }
    }

    private static void hangar(ServerWorld world, BlockPos.Mutable pos, int x, int z,
                               int dx, int dz, int baseY) {
        int lx = dx - 97;
        int lz = dz - 75;
        boolean edgeX = Math.abs(lx) == 52;
        boolean edgeZ = Math.abs(lz) == 50;
        if (dz == 25 || dz == 125) {
            // Leave a wide vehicle entrance in the south-facing wall.
            if (dz == 25 && Math.abs(lx) <= 22) return;
            if (edgeX || edgeZ) {
                for (int y = 1; y <= 23; y++) {
                    if (edgeX || dz == 125 || y >= 20) {
                        place(world, pos, x, baseY + y, z,
                                y >= 20 ? Blocks.BLUE_CONCRETE : Blocks.LIGHT_GRAY_CONCRETE);
                    }
                }
            }
        } else if (edgeX) {
            for (int y = 1; y <= 23; y++) {
                place(world, pos, x, baseY + y, z, y == 23
                        ? Blocks.BLUE_CONCRETE : Blocks.LIGHT_GRAY_CONCRETE);
            }
        } else if (edgeZ) {
            for (int y = 1; y <= 23; y++) {
                place(world, pos, x, baseY + y, z, y == 23
                        ? Blocks.BLUE_CONCRETE : Blocks.LIGHT_GRAY_CONCRETE);
            }
        }
        if (Math.abs(lx) <= 50 && Math.abs(lz) <= 48) {
            place(world, pos, x, baseY + 23, z,
                    Math.floorMod(dx, 10) == 0 && Math.floorMod(dz, 10) == 0
                            ? Blocks.SEA_LANTERN : Blocks.LIGHT_GRAY_CONCRETE);
        }
    }

    private static boolean inside(int x, int z, int minX, int maxX, int minZ, int maxZ) {
        return x >= minX && x <= maxX && z >= minZ && z <= maxZ;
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

    private static final class CampusState extends PersistentState {
        private static final Codec<CampusState> CODEC = Codec.PASSTHROUGH.xmap(
                dynamic -> CampusState.fromNbt((NbtCompound) dynamic.convert(NbtOps.INSTANCE).getValue(), null),
                state -> new Dynamic<>(NbtOps.INSTANCE, state.writeNbt(new NbtCompound(), null))
        );
        private static final PersistentStateType<CampusState> TYPE =
                new PersistentStateType<>("schal_space_program_schal_industries", CampusState::new, CODEC, DataFixTypes.LEVEL);
        private final Set<Long> generatedChunks = new HashSet<>();

        private static CampusState fromNbt(NbtCompound nbt, RegistryWrapper.WrapperLookup registries) {
            CampusState state = new CampusState();
            for (long value : nbt.getLongArray("generated_chunks").orElse(new long[0])) {
                state.generatedChunks.add(value);
            }
            return state;
        }

        private boolean isGenerated(long chunkKey) {
            return generatedChunks.contains(chunkKey);
        }

        private void markGenerated(long chunkKey) {
            if (generatedChunks.add(chunkKey)) markDirty();
        }

        public NbtCompound writeNbt(NbtCompound nbt, RegistryWrapper.WrapperLookup registries) {
            long[] values = new long[generatedChunks.size()];
            int index = 0;
            for (long value : generatedChunks) values[index++] = value;
            nbt.putLongArray("generated_chunks", values);
            return nbt;
        }
    }
}
