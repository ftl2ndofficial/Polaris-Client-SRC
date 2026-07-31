package polaris.utils.render.post.shaderfog;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.GpuTexture;
import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.blaze3d.textures.TextureFormat;
import com.mojang.blaze3d.vertex.VertexFormat;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.util.OptionalDouble;
import java.util.OptionalInt;
import net.minecraft.client.gl.UniformType;
import net.minecraft.util.math.Vec3d;
import net.minecraft.client.gl.Framebuffer;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.util.Identifier;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.Camera;
import org.lwjgl.system.MemoryUtil;
import polaris.utils.render.RenderSampler;

public final class ShaderFogRenderer {
    private static final Identifier PIPELINE_ID = Identifier.of((String)"cataclysm", (String)"pipeline/post/shaderfog_composite");
    private static final Identifier VS = Identifier.of((String)"cataclysm", (String)"post/shaderfog/fullscreen");
    private static final Identifier FS = Identifier.of((String)"cataclysm", (String)"post/shaderfog/composite");
    private static final int UNIFORM_BYTES = 112;
    private static RenderPipeline pipeline;
    private static GpuBuffer uniformBuffer;
    private static GpuBuffer dummyVertexBuffer;
    private static ByteBuffer dataBuffer;
    private static GpuTexture sceneCopy;
    private static GpuTextureView sceneView;
    private static int lastW;
    private static int lastH;
    private static boolean disabledAfterError;
    private static long lastNanos;
    private static float animTime;
    private static float realTime;

    private ShaderFogRenderer() {
    }

    public static boolean isDisabledAfterError() {
        return disabledAfterError;
    }

    public static void clear() {
        lastNanos = -1L;
        animTime = 0.0f;
        realTime = 0.0f;
    }

