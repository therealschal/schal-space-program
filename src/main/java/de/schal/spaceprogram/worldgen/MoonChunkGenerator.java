package de.schal.spaceprogram.worldgen;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import de.schal.spaceprogram.SchalSpaceProgram;
import de.schal.spaceprogram.block.ModBlocks;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.world.HeightLimitView;
import net.minecraft.world.Heightmap;
import net.minecraft.world.biome.source.BiomeAccess;
import net.minecraft.world.biome.source.BiomeSource;
import net.minecraft.world.ChunkRegion;
import net.minecraft.world.gen.GenerationStep;
import net.minecraft.world.gen.StructureAccessor;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.world.gen.chunk.ChunkGenerator;
import net.minecraft.world.gen.chunk.VerticalBlockSample;
import net.minecraft.world.gen.noise.NoiseConfig;

import java.util.List;
import java.util.concurrent.CompletableFuture;

/**
 * First playable lunar generator: a mostly level surface shaped only by
 * deterministic crater bowls and their raised ejecta rims.
 */
public final class MoonChunkGenerator extends ChunkGenerator {
    public static final MapCodec<MoonChunkGenerator> CODEC = RecordCodecBuilder.mapCodec(instance ->
            instance.group(
                    BiomeSource.CODEC.fieldOf("biome_source")
                            .forGetter(generator -> generator.biomeSource)
            ).apply(instance, MoonChunkGenerator::new)
    );

    private static final int MIN_Y = -64;
    private static final int WORLD_HEIGHT = 384;
    private static final int BEDROCK_Y = MIN_Y;
    private static final int REGOLITH_LAYERS = 3;
    private static final Identifier CRATER_RANDOM_ID =
            Identifier.of(SchalSpaceProgram.MOD_ID, "moon_craters");

    public MoonChunkGenerator(BiomeSource biomeSource) {
        super(biomeSource);
    }

    @Override
    protected MapCodec<? extends ChunkGenerator> getCodec() {
        return CODEC;
    }

    @Override
    public CompletableFuture<Chunk> populateNoise(
            net.minecraft.world.gen.chunk.Blender blender,
            NoiseConfig noiseConfig,
            StructureAccessor structureAccessor,
            Chunk chunk
    ) {
        long worldSeed = noiseConfig.getOrCreateRandomDeriver(CRATER_RANDOM_ID)
                .split("moon_surface_seed").nextLong();
        ChunkPos chunkPos = chunk.getPos();
        int startX = chunkPos.getStartX();
        int startZ = chunkPos.getStartZ();
        BlockPos.Mutable mutablePos = new BlockPos.Mutable();

        for (int localX = 0; localX < 16; localX++) {
            for (int localZ = 0; localZ < 16; localZ++) {
                int x = startX + localX;
                int z = startZ + localZ;
                int surfaceY = surfaceHeight(worldSeed, x, z);
                int topY = Math.min(surfaceY, MIN_Y + WORLD_HEIGHT - 1);

                for (int y = MIN_Y; y <= topY; y++) {
                    mutablePos.set(x, y, z);
                    chunk.setBlockState(mutablePos, blockAt(y, surfaceY), false);
                }
            }
        }

        return CompletableFuture.completedFuture(chunk);
    }

    @Override
    public void buildSurface(ChunkRegion region, StructureAccessor structures,
                             NoiseConfig noiseConfig, Chunk chunk) {
        // Regolith and crater rims are already written during base terrain generation.
    }

    @Override
    public void carve(ChunkRegion chunkRegion, long seed, NoiseConfig noiseConfig,
                      BiomeAccess biomeAccess, StructureAccessor structureAccessor,
                      Chunk chunk, GenerationStep.Carver carverStep) {
        // This first pass intentionally generates craters only; no caves yet.
    }

    @Override
    public int getHeight(int x, int z, Heightmap.Type heightmap,
                         HeightLimitView world, NoiseConfig noiseConfig) {
        long worldSeed = noiseConfig.getOrCreateRandomDeriver(CRATER_RANDOM_ID)
                .split("moon_surface_seed").nextLong();
        return surfaceHeight(worldSeed, x, z) + 1;
    }

    @Override
    public VerticalBlockSample getColumnSample(int x, int z, HeightLimitView world,
                                                NoiseConfig noiseConfig) {
        long worldSeed = noiseConfig.getOrCreateRandomDeriver(CRATER_RANDOM_ID)
                .split("moon_surface_seed").nextLong();
        int bottomY = world.getBottomY();
        int height = world.getHeight();
        int surfaceY = surfaceHeight(worldSeed, x, z);
        BlockState[] states = new BlockState[height];

        for (int index = 0; index < height; index++) {
            states[index] = blockAt(bottomY + index, surfaceY);
        }
        return new VerticalBlockSample(bottomY, states);
    }

    @Override
    public void getDebugHudText(List<String> text, NoiseConfig noiseConfig, BlockPos pos) {
        text.add("SCHAL Moon: crater-only terrain");
    }

    @Override
    public void populateEntities(ChunkRegion region) {
        // No lunar entities are added by the terrain generator.
    }

    @Override
    public int getMinimumY() {
        return MIN_Y;
    }

    @Override
    public int getWorldHeight() {
        return WORLD_HEIGHT;
    }

    @Override
    public int getSeaLevel() {
        return -64;
    }

    private static int surfaceHeight(long worldSeed, int x, int z) {
        return (int) Math.round(MoonTerrainSampler.craterHeightAt(
                worldSeed, x, z, MoonTerrainSampler.Settings.standard()));
    }

    private static BlockState blockAt(int y, int surfaceY) {
        if (y < MIN_Y || y > surfaceY) {
            return Blocks.AIR.getDefaultState();
        }
        if (y == BEDROCK_Y) {
            return Blocks.BEDROCK.getDefaultState();
        }
        if (y >= surfaceY - REGOLITH_LAYERS + 1) {
            return ModBlocks.LUNAR_REGOLITH.getDefaultState();
        }
        return ModBlocks.MOON_STONE.getDefaultState();
    }
}
