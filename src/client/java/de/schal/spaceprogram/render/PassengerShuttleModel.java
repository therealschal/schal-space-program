package de.schal.spaceprogram.render;

import de.schal.spaceprogram.entity.PassengerShuttleEntity;
import net.minecraft.client.model.ModelData;
import net.minecraft.client.model.ModelPart;
import net.minecraft.client.model.ModelPartBuilder;
import net.minecraft.client.model.ModelPartData;
import net.minecraft.client.model.ModelTransform;
import net.minecraft.client.model.TexturedModelData;
import net.minecraft.client.render.entity.model.SinglePartEntityModel;

public final class PassengerShuttleModel extends SinglePartEntityModel<PassengerShuttleEntity> {
    public enum Part { HULL, GLASS, CYAN, DARK }
    private final ModelPart root;

    public PassengerShuttleModel(ModelPart root) { this.root = root; }

    public static TexturedModelData getTexturedModelData(Part part) {
        ModelData data = new ModelData();
        ModelPartData root = data.getRoot();
        switch (part) {
            case HULL -> addHull(root);
            case GLASS -> addGlass(root);
            case CYAN -> addCyanDetails(root);
            case DARK -> addDarkHardware(root);
        }
        return TexturedModelData.of(data, 64, 64);
    }

    // Original passenger craft inspired by the reference: a long pointed nose,
    // swept delta wings and a raised, panoramic passenger cabin.
    // Forward direction is negative Z; the upper surface is negative Y.
    private static void addHull(ModelPartData root) {
        root.addChild("lower_keel", ModelPartBuilder.create().uv(0, 0)
                .cuboid(-7, -3, -31, 14, 6, 57)
                .cuboid(-5, -2, -40, 10, 4, 15)
                .cuboid(-3, -1, -46, 6, 2, 9), ModelTransform.NONE);
        root.addChild("upper_forward_deck", ModelPartBuilder.create().uv(0, 0)
                .cuboid(-8, -7, -31, 16, 4, 22)
                .cuboid(-6, -9, -25, 12, 3, 14), ModelTransform.NONE);
        root.addChild("raised_passenger_cabin", ModelPartBuilder.create().uv(0, 0)
                .cuboid(-9, -12, -9, 18, 8, 31)
                .cuboid(-7, -14, -3, 14, 3, 20), ModelTransform.NONE);

        root.addChild("left_inner_wing", ModelPartBuilder.create().uv(0, 0)
                .cuboid(-30, -4, -7, 23, 3, 35), ModelTransform.NONE);
        root.addChild("right_inner_wing", ModelPartBuilder.create().uv(0, 0)
                .cuboid(7, -4, -7, 23, 3, 35), ModelTransform.NONE);
        root.addChild("left_swept_wing", ModelPartBuilder.create().uv(0, 0)
                .cuboid(-47, -3, -2, 19, 3, 25), ModelTransform.of(0, 0, 0, 0, 0.0F, -0.10F));
        root.addChild("right_swept_wing", ModelPartBuilder.create().uv(0, 0)
                .cuboid(28, -3, -2, 19, 3, 25), ModelTransform.of(0, 0, 0, 0, 0.0F, 0.10F));

        root.addChild("left_rear_fin", ModelPartBuilder.create().uv(0, 0)
                .cuboid(-18, -10, 15, 5, 9, 13), ModelTransform.NONE);
        root.addChild("right_rear_fin", ModelPartBuilder.create().uv(0, 0)
                .cuboid(13, -10, 15, 5, 9, 13), ModelTransform.NONE);
        root.addChild("dorsal_spine", ModelPartBuilder.create().uv(0, 0)
                .cuboid(-3, -16, 13, 6, 4, 13), ModelTransform.NONE);
    }

    private static void addGlass(ModelPartData root) {
        root.addChild("front_cockpit", ModelPartBuilder.create().uv(0, 0)
                .cuboid(-5, -9, -34, 10, 2, 13), ModelTransform.NONE);
        root.addChild("panoramic_cabin_glass", ModelPartBuilder.create().uv(0, 0)
                .cuboid(-8, -13, -6, 16, 2, 22), ModelTransform.NONE);
        ModelPartBuilder sideWindows = ModelPartBuilder.create().uv(0, 0);
        for (int i = 0; i < 4; i++) {
            float z = -4 + i * 6;
            sideWindows.cuboid(-9.5F, -10, z, 1, 4, 4);
            sideWindows.cuboid(8.5F, -10, z, 1, 4, 4);
        }
        root.addChild("cabin_side_windows", sideWindows, ModelTransform.NONE);
    }

    private static void addCyanDetails(ModelPartData root) {
        root.addChild("wing_edge_stripes", ModelPartBuilder.create().uv(0, 0)
                .cuboid(-43, -4, 2, 14, 1, 2)
                .cuboid(29, -4, 2, 14, 1, 2), ModelTransform.NONE);
        root.addChild("engine_glow", ModelPartBuilder.create().uv(0, 0)
                .cuboid(-13, -4, 25, 5, 4, 2)
                .cuboid(8, -4, 25, 5, 4, 2), ModelTransform.NONE);
        root.addChild("navigation_lights", ModelPartBuilder.create().uv(0, 0)
                .cuboid(-46, -3, 18, 3, 2, 3)
                .cuboid(43, -3, 18, 3, 2, 3), ModelTransform.NONE);
    }

    private static void addDarkHardware(ModelPartData root) {
        root.addChild("twin_rear_engines", ModelPartBuilder.create().uv(0, 0)
                .cuboid(-16, -6, 13, 8, 8, 18)
                .cuboid(8, -6, 13, 8, 8, 18), ModelTransform.NONE);
        root.addChild("engine_exhausts", ModelPartBuilder.create().uv(0, 0)
                .cuboid(-14, -5, 30, 5, 6, 2)
                .cuboid(9, -5, 30, 5, 6, 2), ModelTransform.NONE);
        root.addChild("landing_gear", ModelPartBuilder.create().uv(0, 0)
                .cuboid(-7, 2, -22, 3, 8, 3)
                .cuboid(4, 2, -22, 3, 8, 3)
                .cuboid(-2, 2, 20, 4, 8, 4), ModelTransform.NONE);
        root.addChild("underside_panels", ModelPartBuilder.create().uv(0, 0)
                .cuboid(-8, 3, -8, 16, 2, 23), ModelTransform.NONE);
    }

    @Override public ModelPart getPart() { return this.root; }

    @Override
    public void setAngles(PassengerShuttleEntity entity, float limbAngle, float limbDistance,
                          float animationProgress, float headYaw, float headPitch) {
        int tick = entity.getAnimationTick();
        int phase = entity.getFlightPhase();
        float gear;
        if (phase == 3) {
            gear = 0.0F;
        } else if (phase == 2) {
            gear = 1.0F - Math.max(0.0F, Math.min(1.0F, (tick - 18.0F) / 42.0F));
        } else {
            gear = Math.max(0.0F, Math.min(1.0F, (tick - 8.0F) / 35.0F));
        }
        if (this.root.hasChild("landing_gear")) {
            this.root.getChild("landing_gear").pivotY = -7.0F * (1.0F - gear);
        }
    }
}
