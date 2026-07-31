package polaris.api.module.impl.visual.esp;

import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import net.minecraft.client.MinecraftClient;
import net.minecraft.util.math.MathHelper;
import net.minecraft.client.render.Camera;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.math.RotationAxis;
import org.joml.Matrix3f;
import org.joml.Matrix4f;
import org.joml.Matrix4fc;
import org.joml.Quaternionfc;
import org.joml.Vector3f;
import org.joml.Vector4f;
import polaris.utils.render.Render3D;

public final class EspGeometry {
    private static final double NEAR_PLANE = 0.05;
    private static final double MAX_SAFE_COORD = 3.0E7;
    private static final int[][] AABB_EDGES = new int[][]{{0, 1}, {0, 2}, {0, 4}, {1, 3}, {1, 5}, {2, 3}, {2, 6}, {3, 7}, {4, 5}, {4, 6}, {5, 7}, {6, 7}};

    private EspGeometry() {
    }

    public static ProjectionContext createProjectionContext(MinecraftClient mc, float tickDelta) {
        if (mc.gameRenderer == null || mc.getWindow() == null) {
            return null;
        }
        Camera camera = mc.gameRenderer.getCamera();
        if (camera == null || !camera.isReady()) {
            return null;
        }
        Vec3d cameraPos = EspGeometry.isFinite(Render3D.lastCameraPos) ? Render3D.lastCameraPos : camera.getCameraPos();
        float resolvedTickDelta = Float.isFinite(tickDelta) ? tickDelta : Render3D.lastTickDelta;
        MatrixStack stack = new MatrixStack();
        stack.multiply((Quaternionfc)RotationAxis.POSITIVE_X.rotationDegrees(camera.getPitch()));
        stack.multiply((Quaternionfc)RotationAxis.POSITIVE_Y.rotationDegrees(camera.getYaw() + 180.0f));
        return new ProjectionContext(cameraPos, new Matrix4f((Matrix4fc)Render3D.lastProjMat), new Matrix3f((Matrix4fc)stack.peek().getPositionMatrix()), mc.getWindow().getScaledWidth(), mc.getWindow().getScaledHeight(), resolvedTickDelta, EspGeometry.createCorners(), new Vector3f(), new Vector3f(), new Vector4f(), new double[4]);
    }

    public static Box interpolatedBox(Entity entity, float tickDelta) {
        Vec3d pos = entity.getLerpedPos(tickDelta);
        return entity.getDimensions(entity.getPose()).getBoxAt(pos.x, pos.y, pos.z);
    }

    public static ScreenBox projectEntityBox(Entity entity, ProjectionContext context) {
        Box box = EspGeometry.interpolatedBox(entity, context.tickDelta()).expand(0.025, 0.0, 0.025);
        box = new Box(box.minX, box.minY, box.minZ, box.maxX, box.maxY + 0.05, box.maxZ);
        return EspGeometry.projectBox(box, context);
    }

    public static ScreenBox projectBox(Box box, ProjectionContext context) {
        if (box == null || context == null) {
            return null;
        }
        EspGeometry.fillViewSpaceCorners(box, context);
        double[] bounds = context.bounds();
        bounds[0] = Double.POSITIVE_INFINITY;
        bounds[1] = Double.POSITIVE_INFINITY;
        bounds[2] = Double.NEGATIVE_INFINITY;
        bounds[3] = Double.NEGATIVE_INFINITY;
        int projected = 0;
        for (Vector3f corner : context.corners()) {
            projected += EspGeometry.accumulateProjectedBounds(bounds, corner, context);
        }
        for (int[] edge : AABB_EDGES) {
            projected += EspGeometry.accumulateClippedEdgeBounds(bounds, context.corners()[edge[0]], context.corners()[edge[1]], context);
        }
        if (projected <= 0) {
            return null;
        }
        double d = bounds[0];
        double minY = bounds[1];
        double maxX = bounds[2];
        double maxY = bounds[3];
        if (!(Double.isFinite(d) && Double.isFinite(minY) && Double.isFinite(maxX) && Double.isFinite(maxY))) {
            return null;
        }
        if (maxX <= d || maxY <= minY || maxX - d < 1.0 || maxY - minY < 1.0) {
            return null;
        }
        return new ScreenBox(d, minY, maxX, maxY);
    }

    public static ScreenAnchor resolveTopAnchor(Entity entity, ProjectionContext context, ScreenBox fallbackBox) {
        Vec3d interpolated = entity.getLerpedPos(context.tickDelta());
        double height = entity.getDimensions(entity.getPose()).comp_2186();
        double topOffset = entity instanceof PlayerEntity ? 0.38 : 0.06;
        return EspGeometry.resolveTopAnchor(interpolated, height, topOffset, context, fallbackBox);
    }

