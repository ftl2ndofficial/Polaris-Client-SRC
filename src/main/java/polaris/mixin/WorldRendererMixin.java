package polaris.mixin;

import com.mojang.blaze3d.buffers.GpuBufferSlice;
import com.mojang.blaze3d.opengl.GlStateManager;
import java.util.Set;
import net.minecraft.client.gl.ShaderLoader;
import net.minecraft.client.render.state.WorldRenderState;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.world.BlockRenderView;
import net.minecraft.util.math.BlockPos;
import net.minecraft.block.BlockState;
import net.minecraft.client.gl.Framebuffer;
import net.minecraft.client.gl.PostEffectProcessor;
import net.minecraft.util.Identifier;
import net.minecraft.client.MinecraftClient;
import net.minecraft.util.profiler.Profiler;
import net.minecraft.client.render.Camera;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.render.BufferBuilderStorage;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.client.render.WorldRenderer;
import net.minecraft.client.render.LightmapTextureManager;
import net.minecraft.client.render.RenderTickCounter;
import net.minecraft.client.render.FrameGraphBuilder;
import net.minecraft.client.util.ObjectAllocator;
import net.minecraft.client.util.Handle;
import net.minecraft.client.render.SkyRendering;
import org.joml.Matrix4f;
import org.joml.Matrix4fc;
import org.joml.Quaternionf;
import org.joml.Quaternionfc;
import org.joml.Vector4f;
import org.lwjgl.opengl.GL11;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import polaris.IMinecraft;
import polaris.api.events.impl.WorldRenderEvent;
import polaris.api.module.impl.visual.Ambience;
import polaris.api.module.impl.visual.FogBlur;
import polaris.api.module.impl.visual.KillEffect;
import polaris.api.module.impl.visual.NoRender;
import polaris.api.module.impl.visual.ShaderChams;
import polaris.api.module.impl.visual.ShaderFog;
import polaris.manager.Manager;
import polaris.screens.clickgui.ClickGuiOpenEffects;
import polaris.utils.render.Render3D;
import polaris.utils.render.RenderCompatibility;
import polaris.utils.render.post.fogblur.FogBlurRenderer;
import polaris.utils.render.ui.blur.BlurFramebuffer;
import polaris.utils.render.world.blockoutline.BlockOutline3D;
import polaris.utils.render.world.starsparkle.StarSparkle3D;
import polaris.utils.render.world.watercaustic.WaterCaustic3D;

