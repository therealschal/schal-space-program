package de.schal.spaceprogram.worldgen;

/**
 * Deterministic region-grid planner for future lunar structures.
 * It selects at most one candidate per region cell and enforces a minimum
 * spacing without scanning loaded chunks or touching world state.
 */
public final class StructurePlacementPlanner {
    private StructurePlacementPlanner() {
    }

    public record Candidate(int blockX, int blockZ, int regionX, int regionZ, long typeSeed) {
    }

    /**
     * Produces a stable candidate for a region cell. Callers remain responsible
     * for biome, terrain, height, protected-area and collision validation.
     */
    public static Candidate candidate(long worldSeed, int regionX, int regionZ,
                                       int regionSize, int margin, long structureSalt) {
        if (regionSize <= 0 || margin < 0 || margin * 2 >= regionSize) {
            throw new IllegalArgumentException("Invalid region size or margin");
        }

        long seed = MoonTerrainMath.sampleSeed(worldSeed, regionX, regionZ, structureSalt);
        int usable = regionSize - margin * 2;
        int offsetX = margin + (int) Math.floor(unit(seed) * usable);
        int offsetZ = margin + (int) Math.floor(unit(mix(seed)) * usable);
        int blockX = regionX * regionSize + offsetX;
        int blockZ = regionZ * regionSize + offsetZ;
        return new Candidate(blockX, blockZ, regionX, regionZ, mix(seed ^ structureSalt));
    }

    /** Deterministic chance gate for a structure type in a region. */
    public static boolean regionHasStructure(long worldSeed, int regionX, int regionZ,
                                             long structureSalt, double chance) {
        long seed = MoonTerrainMath.sampleSeed(worldSeed, regionX, regionZ, structureSalt);
        return unit(seed) < Math.max(0.0, Math.min(1.0, chance));
    }

    private static double unit(long value) {
        return (value >>> 11) * 0x1.0p-53;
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
