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
        BlockState hangar = hangarBlock(dx, dy, dz);
        if (hangar != null) return hangar;

        // Passenger terminal and crew quarters on the upper side of the hub.
        if (inside(dx, dy - 13, dz, 12, 4, 8)) {
            BlockState room = roomBlock(dx, dy - 13, dz, 12, 4, 8, Blocks.LIGHT_BLUE_STAINED_GLASS);
            if (room != null) return room;
        }
        if (inside(dx, dy + 13, dz, 10, 4, 8)) {
            BlockState room = roomBlock(dx, dy + 13, dz, 10, 4, 8, Blocks.WHITE_CONCRETE);
            if (room != null) return room;
        }

        // Cargo centre and workshop modules extending from the two ends.
        if (inside(dx - 18, dy, dz, 8, 5, 8)) {
            BlockState room = roomBlock(dx - 18, dy, dz, 8, 5, 8, Blocks.GRAY_CONCRETE);
            if (room != null) return room;
        }
        if (inside(dx + 18, dy, dz, 8, 5, 8)) {
            BlockState room = roomBlock(dx + 18, dy, dz, 8, 5, 8, Blocks.CYAN_TERRACOTTA);
            if (room != null) return room;
        }

        // Medical, shops and service pods around the central module.
        if (inside(dx, dy, dz - 22, 7, 4, 6)) {
            BlockState room = roomBlock(dx, dy, dz - 22, 7, 4, 6, Blocks.WHITE_CONCRETE);
            if (room != null) return room;
        }
        if (inside(dx, dy, dz + 22, 7, 4, 6)) {
            BlockState room = roomBlock(dx, dy, dz + 22, 7, 4, 6, Blocks.LIGHT_BLUE_CONCRETE);
            if (room != null) return room;
        }

        // Elevated control tower with a glass observation room.
        if (inside(dx, dy - 22, dz, 3, 5, 3)) {
            if (Math.abs(dy - 22) == 5) return Blocks.IRON_BLOCK.getDefaultState();
            if (Math.abs(dx) == 3 || Math.abs(dz) == 3) {
                return Blocks.GLASS.getDefaultState();
            }
            if (dy == 20) return Blocks.SEA_LANTERN.getDefaultState();
        }

        // Longitudinal corridors connect the central concourse to both hangars.
        if (Math.abs(dz) <= 2 && Math.abs(dx) >= 10 && Math.abs(dx) <= 29
                && Math.abs(dy) <= 2) {
            if (dy == -2) return Blocks.SMOOTH_STONE.getDefaultState();
            if (Math.abs(dz) == 2) return Blocks.LIGHT_GRAY_CONCRETE.getDefaultState();
            if (dy == 2) {
                return Math.floorMod(x, 6) == 0
                        ? Blocks.SEA_LANTERN.getDefaultState()
                        : Blocks.IRON_BLOCK.getDefaultState();
            }
            if (dy == 0 && Math.floorMod(x, 5) == 0 && dz == 0) {
                return Blocks.CYAN_CARPET.getDefaultState();
            }
        }

        // Short connecting corridors between the modules.
        if (Math.abs(dx) <= 2 && Math.abs(dz) <= 14 && Math.abs(dy) <= 2) {
            if (dy == -2) return Blocks.SMOOTH_STONE.getDefaultState();
            if (Math.abs(dx) == 2 || Math.abs(dz) == 14) {
                return Blocks.IRON_BLOCK.getDefaultState();
            }
            if (dy == 2 && Math.floorMod(x + z, 7) == 0) {
                return Blocks.SEA_LANTERN.getDefaultState();
            }
        }

        BlockState interior = stationInteriorBlock(dx, dy, dz);
        if (interior != null) return interior;
        return null;
    }

    /**
     * Furnishes the station's main public spaces with simple vanilla block props.
     * All props are deterministic and are generated only in the chunks they occupy.
     */
    private static BlockState stationInteriorBlock(int dx, int dy, int dz) {
        // Main concourse: information counters, seating and illuminated floor guides.
        if (Math.abs(dx) <= 8 && Math.abs(dz) <= 8 && dy >= -4 && dy <= 4) {
            if (dy == -4 && Math.abs(dx) <= 1 && Math.abs(dz) <= 7) {
                return Blocks.CYAN_TERRACOTTA.getDefaultState();
            }
            if (dy == -4 && Math.abs(dz) == 7 && Math.floorMod(dx, 3) == 0) {
                return Blocks.YELLOW_CONCRETE.getDefaultState();
            }
            if (dy == -4 && Math.abs(dx) == 7 && Math.floorMod(dz, 3) == 0) {
                return Blocks.YELLOW_CONCRETE.getDefaultState();
            }
            // Two information desks on either side of the central walkway.
            if (dy == -4 && Math.abs(dx) == 6 && Math.abs(dz) <= 2) {
                return Blocks.QUARTZ_BLOCK.getDefaultState();
            }
            if (dy == -3 && Math.abs(dx) == 6 && Math.abs(dz) <= 2) {
                return Blocks.LIGHT_BLUE_STAINED_GLASS.getDefaultState();
            }
            // Waiting benches, kept clear of the central walking route.
            if (dy == -4 && Math.abs(dx) >= 3 && Math.abs(dx) <= 5
                    && Math.abs(dz) >= 4 && Math.abs(dz) <= 6) {
                return Blocks.SMOOTH_STONE_SLAB.getDefaultState();
            }
            if (dy == -3 && Math.abs(dx) >= 3 && Math.abs(dx) <= 5
                    && Math.abs(dz) >= 4 && Math.abs(dz) <= 6) {
                return Blocks.CYAN_CARPET.getDefaultState();
            }
            // Ceiling lights in a regular pattern.
            if (dy == 4 && Math.floorMod(dx, 4) == 0 && Math.floorMod(dz, 4) == 0) {
                return Blocks.SEA_LANTERN.getDefaultState();
            }
        }

        // Passenger terminal: rows of seats and a check-in counter.
        int terminalY = dy - 13;
        if (inside(dx, terminalY, dz, 12, 4, 8)) {
            if (terminalY == -2 && Math.abs(dx) <= 9 && Math.abs(dz) <= 5
                    && Math.floorMod(dx, 3) == 0 && Math.abs(dz) >= 3) {
                return Blocks.SMOOTH_STONE_SLAB.getDefaultState();
            }
            if (terminalY == -1 && Math.abs(dx) <= 9 && Math.abs(dz) <= 5
                    && Math.floorMod(dx, 3) == 0 && Math.abs(dz) >= 3) {
                return Blocks.BLUE_CARPET.getDefaultState();
            }
            if (terminalY == -2 && dz == -6 && Math.abs(dx) <= 5) {
                return Blocks.QUARTZ_BLOCK.getDefaultState();
            }
            if (terminalY == -1 && dz == -6 && Math.abs(dx) <= 5) {
                return Blocks.LIGHT_BLUE_STAINED_GLASS.getDefaultState();
            }
        }

        // Crew quarters: compact beds and personal lockers.
        int crewY = dy + 13;
        if (inside(dx, crewY, dz, 10, 4, 8)) {
            if (crewY == -2 && Math.abs(dx) >= 5 && Math.abs(dx) <= 8
                    && Math.abs(dz) <= 4 && Math.floorMod(dz, 2) == 0) {
                return Blocks.WHITE_BED.getDefaultState();
            }
            if (crewY == -2 && Math.abs(dx) == 8 && Math.abs(dz) <= 5) {
                return Blocks.IRON_BLOCK.getDefaultState();
            }
        }

        // Cargo centre: marked sorting lanes and storage crates.
        int cargoX = dx - 18;
        if (inside(cargoX, dy, dz, 8, 5, 8)) {
            if (dy == -4 && Math.abs(dz) <= 1) return Blocks.YELLOW_CONCRETE.getDefaultState();
            if (dy == -4 && Math.abs(cargoX) >= 5 && Math.abs(dz) >= 4
                    && Math.floorMod(cargoX + dz, 3) == 0) {
                return Blocks.BARREL.getDefaultState();
            }
        }

        // Workshop: workbenches and tool-storage blocks.
        int workshopX = dx + 18;
        if (inside(workshopX, dy, dz, 8, 5, 8)) {
            if (dy == -4 && Math.abs(workshopX) <= 5 && Math.abs(dz) == 5) {
                return Blocks.IRON_BLOCK.getDefaultState();
            }
            if (dy == -3 && Math.abs(workshopX) <= 5 && Math.abs(dz) == 5) {
                return Blocks.CRAFTING_TABLE.getDefaultState();
            }
            if (dy == -4 && Math.abs(workshopX) >= 6 && Math.abs(dz) >= 5) {
                return Blocks.BARREL.getDefaultState();
            }
        }

        // Medical bay: central treatment beds and clean white floor markings.
        int medicalZ = dz - 22;
        if (inside(dx, dy, medicalZ, 7, 4, 6)) {
            if (dy == -3 && Math.abs(dx) <= 4 && Math.abs(medicalZ) <= 2
                    && Math.floorMod(dx, 3) == 0) {
                return Blocks.WHITE_BED.getDefaultState();
            }
            if (dy == -3 && Math.abs(dx) == 5 && Math.abs(medicalZ) <= 3) {
                return Blocks.LIGHT_BLUE_CONCRETE.getDefaultState();
            }
        }

        // Shops and service pod: display counters along the inner wall.
        int shopZ = dz + 22;
        if (inside(dx, dy, shopZ, 7, 4, 6)) {
            if (dy == -3 && shopZ <= -3 && Math.abs(dx) <= 5) {
                return Blocks.SMOOTH_QUARTZ.getDefaultState();
            }
            if (dy == -2 && shopZ <= -3 && Math.abs(dx) <= 5) {
                return Blocks.GLASS.getDefaultState();
            }
        }
        return null;
    }

    private static BlockState hangarBlock(int dx, int dy, int dz) {
        // West and east hangars are deliberately wide enough for large shuttle models.
        boolean west = dx >= -48 && dx <= -29 && Math.abs(dz) <= 17;
        boolean east = dx >= 29 && dx <= 48 && Math.abs(dz) <= 17;
        if (!west && !east) return null;

        int localX = west ? dx + 39 : dx - 39;
        if (Math.abs(dy) > 6 || Math.abs(dz) > 17) return null;

        // The outer end is the hangar mouth; leave a clear opening framed in cyan.
        boolean outerMouth = west ? dx == -48 : dx == 48;
        if (outerMouth) {
            if (Math.abs(dz) == 17 || Math.abs(dy) == 6) {
                return Blocks.CYAN_CONCRETE.getDefaultState();
            }
            return null;
        }

        // Two clearly marked shuttle berths sit side by side inside each hangar.
        if (dy == -6) {
            int berth = dz < 0 ? -8 : 8;
            int berthOffset = Math.abs(dz - berth);
            if (Math.abs(localX) <= 7 && berthOffset <= 5) {
                if (Math.abs(localX) == 7 || berthOffset == 5) {
                    return Blocks.CYAN_CONCRETE.getDefaultState();
                }
                if (localX == 0 || berthOffset == 0) {
                    return Blocks.WHITE_CONCRETE.getDefaultState();
                }
                if (Math.abs(localX) == 6 || berthOffset == 4) {
                    return Blocks.YELLOW_CONCRETE.getDefaultState();
                }
                return Blocks.SMOOTH_STONE.getDefaultState();
            }

            // A central taxi lane guides ships between the hangar mouth and corridor.
            if (dz == 0) return Blocks.YELLOW_CONCRETE.getDefaultState();
            if (Math.abs(dz) == 2 && Math.floorMod(localX, 3) == 0) {
                return Blocks.CYAN_TERRACOTTA.getDefaultState();
            }
            if (Math.floorMod(xor(localX, dz), 13) == 0) {
                return Blocks.YELLOW_CONCRETE.getDefaultState();
            }
            return Blocks.SMOOTH_STONE.getDefaultState();
        }

        // Roof and side walls.
        if (dy == 6 || Math.abs(dz) == 17) {
            // Recessed control panels are visible from the hangar floor.
            if (Math.abs(dz) == 17 && Math.abs(localX) <= 2 && dy >= -2 && dy <= 1) {
                if (dy == 0) return Blocks.CYAN_STAINED_GLASS.getDefaultState();
                return Blocks.BLACK_CONCRETE.getDefaultState();
            }
            return Blocks.LIGHT_GRAY_CONCRETE.getDefaultState();
        }

        // Ceiling lights and structural ribs.
        if (dy == 5 && Math.floorMod(localX, 6) == 0 && Math.floorMod(dz, 8) == 0) {
            return Blocks.SEA_LANTERN.getDefaultState();
        }
        if (dy == 4 && Math.floorMod(localX, 5) == 0 && Math.abs(dz) <= 15) {
            return Blocks.IRON_BLOCK.getDefaultState();
        }
        if (Math.floorMod(localX, 7) == 0 && Math.abs(dz) == 16) {
            return Blocks.IRON_BARS.getDefaultState();
        }

        // Safety lights beside the taxi lane and illuminated berth identifiers.
        if (dy == -5 && (Math.abs(dz) == 3 || Math.abs(dz) == 14)
                && Math.floorMod(localX, 4) == 0) {
            return Blocks.SEA_LANTERN.getDefaultState();
        }
        if (dy == -4 && Math.abs(localX) == 6 && (dz == -8 || dz == 8)) {
            return Blocks.LIGHT_BLUE_STAINED_GLASS.getDefaultState();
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
