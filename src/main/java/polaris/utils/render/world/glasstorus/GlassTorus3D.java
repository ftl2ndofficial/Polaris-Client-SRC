package polaris.utils.render.world.glasstorus;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.GpuTexture;
import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.blaze3d.textures.TextureFormat;
import com.mojang.blaze3d.vertex.VertexFormat;
import com.mojang.blaze3d.vertex.VertexFormatElement;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.util.OptionalDouble;
import java.util.OptionalInt;
import net.minecraft.client.gl.UniformType;
import net.minecraft.util.math.Vec3d;
import net.minecraft.client.gl.Framebuffer;
import net.minecraft.util.Identifier;
import net.minecraft.client.MinecraftClient;
import org.joml.Matrix4f;
import org.joml.Matrix4fc;
import org.joml.Vector3f;
import org.lwjgl.system.MemoryUtil;
import polaris.utils.render.RenderSampler;

public final class GlassTorus3D {
    private static final MinecraftClient MC = MinecraftClient.getInstance();
    private static final int UNIFORM_SIZE = 112;
    private static final int MAX_VERTICES = 48000;
    private static final int VERTEX_SIZE = 16;
    private static final int SEGMENTS = 20;
    private static final float[] worldX = new float[48000];
    private static final float[] worldY = new float[48000];
    private static final float[] worldZ = new float[48000];
    private static final int[] colors = new int[48000];
    private static int vertexCount;
    private static RenderPipeline pipeline;
    private static GpuBuffer uniformBuffer;
    private static GpuBuffer vertexBuffer;
    private static GpuTexture sceneCopy;
    private static GpuTextureView sceneCopyView;
    private static int copyW;
    private static int copyH;
    private static boolean disabled;
    private static int errorCount;
    private static boolean initedOnce;
    private static final Matrix4f projection;
    private static final Matrix4f view;
    private static final Matrix4f mvp;
    private static final Matrix4f model;
    private static final Vector3f tmp;
    private static float lastNoise;
    private static float lastReflect;
    private static float lastBlur;

    private GlassTorus3D() {
    }

    public static void setMatrices(Matrix4f proj, Matrix4f viewMat) {
        if (proj != null) {
            projection.set((Matrix4fc)proj);
        }
        if (viewMat != null) {
            view.set((Matrix4fc)viewMat);
        }
    }

    public static void begin() {
        if (disabled) {
            return;
        }
        if (pipeline == null) {
            GlassTorus3D.init();
        }
        vertexCount = 0;
    }

