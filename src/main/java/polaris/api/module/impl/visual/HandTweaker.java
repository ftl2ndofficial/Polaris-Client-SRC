package polaris.api.module.impl.visual;

import net.minecraft.util.Hand;
import net.minecraft.item.CrossbowItem;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.math.RotationAxis;
import org.joml.Matrix4f;
import org.joml.Matrix4fc;
import org.joml.Quaternionfc;
import org.joml.Vector4f;
import polaris.api.events.annotation.SubscribeEvent;
import polaris.api.events.impl.HandOffsetEvent;
import polaris.api.module.Module;
import polaris.api.module.ModuleCategory;
import polaris.api.settings.impl.BooleanSetting;
import polaris.api.settings.impl.ButtonSetting;
import polaris.api.settings.impl.NumberSetting;
import polaris.screens.handeditor.HandEditorScreen;

public final class HandTweaker
extends Module {
    private static HandTweaker instance;
    private final ButtonSetting editor = this.register(new ButtonSetting("Open Editor", "Hide the menu and place the hands by dragging them.", HandTweaker::openEditor));
    private final BooleanSetting skipCrossbow = this.register(new BooleanSetting("Skip Crossbow", "Leave the crossbow at its vanilla position.", true));
    private final NumberSetting mainX = this.register(new NumberSetting("Main X", "Main hand X offset.", 0.0, -1.5, 1.5, 0.01));
    private final NumberSetting mainY = this.register(new NumberSetting("Main Y", "Main hand Y offset.", 0.0, -1.5, 1.5, 0.01));
    private final NumberSetting mainZ = this.register(new NumberSetting("Main Z", "Main hand Z offset.", 0.0, -2.5, 2.5, 0.01));
    private final NumberSetting mainScale = this.register(new NumberSetting("Main Scale", "Main hand scale.", 1.0, 0.3, 2.0, 0.01));
    private final NumberSetting mainPitch = this.register(new NumberSetting("Main Pitch", "Main hand pitch.", 0.0, -90.0, 90.0, 1.0));
    private final NumberSetting mainYaw = this.register(new NumberSetting("Main Yaw", "Main hand yaw.", 0.0, -90.0, 90.0, 1.0));
    private final NumberSetting mainRoll = this.register(new NumberSetting("Main Roll", "Main hand roll.", 0.0, -90.0, 90.0, 1.0));
    private final NumberSetting offX = this.register(new NumberSetting("Off X", "Off hand X offset.", 0.0, -1.5, 1.5, 0.01));
    private final NumberSetting offY = this.register(new NumberSetting("Off Y", "Off hand Y offset.", 0.0, -1.5, 1.5, 0.01));
    private final NumberSetting offZ = this.register(new NumberSetting("Off Z", "Off hand Z offset.", 0.0, -2.5, 2.5, 0.01));
    private final NumberSetting offScale = this.register(new NumberSetting("Off Scale", "Off hand scale.", 1.0, 0.3, 2.0, 0.01));
    private final NumberSetting offPitch = this.register(new NumberSetting("Off Pitch", "Off hand pitch.", 0.0, -90.0, 90.0, 1.0));
    private final NumberSetting offYaw = this.register(new NumberSetting("Off Yaw", "Off hand yaw.", 0.0, -90.0, 90.0, 1.0));
    private final NumberSetting offRoll = this.register(new NumberSetting("Off Roll", "Off hand roll.", 0.0, -90.0, 90.0, 1.0));
    private static final float ARM_BASE_X = 0.56f;
    private static final float ARM_BASE_Y = -0.52f;
    private static final float ARM_BASE_Z = -0.72f;
    private static final long CAPTURE_TTL_MS = 250L;
    private static final Matrix4f[] handPose;
    private static final long[] handCapturedAt;
    private static final Matrix4f projection;
    private static long projectionCapturedAt;

    public HandTweaker() {
        super("HandTweaker", "Place the first-person hands by hand.", ModuleCategory.VISUAL);
        instance = this;
    }

    public static HandTweaker getInstance() {
        return instance;
    }

    private static void openEditor() {
        MinecraftClient client = MinecraftClient.getInstance();
        if (client == null || client.player == null || client.world == null) {
            return;
        }
        client.setScreen((Screen)new HandEditorScreen(client.currentScreen));
    }

    public NumberSetting x(boolean main) {
        return main ? this.mainX : this.offX;
    }

    public NumberSetting y(boolean main) {
        return main ? this.mainY : this.offY;
    }

    public NumberSetting z(boolean main) {
        return main ? this.mainZ : this.offZ;
    }

    public NumberSetting scale(boolean main) {
        return main ? this.mainScale : this.offScale;
    }

    public NumberSetting pitch(boolean main) {
        return main ? this.mainPitch : this.offPitch;
    }

    public NumberSetting yaw(boolean main) {
        return main ? this.mainYaw : this.offYaw;
    }

    public NumberSetting roll(boolean main) {
        return main ? this.mainRoll : this.offRoll;
    }

    public NumberSetting[] all(boolean main) {
        return new NumberSetting[]{this.x(main), this.y(main), this.z(main), this.scale(main), this.pitch(main), this.yaw(main), this.roll(main)};
    }

    public void reset(boolean main) {
        for (NumberSetting setting : this.all(main)) {
            setting.reset();
        }
    }

    public void resetBoth() {
        this.reset(true);
        this.reset(false);
    }

    public static void captureProjection(Matrix4f matrix) {
        if (matrix == null) {
            return;
        }
        projection.set((Matrix4fc)matrix);
        projectionCapturedAt = System.currentTimeMillis();
    }

    private static void captureHand(boolean main, Matrix4f pose) {
        int index = main ? 0 : 1;
        handPose[index].set((Matrix4fc)pose);
        HandTweaker.handCapturedAt[index] = System.currentTimeMillis();
    }

    public float[] projectHand(boolean main, float screenWidth, float screenHeight) {
        float baseZ;
        float baseY;
        int index = main ? 0 : 1;
        long now = System.currentTimeMillis();
        if (now - handCapturedAt[index] > 250L || now - projectionCapturedAt > 250L) {
            return null;
        }
        float baseX = (float)((Double)this.x(main).getValue()).doubleValue() + (main ? 0.56f : -0.56f);
        float[] anchor = HandTweaker.project(index, baseX, baseY = (float)((Double)this.y(main).getValue()).doubleValue() + -0.52f, baseZ = (float)((Double)this.z(main).getValue()).doubleValue() + -0.72f, screenWidth, screenHeight);
        if (anchor == null) {
            return null;
        }
        float[] alongX = HandTweaker.project(index, baseX + 1.0f, baseY, baseZ, screenWidth, screenHeight);
        float[] alongY = HandTweaker.project(index, baseX, baseY + 1.0f, baseZ, screenWidth, screenHeight);
        if (alongX == null || alongY == null) {
            return null;
        }
        float perX = alongX[0] - anchor[0];
        float perY = alongY[1] - anchor[1];
        if (Math.abs(perX) < 0.001f || Math.abs(perY) < 0.001f) {
            return null;
        }
        return new float[]{anchor[0], anchor[1], perX, perY};
    }

    private static float[] project(int index, float x, float y, float z, float screenWidth, float screenHeight) {
        Vector4f point = new Vector4f(x, y, z, 1.0f);
        handPose[index].transform(point);
        projection.transform(point);
        if (point.w <= 1.0E-4f) {
            return null;
        }
        float ndcX = point.x / point.w;
        float ndcY = point.y / point.w;
        return new float[]{(ndcX * 0.5f + 0.5f) * screenWidth, (1.0f - (ndcY * 0.5f + 0.5f)) * screenHeight};
    }

    @SubscribeEvent
    private void onHandOffset(HandOffsetEvent event) {
        float scaleValue;
        boolean main;
        boolean bl = main = event.getHand() == Hand.MAIN_HAND;
        if (main && ((Boolean)this.skipCrossbow.getValue()).booleanValue() && event.getStack().getItem() instanceof CrossbowItem) {
            return;
        }
        MatrixStack matrices = event.getMatrices();
        HandTweaker.captureHand(main, matrices.peek().getPositionMatrix());
        matrices.translate(((Double)this.x(main).getValue()).doubleValue(), ((Double)this.y(main).getValue()).doubleValue(), ((Double)this.z(main).getValue()).doubleValue());
        float pitchValue = this.pitch(main).getFloat();
        float yawValue = this.yaw(main).getFloat();
        float rollValue = this.roll(main).getFloat();
        if (pitchValue != 0.0f) {
            matrices.multiply((Quaternionfc)RotationAxis.POSITIVE_X.rotationDegrees(pitchValue));
        }
        if (yawValue != 0.0f) {
            matrices.multiply((Quaternionfc)RotationAxis.POSITIVE_Y.rotationDegrees(yawValue));
        }
        if (rollValue != 0.0f) {
            matrices.multiply((Quaternionfc)RotationAxis.POSITIVE_Z.rotationDegrees(rollValue));
        }
        if ((scaleValue = this.scale(main).getFloat()) != 1.0f) {
            event.setScale(scaleValue);
        }
    }

    static {
        handPose = new Matrix4f[]{new Matrix4f(), new Matrix4f()};
        handCapturedAt = new long[2];
        projection = new Matrix4f();
    }
}

