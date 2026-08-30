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
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import net.minecraft.client.gl.Framebuffer;
import net.minecraft.util.Identifier;
import net.minecraft.client.MinecraftClient;
import org.joml.Matrix4f;
import org.lwjgl.system.MemoryUtil;

@Ml5nP
@dtp3NYrM8Z
@nGBvL
public final class SR6rsMZhryt {
   public static RenderPipeline pipeline;
   private static final float[] vertices = new float[40960];
   public static GpuBuffer vertexBuffer;
   public static GpuBuffer uniformBuffer;
   public static boolean disabledAfterError;
   public static GpuBuffer outlineDataBuffer;
   public static final int MAX_VERTICES = 8192;
   public static final MinecraftClient mc = MinecraftClient.getInstance();
   public static final int VERTEX_STRIDE = 5;
   public static final Matrix4f projectionMatrix = new Matrix4f();
   public static final Matrix4f identityMatrix = new Matrix4f();
   public static double animationTime;
   public static final int UNIFORM_SIZE = 128;
   public static final Matrix4f combinedMatrix = new Matrix4f();
   public static long lastNanos;
   public static final Matrix4f viewMatrix = new Matrix4f();
   public static final int OUTLINE_DATA_SIZE = 32;
   public static int vertexCount;
   public static final int VERTEX_SIZE = 24;

   public SR6rsMZhryt() {
   }

   public static void aFW1Ff(float var0, float var1, float var2, float var3, float var4) {
      if (vertexCount < 8192 && Float.isFinite(var0) && Float.isFinite(var1) && Float.isFinite(var2)) {
         int var5 = vertexCount++ * 5;
         vertices[var5] = var0;
         vertices[var5 + 1] = var1;
         vertices[var5 + 2] = var2;
         vertices[var5 + 3] = var3;
         vertices[var5 + 4] = var4;
      }
   }

   public static void init() {
      if (pipeline == null) {
         try {
            VertexFormat var0 = VertexFormat.builder()
               .add("inPosition", VertexFormatElement.POSITION)
               .add("inColor", VertexFormatElement.COLOR)
               .add("inUV", VertexFormatElement.UV)
               .build();
            pipeline = RenderPipeline.builder(new Snippet[0])
               .withLocation(Identifier.of("cataclysm", "pipeline/world/blockoutline"))
               .withVertexShader(Identifier.of("cataclysm", "world/shared/particle_billboard"))
               .withFragmentShader(Identifier.of("cataclysm", "world/blockoutline/blockoutline"))
               .withVertexFormat(var0, DrawMode.TRIANGLES)
               .withUniform("Uniforms", UniformType.UNIFORM_BUFFER)
               .withUniform("OutlineData", UniformType.UNIFORM_BUFFER)
               .withBlend(BlendFunction.TRANSLUCENT)
               .withDepthTestFunction(DepthTestFunction.LEQUAL_DEPTH_TEST)
               .withDepthWrite(false)
               .withCull(false)
               .build();
            uniformBuffer = RenderSystem.getDevice().createBuffer(() -> "BlockOutline3D Uniforms", 136, 128L);
            outlineDataBuffer = RenderSystem.getDevice().createBuffer(() -> "BlockOutline3D Data", 136, 32L);
            vertexBuffer = RenderSystem.getDevice().createBuffer(() -> "BlockOutline3D Vertices", 40, 196608L);
         } catch (Throwable var1) {
            var1.printStackTrace();
            disabledAfterError = true;
         }
      }
   }

   public static void hwPE1HhS(ByteBuffer var0, Matrix4f var1) {
      var0.putFloat(var1.m00()).putFloat(var1.m01()).putFloat(var1.m02()).putFloat(var1.m03());
      var0.putFloat(var1.m10()).putFloat(var1.m11()).putFloat(var1.m12()).putFloat(var1.m13());
      var0.putFloat(var1.m20()).putFloat(var1.m21()).putFloat(var1.m22()).putFloat(var1.m23());
      var0.putFloat(var1.m30()).putFloat(var1.m31()).putFloat(var1.m32()).putFloat(var1.m33());
   }

