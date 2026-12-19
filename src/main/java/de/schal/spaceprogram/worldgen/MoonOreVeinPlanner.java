package de.schal.spaceprogram.worldgen;

/**
 * Deterministic clustered ore-vein planner for lunar chunk generation.
 *
 * It produces bounded vein candidates from world coordinates and does not
 * place blocks itself. A future chunk generator must still verify that each
 * candidate replaces valid lunar host rock.
 */
public final class MoonOreVeinPlanner {
    public enum Ore {
        LUNARIUM(0x4C554E415249554DL, 0.34, 8, 118, 3.2, 5.0, 3.2),
        ASTRALITH(0x41535452414C4954L, 0.17, 12, 92, 2.4, 3.6, 2.4),
        SOLARIUM(0x534F4C415249554DL, 0.075, 8, 68, 1.8, 2.8, 1.8),
        VOIDSTEEL(0x564F494453544545L, 0.018, 4, 42, 1.3, 2.0, 1.3);

        private final long salt;
        private final double chance;
        private final int minY;
        private final int maxY;
        private final double radiusX;
        private final double radiusY;
        private final double radiusZ;

        Ore(long salt, double chance, int minY, int maxY,
            double radiusX, double radiusY, double radiusZ) {
            this.salt = salt;
            this.chance = chance;
            this.minY = minY;
            this.maxY = maxY;
            this.radiusX = radiusX;
            this.radiusY = radiusY;
            this.radiusZ = radiusZ;
        }
    }

    public record Vein(Ore ore, int centerX, int centerY, int centerZ,
                       double radiusX, double radiusY, double radiusZ) {
        public boolean contains(int x, int y, int z) {
            double dx = (x - centerX) / radiusX;
            double dy = (y - centerY) / radiusY;
            double dz = (z - centerZ) / radiusZ;
            return dx * dx + dy * dy + dz * dz <= 1.0;
        }
    }

    private static final int CELL_XZ = 32;
    private static final int CELL_Y = 24;
    private static final long X_SALT = 0x4F52455843454E54L;
    private static final long Y_SALT = 0x4F52455943454E54L;
    private static final long Z_SALT = 0x4F52455A43454E54L;

    private MoonOreVeinPlanner() {
    }

    /**
     * Returns the possible vein for one ore type and 3D region cell.
     * Empty means this cell did not roll a vein or its center is outside
     * that ore's permitted depth range.
     */
    public static Vein candidate(long worldSeed, Ore ore, int cellX, int cellY, int cellZ) {
        long seed = mix(worldSeed ^ ore.salt);
        seed = mix(seed ^ (long) cellX * 0x9E3779B185EBCA87L);
        seed = mix(seed ^ (long) cellY * 0xC2B2AE3D27D4EB4FL);
        seed = mix(seed ^ (long) cellZ * 0x165667B19E3779F9L);

        if (unit(seed) >= ore.chance) {
            return null;
        }

        int centerX = cellX * CELL_XZ
                + (int) (unit(mix(seed ^ X_SALT)) * CELL_XZ);
        int centerY = cellY * CELL_Y
                + (int) (unit(mix(seed ^ Y_SALT)) * CELL_Y);
        int centerZ = cellZ * CELL_XZ
                + (int) (unit(mix(seed ^ Z_SALT)) * CELL_XZ);

        if (centerY < ore.minY || centerY > ore.maxY) {
            return null;
        }

        double size = 0.72 + unit(mix(seed ^ 0x53495A4546414354L)) * 0.56;
        return new Vein(ore, centerX, centerY, centerZ,
                ore.radiusX * size, ore.radiusY * size, ore.radiusZ * size);
    }

    /**
     * Checks only the nearby region cells that can overlap the requested
     * block. The returned array contains at most one candidate per cell.
     */
    public static boolean isOreBlock(long worldSeed, Ore ore, int x, int y, int z) {
        int cellX = Math.floorDiv(x, CELL_XZ);
        int cellY = Math.floorDiv(y, CELL_Y);
        int cellZ = Math.floorDiv(z, CELL_XZ);

        for (int cx = cellX - 1; cx <= cellX + 1; cx++) {
            for (int cy = cellY - 1; cy <= cellY + 1; cy++) {
                for (int cz = cellZ - 1; cz <= cellZ + 1; cz++) {
                    Vein vein = candidate(worldSeed, ore, cx, cy, cz);
                    if (vein != null && vein.contains(x, y, z)) {
                        return true;
                    }
                }
            }
        }
        return false;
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
