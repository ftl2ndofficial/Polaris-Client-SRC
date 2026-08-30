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
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.VertexFormat;
import com.mojang.blaze3d.vertex.VertexFormatElement;
import com.mojang.blaze3d.vertex.VertexFormat.DrawMode;
import java.nio.ByteBuffer;
import java.util.OptionalDouble;
import java.util.OptionalInt;
import net.minecraft.client.gl.UniformType;
import net.minecraft.client.gl.Framebuffer;
import net.minecraft.util.Identifier;
import org.joml.Matrix4f;
import org.lwjgl.system.MemoryUtil;

@dtp3NYrM8Z
@VaQXV
@SRt3sbY
@nGBvL
public final class qicniQvgWn8 {
   public static GpuBuffer uniformBuffer;
   public static final Matrix4f combined = new Matrix4f();
   public static final int VERTEX_SIZE = 24;
   public static long lastNanos;
   public static final int UNIFORM_SIZE = 112;
   public static boolean disabledAfterError;
   private static final float[] QUAD = new float[]{
      -1.0F, -1.0F, 0.0F, 0.0F, 1.0F, -1.0F, 1.0F, 0.0F, 1.0F, 1.0F, 1.0F, 1.0F, -1.0F, -1.0F, 0.0F, 0.0F, 1.0F, 1.0F, 1.0F, 1.0F, -1.0F, 1.0F, 0.0F, 1.0F
   };
   public static final int VERTEX_COUNT = 6;
   public static RenderPipeline pipeline;
   public static GpuBuffer vertexBuffer;
   public static double animationTime;

   public qicniQvgWn8() {
   }

   public static void YbuiMmCp1n6() {
      if (pipeline == null) {
         try {
            VertexFormat var0 = VertexFormat.builder()
               .add("inPosition", VertexFormatElement.POSITION)
               .add("inColor", VertexFormatElement.COLOR)
               .add("inUV", VertexFormatElement.UV)
               .build();
            pipeline = RenderPipeline.builder(new Snippet[0])
               .withLocation(Identifier.of("cataclysm", "pipeline/world/skyshader"))
               .withVertexShader(Identifier.of("cataclysm", "world/skyshader/fullscreen"))
               .withFragmentShader(Identifier.of("cataclysm", "world/skyshader/skyshader"))
               .withVertexFormat(var0, DrawMode.TRIANGLES)
               .withUniform("SkyData", UniformType.UNIFORM_BUFFER)
               .withBlend(BlendFunction.TRANSLUCENT)
               .withDepthTestFunction(DepthTestFunction.LEQUAL_DEPTH_TEST)
               .withDepthWrite(false)
               .withCull(false)
               .build();
            uniformBuffer = RenderSystem.getDevice().createBuffer(() -> "SkyShader3D Uniforms", 136, 112L);
            vertexBuffer = RenderSystem.getDevice().createBuffer(() -> "SkyShader3D Vertices", 40, 144L);
            ByteBuffer var1 = MemoryUtil.memAlloc(144);

            for (int var2 = 0; var2 < 6; var2++) {
               int var3 = var2 * 4;
               var1.putFloat(QUAD[var3]).putFloat(QUAD[var3 + 1]).putFloat(1.0F);
               var1.putInt(-1);
               var1.putFloat(QUAD[var3 + 2]).putFloat(QUAD[var3 + 3]);
            }

            var1.flip();
            RenderSystem.getDevice().createCommandEncoder().writeToBuffer(vertexBuffer.slice(), var1);
            MemoryUtil.memFree(var1);
         } catch (Throwable var4) {
            var4.printStackTrace();
            disabledAfterError = true;
         }
      }
   }

   public static void wQLk01W(ByteBuffer var0, Matrix4f var1) {
      var0.putFloat(var1.m00()).putFloat(var1.m01()).putFloat(var1.m02()).putFloat(var1.m03());
      var0.putFloat(var1.m10()).putFloat(var1.m11()).putFloat(var1.m12()).putFloat(var1.m13());
      var0.putFloat(var1.m20()).putFloat(var1.m21()).putFloat(var1.m22()).putFloat(var1.m23());
      var0.putFloat(var1.m30()).putFloat(var1.m31()).putFloat(var1.m32()).putFloat(var1.m33());
   }

