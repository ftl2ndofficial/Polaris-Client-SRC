package polaris.mixin;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.buffers.GpuBufferSlice;
import net.minecraft.client.render.Camera;
import net.minecraft.block.enums.CameraSubmersionType;
import net.minecraft.client.render.fog.FogRenderer;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import polaris.api.module.impl.visual.NoRender;

@Mixin(value={FogRenderer.class})
public abstract class FogRendererMixin {
    @Shadow
    @Final
    private GpuBuffer emptyBuffer;
    @Shadow
    @Final
    private static int FOG_UBO_SIZE;

    @Inject(method={"getFogBuffer(Lnet/minecraft/FogRenderer$FogType;)Lcom/mojang/blaze3d/buffers/GpuBufferSlice;"}, at={@At(value="HEAD")}, cancellable=true, require=0)
    private void cataclysm$getFogBuffer(FogRenderer.FogType fogType, CallbackInfoReturnable<GpuBufferSlice> cir) {
        if (NoRender.isActive("Fog")) {
            cir.setReturnValue((Object)this.emptyBuffer.slice(0L, (long)FOG_UBO_SIZE));
        }
    }

    @Inject(method={"getCameraSubmersionType(Lnet/minecraft/Camera;)Lnet/minecraft/CameraSubmersionType;"}, at={@At(value="HEAD")}, cancellable=true, require=0)
    private void cataclysm$getFogType(Camera camera, CallbackInfoReturnable<CameraSubmersionType> cir) {
        if (camera != null && camera.getSubmersionType() == CameraSubmersionType.LAVA && NoRender.isActive("Lava")) {
            cir.setReturnValue((Object)CameraSubmersionType.ATMOSPHERIC);
        }
    }
}

