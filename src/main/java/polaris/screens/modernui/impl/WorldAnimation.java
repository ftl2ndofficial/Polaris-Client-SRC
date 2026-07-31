package polaris.screens.modernui.impl;

import com.mojang.blaze3d.buffers.GpuBufferSlice;
import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.gui.render.GuiRenderer;
import net.minecraft.client.render.RawProjectionMatrix;
import net.minecraft.util.math.Vec3d;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.render.Camera;
import org.joml.Matrix4f;
import org.joml.Matrix4fc;
import polaris.utils.render.Render3D;
import polaris.utils.render.ui.Render2D;

public final class WorldAnimation {
    private static final double DISTANCE = 7.5;
    private static final float NEAR_PLANE = 0.05f;
    private static final float CLOSE_STEP = 0.08f;
    private static final float WORLD_SCALE = 0.016f;
    private static final float GUI_RENDERER_Z_OFFSET = 11000.0f;
    private static State state;
    private static RawProjectionMatrix projectionBuffer;
    private static boolean renderingDetached;
    private static GpuBufferSlice projectionOverride;

    private WorldAnimation() {
    }

    public static void start(DetachedPanel screen, float previousValue, float value) {
        MinecraftClient client = MinecraftClient.getInstance();
        if (client == null || client.world == null || client.player == null || screen == null) {
            WorldAnimation.stop();
            return;
        }
        Camera camera = client.gameRenderer.getCamera();
        float yaw = camera.getYaw();
        float pitch = camera.getPitch();
        Vec3d look = WorldAnimation.lookVector(yaw, pitch);
        double offsetDistance = 7.5 * (double)client.getWindow().getFramebufferHeight() / 1080.0;
        Vec3d anchor = camera.getCameraPos().add(look.x * offsetDistance, look.y * offsetDistance, look.z * offsetDistance);
        float fixedWidth = Render2D.getFixedScaledWidth();
        float fixedHeight = Render2D.getFixedScaledHeight();
        state = new State(screen, anchor, yaw, pitch, WorldAnimation.resolveWorldScale(anchor, yaw, pitch, fixedWidth, fixedHeight), WorldAnimation.clamp01(previousValue), WorldAnimation.clamp01(value), true);
    }

    public static void stop() {
        state = null;
        renderingDetached = false;
        projectionOverride = null;
    }

    public static boolean isActive() {
        return state != null;
    }

    public static boolean isRenderingDetached() {
        return renderingDetached;
    }

    public static void tick() {
        State current = state;
        if (current == null) {
            return;
        }
        current.previousValue = current.value;
        if (current.skipNextTick) {
            current.skipNextTick = false;
            return;
        }
        current.value = Math.max(0.0f, current.value - 0.08f);
        if (current.value == 0.0f && current.previousValue == 0.0f) {
            WorldAnimation.stop();
        }
    }

