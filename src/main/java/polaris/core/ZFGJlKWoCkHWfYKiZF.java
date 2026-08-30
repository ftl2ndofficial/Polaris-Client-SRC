package polaris.core;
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


import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderPipeline.Snippet;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.VertexFormat.DrawMode;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.gl.UniformType;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.util.Identifier;
import net.minecraft.client.gui.DrawContext;
import org.joml.Matrix3x2f;
import org.lwjgl.system.MemoryStack;
import polaris.mixin.accessor.GuiGraphicsExtractorAccessor;

@SRt3sbY
public final class ZFGJlKWoCkHWfYKiZF implements AutoCloseable {
   public static final int FLOATS_PER_PARAM = 4;
   public static final RenderPipeline SHINE_PIPELINE = RenderPipeline.builder(new Snippet[0])
      .withLocation(TbJVNGV("pipeline/shine"))
      .withVertexShader(TbJVNGV("ui/shine/shine"))
      .withFragmentShader(TbJVNGV("ui/shine/shine"))
      .withVertexFormat(VertexFormats.POSITION_TEXTURE, DrawMode.QUADS)
      .withBlend(BlendFunction.TRANSLUCENT)
      .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
      .withCull(false)
      .withUniform("DynamicTransforms", UniformType.UNIFORM_BUFFER)
      .withUniform("Projection", UniformType.UNIFORM_BUFFER)
      .withUniform("ShineParamsArray", UniformType.UNIFORM_BUFFER)
      .build();
   public final List<bMRVQiGTxQKF12o> preparedShines = new ArrayList<>(64);
   public static volatile ZFGJlKWoCkHWfYKiZF instance;
   public GpuBuffer paramsBuffer;
   public DrawContext activeGraphics;
   public static final int MAX_SHINES = 512;
   public boolean paramsDirty = true;
   public static final int PARAMS_PER_SHINE = 4;
   public static final int UNIFORM_BYTES = 32768;

   public ZFGJlKWoCkHWfYKiZF() {
   }

   public void beginFrame(DrawContext var1) {
      this.activeGraphics = var1;
   }

   public static void closeInstance() {
      ZFGJlKWoCkHWfYKiZF var0 = instance;
      if (var0 != null) {
         var0.close();
         instance = null;
      }
   }

   public void HTu6CMehTk() {
      if (this.paramsBuffer != null) {
         this.paramsBuffer.close();
         this.paramsBuffer = null;
      }
   }

   public void flush() {
      this.activeGraphics = null;
   }

   public static ZFGJlKWoCkHWfYKiZF getInstance() {
      ZFGJlKWoCkHWfYKiZF var0 = instance;
      if (var0 == null) {
         synchronized (ZFGJlKWoCkHWfYKiZF.class) {
            var0 = instance;
            if (var0 == null) {
               var0 = new ZFGJlKWoCkHWfYKiZF();
               instance = var0;
            }
         }
      }

      return var0;
   }

   public void vzTdFqgEVM(DrawContext var1, bMRVQiGTxQKF12o var2) {
      if (var1 != null && var2 != null && var2.visible()) {
         try {
            Matrix3x2f var3 = kGFfU7tSDUVk.pose(var1);
            ((GuiGraphicsExtractorAccessor)var1).cataclysm$getGuiRenderState().addSimpleElement(new LXMPnJjbJZ8p84lqJ(var3, var2, xIowZV9SYX0UZEsris.current()));
         } catch (RuntimeException var4) {
         }
      }
   }

   public boolean reserve(bMRVQiGTxQKF12o var1) {
      if (this.preparedShines.size() == 512) {
         return false;
      }

      this.preparedShines.add(var1);
      this.paramsDirty = true;
      return true;
   }

   public ByteBuffer VdeGBz(MemoryStack var1, List<bMRVQiGTxQKF12o> var2) {
      int var3 = Math.max(1, var2.size()) * 4 * 4 * 4;
      ByteBuffer var4 = var1.calloc(var3);

      for (int var5 = 0; var5 < var2.size(); var5++) {
         bMRVQiGTxQKF12o var6 = (bMRVQiGTxQKF12o)var2.get(var5);
         int var7 = var5 * 4 * 4 * 4;
         var4.putFloat(var7, var6.radiusTopLeft());
         var4.putFloat(var7 + 4, var6.radiusTopRight());
         var4.putFloat(var7 + 8, var6.radiusBottomRight());
         var4.putFloat(var7 + 12, var6.radiusBottomLeft());
         var4.putFloat(var7 + 16, var6.width());
         var4.putFloat(var7 + 20, var6.height());
         var4.putFloat(var7 + 24, var6.smoothness());
         var4.putFloat(var7 + 28, var6.progress());
         var4.putFloat(var7 + 32, var6.dirX());
         var4.putFloat(var7 + 36, var6.dirY());
         var4.putFloat(var7 + 40, var6.bandWidth());
         var4.putFloat(var7 + 44, var6.intensity());
         Ghgptg(var4, var7 + 48, var6.color());
      }

      var4.position(0);
      return var4;
   }