   public static void render(Matrix4f var0, Matrix4f var1, Framebuffer var2, int var3, int var4, int var5, float var6, float var7) {
      if (!disabledAfterError) {
         if (pipeline == null) {
            YbuiMmCp1n6();
         }

         if (pipeline != null && uniformBuffer != null && vertexBuffer != null) {
            if (var2 != null && var2.getColorAttachmentView() != null && var2.getDepthAttachmentView() != null) {
               long var8 = System.nanoTime();
               if (lastNanos != 0L) {
                  double var10 = (var8 - lastNanos) / 1.0E9;
                  animationTime = animationTime + Math.clamp(var10, 0.0, 0.1) * Math.max(var6, 0.0F);
               }

               lastNanos = var8;
               float var34 = (float)animationTime;
               combined.set(var0).mul(var1);
               Matrix4f var11 = new Matrix4f(combined);

               try {
                  var11.invert();
               } catch (Throwable var30) {
                  return;
               }

               if (l4PGtj8IwBQ(var11)) {
                  ByteBuffer var12 = MemoryUtil.memAlloc(112);
                  wQLk01W(var12, var11);
                  float var13 = (var4 >> 16 & 0xFF) / 255.0F;
                  float var14 = (var4 >> 8 & 0xFF) / 255.0F;
                  float var15 = (var4 & 0xFF) / 255.0F;
                  var12.putFloat(var13).putFloat(var14).putFloat(var15).putFloat(1.0F);
                  float var16 = (var5 >> 16 & 0xFF) / 255.0F;
                  float var17 = (var5 >> 8 & 0xFF) / 255.0F;
                  float var18 = (var5 & 0xFF) / 255.0F;
                  var12.putFloat(var16).putFloat(var17).putFloat(var18).putFloat(1.0F);
                  var12.putFloat(var34).putFloat(var3).putFloat(Math.clamp(var7, 0.0F, 1.0F)).putFloat(0.0F);
                  var12.flip();

                  try {
                     CommandEncoder var19 = RenderSystem.getDevice().createCommandEncoder();
                     var19.writeToBuffer(uniformBuffer.slice(), var12);
                     RenderPass var20 = var19.createRenderPass(
                        () -> "SkyShader3D",
                        var2.getColorAttachmentView(),
                        OptionalInt.empty(),
                        var2.getDepthAttachmentView(),
                        OptionalDouble.empty()
                     );

                     try {
                        var20.setPipeline(pipeline);
                        var20.setUniform("SkyData", uniformBuffer);
                        var20.setVertexBuffer(0, vertexBuffer);
                        var20.draw(0, 6);
                     } catch (Throwable var31) {
                        if (var20 != null) {
                           try {
                              var20.close();
                           } catch (Throwable var29) {
                              var31.addSuppressed(var29);
                           }
                        }

                        throw var31;
                     }

                     if (var20 != null) {
                        var20.close();
                     }
                  } catch (Throwable var32) {
                     disabledAfterError = true;
                  } finally {
                     MemoryUtil.memFree(var12);
                  }
               }
            }
         }
      }
   }

   public static boolean l4PGtj8IwBQ(Matrix4f var0) {
      return Float.isFinite(var0.m00())
         && Float.isFinite(var0.m01())
         && Float.isFinite(var0.m02())
         && Float.isFinite(var0.m03())
         && Float.isFinite(var0.m10())
         && Float.isFinite(var0.m11())
         && Float.isFinite(var0.m12())
         && Float.isFinite(var0.m13())
         && Float.isFinite(var0.m20())
         && Float.isFinite(var0.m21())
         && Float.isFinite(var0.m22())
         && Float.isFinite(var0.m23())
         && Float.isFinite(var0.m30())
         && Float.isFinite(var0.m31())
         && Float.isFinite(var0.m32())
         && Float.isFinite(var0.m33());
   }
}