@Mixin(value={WorldRenderer.class})
public class WorldRendererMixin
implements IMinecraft {
    @Shadow
    @Final
    private MinecraftClient client;
    @Shadow
    @Final
    private BufferBuilderStorage bufferBuilders;
    @Shadow
    @Final
    private SkyRendering skyRendering;
    @Shadow
    private ClientWorld world;
    @Shadow
    private Framebuffer entityOutlineFramebuffer;

    @Redirect(method={"render(Lnet/minecraft/ObjectAllocator;Lnet/minecraft/RenderTickCounter;ZLnet/minecraft/Camera;Lorg/joml/Matrix4f;Lorg/joml/Matrix4f;Lorg/joml/Matrix4f;Lcom/mojang/blaze3d/buffers/GpuBufferSlice;Lorg/joml/Vector4f;Z)V"}, at=@At(value="INVOKE", target="Lnet/minecraft/ShaderLoader;loadPostEffect(Lnet/minecraft/Identifier;Ljava/util/Set;)Lnet/minecraft/PostEffectProcessor;"), require=0)
    private PostEffectProcessor cataclysm$skipOutlineSobel(ShaderLoader manager, Identifier id, Set<Identifier> targetSet) {
        if (ShaderChams.isActive() && "entity_outline".equals(id.getPath())) {
            return null;
        }
        return manager.loadPostEffect(id, targetSet);
    }

    @Inject(method={"drawEntityOutlinesFramebuffer()V"}, at={@At(value="HEAD")}, cancellable=true, require=0)
    private void cataclysm$shaderChamsComposite(CallbackInfo ci) {
        ShaderChams chams = ShaderChams.getInstance();
        if (chams == null || !chams.isEnabled()) {
            return;
        }
        ci.cancel();
        if (ShaderChams.isActive() && this.entityOutlineFramebuffer != null) {
            chams.onComposite(this.client.getFramebuffer(), this.entityOutlineFramebuffer);
        }
    }

    @Inject(method={"renderSky(Lnet/minecraft/FrameGraphBuilder;Lnet/minecraft/Camera;Lcom/mojang/blaze3d/buffers/GpuBufferSlice;)V"}, at={@At(value="HEAD")}, cancellable=true)
    private void onRenderSky(FrameGraphBuilder frameGraphBuilder, Camera camera, GpuBufferSlice fog, CallbackInfo ci) {
        NoRender noRender = NoRender.getInstance();
        if (noRender == null || !noRender.shouldHideSkyBackground() || this.world == null) {
            return;
        }
        ci.cancel();
    }

    @Inject(method={"render(Lnet/minecraft/ObjectAllocator;Lnet/minecraft/RenderTickCounter;ZLnet/minecraft/Camera;Lorg/joml/Matrix4f;Lorg/joml/Matrix4f;Lorg/joml/Matrix4f;Lcom/mojang/blaze3d/buffers/GpuBufferSlice;Lorg/joml/Vector4f;Z)V"}, at={@At(value="HEAD")})
    private void onRenderHead(ObjectAllocator allocator, RenderTickCounter tickCounter, boolean renderBlockOutline, Camera camera, Matrix4f positionMatrix, Matrix4f projectionMatrix, Matrix4f frustumMatrix, GpuBufferSlice fog, Vector4f fogColor, boolean renderSky, CallbackInfo ci) {
        MatrixStack captureStack = new MatrixStack();
        captureStack.multiplyPositionMatrix((Matrix4fc)new Matrix4f((Matrix4fc)positionMatrix));
        Render3D.lastProjMat.set((Matrix4fc)projectionMatrix);
        Render3D.lastModMat.set((Matrix4fc)positionMatrix);
        Render3D.lastWorldSpaceMatrix.set((Matrix4fc)captureStack.peek().getPositionMatrix());
        Render3D.setLastWorldSpaceEntry(captureStack.peek());
        Render3D.setLastTickDelta(tickCounter.getTickProgress(true));
        Render3D.setLastCameraPos(camera.getCameraPos());
        Render3D.setLastCameraRotation(new Quaternionf((Quaternionfc)camera.getRotation()));
        WaterCaustic3D.setMatrices(projectionMatrix, positionMatrix);
        StarSparkle3D.setMatrices(projectionMatrix, positionMatrix);
        BlockOutline3D.setMatrices(projectionMatrix, positionMatrix);
        if (fogColor == null) {
            return;
        }
        Ambience ambience = Ambience.getInstance();
        if (ambience != null && ambience.isEnabled() && ambience.hasCustomSkyColor()) {
            int customColor = ambience.getCustomSkyColor();
            float r = (float)(customColor >> 16 & 0xFF) / 255.0f;
            float g = (float)(customColor >> 8 & 0xFF) / 255.0f;
            float b = (float)(customColor & 0xFF) / 255.0f;
            fogColor.set(fogColor.x * 0.25f + r * 0.75f, fogColor.y * 0.25f + g * 0.75f, fogColor.z * 0.25f + b * 0.75f, fogColor.w);
        }
        float saturation = KillEffect.getWorldSaturationMultiplier();
        if (ambience != null && ambience.isEnabled()) {
            saturation *= ambience.getSaturationFactor();
        }
        if (Float.isFinite(saturation) && Math.abs(saturation - 1.0f) > 5.0E-4f) {
            saturation = Math.clamp(saturation, 0.0f, 2.0f);
            float luminance = fogColor.x * 0.2126f + fogColor.y * 0.7152f + fogColor.z * 0.0722f;
            fogColor.set(luminance + (fogColor.x - luminance) * saturation, luminance + (fogColor.y - luminance) * saturation, luminance + (fogColor.z - luminance) * saturation, fogColor.w);
        }
        BlurFramebuffer.setSkyFallbackColor(fogColor.x, fogColor.y, fogColor.z);
        FogBlurRenderer.setFallbackColor(fogColor.x, fogColor.y, fogColor.z);
    }

    @Inject(method={"hasBlindnessOrDarkness(Lnet/minecraft/Camera;)Z"}, at={@At(value="HEAD")}, cancellable=true)
    private void onHasBlindnessOrDarkness(Camera camera, CallbackInfoReturnable<Boolean> cir) {
        NoRender noRender = NoRender.getInstance();
        if (noRender == null || !noRender.isEnabled()) {
            return;
        }
        Entity entity = camera.getFocusedEntity();
        if (!(entity instanceof LivingEntity)) {
            return;
        }
        LivingEntity livingEntity = (LivingEntity)entity;
        boolean hasBlindness = livingEntity.hasStatusEffect(StatusEffects.BLINDNESS);
        boolean hasDarkness = livingEntity.hasStatusEffect(StatusEffects.DARKNESS);
        if (NoRender.isActive("Bad Effects") && hasBlindness && !hasDarkness) {
            cir.setReturnValue((Object)false);
        }
        if (NoRender.isActive("Darkness") && hasDarkness && !hasBlindness) {
            cir.setReturnValue((Object)false);
        }
        if (NoRender.isActive("Bad Effects") && NoRender.isActive("Darkness")) {
            cir.setReturnValue((Object)false);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Inject(method={"render(Lnet/minecraft/ObjectAllocator;Lnet/minecraft/RenderTickCounter;ZLnet/minecraft/Camera;Lorg/joml/Matrix4f;Lorg/joml/Matrix4f;Lorg/joml/Matrix4f;Lcom/mojang/blaze3d/buffers/GpuBufferSlice;Lorg/joml/Vector4f;Z)V"}, at={@At(value="RETURN")})
    private void onRenderWorld(ObjectAllocator allocator, RenderTickCounter tickCounter, boolean renderBlockOutline, Camera camera, Matrix4f positionMatrix, Matrix4f projectionMatrix, Matrix4f frustumMatrix, GpuBufferSlice fog, Vector4f fogColor, boolean renderSky, CallbackInfo ci) {
        if (WorldRendererMixin.mc.world == null || WorldRendererMixin.mc.player == null) {
            return;
        }
        RenderCompatibility.primeFromCurrentContext();
        MatrixStack stack = new MatrixStack();
        stack.multiplyPositionMatrix((Matrix4fc)new Matrix4f((Matrix4fc)positionMatrix));
        boolean prevDepthTest = GL11.glIsEnabled((int)2929);
        boolean prevBlend = GL11.glIsEnabled((int)3042);
        boolean prevCull = GL11.glIsEnabled((int)2884);
        boolean prevScissor = GL11.glIsEnabled((int)3089);
        boolean prevDepthMask = GL11.glGetBoolean((int)2930);
        int prevDepthFunc = GL11.glGetInteger((int)2932);
        int prevBlendSrcRgb = GL11.glGetInteger((int)32969);
        int prevBlendDstRgb = GL11.glGetInteger((int)32968);
        int prevBlendSrcAlpha = GL11.glGetInteger((int)32971);
        int prevBlendDstAlpha = GL11.glGetInteger((int)32970);
        int[] prevScissorBox = new int[4];
        GL11.glGetIntegerv((int)3088, (int[])prevScissorBox);
        try {
            WorldRenderEvent event = new WorldRenderEvent(stack, tickCounter.getTickProgress(true));
            Manager.postEvent(event);
            Render3D.onWorldRender(event);
        }
        finally {
            this.restoreRenderState(prevDepthTest, prevBlend, prevCull, prevScissor, prevDepthMask, prevDepthFunc, prevBlendSrcRgb, prevBlendDstRgb, prevBlendSrcAlpha, prevBlendDstAlpha, prevScissorBox);
        }
    }

    @Inject(method={"getPathNode214(Lcom/mojang/blaze3d/buffers/GpuBufferSlice;Lnet/minecraft/WorldRenderState;Lnet/minecraft/Profiler;Lorg/joml/Matrix4f;Lnet/minecraft/Handle;Lnet/minecraft/Handle;ZLnet/minecraft/Handle;Lnet/minecraft/Handle;)V"}, at={@At(value="INVOKE", target="Lnet/minecraft/SectionRenderState;renderSection(Lnet/minecraft/BlockRenderLayerGroup;Lnet/minecraft/GpuSampler;)V", ordinal=1, shift=At.Shift.AFTER)}, require=0)
    private void cataclysm$fragEffectAfterTranslucent(GpuBufferSlice fog, WorldRenderState levelRenderState, Profiler profiler, Matrix4f positionMatrix, Handle<Framebuffer> mainTarget, Handle<Framebuffer> translucentTarget, boolean renderBlockOutline, Handle<Framebuffer> itemEntityTarget, Handle<Framebuffer> entityOutlineTarget, CallbackInfo ci) {
        KillEffect killEffect;
        ShaderFog shaderFog;
        if (WorldRendererMixin.mc.world == null || WorldRendererMixin.mc.player == null) {
            return;
        }
        Framebuffer target = mainTarget != null ? (Framebuffer)mainTarget.get() : this.client.getFramebuffer();
        FogBlur fogBlur = FogBlur.getInstance();
        if (fogBlur != null && fogBlur.isEnabled()) {
            fogBlur.onAfterTranslucent(target);
        }
        if ((shaderFog = ShaderFog.getInstance()) != null && shaderFog.isEnabled()) {
            shaderFog.onAfterTranslucent(target);
        }
        if ((killEffect = KillEffect.getInstanceIfReady()) != null && killEffect.isEnabled()) {
            killEffect.onAfterTranslucent(target, Render3D.lastProjMat, positionMatrix, Render3D.lastCameraPos);
        } else {
            ClickGuiOpenEffects.renderScanIfNeeded(target, Render3D.lastProjMat, positionMatrix, Render3D.lastCameraPos);
        }
    }

    private void restoreRenderState(boolean depthTest, boolean blend, boolean cull, boolean scissor, boolean depthMask, int depthFunc, int blendSrcRgb, int blendDstRgb, int blendSrcAlpha, int blendDstAlpha, int[] scissorBox) {
        if (depthTest) {
            GlStateManager._enableDepthTest();
        } else {
            GlStateManager._disableDepthTest();
        }
        GlStateManager._depthMask((boolean)depthMask);
        GlStateManager._depthFunc((int)depthFunc);
        GlStateManager._colorMask((boolean)true, (boolean)true, (boolean)true, (boolean)true);
        if (blend) {
            GlStateManager._enableBlend();
            GlStateManager._blendFuncSeparate((int)blendSrcRgb, (int)blendDstRgb, (int)blendSrcAlpha, (int)blendDstAlpha);
        } else {
            GlStateManager._disableBlend();
        }
        if (cull) {
            GlStateManager._enableCull();
        } else {
            GlStateManager._disableCull();
        }
        if (scissor) {
            GlStateManager._enableScissorTest();
            GlStateManager._scissorBox((int)scissorBox[0], (int)scissorBox[1], (int)scissorBox[2], (int)scissorBox[3]);
        } else {
            GlStateManager._disableScissorTest();
        }
    }

    @Inject(method={"getLightmapCoordinates(Lnet/minecraft/WorldRenderer$BrightnessGetter;Lnet/minecraft/BlockRenderView;Lnet/minecraft/BlockState;Lnet/minecraft/BlockPos;)I"}, at={@At(value="RETURN")}, cancellable=true, require=0)
    private static void cataclysm$torchLight(WorldRenderer.BrightnessGetter brightnessGetter, BlockRenderView level, BlockState state, BlockPos pos, CallbackInfoReturnable<Integer> cir) {
        if (!Ambience.isTorchLightActive()) {
            return;
        }
        int extra = Ambience.torchLightAt(pos.getX(), pos.getY(), pos.getZ());
        if (extra <= 0) {
            return;
        }
        int packed = cir.getReturnValueI();
        if (extra > LightmapTextureManager.getBlockLightCoordinates((int)packed)) {
            cir.setReturnValue((Object)LightmapTextureManager.pack((int)extra, (int)LightmapTextureManager.getSkyLightCoordinates((int)packed)));
        }
    }
}

