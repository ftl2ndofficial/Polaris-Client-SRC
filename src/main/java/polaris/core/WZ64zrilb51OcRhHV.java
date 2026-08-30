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

@nGBvL
public final class WZ64zrilb51OcRhHV {
   public static final Matrix4f combinedMatrix = new Matrix4f();
   public static final int MAX_VERTICES = 16384;
   public static final int VERTEX_STRIDE = 5;
   private static final float[] vertices = new float[81920];
   public static final int UNIFORM_SIZE = 128;
   public static GpuBuffer vertexBuffer;
   public static final int SPARKLE_DATA_SIZE = 48;
   public static int vertexCount;
   public static final Matrix4f identityMatrix = new Matrix4f();
   public static GpuBuffer uniformBuffer;
   public static RenderPipeline pipeline;
   public static final int VERTEX_SIZE = 24;
   public static final MinecraftClient mc = MinecraftClient.getInstance();
   public static GpuBuffer sparkleDataBuffer;
   public static boolean disabledAfterError;
   public static final Matrix4f projectionMatrix = new Matrix4f();
   public static final Matrix4f viewMatrix = new Matrix4f();

   public WZ64zrilb51OcRhHV() {
   }

   public static void begin() {
      if (!disabledAfterError) {
         if (pipeline == null) {
            init();
         }

         vertexCount = 0;
      }
   }

   public static void al1X5l(ByteBuffer var0, Matrix4f var1) {
      var0.putFloat(var1.m00()).putFloat(var1.m01()).putFloat(var1.m02()).putFloat(var1.m03());
      var0.putFloat(var1.m10()).putFloat(var1.m11()).putFloat(var1.m12()).putFloat(var1.m13());
      var0.putFloat(var1.m20()).putFloat(var1.m21()).putFloat(var1.m22()).putFloat(var1.m23());
      var0.putFloat(var1.m30()).putFloat(var1.m31()).putFloat(var1.m32()).putFloat(var1.m33());
   }

   public static void FQkdcL(float var0, float var1, float var2, float var3, float var4) {
      if (vertexCount < 16384 && Float.isFinite(var0) && Float.isFinite(var1) && Float.isFinite(var2) && Float.isFinite(var3) && Float.isFinite(var4)) {
         int var5 = vertexCount++ * 5;
         vertices[var5] = var0;
         vertices[var5 + 1] = var1;
         vertices[var5 + 2] = var2;
         vertices[var5 + 3] = var3;
         vertices[var5 + 4] = var4;
      }
   }

