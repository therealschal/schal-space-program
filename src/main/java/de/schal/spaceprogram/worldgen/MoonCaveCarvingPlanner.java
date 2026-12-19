package de.schal.spaceprogram.worldgen;

/**
 * Bounded, deterministic cave-carving decisions for lunar chunk generation.
 *
 * This planner does not edit chunks. The future chunk generator supplies
 * sampled terrain height and applies the returned decision to valid host rock.
 */
public final class MoonCaveCarvingPlanner {
    public record Settings(
            int minimumY,
            int maximumY,
            int minimumDepthBelowSurface,
            double baseThreshold,
            double deepCaveBonus,
            double chamberThreshold
    ) {
        public Settings {
            if (maximumY <= minimumY || minimumDepthBelowSurface < 1) {
                throw new IllegalArgumentException("Invalid cave vertical bounds");
            }
            baseThreshold = clamp(baseThreshold, 0.0, 1.0);
            deepCaveBonus = clamp(deepCaveBonus, 0.0, 0.35);
            chamberThreshold = clamp(chamberThreshold, 0.0, 1.0);
        }

        public static Settings standard() {
            return new Settings(8, 112, 7, 0.19, 0.08, 0.105);
        }
    }

    private MoonCaveCarvingPlanner() {
    }

    /**
     * True when a block is eligible for cave carving. A surface buffer keeps
     * the generator from accidentally turning most craters into open pits.
     */
    public static boolean shouldCarve(long worldSeed, int x, int y, int z,
                                      double surfaceHeight, Settings settings) {
        if (y < settings.minimumY() || y > settings.maximumY()) {
            return false;
        }
        if (y >= surfaceHeight - settings.minimumDepthBelowSurface()) {
            return false;
        }

        double depth = Math.max(0.0, surfaceHeight - y);
        double deepFactor = Math.min(1.0, depth / 64.0);
        double threshold = settings.baseThreshold()
                + settings.deepCaveBonus() * deepFactor;

        return MoonTerrainMath.shouldCarveCave(worldSeed, x, y, z, threshold);
    }

    /**
     * Identifies larger chambers using a separate low-frequency field.
     * Call only after shouldCarve returns true; chamber carving should remain
     * limited to valid lunar rock to preserve the terrain shell.
     */
    public static boolean isLargeChamber(long worldSeed, int x, int y, int z,
                                         Settings settings) {
        if (y < settings.minimumY() || y > settings.maximumY()) {
            return false;
        }
        double chamberField = MoonTerrainMath.caveScore(
                worldSeed ^ 0x4348414D424552L, x >> 1, y >> 1, z >> 1);
        return chamberField < settings.chamberThreshold();
    }

    private static double clamp(double value, double min, double max) {
        return Math.max(min, Math.min(max, value));
    }
}
