package polaris.utils.render.ui.ripple;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.VertexFormat;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.gl.UniformType;
import net.minecraft.client.gui.render.state.SimpleGuiElementRenderState;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.util.Identifier;
import net.minecraft.client.gui.DrawContext;
import org.joml.Matrix3x2f;
import org.lwjgl.system.MemoryStack;
import polaris.mixin.accessor.GuiGraphicsExtractorAccessor;
import polaris.utils.render.ScissorUtil;
import polaris.utils.render.ui.Render2DCoordinateSpace;
import polaris.utils.render.ui.ripple.BuiltRipple;
import polaris.utils.render.ui.ripple.RippleRenderState;

public final class RippleRenderer
implements AutoCloseable {
    private static final int MAX_RIPPLES = 512;
    private static final int PARAMS_PER_RIPPLE = 5;
    private static final int FLOATS_PER_PARAM = 4;
    private static final int UNIFORM_BYTES = 40960;
    private static volatile RippleRenderer instance;
    public static final RenderPipeline RIPPLE_PIPELINE;
    private final List<BuiltRipple> preparedRipples = new ArrayList<BuiltRipple>(128);
    private DrawContext activeGraphics;
    private GpuBuffer paramsBuffer;
    private boolean paramsDirty = true;

    private RippleRenderer() {
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static RippleRenderer getInstance() {
        RippleRenderer local = instance;
        if (local != null) return local;
        Class<RippleRenderer> clazz = RippleRenderer.class;
        synchronized (RippleRenderer.class) {
            local = instance;
            if (local != null) return local;
            instance = local = new RippleRenderer();
            // ** MonitorExit[var1_1] (shouldn't be in output)
            return local;
        }
    }

    public static void closeInstance() {
        RippleRenderer local = instance;
        if (local != null) {
            local.close();
            instance = null;
        }
    }

    public void beginFrame(DrawContext graphics) {
        this.activeGraphics = graphics;
    }

    public void enqueue(BuiltRipple ripple) {
        this.submit(this.activeGraphics, ripple);
    }

    public void flush() {
        this.activeGraphics = null;
    }

    public void beginGuiFrame() {
        this.preparedRipples.clear();
        this.paramsDirty = false;
    }

    public boolean isRipplePipeline(RenderPipeline pipeline) {
        return pipeline == RIPPLE_PIPELINE;
    }

    public void bindParams(RenderPass renderPass) {
        if (renderPass == null || this.preparedRipples.isEmpty()) {
            return;
        }
        GpuBuffer buffer = this.ensureParamsBuffer();
        if (buffer != null) {
            renderPass.setUniform("RippleParamsArray", buffer);
        }
    }

    public void prepareBuffers() {
        if (this.preparedRipples.isEmpty() || !this.paramsDirty) {
            return;
        }
        GpuBuffer buffer = this.ensureWritableParamsBuffer();
        if (buffer == null) {
            return;
        }
        try (MemoryStack stack = MemoryStack.stackPush();){
            ByteBuffer uniformData = this.buildUniformData(stack, this.preparedRipples);
            RenderSystem.getDevice().createCommandEncoder().writeToBuffer(buffer.slice(0L, (long)uniformData.remaining()), uniformData);
            this.paramsDirty = false;
        }
        catch (RuntimeException ignored) {
            this.paramsDirty = true;
        }
    }

    boolean reserve(BuiltRipple ripple) {
        if (this.preparedRipples.size() == 512) {
            return false;
        }
        this.preparedRipples.add(ripple);
        this.paramsDirty = true;
        return true;
    }

    private void submit(DrawContext graphics, BuiltRipple ripple) {
        if (graphics == null || ripple == null || !ripple.visible()) {
            return;
        }
        try {
            Matrix3x2f pose = Render2DCoordinateSpace.pose(graphics);
            ((GuiGraphicsExtractorAccessor)graphics).cataclysm$getGuiRenderState().addSimpleElement((SimpleGuiElementRenderState)new RippleRenderState(pose, ripple, ScissorUtil.current()));
        }
        catch (RuntimeException runtimeException) {
            // empty catch block
        }
    }

    private GpuBuffer ensureParamsBuffer() {
        if (!this.paramsDirty && this.paramsBuffer != null) {
            return this.paramsBuffer;
        }
        this.prepareBuffers();
        if (!this.paramsDirty && this.paramsBuffer != null) {
            return this.paramsBuffer;
        }
        this.closeParamsBuffer();
        try (MemoryStack stack = MemoryStack.stackPush();){
            ByteBuffer uniformData = this.buildUniformData(stack, this.preparedRipples);
            this.paramsBuffer = RenderSystem.getDevice().createBuffer(() -> "cataclysm_ripple_params", 128, uniformData);
            this.paramsDirty = false;
            GpuBuffer gpuBuffer = this.paramsBuffer;
            return gpuBuffer;
        }
    }

    private GpuBuffer ensureWritableParamsBuffer() {
        if (this.paramsBuffer != null && !this.paramsBuffer.isClosed() && this.paramsBuffer.size() >= 40960L) {
            return this.paramsBuffer;
        }
        this.closeParamsBuffer();
        try {
            this.paramsBuffer = RenderSystem.getDevice().createBuffer(() -> "cataclysm_ripple_params", 136, 40960L);
            return this.paramsBuffer;
        }
        catch (RuntimeException ignored) {
            return null;
        }
    }

    private ByteBuffer buildUniformData(MemoryStack stack, List<BuiltRipple> batch) {
        int usedBytes = Math.max(1, batch.size()) * 5 * 4 * 4;
        ByteBuffer data = stack.calloc(usedBytes);
        for (int i = 0; i < batch.size(); ++i) {
            BuiltRipple ripple = batch.get(i);
            int offset = i * 5 * 4 * 4;
            data.putFloat(offset, ripple.radiusTopLeft());
            data.putFloat(offset + 4, ripple.radiusTopRight());
            data.putFloat(offset + 8, ripple.radiusBottomRight());
            data.putFloat(offset + 12, ripple.radiusBottomLeft());
            data.putFloat(offset + 16, ripple.width());
            data.putFloat(offset + 20, ripple.height());
            data.putFloat(offset + 24, ripple.smoothness());
            data.putFloat(offset + 28, ripple.isTextured() ? 1.0f : 0.0f);
            data.putFloat(offset + 32, ripple.centerX());
            data.putFloat(offset + 36, ripple.centerY());
            data.putFloat(offset + 40, ripple.rippleRadius());
            data.putFloat(offset + 44, ripple.rippleSmoothness());
            RippleRenderer.putColor(data, offset + 48, ripple.sourceColor());
            RippleRenderer.putColor(data, offset + 64, ripple.targetColor());
        }
        data.position(0);
        return data;
    }

    private static void putColor(ByteBuffer data, int offset, int color) {
        data.putFloat(offset, (float)(color >>> 16 & 0xFF) / 255.0f);
        data.putFloat(offset + 4, (float)(color >>> 8 & 0xFF) / 255.0f);
        data.putFloat(offset + 8, (float)(color & 0xFF) / 255.0f);
        data.putFloat(offset + 12, (float)(color >>> 24 & 0xFF) / 255.0f);
    }

    private void closeParamsBuffer() {
        if (this.paramsBuffer != null) {
            this.paramsBuffer.close();
            this.paramsBuffer = null;
        }
    }

    private static Identifier id(String path) {
        return Identifier.of((String)"cataclysm", (String)path);
    }

    @Override
    public void close() {
        this.preparedRipples.clear();
        this.activeGraphics = null;
        this.closeParamsBuffer();
    }

    static {
        RIPPLE_PIPELINE = RenderPipeline.builder((RenderPipeline.Snippet[])new RenderPipeline.Snippet[0]).withLocation(RippleRenderer.id("pipeline/ripple")).withVertexShader(RippleRenderer.id("ui/ripple/ripple")).withFragmentShader(RippleRenderer.id("ui/ripple/ripple")).withVertexFormat(VertexFormats.POSITION_TEXTURE, VertexFormat.DrawMode.QUADS).withBlend(BlendFunction.TRANSLUCENT).withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST).withCull(false).withUniform("DynamicTransforms", UniformType.UNIFORM_BUFFER).withUniform("Projection", UniformType.UNIFORM_BUFFER).withUniform("RippleParamsArray", UniformType.UNIFORM_BUFFER).build();
    }
}