    public static ScreenAnchor resolveTopAnchor(Vec3d interpolated, double height, double topOffset, ProjectionContext context, ScreenBox fallbackBox) {
        if (!EspGeometry.isFinite(interpolated)) {
            return fallbackBox != null ? new ScreenAnchor(fallbackBox.centerX(), fallbackBox.minY()) : null;
        }
        ScreenPoint projected = EspGeometry.worldSpaceToScreenSpace(interpolated.x, interpolated.y + height + topOffset, interpolated.z, context);
        if (EspGeometry.isUsableAnchorPoint(projected, context)) {
            double marginX = (double)context.screenWidth() * 0.45;
            double marginY = (double)context.screenHeight() * 0.45;
            return new ScreenAnchor(MathHelper.clamp((double)projected.x(), (double)(-marginX), (double)((double)context.screenWidth() + marginX)), MathHelper.clamp((double)projected.y(), (double)(-marginY), (double)((double)context.screenHeight() + marginY)));
        }
        return fallbackBox != null ? new ScreenAnchor(fallbackBox.centerX(), fallbackBox.minY()) : null;
    }

    public static boolean isOnScreen(ScreenBox box, ProjectionContext context) {
        double marginX = (double)context.screenWidth() * 0.35;
        double marginY = (double)context.screenHeight() * 0.35;
        return box.maxX() >= -marginX && box.minX() <= (double)context.screenWidth() + marginX && box.maxY() >= -marginY && box.minY() <= (double)context.screenHeight() + marginY;
    }

    public static boolean isFinite(Vec3d pos) {
        return pos != null && Double.isFinite(pos.x) && Double.isFinite(pos.y) && Double.isFinite(pos.z) && Math.abs(pos.x) < 3.0E7 && Math.abs(pos.y) < 3.0E7 && Math.abs(pos.z) < 3.0E7;
    }

    public static ScreenPoint projectWorldToScreenSpace(Vec3d worldPos, ProjectionContext context) {
        if (!EspGeometry.isFinite(worldPos)) {
            return null;
        }
        return EspGeometry.projectWorldToScreenSpace(worldPos.x, worldPos.y, worldPos.z, context);
    }

    public static ScreenPoint projectWorldToScreenSpace(double worldX, double worldY, double worldZ, ProjectionContext context) {
        if (context == null) {
            return null;
        }
        return EspGeometry.worldSpaceToScreenSpace(worldX, worldY, worldZ, context);
    }

    private static ScreenPoint worldSpaceToScreenSpace(double worldX, double worldY, double worldZ, ProjectionContext context) {
        Vector3f view = EspGeometry.toCameraViewSpace(worldX, worldY, worldZ, context, context.pointScratch());
        if (!EspGeometry.isVisibleViewPoint(view)) {
            return null;
        }
        Vector4f clip = context.projection().transform(context.clipScratch4().set(view.x, view.y, view.z, 1.0f));
        if (clip.w <= 1.0E-6f) {
            return null;
        }
        float invW = 1.0f / clip.w;
        float ndcX = clip.x * invW;
        float ndcY = clip.y * invW;
        float ndcZ = clip.z * invW;
        if (!(Float.isFinite(ndcX) && Float.isFinite(ndcY) && Float.isFinite(ndcZ))) {
            return null;
        }
        double screenX = ((double)ndcX * 0.5 + 0.5) * (double)context.screenWidth();
        double screenY = (1.0 - ((double)ndcY * 0.5 + 0.5)) * (double)context.screenHeight();
        double screenZ = (double)ndcZ * 0.5 + 0.5;
        if (!(Double.isFinite(screenX) && Double.isFinite(screenY) && Double.isFinite(screenZ))) {
            return null;
        }
        return new ScreenPoint(screenX, screenY, screenZ);
    }

    private static boolean isUsableAnchorPoint(ScreenPoint point, ProjectionContext context) {
        if (point == null || point.z() < 0.0 || point.z() > 1.0) {
            return false;
        }
        double marginX = (double)context.screenWidth() * 0.5;
        double marginY = (double)context.screenHeight() * 0.5;
        return point.x() >= -marginX && point.x() <= (double)context.screenWidth() + marginX && point.y() >= -marginY && point.y() <= (double)context.screenHeight() + marginY;
    }

    private static void fillViewSpaceCorners(Box box, ProjectionContext context) {
        EspGeometry.toCameraViewSpace(box.minX, box.minY, box.minZ, context, context.corners()[0]);
        EspGeometry.toCameraViewSpace(box.maxX, box.minY, box.minZ, context, context.corners()[1]);
        EspGeometry.toCameraViewSpace(box.minX, box.maxY, box.minZ, context, context.corners()[2]);
        EspGeometry.toCameraViewSpace(box.maxX, box.maxY, box.minZ, context, context.corners()[3]);
        EspGeometry.toCameraViewSpace(box.minX, box.minY, box.maxZ, context, context.corners()[4]);
        EspGeometry.toCameraViewSpace(box.maxX, box.minY, box.maxZ, context, context.corners()[5]);
        EspGeometry.toCameraViewSpace(box.minX, box.maxY, box.maxZ, context, context.corners()[6]);
        EspGeometry.toCameraViewSpace(box.maxX, box.maxY, box.maxZ, context, context.corners()[7]);
    }