    public static GpuBufferSlice projectionOverride() {
        return projectionOverride;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public static void render(GuiRenderer renderer, DrawContext graphics, GpuBufferSlice fogBuffer, float partialTicks) {
        State current = state;
        if (current == null || renderer == null) {
            return;
        }
        MinecraftClient client = MinecraftClient.getInstance();
        if (client == null || client.world == null || client.player == null || client.options.hudHidden) {
            WorldAnimation.stop();
            return;
        }
        if (client.currentScreen != null) {
            WorldAnimation.stop();
            return;
        }
        float fixedWidth = Render2D.getFixedScaledWidth();
        float fixedHeight = Render2D.getFixedScaledHeight();
        float progress = WorldAnimation.interpolate(current.previousValue, current.value, partialTicks);
        Matrix4f projection = WorldAnimation.createDetachedProjection(current, progress, fixedWidth, fixedHeight);
        if (projection == null) {
            return;
        }
        MatrixProjector projector = new MatrixProjector(projection, fixedWidth, fixedHeight);
        if (!WorldAnimation.isPanelVisible(projector, fixedWidth, fixedHeight)) {
            return;
        }
        current.screen.renderDetachedBackground(graphics, progress, fixedWidth, fixedHeight);
        renderer.render(fogBuffer);
        renderingDetached = true;
        projectionOverride = WorldAnimation.projectionBuffer(new Matrix4f((Matrix4fc)projection).translate(0.0f, 0.0f, 11000.0f));
        RenderSystem.backupProjectionMatrix();
        try {
            Render2D.withProjection(projection, projector, () -> current.screen.renderDetached(graphics, partialTicks));
            renderer.render(fogBuffer);
        }
        finally {
            RenderSystem.restoreProjectionMatrix();
            projectionOverride = null;
            renderingDetached = false;
        }
    }

    private static GpuBufferSlice projectionBuffer(Matrix4f projection) {
        if (projectionBuffer == null) {
            projectionBuffer = new RawProjectionMatrix("cataclysm_modern_ui_world");
        }
        return projectionBuffer.set(projection);
    }

    private static Matrix4f createDetachedProjection(State state, float progress, float fixedWidth, float fixedHeight) {
        float animationScale = WorldAnimation.scale(progress);
        if (animationScale <= 0.001f) {
            return null;
        }
        Vec3d cameraPos = Render3D.lastCameraPos;
        float centerX = fixedWidth * 0.5f;
        float centerY = fixedHeight * 0.5f;
        float relativeX = (float)(state.anchor.x - cameraPos.x);
        float relativeY = (float)(state.anchor.y - cameraPos.y);
        float relativeZ = (float)(state.anchor.z - cameraPos.z);
        Matrix4f model = new Matrix4f().translate(relativeX, relativeY, relativeZ).rotateY((float)Math.toRadians(-state.yaw + 180.0f)).rotateX((float)Math.toRadians(-state.pitch + 180.0f)).scale(state.worldScale, state.worldScale, state.worldScale).scale(animationScale, animationScale, 1.0f).translate(-centerX, -centerY, 0.0f);
        return new Matrix4f((Matrix4fc)Render3D.lastProjMat).mul((Matrix4fc)Render3D.lastModMat).mul((Matrix4fc)model);
    }

    private static float resolveWorldScale(Vec3d anchor, float yaw, float pitch, float fixedWidth, float fixedHeight) {
        float centerX = fixedWidth * 0.5f;
        float centerY = fixedHeight * 0.5f;
        Vec3d cameraPos = Render3D.lastCameraPos;
        float relativeX = (float)(anchor.x - cameraPos.x);
        float relativeY = (float)(anchor.y - cameraPos.y);
        float relativeZ = (float)(anchor.z - cameraPos.z);
        Matrix4f unitProjection = new Matrix4f((Matrix4fc)Render3D.lastProjMat).mul((Matrix4fc)Render3D.lastModMat).mul((Matrix4fc)new Matrix4f().translate(relativeX, relativeY, relativeZ).rotateY((float)Math.toRadians(-yaw + 180.0f)).rotateX((float)Math.toRadians(-pitch + 180.0f)).translate(-centerX, -centerY, 0.0f));
        MatrixProjector projector = new MatrixProjector(unitProjection, fixedWidth, fixedHeight);
        Render2D.ProjectedPoint left = projector.project(0.0f, centerY);
        Render2D.ProjectedPoint right = projector.project(fixedWidth, centerY);
        Render2D.ProjectedPoint top = projector.project(centerX, 0.0f);
        Render2D.ProjectedPoint bottom = projector.project(centerX, fixedHeight);
        float widthScale = Float.NaN;
        if (left != null && right != null) {
            widthScale = fixedWidth / Math.max(1.0E-4f, Math.abs(right.x() - left.x()));
        }
        float heightScale = Float.NaN;
        if (top != null && bottom != null) {
            heightScale = fixedHeight / Math.max(1.0E-4f, Math.abs(bottom.y() - top.y()));
        }
        float scaleSum = 0.0f;
        int scaleCount = 0;
        if (Float.isFinite(widthScale) && widthScale > 0.0f) {
            scaleSum += widthScale;
            ++scaleCount;
        }
        if (Float.isFinite(heightScale) && heightScale > 0.0f) {
            scaleSum += heightScale;
            ++scaleCount;
        }
        return scaleCount == 0 ? 0.016f : scaleSum / (float)scaleCount;
    }

    private static boolean isPanelVisible(MatrixProjector projector, float fixedWidth, float fixedHeight) {
        return projector.project(0.0f, 0.0f) != null || projector.project(fixedWidth, 0.0f) != null || projector.project(fixedWidth, fixedHeight) != null || projector.project(0.0f, fixedHeight) != null;
    }

    private static Vec3d lookVector(float yaw, float pitch) {
        double yawRadians = Math.toRadians(yaw);
        double pitchRadians = Math.toRadians(pitch);
        double pitchCos = Math.cos(pitchRadians);
        return new Vec3d(-Math.sin(yawRadians) * pitchCos, -Math.sin(pitchRadians), Math.cos(yawRadians) * pitchCos);
    }

    private static float scale(float progress) {
        return Math.max(0.001f, WorldAnimation.easeOutBack(WorldAnimation.clamp01(progress)));
    }

    private static float interpolate(float previous, float current, float partialTicks) {
        float clampedPartial = WorldAnimation.clamp01(partialTicks);
        return previous + (current - previous) * clampedPartial;
    }

    private static float clamp01(float value) {
        return Math.max(0.0f, Math.min(1.0f, value));
    }

    private static float easeOutBack(float value) {
        float overshoot = 1.70158f;
        float shifted = value - 1.0f;
        return 1.0f + (overshoot + 1.0f) * shifted * shifted * shifted + overshoot * shifted * shifted;
    }

    private static final class State {
        private final DetachedPanel screen;
        private final Vec3d anchor;
        private final float yaw;
        private final float pitch;
        private final float worldScale;
        private float previousValue;
        private float value;
        private boolean skipNextTick;

        private State(DetachedPanel screen, Vec3d anchor, float yaw, float pitch, float worldScale, float previousValue, float value, boolean skipNextTick) {
            this.screen = screen;
            this.anchor = anchor;
            this.yaw = yaw;
            this.pitch = pitch;
            this.worldScale = worldScale;
            this.previousValue = previousValue;
            this.value = value;
            this.skipNextTick = skipNextTick;
        }
    }

    public static interface DetachedPanel {
        public void renderDetachedBackground(DrawContext var1, float var2, float var3, float var4);

        public void renderDetached(DrawContext var1, float var2);
    }

    private static final class MatrixProjector
    implements Render2D.PointProjector {
        private final Matrix4f matrix;
        private final float fixedWidth;
        private final float fixedHeight;

        private MatrixProjector(Matrix4f matrix, float fixedWidth, float fixedHeight) {
            this.matrix = matrix;
            this.fixedWidth = fixedWidth;
            this.fixedHeight = fixedHeight;
        }

        @Override
        public Render2D.ProjectedPoint project(float x, float y) {
            float clipX = this.matrix.m00() * x + this.matrix.m10() * y + this.matrix.m30();
            float clipY = this.matrix.m01() * x + this.matrix.m11() * y + this.matrix.m31();
            float clipW = this.matrix.m03() * x + this.matrix.m13() * y + this.matrix.m33();
            if (clipW <= 0.05f) {
                return null;
            }
            float inverseW = 1.0f / clipW;
            float ndcX = clipX * inverseW;
            float ndcY = clipY * inverseW;
            return new Render2D.ProjectedPoint((ndcX * 0.5f + 0.5f) * this.fixedWidth, (1.0f - (ndcY * 0.5f + 0.5f)) * this.fixedHeight);
        }
    }
}

