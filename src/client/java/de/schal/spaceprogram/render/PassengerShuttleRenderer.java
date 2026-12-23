package de.schal.spaceprogram.render;

import de.schal.spaceprogram.entity.PassengerShuttleEntity;
import net.minecraft.client.render.OverlayTexture;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.entity.EntityRenderer;
import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.RotationAxis;

public final class PassengerShuttleRenderer extends EntityRenderer<PassengerShuttleEntity> {
    private static final Identifier HULL_TEXTURE = Identifier.of("minecraft", "textures/block/iron_block.png");
    private static final Identifier GLASS_TEXTURE = Identifier.of("minecraft", "textures/block/light_blue_stained_glass.png");
    private static final Identifier CYAN_TEXTURE = Identifier.of("minecraft", "textures/block/cyan_concrete.png");
    private static final Identifier DARK_TEXTURE = Identifier.of("minecraft", "textures/block/polished_deepslate.png");

    private final PassengerShuttleModel hull;
    private final PassengerShuttleModel glass;
    private final PassengerShuttleModel cyan;
    private final PassengerShuttleModel dark;
    private final NpcShipModel fighter;
    private final NpcShipModel largePassenger;
    private final NpcShipModel cargo;

    public PassengerShuttleRenderer(EntityRendererFactory.Context context) {
        super(context);
        this.shadowRadius = 1.5F;
        this.hull = new PassengerShuttleModel(
                PassengerShuttleModel.getTexturedModelData(PassengerShuttleModel.Part.HULL).createModel());
        this.glass = new PassengerShuttleModel(
                PassengerShuttleModel.getTexturedModelData(PassengerShuttleModel.Part.GLASS).createModel());
        this.cyan = new PassengerShuttleModel(
                PassengerShuttleModel.getTexturedModelData(PassengerShuttleModel.Part.CYAN).createModel());
        this.dark = new PassengerShuttleModel(
                PassengerShuttleModel.getTexturedModelData(PassengerShuttleModel.Part.DARK).createModel());
        this.fighter = new NpcShipModel(NpcShipModel.getTexturedModelData(NpcShipModel.ShipClass.FIGHTER).createModel());
        this.largePassenger = new NpcShipModel(NpcShipModel.getTexturedModelData(NpcShipModel.ShipClass.LARGE_PASSENGER).createModel());
        this.cargo = new NpcShipModel(NpcShipModel.getTexturedModelData(NpcShipModel.ShipClass.CARGO).createModel());
    }

    @Override
    public void render(PassengerShuttleEntity entity, float yaw, float tickDelta,
                       MatrixStack matrices, VertexConsumerProvider vertexConsumers, int light) {
        matrices.push();
        matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(180.0F - yaw));
        matrices.multiply(RotationAxis.POSITIVE_X.rotationDegrees(entity.getPitch(tickDelta)));
        matrices.translate(0.0D, 1.5D, 0.0D);
        // ModelPart cuboids are already converted from model pixels to blocks.
        // Applying another 1/16 scale here made the shuttle 16 times too small.

        if (entity.getFlightPhase() == 3) {
            NpcShipModel selected = switch (entity.getNpcShipClass()) {
                case PassengerShuttleEntity.NPC_FIGHTER -> this.fighter;
                case PassengerShuttleEntity.NPC_CARGO -> this.cargo;
                default -> this.largePassenger;
            };
            renderNpcPart(selected, HULL_TEXTURE, entity, matrices, vertexConsumers, light, tickDelta);
        } else {
            renderPart(this.hull, HULL_TEXTURE, entity, matrices, vertexConsumers, light, tickDelta);
            renderPart(this.dark, DARK_TEXTURE, entity, matrices, vertexConsumers, light, tickDelta);
            renderPart(this.glass, GLASS_TEXTURE, entity, matrices, vertexConsumers, light, tickDelta);
            renderPart(this.cyan, CYAN_TEXTURE, entity, matrices, vertexConsumers, light, tickDelta);
        }

        matrices.pop();
        super.render(entity, yaw, tickDelta, matrices, vertexConsumers, light);
    }

    private static void renderNpcPart(NpcShipModel model, Identifier texture,
                                      PassengerShuttleEntity entity, MatrixStack matrices,
                                      VertexConsumerProvider vertexConsumers, int light, float tickDelta) {
        model.setAngles(entity, 0.0F, 0.0F, tickDelta, 0.0F, 0.0F);
        VertexConsumer vertices = vertexConsumers.getBuffer(RenderLayer.getEntityCutoutNoCull(texture));
        model.render(matrices, vertices, light, OverlayTexture.DEFAULT_UV, 0xFFFFFFFF);
    }

    private static void renderPart(PassengerShuttleModel model, Identifier texture,
                                   PassengerShuttleEntity entity, MatrixStack matrices,
                                   VertexConsumerProvider vertexConsumers, int light, float tickDelta) {
        model.setAngles(entity, 0.0F, 0.0F, tickDelta, 0.0F, 0.0F);
        VertexConsumer vertices = vertexConsumers.getBuffer(RenderLayer.getEntityCutoutNoCull(texture));
        model.render(matrices, vertices, light, OverlayTexture.DEFAULT_UV, 0xFFFFFFFF);
    }

    @Override
    public Identifier getTexture(PassengerShuttleEntity entity) {
        return HULL_TEXTURE;
    }
}
