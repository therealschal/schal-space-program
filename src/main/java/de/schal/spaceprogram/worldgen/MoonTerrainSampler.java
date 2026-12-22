package de.schal.spaceprogram.worldgen;

/**
 * Deterministic surface-height sampler for the future Moon chunk generator.
 *
 * This class only calculates heights; it does not register a dimension or
 * write blocks. The same seed and coordinates always produce the same result.
 */
public final class MoonTerrainSampler {
    private static final long BROAD_SALT = 0x4D4F4F4E42524F41L;
    private static final long MEDIUM_SALT = 0x4D4F4F4E4D454449L;
    private static final long FINE_SALT = 0x4D4F4F4E46494E45L;
    private static final long CRATER_SALT = 0x4352415445525345L;
    private static final long CRATER_CHANCE_SALT = 0x4352415445524348L;
    private static final long CRATER_X_SALT = 0x4352415445525858L;
    private static final long CRATER_Z_SALT = 0x4352415445525A5AL;
    private static final long CRATER_RADIUS_SALT = 0x4352415445525241L;
    private static final long CRATER_DENSITY_SALT = 0x435241544552444EL;

    private MoonTerrainSampler() {
    }

    public record Settings(
            int baseHeight,
            double broadAmplitude,
            double mediumAmplitude,
            double fineAmplitude,
            int craterCellSize,
            double craterChance,
            double minCraterRadius,
            double maxCraterRadius,
            double craterDepthFactor
    ) {
        public Settings {
            if (craterCellSize < 32) {
                throw new IllegalArgumentException("Crater cell size must be at least 32 blocks");
            }
            if (minCraterRadius <= 0.0 || maxCraterRadius < minCraterRadius
                    || maxCraterRadius >= craterCellSize * 0.45) {
                throw new IllegalArgumentException("Crater radii must fit safely inside a region cell");
            }
            if (broadAmplitude < 0.0 || mediumAmplitude < 0.0 || fineAmplitude < 0.0
                    || craterDepthFactor < 0.0) {
                throw new IllegalArgumentException("Terrain amplitudes cannot be negative");
            }
            craterChance = clamp(craterChance, 0.0, 1.0);
        }

        public static Settings standard() {
            // A moderate local chance is multiplied by a smooth regional density field.
            // This creates broad crater-poor plains as well as heavily cratered districts.
            return new Settings(96, 13.0, 5.0, 1.5,
                    256, 0.62, 18.0, 92.0, 0.22);
        }
    }

    /**
     * Samples the lunar surface at block coordinates.
     * Broad terrain, medium ridges, fine surface variation and crater bowls
     * are combined without reading neighboring chunks.
     */
    public static double heightAt(long worldSeed, int blockX, int blockZ, Settings settings) {
        double broad = valueNoise2D(worldSeed, blockX / 192.0, blockZ / 192.0, BROAD_SALT);
        double medium = valueNoise2D(worldSeed, blockX / 64.0, blockZ / 64.0, MEDIUM_SALT);
        double fine = valueNoise2D(worldSeed, blockX / 20.0, blockZ / 20.0, FINE_SALT);

        double height = settings.baseHeight()
                + broad * settings.broadAmplitude()
                + medium * settings.mediumAmplitude()
                + fine * settings.fineAmplitude();

        height += craterOffsetAt(worldSeed, blockX, blockZ, settings);

        return height;
    }

    /**
     * Samples only crater bowls and their raised rims on a level lunar plain.
     * This is used by the first playable crater-only chunk generator.
     */
    public static double craterHeightAt(long worldSeed, int blockX, int blockZ, Settings settings) {
        return settings.baseHeight() + craterOffsetAt(worldSeed, blockX, blockZ, settings);
    }

    private static double craterOffsetAt(long worldSeed, int blockX, int blockZ, Settings settings) {
        double offset = 0.0;
        int cellSize = settings.craterCellSize();
        int cellX = Math.floorDiv(blockX, cellSize);
        int cellZ = Math.floorDiv(blockZ, cellSize);

        // Check the neighboring region cells because crater rims can cross borders.
        for (int regionX = cellX - 1; regionX <= cellX + 1; regionX++) {
            for (int regionZ = cellZ - 1; regionZ <= cellZ + 1; regionZ++) {
                long craterSeed = MoonTerrainMath.sampleSeed(
                        worldSeed, regionX, regionZ, CRATER_SALT);
                double regionalDensity = craterDensityAt(worldSeed, regionX, regionZ);
                double localChance = settings.craterChance() * regionalDensity;
                if (localChance <= 0.001
                        || MoonTerrainMath.sample01(craterSeed, 0, 0, 0, CRATER_CHANCE_SALT)
                        >= localChance) {
                    continue;
                }

                double centerX = regionX * (double) cellSize
                        + MoonTerrainMath.sample01(craterSeed, 0, 0, 0, CRATER_X_SALT) * cellSize;
                double centerZ = regionZ * (double) cellSize
                        + MoonTerrainMath.sample01(craterSeed, 0, 0, 0, CRATER_Z_SALT) * cellSize;
                double radiusRange = settings.maxCraterRadius() - settings.minCraterRadius();
                double radius = settings.minCraterRadius()
                        + MoonTerrainMath.sample01(craterSeed, 0, 0, 0, CRATER_RADIUS_SALT) * radiusRange;
                double dx = blockX - centerX;
                double dz = blockZ - centerZ;
                double distance = Math.sqrt(dx * dx + dz * dz);
                offset += MoonTerrainMath.craterHeightOffset(
                        distance, radius, radius * settings.craterDepthFactor());
            }
        }
        return offset;
    }

    /**
     * Smooth large-scale crater-density field. Regional variation remains visible,
     * but every region keeps a substantial baseline chance of receiving craters.
     * This prevents enormous crater-free plains while allowing some areas to be
     * noticeably more cratered than others. It is sampled in world coordinates,
     * so density does not reset at chunk borders.
     */
    private static double craterDensityAt(long worldSeed, int regionX, int regionZ) {
        double regionalNoise = valueNoise2D(
                worldSeed, regionX / 4.5, regionZ / 4.5, CRATER_DENSITY_SALT);
        double activity = (regionalNoise + 1.0) * 0.5;
        double normalized = clamp((activity - 0.28) / 0.55, 0.0, 1.0);
        // Smoothstep keeps transitions gradual; the 0.65 floor prevents craterless regions.
        double regionalVariation = normalized * normalized * (3.0 - 2.0 * normalized);
        return 0.65 + regionalVariation * 0.35;
    }

    private static double valueNoise2D(long seed, double x, double z, long salt) {
        int x0 = floorToInt(x);
        int z0 = floorToInt(z);
        double tx = smooth(x - x0);
        double tz = smooth(z - z0);

        double a = sampleSigned(seed, x0, z0, salt);
        double b = sampleSigned(seed, x0 + 1, z0, salt);
        double c = sampleSigned(seed, x0, z0 + 1, salt);
        double d = sampleSigned(seed, x0 + 1, z0 + 1, salt);
        return lerp(lerp(a, b, tx), lerp(c, d, tx), tz);
    }

    private static double sampleSigned(long seed, int x, int z, long salt) {
        return MoonTerrainMath.sample01(seed, x, 0, z, salt) * 2.0 - 1.0;
    }

    private static int floorToInt(double value) {
        return (int) Math.floor(value);
    }

    private static double smooth(double value) {
        return value * value * (3.0 - 2.0 * value);
    }

    private static double lerp(double a, double b, double amount) {
        return a + (b - a) * amount;
    }

    private static double clamp(double value, double min, double max) {
        return Math.max(min, Math.min(max, value));
    }
}