   public static boolean ySr0ciM(Matrix4f var0) {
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

   public static void QD6od0mZWLrG(ByteBuffer var0, int var1, float var2) {
      float var3 = (var1 >> 16 & 0xFF) / 255.0F;
      float var4 = (var1 >> 8 & 0xFF) / 255.0F;
      float var5 = (var1 & 0xFF) / 255.0F;
      var0.putFloat(var3).putFloat(var4).putFloat(var5).putFloat(var2);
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
               .withLocation(Identifier.of("cataclysm", "pipeline/world/starsparkle"))
               .withVertexShader(Identifier.of("cataclysm", "world/shared/particle_billboard"))
               .withFragmentShader(Identifier.of("cataclysm", "world/starsparkle/starsparkle"))
               .withVertexFormat(var0, DrawMode.TRIANGLES)
               .withUniform("Uniforms", UniformType.UNIFORM_BUFFER)
               .withUniform("SparkleData", UniformType.UNIFORM_BUFFER)
               .withBlend(BlendFunction.TRANSLUCENT)
               .withDepthTestFunction(DepthTestFunction.LEQUAL_DEPTH_TEST)
               .withDepthWrite(false)
               .withCull(false)
               .build();
            uniformBuffer = RenderSystem.getDevice().createBuffer(() -> "StarSparkle3D Uniforms", 136, 128L);
            sparkleDataBuffer = RenderSystem.getDevice().createBuffer(() -> "StarSparkle3D Data", 136, 48L);
            vertexBuffer = RenderSystem.getDevice().createBuffer(() -> "StarSparkle3D Vertices", 40, 393216L);
         } catch (Exception var1) {
            disabledAfterError = true;
         }
      }
   }

   public static void setMatrices(Matrix4f var0, Matrix4f var1) {
      projectionMatrix.set(var0);
      viewMatrix.set(var1);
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
      OjfKNSEf(var8, var9, var10, var11, var9, var10, var11, var9, var13, var8, var9, var13);
      OjfKNSEf(var8, var12, var10, var8, var12, var13, var11, var12, var13, var11, var12, var10);
      OjfKNSEf(var8, var9, var10, var8, var12, var10, var11, var12, var10, var11, var9, var10);
      OjfKNSEf(var8, var9, var13, var11, var9, var13, var11, var12, var13, var8, var12, var13);
      OjfKNSEf(var8, var9, var10, var8, var9, var13, var8, var12, var13, var8, var12, var10);
      OjfKNSEf(var11, var9, var10, var11, var12, var10, var11, var12, var13, var11, var9, var13);
   }

   public static void OjfKNSEf(
      float var0, float var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8, float var9, float var10, float var11
   ) {
      FQkdcL(var0, var1, var2, 0.0F, 0.0F);
      FQkdcL(var3, var4, var5, 1.0F, 0.0F);
      FQkdcL(var6, var7, var8, 1.0F, 1.0F);
      FQkdcL(var0, var1, var2, 0.0F, 0.0F);
      FQkdcL(var6, var7, var8, 1.0F, 1.0F);
      FQkdcL(var9, var10, var11, 0.0F, 1.0F);
   }

   public static void end(int var0, int var1, float var2, float var3, float var4, float var5) {
      if (!disabledAfterError) {
         if (pipeline != null && vertexCount != 0 && uniformBuffer != null && sparkleDataBuffer != null && vertexBuffer != null) {
            if (Float.isFinite(var2) && Float.isFinite(var3) && Float.isFinite(var4) && Float.isFinite(var5)) {
               int var6 = Math.min(vertexCount, 16384);
               Matrix4f var7 = combinedMatrix.set(projectionMatrix).mul(viewMatrix);
               if (!ySr0ciM(var7)) {
                  vertexCount = 0;
               } else {
                  var2 = Math.clamp(var2, 0.0F, 1.0F);
                  var3 = Math.clamp(var3, 0.0F, 2.0F);
                  var5 = Math.clamp(var5, 0.05F, 6.0F);
                  ByteBuffer var8 = MemoryUtil.memAlloc(128);
                  al1X5l(var8, var7);
                  al1X5l(var8, identityMatrix);
                  var8.flip();
                  ByteBuffer var9 = MemoryUtil.memAlloc(48);
                  QD6od0mZWLrG(var9, var0, var2);
                  QD6od0mZWLrG(var9, var1, var3);
                  var9.putFloat(var4).putFloat(var5).putFloat(0.0F).putFloat(0.0F);
                  var9.flip();
                  ByteBuffer var10 = MemoryUtil.memAlloc(var6 * 24);

                  for (int var11 = 0; var11 < var6; var11++) {
                     int var12 = var11 * 5;
                     var10.putFloat(vertices[var12]).putFloat(vertices[var12 + 1]).putFloat(vertices[var12 + 2]);
                     var10.putInt(-1);
                     var10.putFloat(vertices[var12 + 3]).putFloat(vertices[var12 + 4]);
                  }

                  var10.flip();

                  label128: {
                     try {
                        CommandEncoder var28 = RenderSystem.getDevice().createCommandEncoder();
                        var28.writeToBuffer(uniformBuffer.slice(), var8);
                        var28.writeToBuffer(sparkleDataBuffer.slice(), var9);
                        var28.writeToBuffer(vertexBuffer.slice(), var10);
                        Framebuffer var29 = mc.getFramebuffer();
                        if (var29 != null && var29.getColorAttachmentView() != null && var29.getDepthAttachmentView() != null) {
                           RenderPass var13 = var28.createRenderPass(
                              () -> "StarSparkle3D",
                              var29.getColorAttachmentView(),
                              OptionalInt.empty(),
                              var29.getDepthAttachmentView(),
                              OptionalDouble.empty()
                           );

                           try {
                              var13.setPipeline(pipeline);
                              var13.setUniform("Uniforms", uniformBuffer);
                              var13.setUniform("SparkleData", sparkleDataBuffer);
                              var13.setVertexBuffer(0, vertexBuffer);
                              var13.draw(0, var6);
                           } catch (Throwable var22) {
                              if (var13 != null) {
                                 try {
                                    var13.close();
                                 } catch (Throwable var21) {
                                    var22.addSuppressed(var21);
                                 }
                              }

                              throw var22;
                           }

                           if (var13 != null) {
                              var13.close();
                           }
                           break label128;
                        }

                        vertexCount = 0;
                     } catch (Throwable var23) {
                        disabledAfterError = true;
                        break label128;
                     } finally {
                        MemoryUtil.memFree(var8);
                        MemoryUtil.memFree(var9);
                        MemoryUtil.memFree(var10);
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
   }
}
