package polaris.api.module.impl.visual.richdog;

import net.minecraft.util.math.MathHelper;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.model.ModelTransform;
import net.minecraft.client.model.ModelPartBuilder;
import net.minecraft.client.model.TexturedModelData;
import net.minecraft.client.model.ModelData;
import net.minecraft.client.model.ModelPartData;
import net.minecraft.client.model.ModelPart;
import net.minecraft.util.math.RotationAxis;
import org.joml.Quaternionfc;
import polaris.api.module.impl.visual.richdog.PetBrain;

public final class PetModel {
    private final ModelPart head;
    private final ModelPart neck;
    private final ModelPart body;
    private final ModelPart frontLeftLeg;
    private final ModelPart frontRightLeg;
    private final ModelPart leftBackLeg;
    private final ModelPart rightBackLeg;
    private final ModelPart tail;

    public PetModel() {
        ModelPart root = PetModel.bakeRoot();
        this.head = root.getChild("head");
        this.neck = root.getChild("neck");
        this.body = root.getChild("body");
        this.frontLeftLeg = root.getChild("front_left_leg");
        this.frontRightLeg = root.getChild("front_right_leg");
        this.leftBackLeg = root.getChild("left_back_leg");
        this.rightBackLeg = root.getChild("right_back_leg");
        this.tail = root.getChild("tail");
    }

    private static ModelPart bakeRoot() {
        ModelData mesh = new ModelData();
        ModelPartData parts = mesh.getRoot();
        ModelPartData head = parts.addChild("head", ModelPartBuilder.create().uv(0, 0).cuboid(-3.0f, -3.0f, -4.0f, 6.0f, 6.0f, 4.0f).uv(21, 0).cuboid(-1.5f, 0.0f, -7.0f, 3.0f, 3.0f, 3.0f), ModelTransform.origin((float)0.0f, (float)10.5f, (float)-6.8f));
        head.addChild("left_ear", ModelPartBuilder.create().uv(32, 4).cuboid(0.0f, -5.0f, -1.5f, 1.0f, 3.0f, 3.0f).uv(34, 1).cuboid(0.0f, -5.5f, -0.75f, 1.0f, 1.0f, 1.5f), ModelTransform.origin((float)3.0f, (float)3.0f, (float)-2.0f));
        head.addChild("right_ear", ModelPartBuilder.create().uv(32, 4).cuboid(-1.0f, -5.0f, -1.5f, 1.0f, 3.0f, 3.0f).uv(34, 1).cuboid(-1.0f, -5.5f, -0.75f, 1.0f, 1.0f, 1.5f), ModelTransform.origin((float)-3.0f, (float)3.0f, (float)-2.0f));
        parts.addChild("neck", ModelPartBuilder.create().uv(15, 7).cuboid(-2.95f, -1.0f, -4.0f, 5.9f, 5.0f, 6.0f), ModelTransform.of((float)0.0f, (float)10.5f, (float)-5.0f, (float)-0.43633232f, (float)0.0f, (float)0.0f));
        ModelPartData body = parts.addChild("body", ModelPartBuilder.create(), ModelTransform.origin((float)0.0f, (float)13.5f, (float)-5.0f));
        body.addChild("chest", ModelPartBuilder.create().uv(32, 13).cuboid(-4.0f, -3.5f, -3.0f, 8.0f, 7.0f, 6.0f), ModelTransform.origin((float)0.0f, (float)0.0f, (float)3.0f));
        body.addChild("back", ModelPartBuilder.create().uv(3, 19).cuboid(-3.0f, -3.0f, -0.5f, 6.0f, 6.0f, 11.0f), ModelTransform.origin((float)0.0f, (float)-0.5f, (float)5.5f));
        parts.addChild("front_left_leg", ModelPartBuilder.create().uv(42, 0).cuboid(-1.0f, 0.0f, -1.0f, 2.0f, 5.0f, 2.0f), ModelTransform.origin((float)1.5f, (float)16.0f, (float)-3.0f));
        parts.addChild("front_right_leg", ModelPartBuilder.create().mirrored().uv(42, 0).cuboid(-1.0f, 0.0f, -1.0f, 2.0f, 5.0f, 2.0f), ModelTransform.origin((float)-1.5f, (float)16.0f, (float)-3.0f));
        parts.addChild("left_back_leg", ModelPartBuilder.create().uv(52, 0).cuboid(-1.0f, 0.0f, -1.0f, 2.0f, 5.0f, 2.0f), ModelTransform.origin((float)1.5f, (float)16.0f, (float)9.0f));
        parts.addChild("right_back_leg", ModelPartBuilder.create().mirrored().uv(52, 0).cuboid(-1.0f, 0.0f, -1.0f, 2.0f, 5.0f, 2.0f), ModelTransform.origin((float)-1.5f, (float)16.0f, (float)9.0f));
        parts.addChild("tail", ModelPartBuilder.create().uv(2, 12).cuboid(-1.0f, 2.0f, -1.0f, 2.0f, 8.0f, 2.0f), ModelTransform.of((float)0.0f, (float)9.0f, (float)10.0f, (float)0.3926991f, (float)0.0f, (float)0.0f));
        return TexturedModelData.of((ModelData)mesh, (int)60, (int)36).createModel();
    }

