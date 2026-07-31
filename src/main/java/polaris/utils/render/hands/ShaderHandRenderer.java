package polaris.utils.render.hands;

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
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.util.OptionalDouble;
import java.util.OptionalInt;
import net.minecraft.client.gl.UniformType;
import net.minecraft.client.gl.Framebuffer;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.util.Identifier;
import net.minecraft.client.MinecraftClient;
import org.lwjgl.system.MemoryUtil;
import polaris.utils.render.RenderSampler;
import polaris.utils.render.hands.ShaderHandMode;

public final class ShaderHandRenderer {
    private static final Identifier VERTEX_SHADER = Identifier.of((String)"cataclysm", (String)"effects/shaderhand/fullscreen");
    private static final int UNIFORM_BYTES = 64;
    private static final int UNIFORM_USED_BYTES = 48;
    private static final RenderPipeline[] PIPELINES = new RenderPipeline[ShaderHandMode.count()];
    private static boolean enabled;
    private static ShaderHandMode mode;
    private static boolean animate;
    private static float timeSpeed;
    private static float effectAlpha;
    private static float patternSpeed;
    private static float shift;
    private static float handMotionX;
    private static float handMotionY;
    private static GpuBuffer uniformBuffer;
    private static GpuBuffer dummyVertexBuffer;
    private static ByteBuffer dataBuffer;
    private static GpuTexture sceneTexture;
    private static GpuTextureView sceneView;
    private static int lastWidth;
    private static int lastHeight;
    private static boolean armed;
    private static int consecutiveErrors;
    private static long lastNanos;
    private static float animTime;

    private ShaderHandRenderer() {
    }

    public static void setEnabled(boolean value) {
        enabled = value;
        consecutiveErrors = 0;
        if (!value) {
            armed = false;
        }
    }

    public static void configure(int modeIndex, boolean anim, float timeSpeedValue, float effectAlphaPercent, float patternSpeedValue, float shiftValue, float motionX, float motionY) {
        mode = ShaderHandMode.byIndex(modeIndex);
        animate = anim;
        timeSpeed = Math.max(0.0f, timeSpeedValue);
        effectAlpha = ShaderHandRenderer.clamp01(effectAlphaPercent / 100.0f);
        patternSpeed = Math.max(0.0f, patternSpeedValue);
        shift = Math.max(0.0f, shiftValue);
        handMotionX = motionX;
        handMotionY = motionY;
    }

    public static boolean shouldRender() {
        if (!enabled || consecutiveErrors > 20) {
            return false;
        }
        MinecraftClient mc = MinecraftClient.getInstance();
        return mc != null && mc.player != null && mc.world != null;
    }

    public static void armForHandRender() {
        armed = ShaderHandRenderer.shouldRender();
    }

    public static boolean isArmed() {
        return armed;
    }

    public static void renderAfterHands() {
        if (!armed) {
            return;
        }
        armed = false;
        if (!ShaderHandRenderer.shouldRender()) {
            return;
        }
        Framebuffer target = MinecraftClient.getInstance().getFramebuffer();
        if (!ShaderHandRenderer.isUsable(target)) {
            return;
        }
        try {
            RenderPipeline pipeline = ShaderHandRenderer.pipelineFor(mode);
            if (pipeline == null || !ShaderHandRenderer.ensureResources(target.textureWidth, target.textureHeight)) {
                return;
            }
            ShaderHandRenderer.tickTime();
            ShaderHandRenderer.writeUniforms(target.textureWidth, target.textureHeight);
            CommandEncoder encoder = RenderSystem.getDevice().createCommandEncoder();
            encoder.writeToBuffer(uniformBuffer.slice(0L, (long)dataBuffer.remaining()), dataBuffer);
            encoder.copyTextureToTexture(target.getColorAttachment(), sceneTexture, 0, 0, 0, 0, 0, target.textureWidth, target.textureHeight);
            ShaderHandRenderer.drawShader(encoder, target, pipeline);
            consecutiveErrors = Math.max(0, consecutiveErrors - 1);
        }
        catch (Throwable throwable) {
            ShaderHandRenderer.onSoftError(throwable);
        }
    }

    private static void drawShader(CommandEncoder encoder, Framebuffer target, RenderPipeline pipeline) {
        try (RenderPass pass = encoder.createRenderPass(() -> "cataclysm:shaderhand", target.getColorAttachmentView(), OptionalInt.empty(), null, OptionalDouble.empty());){
            pass.setPipeline(pipeline);
            pass.bindTexture("ColorTexture", sceneView, RenderSampler.linear());
            pass.bindTexture("DepthTexture", target.getDepthAttachmentView(), RenderSampler.nearest());
            pass.setUniform("ShaderHandData", uniformBuffer.slice());
            pass.setVertexBuffer(0, dummyVertexBuffer);
            pass.draw(0, 6);
        }
    }

    private static void tickTime() {
        long now = System.nanoTime();
        if (lastNanos < 0L) {
            lastNanos = now;
            return;
        }
        float delta = Math.min((float)(now - lastNanos) / 1.0E9f, 0.1f);
        lastNanos = now;
        if (animate) {
            animTime = (animTime + delta * timeSpeed) % 100000.0f;
        }
    }

