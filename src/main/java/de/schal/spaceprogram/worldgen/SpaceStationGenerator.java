package de.schal.spaceprogram.worldgen;

import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.chunk.Chunk;

/**
 * Deterministic block-built preview of the orbital Earth cube and ASTRAL SPACE HUB.
 * Geometry is generated per chunk, so distant chunks do not require a giant structure load.
 */
public final class SpaceStationGenerator {
    private static final int EARTH_X = 0;
    private static final int EARTH_Y = 100;
    private static final int EARTH_Z = 0;
    private static final int EARTH_HALF = 20;

    private static final int STATION_X = 110;
    private static final int STATION_Y = 100;
    private static final int STATION_Z = 0;

    private SpaceStationGenerator() {}

    public static void generate(Chunk chunk) {
        int startX = chunk.getPos().getStartX();
        int startZ = chunk.getPos().getStartZ();

        for (int x = startX; x < startX + 16; x++) {
            for (int z = startZ; z < startZ + 16; z++) {
                for (int y = 78; y <= 122; y++) {
                    BlockState state = earthBlock(x, y, z);
                    if (state == null) state = stationBlock(x, y, z);
                    if (state != null) {
                        chunk.setBlockState(new BlockPos(x, y, z), state, false);
                    }
                }
            }
        }
    }

    private static BlockState earthBlock(int x, int y, int z) {
        int dx = x - EARTH_X;
        int dy = y - EARTH_Y;
        int dz = z - EARTH_Z;
        boolean surface = Math.abs(dx) == EARTH_HALF
                || Math.abs(dy) == EARTH_HALF
                || Math.abs(dz) == EARTH_HALF;
        if (!surface || Math.abs(dx) > EARTH_HALF
                || Math.abs(dy) > EARTH_HALF || Math.abs(dz) > EARTH_HALF) {
            return null;
        }

        int u;
        int v;
        if (Math.abs(dx) == EARTH_HALF) {
            u = z;
            v = dy;
        } else if (Math.abs(dz) == EARTH_HALF) {
            u = x;
            v = dy;
        } else {
            u = x;
            v = z;
        }

        double broad = Math.sin((u + 13) * 0.19) * 0.52
                + Math.cos((v - 7) * 0.17) * 0.38
                + Math.sin((u + v) * 0.11) * 0.28;
        double detail = Math.sin(u * 0.73 + v * 0.31) * 0.12
                + Math.cos(v * 0.61 - u * 0.27) * 0.10;
        boolean land = broad + detail > 0.22;
        if (land) {
            return (Math.floorMod(u * 13 + v * 7, 9) == 0
                    ? Blocks.MOSS_BLOCK : Blocks.GRASS_BLOCK).getDefaultState();
        }
        return (Math.floorMod(u * 3 + v * 5, 17) == 0
                ? Blocks.CYAN_STAINED_GLASS : Blocks.BLUE_CONCRETE).getDefaultState();
    }

    private static BlockState stationBlock(int x, int y, int z) {
        int dx = x - STATION_X;
        int dy = y - STATION_Y;
        int dz = z - STATION_Z;

        // Main command hub: a walkable, enclosed 21 x 13 x 21 module.
        if (inside(dx, dy, dz, 10, 6, 10)) {
            if (Math.abs(dy) == 6) return hullRoofOrFloor(dx, dz);
            if (Math.abs(dx) == 10 || Math.abs(dz) == 10) {
                if (dy >= -2 && dy <= 3 && Math.floorMod(dx + dz, 5) != 0) {
                    return Blocks.LIGHT_BLUE_STAINED_GLASS.getDefaultState();
                }
                return Blocks.LIGHT_GRAY_CONCRETE.getDefaultState();
            }
            if (dy == -5) return Blocks.SMOOTH_QUARTZ.getDefaultState();
            if (dy == 4 && Math.floorMod(dx * 3 + dz, 11) == 0) {
                return Blocks.SEA_LANTERN.getDefaultState();
            }
        }

        // Two large hangars, with open internal bays and solid side/roof structure.
        BlockState hangar = hangarBlock(dx, dy, dz, x, z);
        if (hangar != null) return hangar;

        // Passenger terminal and crew quarters on the upper side of the hub.
        if (inside(dx, dy - 13, dz, 12, 4, 8)) {
            return roomBlock(dx, dy - 13, dz, 12, 4, 8, Blocks.LIGHT_BLUE_STAINED_GLASS);
        }
        if (inside(dx, dy + 13, dz, 10, 4, 8)) {
            return roomBlock(dx, dy + 13, dz, 10, 4, 8, Blocks.WHITE_CONCRETE);
        }

        // Cargo centre and workshop modules extending from the two ends.
        if (inside(dx - 18, dy, dz, 8, 5, 8)) {
            return roomBlock(dx - 18, dy, dz, 8, 5, 8, Blocks.GRAY_CONCRETE);
        }
        if (inside(dx + 18, dy, dz, 8, 5, 8)) {
            return roomBlock(dx + 18, dy, dz, 8, 5, 8, Blocks.CYAN_TERRACOTTA);
        }

        // Medical, shops and service pods around the central module.
        if (inside(dx, dy, dz - 22, 7, 4, 6)) {
            return roomBlock(dx, dy, dz - 22, 7, 4, 6, Blocks.WHITE_CONCRETE);
        }
        if (inside(dx, dy, dz + 22, 7, 4, 6)) {
            return roomBlock(dx, dy, dz + 22, 7, 4, 6, Blocks.LIGHT_BLUE_CONCRETE);
        }

        // Elevated control tower with a glass observation room.
        if (inside(dx, dy - 22, dz, 3, 5, 3)) {
            if (Math.abs(dy - 22) == 5) return Blocks.IRON_BLOCK.getDefaultState();
            if (Math.abs(dx) == 3 || Math.abs(dz) == 3) {
                return Blocks.GLASS.getDefaultState();
            }
            if (dy == 20) return Blocks.SEA_LANTERN.getDefaultState();
        }

        // Short connecting corridors between the modules.
        if (Math.abs(dx) <= 2 && Math.abs(dz) <= 14 && Math.abs(dy) <= 2) {
            if (dy == -2) return Blocks.SMOOTH_STONE.getDefaultState();
            if (Math.abs(dx) == 2 || Math.abs(dz) == 14) {
                return Blocks.IRON_BLOCK.getDefaultState();
            }
            if (dy == 2 && Math.floorMod(worldX + worldZ, 7) == 0) {
                return Blocks.SEA_LANTERN.getDefaultState();
            }
        }

        return null;
    }

