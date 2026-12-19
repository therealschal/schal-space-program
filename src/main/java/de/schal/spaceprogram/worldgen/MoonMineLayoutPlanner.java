package de.schal.spaceprogram.worldgen;

import java.util.ArrayList;
import java.util.List;

/**
 * Deterministic room-and-corridor layout planner for generated lunar mines.
 *
 * The result is a blueprint only. A later structure piece/placement system
 * must turn the rooms into blocks, clip pieces to chunk bounds and validate
 * terrain and protected locations before placement.
 */
public final class MoonMineLayoutPlanner {
    public enum RoomType {
        ENTRY,
        MAIN_HALL,
        EXTRACTION,
        STORAGE,
        GENERATOR,
        LABORATORY,
        CREW_ROOM
    }

    public record Room(int x, int y, int z, int width, int height, int depth,
                       RoomType type, int rotation) {
    }

    public record Corridor(int fromRoom, int toRoom, int width, int height) {
    }

    public record Layout(List<Room> rooms, List<Corridor> corridors,
                         int entranceX, int entranceY, int entranceZ) {
        public Layout {
            rooms = List.copyOf(rooms);
            corridors = List.copyOf(corridors);
        }
    }

    private static final long LAYOUT_SALT = 0x4D494E454C41594FUL;

    private MoonMineLayoutPlanner() {
    }

    /**
     * Creates a compact mine blueprint around a supplied anchor.
     * The caller should pass an anchor below the sampled lunar surface.
     */
    public static Layout create(long worldSeed, int anchorX, int anchorY, int anchorZ,
                                int maximumRooms) {
        int count = Math.max(4, Math.min(7, maximumRooms));
        long seed = mix(worldSeed ^ LAYOUT_SALT
                ^ (long) anchorX * 0x9E3779B185EBCA87L
                ^ (long) anchorY * 0xC2B2AE3D27D4EB4FL
                ^ (long) anchorZ * 0x165667B19E3779F9L);

        List<Room> rooms = new ArrayList<>();
        List<Corridor> corridors = new ArrayList<>();

        int rotation = (int) (unit(seed) * 4.0);
        int dx = rotation == 0 ? 1 : rotation == 2 ? -1 : 0;
        int dz = rotation == 1 ? 1 : rotation == 3 ? -1 : 0;

        rooms.add(new Room(anchorX, anchorY, anchorZ, 7, 5, 7,
                RoomType.ENTRY, rotation));
        rooms.add(new Room(anchorX + dx * 12, anchorY, anchorZ + dz * 12,
                11, 6, 11, RoomType.MAIN_HALL, rotation));
        corridors.add(new Corridor(0, 1, 3, 3));

        RoomType[] optionalTypes = {
                RoomType.EXTRACTION, RoomType.STORAGE, RoomType.GENERATOR,
                RoomType.LABORATORY, RoomType.CREW_ROOM
        };

        for (int i = 2; i < count; i++) {
            long roomSeed = mix(seed + i * 0x9E3779B97F4A7C15L);
            int side = (i % 2 == 0) ? 1 : -1;
            int forward = 18 + (i - 2) * 11;
            int lateral = side * (8 + (int) (unit(roomSeed) * 8.0));
            int roomX = anchorX + dx * forward - dz * lateral;
            int roomZ = anchorZ + dz * forward + dx * lateral;
            int roomY = anchorY + (int) Math.floor(unit(mix(roomSeed)) * 5.0) - 2;
            RoomType type = optionalTypes[(int) (unit(mix(roomSeed ^ 0x524F4F4D54595045L))
                    * optionalTypes.length)];
            int width = 7 + (int) (unit(mix(roomSeed ^ 0x5749445448L)) * 5.0);
            int depth = 7 + (int) (unit(mix(roomSeed ^ 0x4445505448L)) * 5.0);
            rooms.add(new Room(roomX, roomY, roomZ, width, 5, depth,
                    type, rotation));
            corridors.add(new Corridor(1, i, 3, 3));
        }

        return new Layout(rooms, corridors, anchorX, anchorY, anchorZ);
    }

    private static double unit(long value) {
        return (mix(value) >>> 11) * 0x1.0p-53;
    }

    private static long mix(long value) {
        value ^= value >>> 30;
        value *= 0xBF58476D1CE4E5B9L;
        value ^= value >>> 27;
        value *= 0x94D049BB133111EBL;
        value ^= value >>> 31;
        return value;
    }
}