    public static void renderRockstar(Vec3d worldPos, float yawDeg, float pitchDeg, float outerRadius, float innerRadius, float noise, float reflect, float blur) {
        if (disabled || pipeline == null) {
            return;
        }
        if (outerRadius < 0.01f && innerRadius < 0.005f) {
            return;
        }
        if (vertexCount + 2400 >= 48000) {
            return;
        }
        lastNoise = noise;
        lastReflect = reflect;
        lastBlur = Math.max(0.0f, blur);
        Vec3d cam = GlassTorus3D.MC.gameRenderer.getCamera().getCameraPos();
        model.identity().translate((float)(worldPos.x - cam.x), (float)(worldPos.y - cam.y), (float)(worldPos.z - cam.z)).rotateY((float)Math.toRadians(-yawDeg)).rotateX((float)Math.toRadians(pitchDeg - 90.0f));
        int white = -1;
        for (int i = 0; i < 20; ++i) {
            double th1 = Math.PI * 2 * (double)i / 20.0;
            double th2 = Math.PI * 2 * (double)(i + 1) / 20.0;
            for (int j = 0; j < 20; ++j) {
                double ph1 = Math.PI * 2 * (double)j / 20.0;
                double ph2 = Math.PI * 2 * (double)(j + 1) / 20.0;
                float x1 = (float)(((double)outerRadius + (double)innerRadius * Math.cos(ph1)) * Math.cos(th1));
                float y1 = (float)((double)innerRadius * Math.sin(ph1));
                float z1 = (float)(((double)outerRadius + (double)innerRadius * Math.cos(ph1)) * Math.sin(th1));
                float x2 = (float)(((double)outerRadius + (double)innerRadius * Math.cos(ph2)) * Math.cos(th1));
                float y2 = (float)((double)innerRadius * Math.sin(ph2));
                float z2 = (float)(((double)outerRadius + (double)innerRadius * Math.cos(ph2)) * Math.sin(th1));
                float x3 = (float)(((double)outerRadius + (double)innerRadius * Math.cos(ph2)) * Math.cos(th2));
                float y3 = (float)((double)innerRadius * Math.sin(ph2));
                float z3 = (float)(((double)outerRadius + (double)innerRadius * Math.cos(ph2)) * Math.sin(th2));
                float x4 = (float)(((double)outerRadius + (double)innerRadius * Math.cos(ph1)) * Math.cos(th2));
                float y4 = (float)((double)innerRadius * Math.sin(ph1));
                float z4 = (float)(((double)outerRadius + (double)innerRadius * Math.cos(ph1)) * Math.sin(th2));
                GlassTorus3D.put(x1, y1, z1, white);
                GlassTorus3D.put(x2, y2, z2, white);
                GlassTorus3D.put(x3, y3, z3, white);
                GlassTorus3D.put(x1, y1, z1, white);
                GlassTorus3D.put(x3, y3, z3, white);
                GlassTorus3D.put(x4, y4, z4, white);
            }
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public static void end() {
        if (disabled || pipeline == null || vertexCount == 0) {
            vertexCount = 0;
            return;
        }
        Framebuffer target = MC.getFramebuffer();
        if (target == null || target.getColorAttachment() == null || target.getColorAttachmentView() == null || target.getDepthAttachmentView() == null) {
            vertexCount = 0;
            return;
        }
        try {
            GlassTorus3D.ensureSceneCopy(target.textureWidth, target.textureHeight);
            CommandEncoder encoder = RenderSystem.getDevice().createCommandEncoder();
            encoder.copyTextureToTexture(target.getColorAttachment(), sceneCopy, 0, 0, 0, 0, 0, target.textureWidth, target.textureHeight);
            ByteBuffer vbo = MemoryUtil.memAlloc((int)(vertexCount * 16));
            ByteBuffer ubo = MemoryUtil.memAlloc((int)112);
            try {
                for (int i = 0; i < vertexCount; ++i) {
                    vbo.putFloat(worldX[i]);
                    vbo.putFloat(worldY[i]);
                    vbo.putFloat(worldZ[i]);
                    vbo.putInt(colors[i]);
                }
                vbo.flip();
                mvp.set((Matrix4fc)projection).mul((Matrix4fc)view);
                GlassTorus3D.putMatrix(ubo, mvp);
                ubo.putFloat(Math.max(0.001f, lastNoise) * 0.01f);
                ubo.putFloat(Math.max(1.0f, lastReflect));
                ubo.putFloat(Math.max(0.0f, lastBlur));
                ubo.putFloat(0.0f);
                ubo.putFloat(1.0f).putFloat(1.0f).putFloat(1.0f).putFloat(0.85f);
                ubo.putFloat(target.textureWidth).putFloat(target.textureHeight).putFloat(0.0f).putFloat(0.0f);
                ubo.flip();
                encoder.writeToBuffer(uniformBuffer.slice(), ubo);
                encoder.writeToBuffer(vertexBuffer.slice(0L, (long)vbo.remaining()), vbo);
                try (RenderPass pass = encoder.createRenderPass(() -> "GlassTorus3D", target.getColorAttachmentView(), OptionalInt.empty(), target.getDepthAttachmentView(), OptionalDouble.empty());){
                    pass.setPipeline(pipeline);
                    pass.setUniform("Uniforms", uniformBuffer);
                    pass.bindTexture("SceneSampler", sceneCopyView, RenderSampler.linear());
                    pass.setVertexBuffer(0, vertexBuffer);
                    pass.draw(0, vertexCount);
                }
                errorCount = 0;
            }
            finally {
                MemoryUtil.memFree((Buffer)vbo);
                MemoryUtil.memFree((Buffer)ubo);
            }
        }
        catch (Throwable t) {
            t.printStackTrace();
            if (++errorCount >= 5) {
                disabled = true;
                GlassTorus3D.closeSceneCopy();
            }
        }
        finally {
            vertexCount = 0;
        }
    }

    private static void put(float x, float y, float z, int color) {
        if (vertexCount >= 48000) {
            return;
        }
        tmp.set(x, y, z);
        model.transformPosition(tmp);
        GlassTorus3D.worldX[GlassTorus3D.vertexCount] = GlassTorus3D.tmp.x;
        GlassTorus3D.worldY[GlassTorus3D.vertexCount] = GlassTorus3D.tmp.y;
        GlassTorus3D.worldZ[GlassTorus3D.vertexCount] = GlassTorus3D.tmp.z;
        GlassTorus3D.colors[GlassTorus3D.vertexCount] = color;
        ++vertexCount;
    }

    private static void init() {
        try {
            VertexFormat format = VertexFormat.builder().add("inPosition", VertexFormatElement.POSITION).add("inColor", VertexFormatElement.COLOR).build();
            pipeline = RenderPipeline.builder((RenderPipeline.Snippet[])new RenderPipeline.Snippet[0]).withLocation(Identifier.of((String)"cataclysm", (String)"pipeline/world/glass_torus")).withVertexShader(Identifier.of((String)"cataclysm", (String)"world/glass_torus/glass_torus")).withFragmentShader(Identifier.of((String)"cataclysm", (String)"world/glass_torus/glass_torus")).withVertexFormat(format, VertexFormat.DrawMode.TRIANGLES).withUniform("Uniforms", UniformType.UNIFORM_BUFFER).withSampler("SceneSampler").withBlend(BlendFunction.TRANSLUCENT).withDepthTestFunction(DepthTestFunction.LEQUAL_DEPTH_TEST).withDepthWrite(false).withCull(false).build();
            if (uniformBuffer == null) {
                uniformBuffer = RenderSystem.getDevice().createBuffer(() -> "GlassTorus Uniforms", 136, 112L);
            }
            if (vertexBuffer == null) {
                vertexBuffer = RenderSystem.getDevice().createBuffer(() -> "GlassTorus Vertices", 40, 768000L);
            }
            initedOnce = true;
        }
        catch (Throwable t) {
            t.printStackTrace();
            pipeline = null;
            disabled = true;
        }
    }

    private static void closeSceneCopy() {
        if (sceneCopyView != null) {
            sceneCopyView.close();
            sceneCopyView = null;
        }
        if (sceneCopy != null) {
            sceneCopy.close();
            sceneCopy = null;
        }
        copyW = -1;
        copyH = -1;
    }

    private static void ensureSceneCopy(int w, int h) {
        if (sceneCopy != null && copyW == w && copyH == h) {
            return;
        }
        GlassTorus3D.closeSceneCopy();
        sceneCopy = RenderSystem.getDevice().createTexture(() -> "GlassTorus SceneCopy", 5, TextureFormat.RGBA8, w, h, 1, 1);
        sceneCopyView = RenderSystem.getDevice().createTextureView(sceneCopy);
        copyW = w;
        copyH = h;
    }

    private static void putMatrix(ByteBuffer b, Matrix4f m) {
        b.putFloat(m.m00()).putFloat(m.m01()).putFloat(m.m02()).putFloat(m.m03());
        b.putFloat(m.m10()).putFloat(m.m11()).putFloat(m.m12()).putFloat(m.m13());
        b.putFloat(m.m20()).putFloat(m.m21()).putFloat(m.m22()).putFloat(m.m23());
        b.putFloat(m.m30()).putFloat(m.m31()).putFloat(m.m32()).putFloat(m.m33());
    }

    static {
        projection = new Matrix4f();
        view = new Matrix4f();
        mvp = new Matrix4f();
        model = new Matrix4f();
        tmp = new Vector3f();
    }
}