    public void setupAnim(float ageInTicks, PetBrain brain) {
        this.head.yaw = brain.getYaw() * ((float)Math.PI / 180);
        this.head.pitch = brain.getPitch() * ((float)Math.PI / 180);
        float swing = brain.limbSwing * 0.6662f;
        float amount = brain.limbSwingAmount;
        this.frontLeftLeg.pitch = MathHelper.cos((double)swing) * 1.4f * amount;
        this.frontRightLeg.pitch = MathHelper.cos((double)(swing + (float)Math.PI)) * 1.4f * amount;
        this.leftBackLeg.pitch = MathHelper.cos((double)(swing + (float)Math.PI)) * 1.4f * amount;
        this.rightBackLeg.pitch = MathHelper.cos((double)swing) * 1.4f * amount;
        if (brain.isLay()) {
            this.frontLeftLeg.pitch = (float)Math.toRadians(-90.0);
            this.frontRightLeg.pitch = (float)Math.toRadians(-90.0);
            this.leftBackLeg.pitch = (float)Math.toRadians(90.0);
            this.rightBackLeg.pitch = (float)Math.toRadians(90.0);
            this.frontLeftLeg.yaw = (float)Math.toRadians(-22.0);
            this.frontRightLeg.yaw = (float)Math.toRadians(22.0);
            this.leftBackLeg.yaw = (float)Math.toRadians(22.0);
            this.rightBackLeg.yaw = (float)Math.toRadians(-22.0);
        } else {
            this.rightBackLeg.yaw = 0.0f;
            this.leftBackLeg.yaw = 0.0f;
            this.frontRightLeg.yaw = 0.0f;
            this.frontLeftLeg.yaw = 0.0f;
        }
        this.tail.pitch = (float)Math.toRadians(brain.isLay() ? 45.0 : 22.0);
        this.tail.roll = (float)(Math.toRadians(-22.5) + (double)0.3926991f + (double)(MathHelper.cos((double)(ageInTicks * 0.15f)) * 0.3f));
    }

    public void render(MatrixStack pose, VertexConsumer consumer, int packedLight, int packedOverlay, PetBrain brain) {
        pose.push();
        pose.translate(0.0f, 1.2f - (brain.isLay() ? 0.3f : 0.0f), 0.0f);
        pose.multiply((Quaternionfc)RotationAxis.POSITIVE_X.rotationDegrees(180.0f));
        pose.multiply((Quaternionfc)RotationAxis.POSITIVE_Y.rotationDegrees(brain.getBody()));
        this.head.render(pose, consumer, packedLight, packedOverlay);
        this.neck.render(pose, consumer, packedLight, packedOverlay);
        this.body.render(pose, consumer, packedLight, packedOverlay);
        this.frontLeftLeg.render(pose, consumer, packedLight, packedOverlay);
        this.frontRightLeg.render(pose, consumer, packedLight, packedOverlay);
        this.leftBackLeg.render(pose, consumer, packedLight, packedOverlay);
        this.rightBackLeg.render(pose, consumer, packedLight, packedOverlay);
        this.tail.render(pose, consumer, packedLight, packedOverlay);
        pose.pop();
    }
}

