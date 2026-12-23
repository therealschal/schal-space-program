package de.schal.spaceprogram.render;

import de.schal.spaceprogram.entity.PassengerShuttleEntity;
import net.minecraft.client.model.ModelData;
import net.minecraft.client.model.ModelPart;
import net.minecraft.client.model.ModelPartBuilder;
import net.minecraft.client.model.ModelPartData;
import net.minecraft.client.model.ModelTransform;
import net.minecraft.client.model.TexturedModelData;
import net.minecraft.client.render.entity.model.SinglePartEntityModel;

/** Three distinct silhouettes used only by autonomous NPC traffic. */
public final class NpcShipModel extends SinglePartEntityModel<PassengerShuttleEntity> {
    public enum ShipClass { FIGHTER, LARGE_PASSENGER, CARGO }

    private final ModelPart root;

    public NpcShipModel(ModelPart root) {
        this.root = root;
    }

    public static TexturedModelData getTexturedModelData(ShipClass shipClass) {
        ModelData data = new ModelData();
        ModelPartData root = data.getRoot();
        switch (shipClass) {
            case FIGHTER -> addFighter(root);
            case LARGE_PASSENGER -> addLargePassenger(root);
            case CARGO -> addCargo(root);
        }
        return TexturedModelData.of(data, 64, 64);
    }

    private static void addFighter(ModelPartData root) {
        root.addChild("fighter_fuselage", ModelPartBuilder.create().uv(0, 0)
                .cuboid(-10, -7, -58, 20, 13, 104)
                .cuboid(-7, -5, -76, 14, 9, 24)
                .cuboid(-6, -2, -88, 12, 6, 15), ModelTransform.NONE);
        root.addChild("fighter_left_swept_wing", ModelPartBuilder.create().uv(0, 0)
                .cuboid(-58, -3, -18, 50, 5, 58)
                .cuboid(-67, -2, 18, 22, 4, 25), ModelTransform.NONE);
        root.addChild("fighter_right_swept_wing", ModelPartBuilder.create().uv(0, 0)
                .cuboid(8, -3, -18, 50, 5, 58)
                .cuboid(45, -2, 18, 22, 4, 25), ModelTransform.NONE);
        root.addChild("fighter_engines", ModelPartBuilder.create().uv(0, 0)
                .cuboid(-27, -8, 24, 13, 14, 34)
                .cuboid(14, -8, 24, 13, 14, 34), ModelTransform.NONE);
        root.addChild("fighter_tail", ModelPartBuilder.create().uv(0, 0)
                .cuboid(-22, -15, 27, 8, 13, 21)
                .cuboid(14, -15, 27, 8, 13, 21), ModelTransform.NONE);
    }

    private static void addLargePassenger(ModelPartData root) {
        root.addChild("passenger_main_deck", ModelPartBuilder.create().uv(0, 0)
                .cuboid(-24, -12, -92, 48, 25, 176)
                .cuboid(-19, -17, -64, 38, 7, 126)
                .cuboid(-15, -7, -111, 30, 13, 25), ModelTransform.NONE);
        root.addChild("passenger_upper_deck", ModelPartBuilder.create().uv(0, 0)
                .cuboid(-18, -25, -58, 36, 9, 112), ModelTransform.NONE);
        root.addChild("passenger_left_wing", ModelPartBuilder.create().uv(0, 0)
                .cuboid(-52, -5, 5, 29, 6, 52), ModelTransform.NONE);
        root.addChild("passenger_right_wing", ModelPartBuilder.create().uv(0, 0)
                .cuboid(23, -5, 5, 29, 6, 52), ModelTransform.NONE);
        root.addChild("passenger_engine_pair", ModelPartBuilder.create().uv(0, 0)
                .cuboid(-39, -10, 52, 16, 16, 37)
                .cuboid(23, -10, 52, 16, 16, 37), ModelTransform.NONE);
        root.addChild("passenger_tail", ModelPartBuilder.create().uv(0, 0)
                .cuboid(-5, -20, 66, 10, 20, 25), ModelTransform.NONE);
    }

    private static void addCargo(ModelPartData root) {
        root.addChild("cargo_bridge_and_hull", ModelPartBuilder.create().uv(0, 0)
                .cuboid(-29, -14, -65, 58, 29, 132)
                .cuboid(-19, -20, -86, 38, 9, 31)
                .cuboid(-24, -10, 58, 48, 21, 31), ModelTransform.NONE);
        root.addChild("cargo_left_container", ModelPartBuilder.create().uv(0, 0)
                .cuboid(-61, -12, -37, 29, 25, 83)
                .cuboid(-61, -15, -32, 29, 3, 73), ModelTransform.NONE);
        root.addChild("cargo_right_container", ModelPartBuilder.create().uv(0, 0)
                .cuboid(32, -12, -37, 29, 25, 83)
                .cuboid(32, -15, -32, 29, 3, 73), ModelTransform.NONE);
        root.addChild("cargo_outer_engines", ModelPartBuilder.create().uv(0, 0)
                .cuboid(-72, -7, 43, 13, 17, 38)
                .cuboid(59, -7, 43, 13, 17, 38), ModelTransform.NONE);
        root.addChild("cargo_rear_thrusters", ModelPartBuilder.create().uv(0, 0)
                .cuboid(-24, -10, 82, 16, 19, 22)
                .cuboid(8, -10, 82, 16, 19, 22), ModelTransform.NONE);
    }

    @Override
    public ModelPart getPart() {
        return this.root;
    }

    @Override
    public void setAngles(PassengerShuttleEntity entity, float limbAngle, float limbDistance,
                          float animationProgress, float headYaw, float headPitch) {
        // NPC ships keep a stable cruise configuration; flight orientation is handled by the entity.
    }
}
