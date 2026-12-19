package de.schal.spaceprogram.worldgen;

/**
 * Deterministic, dependency-free mathematical helpers for the future lunar
 * chunk generator. These methods do not access or modify Minecraft worlds.
 */
public final class MoonTerrainMath {
    private MoonTerrainMath() {
    }

    /** Returns a bowl-and-rim height offset for a crater at the given distance. */
    public static double craterHeightOffset(double distance, double radius, double depth) {
        if (radius <= 0.0 || depth < 0.0 || distance < 0.0) {
            return 0.0;
        }

        double normalized = distance / radius;
        if (normalized >= 1.65) {
            return 0.0;
        }

        // Smooth bowl inside the crater.
        if (normalized <= 1.0) {
            double bowl = 1.0 - normalized * normalized;
            return -depth * bowl * bowl;
        }

        // Raised ejecta rim immediately outside the crater bowl.
        double rimDistance = (normalized - 1.0) / 0.65;
        double rim = Math.sin(Math.PI * rimDistance);
        return depth * 0.16 * Math.max(0.0, rim);
    }

    /** Stable seed for a region, independent of chunk loading order. */
    public static long sampleSeed(long worldSeed, int regionX, int regionZ, long salt) {
        long value = worldSeed ^ salt;
        value = mix(value ^ (long) regionX * 0x9E3779B185EBCA87L);
        value = mix(value ^ (long) regionZ * 0xC2B2AE3D27D4EB4FL);
        return value;
    }

    /**
     * Stable pseudo-noise sample in [0, 1). Suitable for deterministic
     * feature decisions; a real terrain generator should combine several
     * scales rather than use this hash as visual noise by itself.
     */
    public static double sample01(long seed, int x, int y, int z, long salt) {
        long value = seed ^ salt;
        value = mix(value ^ (long) x * 0x9E3779B185EBCA87L);
        value = mix(value ^ (long) y * 0xC2B2AE3D27D4EB4FL);
        value = mix(value ^ (long) z * 0x165667B19E3779F9L);
        return (value >>> 11) * 0x1.0p-53;
    }

    /** Combines broad and fine samples into a repeatable cave-carving score. */
    public static double caveScore(long seed, int x, int y, int z) {
        double broad = sample01(seed, x >> 3, y >> 3, z >> 3, 0x4D4F4F4EL);
        double fine = sample01(seed, x >> 1, y >> 1, z >> 1, 0x43415645L);
        return broad * 0.7 + fine * 0.3;
    }

    /** Returns true when the sampled position falls below the carving threshold. */
    public static boolean shouldCarveCave(long seed, int x, int y, int z, double threshold) {
        return caveScore(seed, x, y, z) < clamp(threshold, 0.0, 1.0);
    }

    /** Stable rarity roll for ore placement, with chance expressed from 0 to 1. */
    public static boolean rollOre(long seed, int x, int y, int z, long oreSalt, double chance) {
        return sample01(seed, x, y, z, oreSalt) < clamp(chance, 0.0, 1.0);
    }

    private static long mix(long value) {
        value ^= value >>> 30;
        value *= 0xBF58476D1CE4E5B9L;
        value ^= value >>> 27;
        value *= 0x94D049BB133111EBL;
        value ^= value >>> 31;
        return value;
    }

    private static double clamp(double value, double min, double max) {
        return Math.max(min, Math.min(max, value));
    }
}
