package de.schal.spaceprogram.worldgen;

/**
 * Converts the lunar height and cave samplers into a deterministic block
 * decision for one vertical column. A Minecraft chunk generator can use this
 * planner to write real blocks without recalculating neighboring columns.
 */
public final class MoonColumnPlanner {
    private static final long REGOLITH_DEPTH_SALT = 0x5245474F4C495448L;
    private static final int MIN_CAVE_DEPTH = 8;
    private static final int MAX_CAVE_DEPTH = 46;
    private static final double CAVE_THRESHOLD = 0.19;

    private MoonColumnPlanner() {
    }

    public enum Material {
        AIR,
        LUNAR_REGOLITH,
        MOON_STONE
    }

    public record Column(int surfaceY, int regolithDepth) {
        public Material materialAt(long worldSeed, int blockX, int blockY, int blockZ) {
            int depth = surfaceY - blockY;
            if (depth < 0) {
                return Material.AIR;
            }

            if (depth >= MIN_CAVE_DEPTH && depth <= MAX_CAVE_DEPTH
                    && MoonTerrainMath.shouldCarveCave(
                            worldSeed, blockX, blockY, blockZ, CAVE_THRESHOLD)) {
                return Material.AIR;
            }

            return depth < regolithDepth ? Material.LUNAR_REGOLITH : Material.MOON_STONE;
        }
    }

    /**
     * Samples the surface and a stable 2-4 block regolith blanket for a column.
     */
    public static Column sample(long worldSeed, int blockX, int blockZ) {
        int surfaceY = (int) Math.round(MoonTerrainSampler.heightAt(
                worldSeed, blockX, blockZ, MoonTerrainSampler.Settings.standard()));
        long columnSeed = MoonTerrainMath.sampleSeed(
                worldSeed, Math.floorDiv(blockX, 4), Math.floorDiv(blockZ, 4), REGOLITH_DEPTH_SALT);
        int regolithDepth = 2 + (int) (MoonTerrainMath.sample01(
                columnSeed, blockX, 0, blockZ, REGOLITH_DEPTH_SALT) * 3.0);
        return new Column(surfaceY, regolithDepth);
    }
}