    private static void writeUniforms(int width, int height) {
        float speed = mode.isPatterned() ? patternSpeed : 1.0f;
        dataBuffer.clear();
        dataBuffer.putFloat(Math.max(1.0f, (float)width));
        dataBuffer.putFloat(Math.max(1.0f, (float)height));
        dataBuffer.putFloat(handMotionX);
        dataBuffer.putFloat(handMotionY);
        dataBuffer.putFloat(speed);
        dataBuffer.putFloat(speed);
        dataBuffer.putFloat(0.0f);
        dataBuffer.putFloat(0.0f);
        dataBuffer.putFloat(animTime);
        dataBuffer.putFloat(shift);
        dataBuffer.putFloat(effectAlpha);
        dataBuffer.putFloat(0.0f);
        dataBuffer.flip();
    }

    private static RenderPipeline pipelineFor(ShaderHandMode target) {
        int index = target.ordinal();
        if (PIPELINES[index] != null) {
            return PIPELINES[index];
        }
        try {
            ShaderHandRenderer.PIPELINES[index] = RenderPipeline.builder((RenderPipeline.Snippet[])new RenderPipeline.Snippet[0]).withLocation(target.pipelineId()).withVertexShader(VERTEX_SHADER).withFragmentShader(target.fragmentShader()).withVertexFormat(VertexFormats.EMPTY, VertexFormat.DrawMode.TRIANGLES).withUniform("ShaderHandData", UniformType.UNIFORM_BUFFER).withSampler("ColorTexture").withSampler("DepthTexture").withBlend(BlendFunction.TRANSLUCENT).withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST).withDepthWrite(false).withCull(false).build();
        }
        catch (Throwable throwable) {
            ShaderHandRenderer.onSoftError(throwable);
            ShaderHandRenderer.PIPELINES[index] = null;
        }
        return PIPELINES[index];
    }

    private static boolean ensureResources(int width, int height) {
        if (uniformBuffer == null || dummyVertexBuffer == null || dataBuffer == null) {
            ShaderHandRenderer.initBuffers();
        }
        ShaderHandRenderer.ensureTextures(width, height);
        return uniformBuffer != null && dummyVertexBuffer != null && dataBuffer != null && sceneTexture != null && sceneView != null;
    }

    private static void initBuffers() {
        ShaderHandRenderer.releaseBuffers();
        try {
            dataBuffer = MemoryUtil.memAlloc((int)48);
            uniformBuffer = RenderSystem.getDevice().createBuffer(() -> "cataclysm:shaderhand_uniform", 136, 64L);
            ByteBuffer dummyData = MemoryUtil.memAlloc((int)4);
            dummyData.putInt(0);
            dummyData.flip();
            dummyVertexBuffer = RenderSystem.getDevice().createBuffer(() -> "cataclysm:shaderhand_dummy_vb", 40, dummyData);
            MemoryUtil.memFree((Buffer)dummyData);
        }
        catch (Throwable throwable) {
            ShaderHandRenderer.onSoftError(throwable);
            ShaderHandRenderer.releaseBuffers();
        }
    }

    private static void ensureTextures(int width, int height) {
        if (sceneTexture != null && lastWidth == width && lastHeight == height) {
            return;
        }
        ShaderHandRenderer.closeTextures();
        try {
            sceneTexture = RenderSystem.getDevice().createTexture(() -> "cataclysm:shaderhand_scene", 5, TextureFormat.RGBA8, width, height, 1, 1);
            sceneView = RenderSystem.getDevice().createTextureView(sceneTexture);
            lastWidth = width;
            lastHeight = height;
        }
        catch (Throwable throwable) {
            ShaderHandRenderer.onSoftError(throwable);
            ShaderHandRenderer.closeTextures();
        }
    }

    private static void releaseBuffers() {
        if (uniformBuffer != null) {
            uniformBuffer.close();
            uniformBuffer = null;
        }
        if (dummyVertexBuffer != null) {
            dummyVertexBuffer.close();
            dummyVertexBuffer = null;
        }
        if (dataBuffer != null) {
            MemoryUtil.memFree((Buffer)dataBuffer);
            dataBuffer = null;
        }
    }

    private static void closeTextures() {
        if (sceneView != null) {
            sceneView.close();
            sceneView = null;
        }
        if (sceneTexture != null) {
            sceneTexture.close();
            sceneTexture = null;
        }
        lastWidth = -1;
        lastHeight = -1;
    }

    private static boolean isUsable(Framebuffer target) {
        return target != null && target.getColorAttachment() != null && target.getColorAttachmentView() != null && target.getDepthAttachmentView() != null && target.textureWidth > 0 && target.textureHeight > 0;
    }

    private static float clamp01(float value) {
        return Math.max(0.0f, Math.min(1.0f, value));
    }

    private static void onSoftError(Throwable throwable) {
        armed = false;
        if (++consecutiveErrors <= 3) {
            throwable.printStackTrace();
        }
    }

    static {
        mode = ShaderHandMode.AQUA;
        animate = true;
        timeSpeed = 1.0f;
        effectAlpha = 1.0f;
        patternSpeed = 1.0f;
        shift = 1.6f;
        handMotionX = 0.72f;
        handMotionY = 0.22f;
        lastWidth = -1;
        lastHeight = -1;
        lastNanos = -1L;
    }
}

