package de.schal.spaceprogram.worldgen;

/**
 * Deterministic candidate selector for buried lunar mine sites.
 *
 * It combines the surface sampler, regional structure spacing and mine layout
 * planner. It does not place blocks or inspect live Minecraft chunks; a real
 * structure generator must still validate terrain, fluids and protected areas.
 */
public final class MoonMineSitePlanner {
    public record Settings(
            int regionSize,
            int regionMargin,
            double spawnChance,
            double minimumBurial,
            double maximumBurial,
            int maximumRooms
    ) {
        public Settings {
            if (regionSize < 96 || regionMargin < 0 || regionMargin * 2 >= regionSize) {
                throw new IllegalArgumentException("Invalid mine region dimensions");
            }
            spawnChance = clamp(spawnChance, 0.0, 1.0);
            if (minimumBurial < 4.0 || maximumBurial < minimumBurial) {
                throw new IllegalArgumentException("Invalid mine burial range");
            }
            maximumRooms = Math.max(4, Math.min(7, maximumRooms));
        }

        public static Settings standard() {
            return new Settings(768, 64, 0.22, 10.0, 26.0, 6);
        }
    }

    public record Site(int anchorX, int anchorY, int anchorZ,
                       double sampledSurfaceY, long siteSeed,
                       MoonMineLayoutPlanner.Layout layout) {
    }

    private static final long MINE_SITE_SALT = 0x4D4F4F4E4D494E45L;
    private static final long X_OFFSET_SALT = 0x4D494E4553495445L;
    private static final long Z_OFFSET_SALT = 0x4D494E455349545AL;
    private static final long DEPTH_SALT = 0x4D494E4544455054L;

    private MoonMineSitePlanner() {
    }

    /**
     * Returns one possible mine site for a region cell, or null if that cell
     * does not contain a mine. Region coordinates are measured in cells.
     */
    public static Site candidate(long worldSeed, int regionX, int regionZ,
                                 Settings settings,
                                 MoonTerrainSampler.Settings terrainSettings) {
        long seed = MoonTerrainMath.sampleSeed(
                worldSeed, regionX, regionZ, MINE_SITE_SALT);

        if (MoonTerrainMath.sample01(seed, 0, 0, 0, MINE_SITE_SALT)
                >= settings.spawnChance()) {
            return null;
        }

        int usable = settings.regionSize() - settings.regionMargin() * 2;
        int offsetX = settings.regionMargin()
                + (int) (MoonTerrainMath.sample01(seed, 0, 0, 0, X_OFFSET_SALT) * usable);
        int offsetZ = settings.regionMargin()
                + (int) (MoonTerrainMath.sample01(seed, 0, 0, 0, Z_OFFSET_SALT) * usable);
        int anchorX = regionX * settings.regionSize() + offsetX;
        int anchorZ = regionZ * settings.regionSize() + offsetZ;

        double surfaceY = MoonTerrainSampler.heightAt(
                worldSeed, anchorX, anchorZ, terrainSettings);
        double burialRange = settings.maximumBurial() - settings.minimumBurial();
        double burial = settings.minimumBurial()
                + MoonTerrainMath.sample01(seed, 0, 0, 0, DEPTH_SALT) * burialRange;
        int anchorY = (int) Math.floor(surfaceY - burial);

        MoonMineLayoutPlanner.Layout layout = MoonMineLayoutPlanner.create(
                seed, anchorX, anchorY, anchorZ, settings.maximumRooms());

        return new Site(anchorX, anchorY, anchorZ, surfaceY, seed, layout);
    }

    private static double clamp(double value, double min, double max) {
        return Math.max(min, Math.min(max, value));
    }
}
