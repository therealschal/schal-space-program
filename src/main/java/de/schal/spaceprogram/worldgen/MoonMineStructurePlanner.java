package de.schal.spaceprogram.worldgen;

import java.util.ArrayList;
import java.util.List;

/**
 * Converts a deterministic mine room layout into compact cuboid build pieces.
 *
 * This is still a placement blueprint: a Minecraft structure piece must later
 * resolve the material keys to registered blocks and place only the portion
 * intersecting the current chunk.
 */
public final class MoonMineStructurePlanner {
    public enum Material {
        REINFORCED_WALL,
        METAL_FLOOR,
        METAL_CEILING,
        AIR,
        LIGHT_PANEL,
        DOOR_FRAME
    }

    public record Cuboid(int minX, int minY, int minZ,
                         int maxX, int maxY, int maxZ,
                         Material material) {
        public Cuboid {
            if (maxX < minX || maxY < minY || maxZ < minZ) {
                throw new IllegalArgumentException("Invalid cuboid bounds");
            }
        }
    }

    private MoonMineStructurePlanner() {
    }

    /**
     * Produces room shells and simple interior fixtures for a mine layout.
     * Room coordinates are treated as the lower corner of each room footprint.
     */
    public static List<Cuboid> createPieces(MoonMineLayoutPlanner.Layout layout) {
        List<Cuboid> pieces = new ArrayList<>();
        for (MoonMineLayoutPlanner.Room room : layout.rooms()) {
            addRoom(pieces, room);
        }
        return List.copyOf(pieces);
    }

    private static void addRoom(List<Cuboid> pieces, MoonMineLayoutPlanner.Room room) {
        int x0 = room.x();
        int y0 = room.y();
        int z0 = room.z();
        int x1 = x0 + room.width() - 1;
        int y1 = y0 + room.height() - 1;
        int z1 = z0 + room.depth() - 1;

        // Floor and ceiling slabs.
        pieces.add(new Cuboid(x0, y0, z0, x1, y0, z1, Material.METAL_FLOOR));
        pieces.add(new Cuboid(x0, y1, z0, x1, y1, z1, Material.METAL_CEILING));

        // Perimeter walls, leaving a two-block-high opening in the front wall.
        pieces.add(new Cuboid(x0, y0 + 1, z0, x1, y1 - 1, z0,
                Material.REINFORCED_WALL));
        pieces.add(new Cuboid(x0, y0 + 1, z1, x1, y1 - 1, z1,
                Material.REINFORCED_WALL));
        pieces.add(new Cuboid(x0, y0 + 1, z0 + 1, x0, y1 - 1, z1 - 1,
                Material.REINFORCED_WALL));
        pieces.add(new Cuboid(x1, y0 + 1, z0 + 1, x1, y1 - 1, z1 - 1,
                Material.REINFORCED_WALL));

        int doorX = x0 + room.width() / 2;
        pieces.add(new Cuboid(doorX - 1, y0 + 1, z0,
                doorX + 1, y0 + 2, z0, Material.AIR));
        pieces.add(new Cuboid(doorX - 1, y0 + 1, z0 - 1,
                doorX + 1, y0 + 2, z0 - 1, Material.DOOR_FRAME));

        // Two ceiling lights, inset from the room ends.
        int lightY = y1 - 1;
        int lightZ = z0 + room.depth() / 2;
        pieces.add(new Cuboid(x0 + 2, lightY, lightZ,
                x0 + 2, lightY, lightZ, Material.LIGHT_PANEL));
        pieces.add(new Cuboid(x1 - 2, lightY, lightZ,
                x1 - 2, lightY, lightZ, Material.LIGHT_PANEL));
    }
}
