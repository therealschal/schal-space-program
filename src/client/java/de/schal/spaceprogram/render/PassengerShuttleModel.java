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

    // Compact commuter craft with a tapered nose, swept wings and twin engines.
    // Forward direction is negative Z.
    private static void addHull(ModelPartData root) {
        root.addChild("main_hull", ModelPartBuilder.create().uv(0, 0)
                .cuboid(-10, -5, -34, 20, 10, 62)
                .cuboid(-8, -7, -23, 16, 2, 43)
                .cuboid(-7, -4, -42, 14, 7, 14)
                .cuboid(-5, -2, -47, 10, 4, 8), ModelTransform.NONE);
        root.addChild("left_wing", ModelPartBuilder.create().uv(0, 0)
                .cuboid(-43, -2, -13, 34, 3, 27), ModelTransform.NONE);
        root.addChild("right_wing", ModelPartBuilder.create().uv(0, 0)
                .cuboid(9, -2, -13, 34, 3, 27), ModelTransform.NONE);
        root.addChild("tail_fin", ModelPartBuilder.create().uv(0, 0)
                .cuboid(-1.5F, -13, 17, 3, 11, 12), ModelTransform.NONE);
        root.addChild("left_tail", ModelPartBuilder.create().uv(0, 0)
                .cuboid(-16, -2, 18, 15, 2, 8), ModelTransform.NONE);
        root.addChild("right_tail", ModelPartBuilder.create().uv(0, 0)
                .cuboid(1, -2, 18, 15, 2, 8), ModelTransform.NONE);
    }

    private static void addGlass(ModelPartData root) {
        root.addChild("cockpit_glass", ModelPartBuilder.create().uv(0, 0)
                .cuboid(-6, -6, -38, 12, 3, 12), ModelTransform.NONE);
        ModelPartBuilder windows = ModelPartBuilder.create().uv(0, 0);
        for (int i = 0; i < 4; i++) {
            float z = -17 + i * 9;
            windows.cuboid(-10.5F, -2, z, 1, 4, 5);
            windows.cuboid(9.5F, -2, z, 1, 4, 5);
        }
        root.addChild("cabin_windows", windows, ModelTransform.NONE);
    }

    private static void addCyanDetails(ModelPartData root) {
        root.addChild("engine_glow", ModelPartBuilder.create().uv(0, 0)
                .cuboid(-7, -3, 27, 5, 6, 2)
                .cuboid(2, -3, 27, 5, 6, 2), ModelTransform.NONE);
        root.addChild("wing_markings", ModelPartBuilder.create().uv(0, 0)
                .cuboid(-39, -3, -4, 23, 1, 3)
                .cuboid(16, -3, -4, 23, 1, 3), ModelTransform.NONE);
        root.addChild("navigation_lights", ModelPartBuilder.create().uv(0, 0)
                .cuboid(-43, -1, 12, 3, 3, 3)
                .cuboid(40, -1, 12, 3, 3, 3), ModelTransform.NONE);
    }

    private static void addDarkHardware(ModelPartData root) {
        root.addChild("engine_nacelles", ModelPartBuilder.create().uv(0, 0)
                .cuboid(-15, -5, 12, 7, 7, 18)
                .cuboid(8, -5, 12, 7, 7, 18), ModelTransform.NONE);
        root.addChild("landing_gear", ModelPartBuilder.create().uv(0, 0)
                .cuboid(-8, 4, -17, 3, 7, 3)
                .cuboid(5, 4, -17, 3, 7, 3)
                .cuboid(-2, 4, 20, 4, 7, 4), ModelTransform.NONE);
    }

    @Override public ModelPart getPart() { return this.root; }

    @Override
    public void setAngles(PassengerShuttleEntity entity, float limbAngle, float limbDistance,
                          float animationProgress, float headYaw, float headPitch) {
        int tick = entity.getAnimationTick();
        int phase = entity.getFlightPhase();
        float gear;
        float ramp;
        if (phase == 3) {
            gear = 0.0F;
            ramp = 0.0F;
        } else if (phase == 2) {
            ramp = 1.0F - Math.min(1.0F, tick / 20.0F);
            gear = 1.0F - Math.max(0.0F, Math.min(1.0F, (tick - 18.0F) / 42.0F));
        } else {
            gear = Math.max(0.0F, Math.min(1.0F, (tick - 8.0F) / 35.0F));
            ramp = phase == 1 ? 1.0F : Math.max(0.0F, Math.min(1.0F, (tick - 62.0F) / 28.0F));
        }
        if (this.root.hasChild("landing_gear")) {
            this.root.getChild("landing_gear").pivotY = -7.0F * (1.0F - gear);
        }
    }
}