   public static boolean gGpMqdU(Matrix4f var0) {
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

   public static void setMatrices(Matrix4f var0, Matrix4f var1) {
      projectionMatrix.set(var0);
      viewMatrix.set(var1);
   }

   public static void end(float var0, float var1, int var2, float var3) {
      if (!disabledAfterError) {
         if (pipeline != null && vertexCount != 0 && uniformBuffer != null && outlineDataBuffer != null && vertexBuffer != null) {
            long var4 = System.nanoTime();
            if (lastNanos != 0L) {
               double var6 = (var4 - lastNanos) / 1.0E9;
               animationTime = animationTime + Math.clamp(var6, 0.0, 0.1) * Math.max(var1, 0.0F);
            }

            lastNanos = var4;
            int var30 = Math.min(vertexCount, 8192);
            Matrix4f var7 = combinedMatrix.set(projectionMatrix).mul(viewMatrix);
            if (!gGpMqdU(var7)) {
               vertexCount = 0;
            } else {
               ByteBuffer var8 = MemoryUtil.memAlloc(128);
               hwPE1HhS(var8, var7);
               hwPE1HhS(var8, identityMatrix);
               var8.flip();
               Framebuffer var9 = mc.getFramebuffer();
               float var10 = var9 != null ? var9.textureWidth : 1920.0F;
               float var11 = var9 != null ? var9.textureHeight : 1080.0F;
               ByteBuffer var12 = MemoryUtil.memAlloc(32);
               var12.putFloat(var10).putFloat(var11).putFloat((float)animationTime).putFloat(Math.clamp(var0, 0.0F, 1.0F));
               float var13 = (var2 >> 16 & 0xFF) / 255.0F;
               float var14 = (var2 >> 8 & 0xFF) / 255.0F;
               float var15 = (var2 & 0xFF) / 255.0F;
               var12.putFloat(var13).putFloat(var14).putFloat(var15).putFloat(Math.clamp(var3, 0.0F, 1.0F));
               var12.flip();
               ByteBuffer var16 = MemoryUtil.memAlloc(var30 * 24);

               for (int var17 = 0; var17 < var30; var17++) {
                  int var18 = var17 * 5;
                  var16.putFloat(vertices[var18]).putFloat(vertices[var18 + 1]).putFloat(vertices[var18 + 2]);
                  var16.putInt(-1);
                  var16.putFloat(vertices[var18 + 3]).putFloat(vertices[var18 + 4]);
               }

               var16.flip();

               label138: {
                  try {
                     CommandEncoder var31 = RenderSystem.getDevice().createCommandEncoder();
                     var31.writeToBuffer(uniformBuffer.slice(), var8);
                     var31.writeToBuffer(outlineDataBuffer.slice(), var12);
                     var31.writeToBuffer(vertexBuffer.slice(), var16);
                     if (var9 != null && var9.getColorAttachmentView() != null && var9.getDepthAttachmentView() != null) {
                        RenderPass var32 = var31.createRenderPass(
                           () -> "BlockOutline3D",
                           var9.getColorAttachmentView(),
                           OptionalInt.empty(),
                           var9.getDepthAttachmentView(),
                           OptionalDouble.empty()
                        );

                        try {
                           var32.setPipeline(pipeline);
                           var32.setUniform("Uniforms", uniformBuffer);
                           var32.setUniform("OutlineData", outlineDataBuffer);
                           var32.setVertexBuffer(0, vertexBuffer);
                           var32.draw(0, var30);
                        } catch (Throwable var27) {
                           if (var32 != null) {
                              try {
                                 var32.close();
                              } catch (Throwable var26) {
                                 var27.addSuppressed(var26);
                              }
                           }

                           throw var27;
                        }

                        if (var32 != null) {
                           var32.close();
                        }
                        break label138;
                     }

                     vertexCount = 0;
                  } catch (Throwable var28) {
                     disabledAfterError = true;
                     break label138;
                  } finally {
                     MemoryUtil.memFree(var8);
                     MemoryUtil.memFree(var12);
                     MemoryUtil.memFree(var16);
                  }

                  return;
               }

               vertexCount = 0;
            }
         } else {
            vertexCount = 0;
         }
      }
   }

   public static void begin() {
      if (!disabledAfterError) {
         if (pipeline == null) {
            init();
         }

         vertexCount = 0;
      }
   }

   public static void box(Box var0) {
      float var1 = (float)var0.minX;
      float var2 = (float)var0.minY;
      float var3 = (float)var0.minZ;
      float var4 = (float)var0.maxX;
      float var5 = (float)var0.maxY;
      float var6 = (float)var0.maxZ;
      Vec3d var7 = mc.gameRenderer.getCamera().getCameraPos();
      float var8 = (float)(var1 - var7.x);
      float var9 = (float)(var2 - var7.y);
      float var10 = (float)(var3 - var7.z);
      float var11 = (float)(var4 - var7.x);
      float var12 = (float)(var5 - var7.y);
      float var13 = (float)(var6 - var7.z);
      fie93CtMCvb(var8, var9, var10, var11, var9, var10, var11, var9, var13, var8, var9, var13);
      fie93CtMCvb(var8, var12, var10, var8, var12, var13, var11, var12, var13, var11, var12, var10);
      fie93CtMCvb(var8, var9, var10, var8, var12, var10, var11, var12, var10, var11, var9, var10);
      fie93CtMCvb(var8, var9, var13, var11, var9, var13, var11, var12, var13, var8, var12, var13);
      fie93CtMCvb(var8, var9, var10, var8, var9, var13, var8, var12, var13, var8, var12, var10);
      fie93CtMCvb(var11, var9, var10, var11, var12, var10, var11, var12, var13, var11, var9, var13);
   }

   public static void fie93CtMCvb(
      float var0, float var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8, float var9, float var10, float var11
   ) {
      aFW1Ff(var0, var1, var2, 0.0F, 0.0F);
      aFW1Ff(var3, var4, var5, 1.0F, 0.0F);
      aFW1Ff(var6, var7, var8, 1.0F, 1.0F);
      aFW1Ff(var0, var1, var2, 0.0F, 0.0F);
      aFW1Ff(var6, var7, var8, 1.0F, 1.0F);
      aFW1Ff(var9, var10, var11, 0.0F, 1.0F);
   }
}
