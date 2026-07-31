package polaris.utils.render.ui.shine;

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
import polaris.utils.render.ui.shine.BuiltShine;
import polaris.utils.render.ui.shine.ShineRenderState;

public final class ShineRenderer
implements AutoCloseable {
    private static final int MAX_SHINES = 512;
    private static final int PARAMS_PER_SHINE = 4;
    private static final int FLOATS_PER_PARAM = 4;
    private static final int UNIFORM_BYTES = 32768;
    private static volatile ShineRenderer instance;
    public static final RenderPipeline SHINE_PIPELINE;
    private final List<BuiltShine> preparedShines = new ArrayList<BuiltShine>(64);
    private DrawContext activeGraphics;
    private GpuBuffer paramsBuffer;
    private boolean paramsDirty = true;

    private ShineRenderer() {
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static ShineRenderer getInstance() {
        ShineRenderer local = instance;
        if (local != null) return local;
        Class<ShineRenderer> clazz = ShineRenderer.class;
        synchronized (ShineRenderer.class) {
            local = instance;
            if (local != null) return local;
            instance = local = new ShineRenderer();
            // ** MonitorExit[var1_1] (shouldn't be in output)
            return local;
        }
    }

    public static void closeInstance() {
        ShineRenderer local = instance;
        if (local != null) {
            local.close();
            instance = null;
        }
    }

    public void beginFrame(DrawContext graphics) {
        this.activeGraphics = graphics;
    }

    public void enqueue(BuiltShine shine) {
        this.submit(this.activeGraphics, shine);
    }

    public void flush() {
        this.activeGraphics = null;
    }

    public void beginGuiFrame() {
        this.preparedShines.clear();
        this.paramsDirty = false;
    }

    public boolean isShinePipeline(RenderPipeline pipeline) {
        return pipeline == SHINE_PIPELINE;
    }

    public void bindParams(RenderPass renderPass) {
        if (renderPass == null || this.preparedShines.isEmpty()) {
            return;
        }
        GpuBuffer buffer = this.ensureParamsBuffer();
        if (buffer != null) {
            renderPass.setUniform("ShineParamsArray", buffer);
        }
    }

    public void prepareBuffers() {
        if (this.preparedShines.isEmpty() || !this.paramsDirty) {
            return;
        }
        GpuBuffer buffer = this.ensureWritableParamsBuffer();
        if (buffer == null) {
            return;
        }
        try (MemoryStack stack = MemoryStack.stackPush();){
            ByteBuffer uniformData = this.buildUniformData(stack, this.preparedShines);
            RenderSystem.getDevice().createCommandEncoder().writeToBuffer(buffer.slice(0L, (long)uniformData.remaining()), uniformData);
            this.paramsDirty = false;
        }
        catch (RuntimeException ignored) {
            this.paramsDirty = true;
        }
    }

    boolean reserve(BuiltShine shine) {
        if (this.preparedShines.size() == 512) {
            return false;
        }
        this.preparedShines.add(shine);
        this.paramsDirty = true;
        return true;
    }

    private void submit(DrawContext graphics, BuiltShine shine) {
        if (graphics == null || shine == null || !shine.visible()) {
            return;
        }
        try {
            Matrix3x2f pose = Render2DCoordinateSpace.pose(graphics);
            ((GuiGraphicsExtractorAccessor)graphics).cataclysm$getGuiRenderState().addSimpleElement((SimpleGuiElementRenderState)new ShineRenderState(pose, shine, ScissorUtil.current()));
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
            ByteBuffer uniformData = this.buildUniformData(stack, this.preparedShines);
            this.paramsBuffer = RenderSystem.getDevice().createBuffer(() -> "cataclysm_shine_params", 128, uniformData);
            this.paramsDirty = false;
            GpuBuffer gpuBuffer = this.paramsBuffer;
            return gpuBuffer;
        }
    }

    private GpuBuffer ensureWritableParamsBuffer() {
        if (this.paramsBuffer != null && !this.paramsBuffer.isClosed() && this.paramsBuffer.size() >= 32768L) {
            return this.paramsBuffer;
        }
        this.closeParamsBuffer();
        try {
            this.paramsBuffer = RenderSystem.getDevice().createBuffer(() -> "cataclysm_shine_params", 136, 32768L);
            return this.paramsBuffer;
        }
        catch (RuntimeException ignored) {
            return null;
        }
    }

    private ByteBuffer buildUniformData(MemoryStack stack, List<BuiltShine> batch) {
        int usedBytes = Math.max(1, batch.size()) * 4 * 4 * 4;
        ByteBuffer data = stack.calloc(usedBytes);
        for (int i = 0; i < batch.size(); ++i) {
            BuiltShine shine = batch.get(i);
            int offset = i * 4 * 4 * 4;
            data.putFloat(offset, shine.radiusTopLeft());
            data.putFloat(offset + 4, shine.radiusTopRight());
            data.putFloat(offset + 8, shine.radiusBottomRight());
            data.putFloat(offset + 12, shine.radiusBottomLeft());
            data.putFloat(offset + 16, shine.width());
            data.putFloat(offset + 20, shine.height());
            data.putFloat(offset + 24, shine.smoothness());
            data.putFloat(offset + 28, shine.progress());
            data.putFloat(offset + 32, shine.dirX());
            data.putFloat(offset + 36, shine.dirY());
            data.putFloat(offset + 40, shine.bandWidth());
            data.putFloat(offset + 44, shine.intensity());
            ShineRenderer.putColor(data, offset + 48, shine.color());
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
        this.preparedShines.clear();
        this.activeGraphics = null;
        this.closeParamsBuffer();
    }

    static {
        SHINE_PIPELINE = RenderPipeline.builder((RenderPipeline.Snippet[])new RenderPipeline.Snippet[0]).withLocation(ShineRenderer.id("pipeline/shine")).withVertexShader(ShineRenderer.id("ui/shine/shine")).withFragmentShader(ShineRenderer.id("ui/shine/shine")).withVertexFormat(VertexFormats.POSITION_TEXTURE, VertexFormat.DrawMode.QUADS).withBlend(BlendFunction.TRANSLUCENT).withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST).withCull(false).withUniform("DynamicTransforms", UniformType.UNIFORM_BUFFER).withUniform("Projection", UniformType.UNIFORM_BUFFER).withUniform("ShineParamsArray", UniformType.UNIFORM_BUFFER).build();
    }
}

