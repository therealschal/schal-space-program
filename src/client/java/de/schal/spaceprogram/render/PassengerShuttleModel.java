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

    public PassengerShuttleModel(ModelPart root) {
        this.root = root;
    }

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

    private static void addHull(ModelPartData root) {
        ModelPartBuilder hull = ModelPartBuilder.create().uv(0, 0)
                .cuboid(-38.0F, -10.0F, -92.0F, 76.0F, 22.0F, 174.0F)
                .cuboid(-29.0F, -15.0F, -62.0F, 58.0F, 8.0F, 112.0F)
                .cuboid(-29.0F, -9.0F, -128.0F, 58.0F, 18.0F, 38.0F)
                .cuboid(-20.0F, -7.0F, -145.0F, 40.0F, 14.0F, 20.0F)
                .cuboid(-6.0F, -42.0F, 60.0F, 12.0F, 34.0F, 32.0F);
        root.addChild("main_hull", hull, ModelTransform.NONE);
        root.addChild("rear_ramp",
                ModelPartBuilder.create().uv(0, 0)
                        .cuboid(-24.0F, -8.0F, 65.0F, 48.0F, 8.0F, 28.0F),
                ModelTransform.NONE);
        root.addChild("left_wing", ModelPartBuilder.create().uv(0, 0)
                .cuboid(-102.0F, -5.0F, -43.0F, 66.0F, 7.0F, 82.0F), ModelTransform.NONE);
        root.addChild("right_wing", ModelPartBuilder.create().uv(0, 0)
                .cuboid(36.0F, -5.0F, -43.0F, 66.0F, 7.0F, 82.0F), ModelTransform.NONE);
        root.addChild("left_tailplane", ModelPartBuilder.create().uv(0, 0)
                .cuboid(-55.0F, -8.0F, 70.0F, 34.0F, 6.0F, 22.0F), ModelTransform.NONE);
        root.addChild("right_tailplane", ModelPartBuilder.create().uv(0, 0)
                .cuboid(21.0F, -8.0F, 70.0F, 34.0F, 6.0F, 22.0F), ModelTransform.NONE);
    }

    private static void addGlass(ModelPartData root) {
        root.addChild("cockpit_glazing", ModelPartBuilder.create().uv(0, 0)
                .cuboid(-25.0F, -23.0F, -119.0F, 50.0F, 5.0F, 31.0F)
                .cuboid(-21.0F, -17.0F, -132.0F, 42.0F, 5.0F, 12.0F), ModelTransform.NONE);
        ModelPartBuilder windows = ModelPartBuilder.create().uv(0, 0);
        for (int i = 0; i < 6; i++) {
            float z = -48.0F + i * 17.0F;
            windows.cuboid(-39.0F, -7.0F, z, 3.0F, 7.0F, 10.0F);
            windows.cuboid(36.0F, -7.0F, z, 3.0F, 7.0F, 10.0F);
        }
        root.addChild("passenger_windows", windows, ModelTransform.NONE);
    }

    private static void addCyanDetails(ModelPartData root) {
        root.addChild("engine_glow", ModelPartBuilder.create().uv(0, 0)
                .cuboid(-61.0F, -5.0F, 88.0F, 22.0F, 10.0F, 5.0F)
                .cuboid(39.0F, -5.0F, 88.0F, 22.0F, 10.0F, 5.0F), ModelTransform.NONE);
        root.addChild("wing_strips", ModelPartBuilder.create().uv(0, 0)
                .cuboid(-100.0F, -6.0F, -4.0F, 25.0F, 2.0F, 3.0F)
                .cuboid(75.0F, -6.0F, -4.0F, 25.0F, 2.0F, 3.0F), ModelTransform.NONE);
        root.addChild("navigation_lights", ModelPartBuilder.create().uv(0, 0)
                .cuboid(-103.0F, -4.0F, 29.0F, 4.0F, 4.0F, 4.0F)
                .cuboid(99.0F, -4.0F, 29.0F, 4.0F, 4.0F, 4.0F), ModelTransform.NONE);
    }

    private static void addDarkHardware(ModelPartData root) {
        root.addChild("engine_nacelles", ModelPartBuilder.create().uv(0, 0)
                .cuboid(-70.0F, -13.0F, 42.0F, 28.0F, 22.0F, 62.0F)
                .cuboid(42.0F, -13.0F, 42.0F, 28.0F, 22.0F, 62.0F), ModelTransform.NONE);
        root.addChild("landing_gear", ModelPartBuilder.create().uv(0, 0)
                .cuboid(-28.0F, 10.0F, -42.0F, 7.0F, 25.0F, 7.0F)
                .cuboid(21.0F, 10.0F, -42.0F, 7.0F, 25.0F, 7.0F)
                .cuboid(-4.0F, 10.0F, 69.0F, 8.0F, 25.0F, 8.0F)
                .cuboid(-38.0F, 32.0F, -46.0F, 26.0F, 5.0F, 14.0F)
                .cuboid(12.0F, 32.0F, -46.0F, 26.0F, 5.0F, 14.0F)
                .cuboid(-15.0F, 32.0F, 66.0F, 30.0F, 5.0F, 15.0F), ModelTransform.NONE);
    }

    @Override
    public ModelPart getPart() {
        return this.root;
    }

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
            this.root.getChild("landing_gear").pivotY = -22.0F * (1.0F - gear);
        }
        if (this.root.hasChild("rear_ramp")) {
            this.root.getChild("rear_ramp").pitch = -1.15F * ramp;
        }
    }
}
