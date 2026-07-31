package polaris.utils.render.post.saturation;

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
import java.util.OptionalInt;
import net.minecraft.client.gl.UniformType;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.util.Identifier;
import net.minecraft.client.MinecraftClient;
import org.lwjgl.system.MemoryUtil;
import polaris.utils.render.RenderSampler;

public class Saturation2D {
    private static final Identifier PIPELINE_ID = Identifier.of((String)"cataclysm", (String)"pipeline/post/saturation");
    private static final Identifier VERTEX_SHADER = Identifier.of((String)"cataclysm", (String)"post/saturation/saturation");
    private static final Identifier FRAGMENT_SHADER = Identifier.of((String)"cataclysm", (String)"post/saturation/saturation");
    private static final ByteBuffer DATA_BUFFER = MemoryUtil.memAlloc((int)16);
    private static RenderPipeline pipeline;
    private static GpuBuffer dummyVertexBuffer;
    private static GpuBuffer uniformBuffer;
    private static GpuTexture tempTexture;
    private static GpuTextureView tempTextureView;
    private static int lastWidth;
    private static int lastHeight;
    private static boolean disabledAfterError;

    private static boolean init() {
        if (pipeline != null) {
            return true;
        }
        try {
            pipeline = RenderPipelines.register((RenderPipeline)RenderPipeline.builder((RenderPipeline.Snippet[])new RenderPipeline.Snippet[0]).withLocation(PIPELINE_ID).withVertexShader(VERTEX_SHADER).withFragmentShader(FRAGMENT_SHADER).withVertexFormat(VertexFormats.EMPTY, VertexFormat.DrawMode.TRIANGLES).withUniform("SaturationData", UniformType.UNIFORM_BUFFER).withSampler("Sampler0").withoutBlend().withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST).withDepthWrite(false).withCull(false).build());
            ByteBuffer dummyData = MemoryUtil.memAlloc((int)4);
            try {
                dummyData.putInt(0);
                dummyData.flip();
                dummyVertexBuffer = RenderSystem.getDevice().createBuffer(() -> "cataclysm:saturation_dummy_vertex", 40, dummyData);
            }
            finally {
                MemoryUtil.memFree((Buffer)dummyData);
            }
            uniformBuffer = RenderSystem.getDevice().createBuffer(() -> "cataclysm:saturation_uniform", 136, 16L);
            return true;
        }
        catch (Throwable throwable) {
            throwable.printStackTrace();
            disabledAfterError = true;
            pipeline = null;
            return false;
        }
    }

    private static void ensureTextures(int width, int height) {
        if (tempTexture != null && width == lastWidth && height == lastHeight) {
            return;
        }
        if (tempTextureView != null) {
            tempTextureView.close();
            tempTextureView = null;
        }
        if (tempTexture != null) {
            tempTexture.close();
            tempTexture = null;
        }
        lastWidth = -1;
        lastHeight = -1;
        tempTexture = RenderSystem.getDevice().createTexture(() -> "cataclysm:saturation_temp", 13, TextureFormat.RGBA8, width, height, 1, 1);
        tempTextureView = RenderSystem.getDevice().createTextureView(tempTexture);
        lastWidth = width;
        lastHeight = height;
    }

    public static void applyWithCopy(float saturation) {
        if (disabledAfterError || !Saturation2D.init()) {
            return;
        }
        MinecraftClient client = MinecraftClient.getInstance();
        if (client.getFramebuffer() == null) {
            return;
        }
        if (!Float.isFinite(saturation)) {
            return;
        }
        float clampedSaturation = Math.clamp(saturation, 0.0f, 2.0f);
        if (Math.abs(clampedSaturation - 1.0f) <= 5.0E-4f) {
            return;
        }
        int width = client.getFramebuffer().textureWidth;
        int height = client.getFramebuffer().textureHeight;
        if (width <= 0 || height <= 0) {
            return;
        }
        Saturation2D.ensureTextures(width, height);
        try {
            CommandEncoder encoder = RenderSystem.getDevice().createCommandEncoder();
            encoder.copyTextureToTexture(client.getFramebuffer().getColorAttachment(), tempTexture, 0, 0, 0, 0, 0, width, height);
            Saturation2D.apply(client.getFramebuffer().getColorAttachmentView(), tempTextureView, clampedSaturation);
        }
        catch (Throwable ignored) {
            disabledAfterError = true;
        }
    }

    private static void apply(GpuTextureView targetView, GpuTextureView sourceView, float saturation) {
        DATA_BUFFER.clear();
        DATA_BUFFER.putFloat(saturation);
        DATA_BUFFER.flip();
        CommandEncoder encoder = RenderSystem.getDevice().createCommandEncoder();
        encoder.writeToBuffer(uniformBuffer.slice(), DATA_BUFFER);
        try (RenderPass renderPass = encoder.createRenderPass(() -> "cataclysm:saturation_pass", targetView, OptionalInt.empty());){
            renderPass.setPipeline(pipeline);
            renderPass.setVertexBuffer(0, dummyVertexBuffer);
            renderPass.bindTexture("Sampler0", sourceView, RenderSampler.linear());
            renderPass.setUniform("SaturationData", uniformBuffer.slice());
            renderPass.draw(0, 6);
        }
    }

    static {
        lastWidth = -1;
        lastHeight = -1;
    }
}