    public static void apply(Framebuffer target, int mode, float intensity, float timeSpeed, int firstColor, int secondColor, int purpleColor, float lightningPower, float strikePeriod, float worldFlash) {
        if (disabledAfterError || target == null || target.getColorAttachment() == null) {
            return;
        }
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc == null || mc.player == null || mc.world == null || mc.gameRenderer == null) {
            return;
        }
        if (!ShaderFogRenderer.ensureReady(target.textureWidth, target.textureHeight)) {
            return;
        }
        try {
            ShaderFogRenderer.tickTime(timeSpeed);
            Camera camera = mc.gameRenderer.getCamera();
            float fov = ((Integer)mc.options.getFov().getValue()).floatValue();
            float tanHalf = (float)Math.tan(Math.toRadians(fov) * 0.5);
            float aspect = (float)target.textureWidth / Math.max(1.0f, (float)target.textureHeight);
            float pitch = (float)Math.toRadians(camera.getPitch());
            float yaw = (float)(Math.PI - Math.toRadians(camera.getYaw()));
            Vec3d cam = camera.getCameraPos();
            ShaderFogRenderer.writeUniforms(mode, intensity, pitch, yaw, tanHalf, aspect, cam, firstColor, secondColor, purpleColor, lightningPower, strikePeriod, worldFlash);
            CommandEncoder encoder = RenderSystem.getDevice().createCommandEncoder();
            encoder.writeToBuffer(uniformBuffer.slice(0L, (long)dataBuffer.remaining()), dataBuffer);
            encoder.copyTextureToTexture(target.getColorAttachment(), sceneCopy, 0, 0, 0, 0, 0, target.textureWidth, target.textureHeight);
            try (RenderPass pass = encoder.createRenderPass(() -> "cataclysm:shaderfog", target.getColorAttachmentView(), OptionalInt.empty(), null, OptionalDouble.empty());){
                pass.setPipeline(pipeline);
                pass.bindTexture("InSampler", sceneView, RenderSampler.linear());
                pass.bindTexture("DepthSampler", target.getDepthAttachmentView(), RenderSampler.nearest());
                pass.setUniform("ShaderFogData", uniformBuffer.slice());
                pass.setVertexBuffer(0, dummyVertexBuffer);
                pass.draw(0, 6);
            }
        }
        catch (Throwable t) {
            disabledAfterError = true;
            t.printStackTrace();
        }
    }

    private static void tickTime(float speed) {
        long now = System.nanoTime();
        if (lastNanos < 0L) {
            lastNanos = now;
            return;
        }
        float dt = Math.min((float)(now - lastNanos) / 1.0E9f, 0.1f);
        lastNanos = now;
        animTime = (animTime + dt * Math.max(0.0f, speed)) % 10000.0f;
        realTime = (realTime + dt) % 10000.0f;
    }

    private static void writeUniforms(int mode, float intensity, float pitch, float yaw, float tanHalf, float aspect, Vec3d cam, int first, int second, int purple, float lightningPower, float strikePeriod, float worldFlash) {
        dataBuffer.clear();
        ShaderFogRenderer.putColor(first);
        ShaderFogRenderer.putColor(second);
        ShaderFogRenderer.putColor(purple);
        dataBuffer.putFloat((float)cam.x);
        dataBuffer.putFloat((float)cam.y);
        dataBuffer.putFloat((float)cam.z);
        dataBuffer.putFloat(0.0f);
        dataBuffer.putFloat(intensity);
        dataBuffer.putFloat(animTime);
        dataBuffer.putFloat(pitch);
        dataBuffer.putFloat(yaw);
        dataBuffer.putFloat(tanHalf);
        dataBuffer.putFloat(aspect);
        dataBuffer.putFloat(mode);
        dataBuffer.putFloat(0.0f);
        dataBuffer.putFloat(Math.max(0.0f, worldFlash));
        dataBuffer.putFloat(Math.max(0.5f, strikePeriod));
        dataBuffer.putFloat(Math.max(0.0f, lightningPower));
        dataBuffer.putFloat(realTime);
        dataBuffer.flip();
    }

    private static void putColor(int argb) {
        dataBuffer.putFloat((float)(argb >> 16 & 0xFF) / 255.0f);
        dataBuffer.putFloat((float)(argb >> 8 & 0xFF) / 255.0f);
        dataBuffer.putFloat((float)(argb & 0xFF) / 255.0f);
        dataBuffer.putFloat((float)(argb >> 24 & 0xFF) / 255.0f);
    }

    private static boolean ensureReady(int w, int h) {
        if (pipeline == null || uniformBuffer == null || dummyVertexBuffer == null || dataBuffer == null) {
            ShaderFogRenderer.init();
        }
        ShaderFogRenderer.ensureTextures(w, h);
        return pipeline != null && uniformBuffer != null && dummyVertexBuffer != null && dataBuffer != null && sceneCopy != null && sceneView != null;
    }

    private static void init() {
        try {
            pipeline = RenderPipeline.builder((RenderPipeline.Snippet[])new RenderPipeline.Snippet[0]).withLocation(PIPELINE_ID).withVertexShader(VS).withFragmentShader(FS).withVertexFormat(VertexFormats.EMPTY, VertexFormat.DrawMode.TRIANGLES).withUniform("ShaderFogData", UniformType.UNIFORM_BUFFER).withSampler("InSampler").withSampler("DepthSampler").withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST).withDepthWrite(false).withCull(false).build();
            dataBuffer = MemoryUtil.memAlloc((int)112);
            uniformBuffer = RenderSystem.getDevice().createBuffer(() -> "cataclysm:shaderfog_uniform", 136, 112L);
            ByteBuffer dummyData = MemoryUtil.memAlloc((int)4);
            dummyData.putInt(0);
            dummyData.flip();
            dummyVertexBuffer = RenderSystem.getDevice().createBuffer(() -> "cataclysm:shaderfog_dummy_vb", 40, dummyData);
            MemoryUtil.memFree((Buffer)dummyData);
        }
        catch (Throwable t) {
            disabledAfterError = true;
            t.printStackTrace();
        }
    }

    private static void ensureTextures(int w, int h) {
        if (sceneCopy != null && lastW == w && lastH == h) {
            return;
        }
        if (sceneView != null) {
            sceneView.close();
        }
        if (sceneCopy != null) {
            sceneCopy.close();
        }
        sceneView = null;
        sceneCopy = null;
        try {
            int usage = 5;
            sceneCopy = RenderSystem.getDevice().createTexture(() -> "cataclysm:shaderfog_scene", usage, TextureFormat.RGBA8, w, h, 1, 1);
            sceneView = RenderSystem.getDevice().createTextureView(sceneCopy);
            lastW = w;
            lastH = h;
        }
        catch (Throwable t) {
            disabledAfterError = true;
            t.printStackTrace();
        }
    }

    static {
        lastW = -1;
        lastH = -1;
        lastNanos = -1L;
    }
}

