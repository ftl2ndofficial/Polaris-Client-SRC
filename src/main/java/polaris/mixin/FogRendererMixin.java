package polaris.mixin;
import polaris.module.misc.auction.*;
import polaris.module.misc.auction.AuctionItem;
import polaris.module.misc.auction.AuctionCategory;

import polaris.module.Module;
import polaris.event.Event;
import polaris.setting.Setting;


import polaris.module.*;
import polaris.module.combat.*;
import polaris.module.movement.*;
import polaris.module.visual.*;
import polaris.module.player.*;
import polaris.module.misc.*;
import polaris.setting.*;
import polaris.gui.*;
import polaris.event.*;
import polaris.render.*;
import polaris.manager.*;
import polaris.util.*;
import polaris.core.*;


import polaris.module.visual.NoRenderModule;
import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.buffers.GpuBufferSlice;
import net.minecraft.client.render.Camera;
import net.minecraft.block.enums.CameraSubmersionType;
import net.minecraft.client.render.fog.FogRenderer;
import net.minecraft.client.render.fog.FogRenderer.FogType;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(FogRenderer.class)
public abstract class FogRendererMixin {
   @Shadow
   @Final
   private GpuBuffer emptyBuffer;
   @Shadow
   @Final
   public static int FOG_UBO_SIZE;

   @Inject(
      method = "getFogBuffer(Lnet/minecraft/client/render/fog/FogRenderer$FogType;)Lcom/mojang/blaze3d/buffers/GpuBufferSlice;",
      at = @At("HEAD"),
      cancellable = true,
      require = 0
   )
   private void cataclysm$getFogBuffer(FogType fogType, CallbackInfoReturnable<GpuBufferSlice> cir) {
      if (NoRenderModule.isActive("Fog")) {
         cir.setReturnValue(this.emptyBuffer.slice(0L, FOG_UBO_SIZE));
      }
   }

   @Inject(method = "getCameraSubmersionType(Lnet/minecraft/client/render/Camera;)Lnet/minecraft/block/enums/CameraSubmersionType;", at = @At("HEAD"), cancellable = true, require = 0)
   private void cataclysm$getFogType(Camera camera, CallbackInfoReturnable<CameraSubmersionType> cir) {
      if (camera != null && camera.getSubmersionType() == CameraSubmersionType.LAVA && NoRenderModule.isActive("Lava")) {
         cir.setReturnValue(CameraSubmersionType.ATMOSPHERIC);
      }
   }
}