    private static BlockState hangarBlock(int dx, int dy, int dz, int worldX, int worldZ) {
        // West and east hangars are deliberately wide enough for large shuttle models.
        boolean west = dx >= -48 && dx <= -29 && Math.abs(dz) <= 17;
        boolean east = dx >= 29 && dx <= 48 && Math.abs(dz) <= 17;
        if (!west && !east) return null;

        int localX = west ? dx + 39 : dx - 39;
        if (Math.abs(dy) > 6 || Math.abs(dz) > 17) return null;

        // Hangar floor, roof and side walls.
        if (dy == -6) {
            if (Math.floorMod(xor(localX, dz), 9) == 0) return Blocks.YELLOW_CONCRETE.getDefaultState();
            return Blocks.SMOOTH_STONE.getDefaultState();
        }
        if (dy == 6 || Math.abs(dz) == 17) {
            return Blocks.LIGHT_GRAY_CONCRETE.getDefaultState();
        }

        // The outer end is the hangar mouth; leave a clear opening framed in cyan.
        boolean outerMouth = west ? dx == -48 : dx == 48;
        if (outerMouth) {
            if (Math.abs(dz) == 17 || Math.abs(dy) == 6) {
                return Blocks.CYAN_CONCRETE.getDefaultState();
            }
            return null;
        }

        // Hangar interior lights and structural ribs.
        if (dy == 5 && Math.floorMod(dx, 6) == 0 && Math.floorMod(dz, 8) == 0) {
            return Blocks.SEA_LANTERN.getDefaultState();
        }
        if (Math.floorMod(dx, 7) == 0 && Math.abs(dz) == 16) {
            return Blocks.IRON_BARS.getDefaultState();
        }
        return null;
    }

    private static BlockState roomBlock(int x, int y, int z, int halfX, int halfY,
                                        int halfZ, Block wall) {
        if (Math.abs(y) == halfY) return Blocks.SMOOTH_QUARTZ.getDefaultState();
        if (Math.abs(x) == halfX || Math.abs(z) == halfZ) {
            if (y >= -1 && y <= 2 && Math.floorMod(x + z, 4) != 0) {
                return Blocks.GLASS.getDefaultState();
            }
            return wall.getDefaultState();
        }
        if (y == -halfY + 1) return Blocks.SMOOTH_STONE.getDefaultState();
        if (y == halfY - 1 && Math.floorMod(x + z, 6) == 0) {
            return Blocks.SEA_LANTERN.getDefaultState();
        }
        return null;
    }

    private static BlockState hullRoofOrFloor(int dx, int dz) {
        if (Math.floorMod(dx + dz, 13) == 0) return Blocks.SEA_LANTERN.getDefaultState();
        return Blocks.IRON_BLOCK.getDefaultState();
    }

    private static boolean inside(int x, int y, int z, int halfX, int halfY, int halfZ) {
        return Math.abs(x) <= halfX && Math.abs(y) <= halfY && Math.abs(z) <= halfZ;
    }

    private static int xor(int a, int b) {
        return a ^ b;
    }
}
