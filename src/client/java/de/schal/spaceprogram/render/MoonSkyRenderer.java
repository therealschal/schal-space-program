package de.schal.spaceprogram.render;

import net.fabricmc.fabric.api.client.rendering.v1.WorldRenderContext;
import net.fabricmc.fabric.api.client.rendering.v1.WorldRenderEvents;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.texture.NativeImage;
import net.minecraft.client.texture.NativeImageBackedTexture;
import net.minecraft.client.MinecraftClient;
import net.minecraft.util.Identifier;
import org.joml.Matrix4f;
import org.joml.Vector3f;

/**
 * Draws the Moon's square Earth sprite as a camera-facing 2D billboard.
 * The vanilla sun is deliberately left untouched.
 */
public final class MoonSkyRenderer {
    private static final Identifier MOON_DIMENSION =
            Identifier.of("schal_space_program", "moon");
    private static Identifier earthTexture;

    private MoonSkyRenderer() {
    }

    public static void initialize() {
        // Register only here. OpenGL textures must be created after the game has
        // established a current render context, not during client entrypoint setup.
        WorldRenderEvents.AFTER_ENTITIES.register(MoonSkyRenderer::renderEarth);
    }

    private static void createEarthTexture() {
        if (earthTexture != null) {
            return;
        }

        NativeImage image = createEarthImage();
        NativeImageBackedTexture texture = new NativeImageBackedTexture(image);
        earthTexture = MinecraftClient.getInstance()
                .getTextureManager()
                .registerDynamicTexture("schal_moon_earth", texture);
    }

    private static void renderEarth(WorldRenderContext context) {
        if (context.world() == null
                || !MOON_DIMENSION.equals(context.world().getRegistryKey().getValue())) {
            return;
        }

        // AFTER_ENTITIES runs on the render thread with the OpenGL context active.
        createEarthTexture();

        if (context.matrixStack() == null || context.consumers() == null) {
            return;
        }

        var matrices = context.matrixStack();
        matrices.push();
        matrices.multiply(context.camera().getRotation());
        matrices.translate(0.0, 0.0, -112.0);
        matrices.scale(7.0f, 7.0f, 1.0f);

        Matrix4f matrix = matrices.peek().getPositionMatrix();
        VertexConsumer vertices = context.consumers()
                .getBuffer(RenderLayer.getEntityCutoutNoCull(earthTexture));

        int light = 0x00F000F0;
        int overlay = 0;
        int white = 0xFFFFFFFF;
        float half = 0.5f;

        // A literal square sprite: no circular mask or 3D sphere.
        emitVertex(vertices, matrix, -half, -half, 0.0f, white, 0.0f, 1.0f, overlay, light);
        emitVertex(vertices, matrix, half, -half, 0.0f, white, 1.0f, 1.0f, overlay, light);
        emitVertex(vertices, matrix, half, half, 0.0f, white, 1.0f, 0.0f, overlay, light);
        emitVertex(vertices, matrix, -half, half, 0.0f, white, 0.0f, 0.0f, overlay, light);

        matrices.pop();
    }

    private static void emitVertex(VertexConsumer vertices, Matrix4f matrix,
                                    float x, float y, float z, int color,
                                    float u, float v, int overlay, int light) {
        Vector3f position = matrix.transformPosition(new Vector3f(x, y, z));
        vertices.vertex(position.x, position.y, position.z, color, u, v,
                overlay, light, 0.0f, 0.0f, 1.0f);
    }

    private static int toNativeRgba(int argb) {
        int a = (argb >>> 24) & 0xFF;
        int r = (argb >>> 16) & 0xFF;
        int g = (argb >>> 8) & 0xFF;
        int b = argb & 0xFF;
        return (a << 24) | (b << 16) | (g << 8) | r;
    }

    private static NativeImage createEarthImage() {
        final int size = 32;
        NativeImage image = new NativeImage(NativeImage.Format.RGBA, size, size, false);

        // A small original pixel-art map. Every pixel is opaque so the silhouette
        // stays square, as requested.
        String[] land = {
                "................................",
                "................................",
                ".....GGG.........................",
                "....GGGGG...............GG.......",
                "...GGGGGGG.............GGGG......",
                "...GGGGGG..............GGGGG.....",
                "....GGGGG..............GGGG......",
                ".....GGGG...............GG.......",
                "......GG..........................",
                "....................GGGG..........",
                ".................GGGGGGGGG........",
                "................GGGGGGGGGGG.......",
                ".................GGGGGGGGGG........",
                "..................GGGGGGG...........",
                "...................GGG..............",
                "................................"
        };

        for (int y = 0; y < size; y++) {
            for (int x = 0; x < size; x++) {
                int mapX = x / 2;
                int mapY = y / 2;
                boolean isLand = land[mapY].charAt(mapX) == 'G';

                int color = isLand
                        ? (((x + y) % 7 == 0) ? 0xFFB7A66A : 0xFF4F9B59)
                        : (((x * 3 + y * 5) % 19 == 0) ? 0xFF2467B2 : 0xFF1768B7);

                // Cloud bands and patches, layered over both oceans and land.
                boolean cloud = (y >= 5 && y <= 7 && x >= 18 && x <= 26)
                        || (y >= 19 && y <= 21 && x >= 5 && x <= 13)
                        || (y >= 25 && y <= 26 && x >= 20 && x <= 28)
                        || (x >= 13 && x <= 15 && y >= 11 && y <= 15);
                if (cloud && ((x + y) % 3 != 0)) {
                    color = 0xFFE5F2F7;
                }

                image.setColor(x, y, toNativeRgba(color));
            }
        }

        return image;
    }
}