   public void beginGuiFrame() {
      this.preparedShines.clear();
      this.paramsDirty = false;
   }

   public void enqueue(bMRVQiGTxQKF12o var1) {
      this.vzTdFqgEVM(this.activeGraphics, var1);
   }

   public void prepareBuffers() {
      if (!this.preparedShines.isEmpty() && this.paramsDirty) {
         GpuBuffer var1 = this.WDduUrgiRI();
         if (var1 != null) {
            try {
               MemoryStack var2 = MemoryStack.stackPush();

               try {
                  ByteBuffer var3 = this.VdeGBz(var2, this.preparedShines);
                  RenderSystem.getDevice().createCommandEncoder().writeToBuffer(var1.slice(0L, var3.remaining()), var3);
                  this.paramsDirty = false;
               } catch (Throwable var6) {
                  if (var2 != null) {
                     try {
                        var2.close();
                     } catch (Throwable var5) {
                        var6.addSuppressed(var5);
                     }
                  }

                  throw var6;
               }

               if (var2 != null) {
                  var2.close();
               }
            } catch (RuntimeException var7) {
               this.paramsDirty = true;
            }
         }
      }
   }

   @Override
   public void close() {
      this.preparedShines.clear();
      this.activeGraphics = null;
      this.HTu6CMehTk();
   }

   public static void Ghgptg(ByteBuffer var0, int var1, int var2) {
      var0.putFloat(var1, (var2 >>> 16 & 0xFF) / 255.0F);
      var0.putFloat(var1 + 4, (var2 >>> 8 & 0xFF) / 255.0F);
      var0.putFloat(var1 + 8, (var2 & 0xFF) / 255.0F);
      var0.putFloat(var1 + 12, (var2 >>> 24 & 0xFF) / 255.0F);
   }

   public GpuBuffer WDduUrgiRI() {
      if (this.paramsBuffer != null && !this.paramsBuffer.isClosed() && this.paramsBuffer.size() >= 32768L) {
         return this.paramsBuffer;
      }

      this.HTu6CMehTk();

      try {
         this.paramsBuffer = RenderSystem.getDevice().createBuffer(() -> "cataclysm_shine_params", 136, 32768L);
         return this.paramsBuffer;
      } catch (RuntimeException var2) {
         return null;
      }
   }

   public void bindParams(RenderPass var1) {
      if (var1 != null && !this.preparedShines.isEmpty()) {
         GpuBuffer var2 = this.QgX53iS7Ee();
         if (var2 != null) {
            var1.setUniform("ShineParamsArray", var2);
         }
      }
   }

   public static Identifier TbJVNGV(String var0) {
      return Identifier.of("cataclysm", var0);
   }

   public boolean isShinePipeline(RenderPipeline var1) {
      return var1 == SHINE_PIPELINE;
   }

   public GpuBuffer QgX53iS7Ee() {
      if (!this.paramsDirty && this.paramsBuffer != null) {
         return this.paramsBuffer;
      }

      this.prepareBuffers();
      if (!this.paramsDirty && this.paramsBuffer != null) {
         return this.paramsBuffer;
      }

      this.HTu6CMehTk();
      MemoryStack var1 = MemoryStack.stackPush();

      GpuBuffer var3;
      try {
         ByteBuffer var2 = this.VdeGBz(var1, this.preparedShines);
         this.paramsBuffer = RenderSystem.getDevice().createBuffer(() -> "cataclysm_shine_params", 128, var2);
         this.paramsDirty = false;
         var3 = this.paramsBuffer;
      } catch (Throwable var5) {
         if (var1 != null) {
            try {
               var1.close();
            } catch (Throwable var4) {
               var5.addSuppressed(var4);
            }
         }

         throw var5;
      }

      if (var1 != null) {
         var1.close();
      }

      return var3;
   }
}