    private static Vector3f toCameraViewSpace(double worldX, double worldY, double worldZ, ProjectionContext context, Vector3f dest) {
        dest.set((float)(worldX - context.cameraPos().x), (float)(worldY - context.cameraPos().y), (float)(worldZ - context.cameraPos().z));
        context.viewRotation().transform(dest);
        return dest;
    }

    private static int accumulateProjectedBounds(double[] bounds, Vector3f viewPos, ProjectionContext context) {
        if (!EspGeometry.isVisibleViewPoint(viewPos)) {
            return 0;
        }
        return EspGeometry.projectViewPointToBounds(viewPos.x, viewPos.y, viewPos.z, context, bounds) ? 1 : 0;
    }

    private static int accumulateClippedEdgeBounds(double[] bounds, Vector3f start, Vector3f end, ProjectionContext context) {
        boolean endVisible;
        boolean startVisible = EspGeometry.isVisibleViewPoint(start);
        if (startVisible == (endVisible = EspGeometry.isVisibleViewPoint(end))) {
            return 0;
        }
        Vector3f clippedPoint = EspGeometry.clipEdgeToNearPlane(start, end, context.clipScratch());
        if (clippedPoint == null) {
            return 0;
        }
        return EspGeometry.projectViewPointToBounds(clippedPoint.x, clippedPoint.y, clippedPoint.z, context, bounds) ? 1 : 0;
    }

    private static Vector3f clipEdgeToNearPlane(Vector3f start, Vector3f end, Vector3f dest) {
        float deltaZ = end.z - start.z;
        if (Math.abs(deltaZ) <= 1.0E-6f) {
            return null;
        }
        float planeZ = -0.05f;
        float t = (planeZ - start.z) / deltaZ;
        if (!Float.isFinite(t) || t < 0.0f || t > 1.0f) {
            return null;
        }
        return dest.set(MathHelper.lerp((float)t, (float)start.x, (float)end.x), MathHelper.lerp((float)t, (float)start.y, (float)end.y), planeZ - 0.001f);
    }

    private static boolean projectViewPointToBounds(float viewX, float viewY, float viewZ, ProjectionContext context, double[] bounds) {
        Vector4f clip = context.projection().transform(context.clipScratch4().set(viewX, viewY, viewZ, 1.0f));
        if (clip.w <= 1.0E-6f) {
            return false;
        }
        float invW = 1.0f / clip.w;
        float ndcX = clip.x * invW;
        float ndcY = clip.y * invW;
        float ndcZ = clip.z * invW;
        if (!(Float.isFinite(ndcX) && Float.isFinite(ndcY) && Float.isFinite(ndcZ))) {
            return false;
        }
        if (ndcZ < -1.0f || ndcZ > 1.0f) {
            return false;
        }
        double screenX = ((double)ndcX * 0.5 + 0.5) * (double)context.screenWidth();
        double screenY = (1.0 - ((double)ndcY * 0.5 + 0.5)) * (double)context.screenHeight();
        if (!Double.isFinite(screenX) || !Double.isFinite(screenY)) {
            return false;
        }
        EspGeometry.expandBounds(bounds, screenX, screenY, context.screenWidth(), context.screenHeight());
        return true;
    }

    private static void expandBounds(double[] bounds, double x, double y, float screenWidth, float screenHeight) {
        double clampedX = MathHelper.clamp((double)x, (double)(-screenWidth), (double)((double)screenWidth * 2.0));
        double clampedY = MathHelper.clamp((double)y, (double)(-screenHeight), (double)((double)screenHeight * 2.0));
        bounds[0] = Math.min(bounds[0], clampedX);
        bounds[1] = Math.min(bounds[1], clampedY);
        bounds[2] = Math.max(bounds[2], clampedX);
        bounds[3] = Math.max(bounds[3], clampedY);
    }

    private static boolean isVisibleViewPoint(Vector3f viewPos) {
        return viewPos != null && Float.isFinite(viewPos.x) && Float.isFinite(viewPos.y) && Float.isFinite(viewPos.z) && (double)(-viewPos.z) > 0.05;
    }

    private static Vector3f[] createCorners() {
        Vector3f[] result = new Vector3f[8];
        for (int i = 0; i < result.length; ++i) {
            result[i] = new Vector3f();
        }
        return result;
    }

    public record ProjectionContext(Vec3d cameraPos, Matrix4f projection, Matrix3f viewRotation, float screenWidth, float screenHeight, float tickDelta, Vector3f[] corners, Vector3f pointScratch, Vector3f clipScratch, Vector4f clipScratch4, double[] bounds) {
    }

    public record ScreenBox(double minX, double minY, double maxX, double maxY) {
        public double width() {
            return this.maxX - this.minX;
        }

        public double height() {
            return this.maxY - this.minY;
        }

        public double centerX() {
            return (this.minX + this.maxX) * 0.5;
        }
    }

    public record ScreenAnchor(double x, double y) {
    }

    public record ScreenPoint(double x, double y, double z) {
    }
}

