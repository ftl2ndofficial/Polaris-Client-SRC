package polaris.api.module.impl.visual;

import net.minecraft.util.Hand;
import net.minecraft.util.Arm;
import net.minecraft.item.CrossbowItem;
import net.minecraft.item.ItemStack;
import net.minecraft.item.TridentItem;
import net.minecraft.util.math.MathHelper;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.math.RotationAxis;
import net.minecraft.registry.Registries;
import org.joml.Quaternionfc;
import polaris.api.events.annotation.SubscribeEvent;
import polaris.api.events.impl.HandAnimationEvent;
import polaris.api.events.impl.SwingDurationEvent;
import polaris.api.module.Module;
import polaris.api.module.ModuleCategory;
import polaris.api.module.impl.combat.AuraModule;
import polaris.api.settings.impl.BooleanSetting;
import polaris.api.settings.impl.ModeSetting;
import polaris.api.settings.impl.NumberSetting;

public class SwingAnimation
extends Module {
    private final ModeSetting swingType = this.register(new ModeSetting("Type", "Swing animation type.", "Chop", "Chop", "Swipe", "Down", "Smooth", "Smooth 2", "Power", "Feast", "Twist", "Stab", "Helix", "Default"));
    private final NumberSetting hitStrength = this.register(new NumberSetting("Strength", "Swing animation strength.", 1.0, 0.5, 3.0, 0.05));
    private final NumberSetting swingSpeed = this.register(new NumberSetting("Duration", "Swing animation duration multiplier.", 1.0, 0.5, 4.0, 0.05));
    private final BooleanSetting onlySwing = this.register(new BooleanSetting("Only Swing", "Animate only while the player swings.", false));
    private final BooleanSetting onlyAura = this.register(new BooleanSetting("Only Aura", "Animate only while Aura has a target.", false));

    public SwingAnimation() {
        super("Swing Animation", "Custom first-person swing animations.", ModuleCategory.VISUAL);
    }

    @SubscribeEvent
    private void onSwingDuration(SwingDurationEvent event) {
        if (this.isBlockedForSwingAnimation(Hand.MAIN_HAND) || this.isBlockedForSwingAnimation(Hand.OFF_HAND)) {
            return;
        }
        if (this.passesAuraFilter()) {
            event.setAnimation(this.swingSpeed.getFloat());
            event.cancel();
        }
    }

    @SubscribeEvent
    private void onHandAnimation(HandAnimationEvent event) {
        if (SwingAnimation.mc.player == null || event.getHand() != Hand.MAIN_HAND || this.isBlockedForSwingAnimation(event.getHand()) || !this.passesAuraFilter()) {
            return;
        }
        MatrixStack matrices = event.getMatrices();
        float swingProgress = event.getSwingProgress();
        int armSide = SwingAnimation.mc.player.getMainArm() == Arm.RIGHT ? 1 : -1;
        float sin1 = MathHelper.sin((double)(swingProgress * swingProgress * (float)Math.PI));
        float sin2 = MathHelper.sin((double)(MathHelper.sqrt((float)swingProgress) * (float)Math.PI));
        float sinSmooth = (float)(Math.sin((double)swingProgress * Math.PI) * 0.5);
        float strength = this.hitStrength.getFloat();
        if (((Boolean)this.onlySwing.getValue()).booleanValue() && SwingAnimation.mc.player.handSwingTicks == 0) {
            matrices.translate((float)armSide * 0.56f, -0.52f, -0.72f);
        } else if (this.swingType.is("Chop")) {
            matrices.translate(0.56f * (float)armSide, -0.44f, -0.72f);
            matrices.translate(0.0f, -0.19800001f, 0.0f);
            matrices.multiply((Quaternionfc)RotationAxis.POSITIVE_Y.rotationDegrees(45.0f * (float)armSide));
            matrices.multiply((Quaternionfc)RotationAxis.POSITIVE_Z.rotationDegrees(sin2 * -20.0f * (float)armSide * strength));
            matrices.multiply((Quaternionfc)RotationAxis.POSITIVE_X.rotationDegrees(sin2 * -80.0f * strength));
            matrices.translate(0.4f, 0.2f, 0.2f);
            matrices.translate(-0.5f, 0.08f, 0.0f);
            matrices.multiply((Quaternionfc)RotationAxis.POSITIVE_Y.rotationDegrees(20.0f));
            matrices.multiply((Quaternionfc)RotationAxis.POSITIVE_X.rotationDegrees(-80.0f));
            matrices.multiply((Quaternionfc)RotationAxis.POSITIVE_Y.rotationDegrees(20.0f));
        } else if (this.swingType.is("Twist")) {
            matrices.translate((float)armSide * 0.56f, -0.36f, -0.72f);
            matrices.multiply((Quaternionfc)RotationAxis.POSITIVE_Y.rotationDegrees(80.0f * (float)armSide));
            matrices.multiply((Quaternionfc)RotationAxis.POSITIVE_X.rotationDegrees(sin2 * -90.0f * strength));
            matrices.multiply((Quaternionfc)RotationAxis.POSITIVE_Z.rotationDegrees((sin1 - sin2) * 60.0f * (float)armSide * strength));
            matrices.multiply((Quaternionfc)RotationAxis.POSITIVE_X.rotationDegrees(-30.0f));
            matrices.translate(0.0f, -0.1f, 0.05f);
        } else if (this.swingType.is("Swipe")) {
            matrices.translate(0.56f * (float)armSide, -0.32f, -0.72f);
            matrices.multiply((Quaternionfc)RotationAxis.POSITIVE_Y.rotationDegrees(70.0f * (float)armSide));
            matrices.multiply((Quaternionfc)RotationAxis.POSITIVE_Z.rotationDegrees(-20.0f * (float)armSide));
            matrices.multiply((Quaternionfc)RotationAxis.POSITIVE_Y.rotationDegrees(sin2 * sin1 * -5.0f * strength));
            matrices.multiply((Quaternionfc)RotationAxis.POSITIVE_X.rotationDegrees(sin2 * sin1 * -120.0f * strength));
            matrices.multiply((Quaternionfc)RotationAxis.POSITIVE_X.rotationDegrees(-70.0f));
        } else if (this.swingType.is("Default")) {
            matrices.translate((float)armSide * 0.56f, -0.52f - sin2 * 0.5f * strength, -0.72f);
            matrices.multiply((Quaternionfc)RotationAxis.POSITIVE_Y.rotationDegrees(45.0f * (float)armSide));
            matrices.multiply((Quaternionfc)RotationAxis.POSITIVE_Y.rotationDegrees(-45.0f * (float)armSide));
        } else if (this.swingType.is("Down")) {
            matrices.translate((float)armSide * 0.56f, -0.32f, -0.72f);
            matrices.multiply((Quaternionfc)RotationAxis.POSITIVE_Y.rotationDegrees(76.0f * (float)armSide));
            matrices.multiply((Quaternionfc)RotationAxis.POSITIVE_Y.rotationDegrees(sin2 * -5.0f * strength));
            matrices.multiply((Quaternionfc)RotationAxis.NEGATIVE_X.rotationDegrees(sin2 * -100.0f * strength));
            matrices.multiply((Quaternionfc)RotationAxis.POSITIVE_X.rotationDegrees(sin2 * -155.0f * strength));
            matrices.multiply((Quaternionfc)RotationAxis.POSITIVE_X.rotationDegrees(-100.0f));
        } else if (this.swingType.is("Smooth")) {
            matrices.translate((float)armSide * 0.56f, -0.42f, -0.72f);
            matrices.multiply((Quaternionfc)RotationAxis.POSITIVE_Y.rotationDegrees((float)armSide * (45.0f + sin1 * -20.0f * strength)));
            matrices.multiply((Quaternionfc)RotationAxis.POSITIVE_Z.rotationDegrees((float)armSide * sin2 * -20.0f * strength));
            matrices.multiply((Quaternionfc)RotationAxis.POSITIVE_X.rotationDegrees(sin2 * -80.0f * strength));
            matrices.multiply((Quaternionfc)RotationAxis.POSITIVE_Y.rotationDegrees((float)armSide * -45.0f));
            matrices.translate(0.0f, -0.1f, 0.0f);
        } else if (this.swingType.is("Smooth 2")) {
            matrices.translate((float)armSide * 0.56f, -0.42f, -0.72f);
            matrices.multiply((Quaternionfc)RotationAxis.POSITIVE_X.rotationDegrees(sin2 * -80.0f * strength));
            matrices.translate(0.0f, -0.1f, 0.0f);
        } else if (this.swingType.is("Power")) {
            matrices.translate((float)armSide * 0.56f, -0.32f, -0.72f);
            matrices.translate(-sinSmooth * sinSmooth * sin1 * (float)armSide * strength, 0.0f, 0.0f);
            matrices.multiply((Quaternionfc)RotationAxis.POSITIVE_Y.rotationDegrees(61.0f * (float)armSide));
            matrices.multiply((Quaternionfc)RotationAxis.POSITIVE_Z.rotationDegrees(sin2 * strength));
            matrices.multiply((Quaternionfc)RotationAxis.POSITIVE_Y.rotationDegrees(sin2 * sin1 * -5.0f * strength));
            matrices.multiply((Quaternionfc)RotationAxis.POSITIVE_X.rotationDegrees(sin2 * sin1 * -30.0f * strength));
            matrices.multiply((Quaternionfc)RotationAxis.POSITIVE_X.rotationDegrees(-60.0f));
            matrices.multiply((Quaternionfc)RotationAxis.POSITIVE_X.rotationDegrees(sinSmooth * -60.0f * strength));
        } else if (this.swingType.is("Feast")) {
            matrices.translate((float)armSide * 0.56f, -0.32f, -0.72f);
            matrices.multiply((Quaternionfc)RotationAxis.POSITIVE_Y.rotationDegrees(30.0f * (float)armSide));
            matrices.multiply((Quaternionfc)RotationAxis.POSITIVE_Y.rotationDegrees(sin2 * 75.0f * (float)armSide * strength));
            matrices.multiply((Quaternionfc)RotationAxis.POSITIVE_X.rotationDegrees(sin2 * -45.0f * strength));
            matrices.multiply((Quaternionfc)RotationAxis.POSITIVE_Y.rotationDegrees(30.0f * (float)armSide));
            matrices.multiply((Quaternionfc)RotationAxis.POSITIVE_X.rotationDegrees(-80.0f));
            matrices.multiply((Quaternionfc)RotationAxis.POSITIVE_Y.rotationDegrees(35.0f * (float)armSide));
        } else if (this.swingType.is("Stab")) {
            matrices.translate((float)armSide * 0.66f, -0.32f, -0.92f);
            matrices.multiply((Quaternionfc)RotationAxis.POSITIVE_Y.rotationDegrees((float)(25 * armSide)));
            matrices.multiply((Quaternionfc)RotationAxis.POSITIVE_Y.rotationDegrees(sin2 * 90.0f * (float)armSide * strength));
            matrices.multiply((Quaternionfc)RotationAxis.POSITIVE_X.rotationDegrees(sin2 * -15.0f * strength));
            matrices.multiply((Quaternionfc)RotationAxis.POSITIVE_Y.rotationDegrees((float)(50 * armSide)));
            matrices.multiply((Quaternionfc)RotationAxis.POSITIVE_X.rotationDegrees(-90.0f));
            matrices.multiply((Quaternionfc)RotationAxis.POSITIVE_Y.rotationDegrees((float)(70 * armSide)));
            matrices.multiply((Quaternionfc)RotationAxis.POSITIVE_Z.rotationDegrees((float)(2 * armSide)));
        } else if (this.swingType.is("Helix")) {
            matrices.translate((float)armSide * 0.66f, -0.32f, -0.92f);
            matrices.multiply((Quaternionfc)RotationAxis.POSITIVE_Y.rotationDegrees((float)(35 * armSide)));
            matrices.multiply((Quaternionfc)RotationAxis.POSITIVE_Y.rotationDegrees(sin2 * 15.0f * (float)armSide * strength));
            matrices.multiply((Quaternionfc)RotationAxis.POSITIVE_X.rotationDegrees(sin2 * -55.0f * strength));
            matrices.multiply((Quaternionfc)RotationAxis.POSITIVE_Y.rotationDegrees((float)(50 * armSide)));
            matrices.multiply((Quaternionfc)RotationAxis.POSITIVE_X.rotationDegrees(-90.0f));
            matrices.multiply((Quaternionfc)RotationAxis.POSITIVE_Y.rotationDegrees((float)(70 * armSide)));
            matrices.multiply((Quaternionfc)RotationAxis.POSITIVE_Z.rotationDegrees((float)(2 * armSide)));
        }
        event.cancel();
    }

    private boolean passesAuraFilter() {
        AuraModule aura = AuraModule.getInstance();
        return (Boolean)this.onlyAura.getValue() == false || aura != null && aura.isEnabled() && AuraModule.target != null;
    }

    private boolean isBlockedForSwingAnimation(Hand hand) {
        return SwingAnimation.mc.player != null && this.isExcludedSwingItem(SwingAnimation.mc.player.getStackInHand(hand));
    }

    private boolean isExcludedSwingItem(ItemStack stack) {
        if (stack == null || stack.isEmpty()) {
            return false;
        }
        if (stack.getItem() instanceof CrossbowItem || stack.getItem() instanceof TridentItem) {
            return true;
        }
        String path = Registries.ITEM.getId((Object)stack.getItem()).getPath();
        return path.contains("spear");
    }
}

