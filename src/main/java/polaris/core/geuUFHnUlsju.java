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
@dtp3NYrM8Z
public class geuUFHnUlsju {
   public static final Matrix4f identityMatrix = new Matrix4f();
   public static final int VERTEX_SIZE = 24;
   public static final int MAX_VERTICES = 16384;
   public static GpuBuffer vertexBuffer;
   private static final float[] vertices = new float[81920];
   public static int vertexCount;
   public static final Matrix4f combinedMatrix = new Matrix4f();
   public static GpuBuffer waterDataBuffer;
   public static final Matrix4f viewMatrix = new Matrix4f();
   public static final Matrix4f projectionMatrix = new Matrix4f();
   public static final MinecraftClient mc = MinecraftClient.getInstance();
   public static boolean disabledAfterError;
   public static GpuBuffer uniformBuffer;
   public static final int UNIFORM_SIZE = 128;
   public static final int WATER_DATA_SIZE = 80;
   public static RenderPipeline pipeline;
   public static final int VERTEX_STRIDE = 5;

   public static void end(int var0, int var1, float var2, float var3, float var4) {
      if (!disabledAfterError) {
         if (pipeline != null && vertexCount != 0 && uniformBuffer != null && waterDataBuffer != null && vertexBuffer != null) {
            if (Float.isFinite(var2) && Float.isFinite(var3) && Float.isFinite(var4)) {
               var2 = Math.clamp(var2, 0.0F, 1.0F);
               var4 = Math.clamp(var4, 0.05F, 4.0F);
               int var5 = Math.min(vertexCount, 16384);
               Matrix4f var6 = combinedMatrix.set(projectionMatrix).mul(viewMatrix);
               if (!XUPvj4WG4(var6)) {
                  vertexCount = 0;
               } else {
                  ByteBuffer var7 = MemoryUtil.memAlloc(128);
                  mHJqiBcjR5H(var7, var6);
                  mHJqiBcjR5H(var7, identityMatrix);
                  var7.flip();
                  ByteBuffer var8 = MemoryUtil.memAlloc(80);
                  float var9 = (var0 >> 16 & 0xFF) / 255.0F;
                  float var10 = (var0 >> 8 & 0xFF) / 255.0F;
                  float var11 = (var0 & 0xFF) / 255.0F;
                  var8.putFloat(var9).putFloat(var10).putFloat(var11).putFloat(var2);
                  float var12 = (var1 >> 16 & 0xFF) / 255.0F;
                  float var13 = (var1 >> 8 & 0xFF) / 255.0F;
                  float var14 = (var1 & 0xFF) / 255.0F;
                  var8.putFloat(var12).putFloat(var13).putFloat(var14).putFloat(var4);
                  var8.putFloat(var3);
                  var8.flip();
                  ByteBuffer var15 = MemoryUtil.memAlloc(var5 * 24);

                  for (int var16 = 0; var16 < var5; var16++) {
                     int var17 = var16 * 5;
                     var15.putFloat(vertices[var17]).putFloat(vertices[var17 + 1]).putFloat(vertices[var17 + 2]);
                     var15.putInt(-1);
                     var15.putFloat(vertices[var17 + 3]).putFloat(vertices[var17 + 4]);
                  }

                  var15.flip();

                  label126: {
                     try {
                        CommandEncoder var32 = RenderSystem.getDevice().createCommandEncoder();
                        var32.writeToBuffer(uniformBuffer.slice(), var7);
                        var32.writeToBuffer(waterDataBuffer.slice(), var8);
                        var32.writeToBuffer(vertexBuffer.slice(), var15);
                        Framebuffer var33 = mc.getFramebuffer();
                        if (var33 != null && var33.getColorAttachmentView() != null && var33.getDepthAttachmentView() != null) {
                           RenderPass var18 = var32.createRenderPass(
                              () -> "WaterCaustic3D",
                              var33.getColorAttachmentView(),
                              OptionalInt.empty(),
                              var33.getDepthAttachmentView(),
                              OptionalDouble.empty()
                           );

                           try {
                              var18.setPipeline(pipeline);
                              var18.setUniform("Uniforms", uniformBuffer);
                              var18.setUniform("WaterData", waterDataBuffer);
                              var18.setVertexBuffer(0, vertexBuffer);
                              var18.draw(0, var5);
                           } catch (Throwable var27) {
                              if (var18 != null) {
                                 try {
                                    var18.close();
                                 } catch (Throwable var26) {
                                    var27.addSuppressed(var26);
                                 }
                              }

                              throw var27;
                           }

                           if (var18 != null) {
                              var18.close();
                           }
                           break label126;
                        }

                        vertexCount = 0;
                     } catch (Throwable var28) {
                        disabledAfterError = true;
                        break label126;
                     } finally {
                        MemoryUtil.memFree(var7);
                        MemoryUtil.memFree(var8);
                        MemoryUtil.memFree(var15);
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

   public static void end(int var0, float var1, float var2, float var3) {
      end(var0, 16777215, var1, var2, var3);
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
      Bo3pHbAkQAt(var8, var9, var10, var11, var9, var10, var11, var9, var13, var8, var9, var13);
      Bo3pHbAkQAt(var8, var12, var10, var8, var12, var13, var11, var12, var13, var11, var12, var10);
      Bo3pHbAkQAt(var8, var9, var10, var8, var12, var10, var11, var12, var10, var11, var9, var10);
      Bo3pHbAkQAt(var8, var9, var13, var11, var9, var13, var11, var12, var13, var8, var12, var13);
      Bo3pHbAkQAt(var8, var9, var10, var8, var9, var13, var8, var12, var13, var8, var12, var10);
      Bo3pHbAkQAt(var11, var9, var10, var11, var12, var10, var11, var12, var13, var11, var9, var13);
   }

   public static boolean XUPvj4WG4(Matrix4f var0) {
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

   public static void Bo3pHbAkQAt(
      float var0, float var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8, float var9, float var10, float var11
   ) {
      ZNrjHOIqmuKj(var0, var1, var2, 0.0F, 0.0F);
      ZNrjHOIqmuKj(var3, var4, var5, 1.0F, 0.0F);
      ZNrjHOIqmuKj(var6, var7, var8, 1.0F, 1.0F);
      ZNrjHOIqmuKj(var0, var1, var2, 0.0F, 0.0F);
      ZNrjHOIqmuKj(var6, var7, var8, 1.0F, 1.0F);
      ZNrjHOIqmuKj(var9, var10, var11, 0.0F, 1.0F);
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
               .withLocation(Identifier.of("cataclysm", "pipeline/world/watercaustic"))
               .withVertexShader(Identifier.of("cataclysm", "world/shared/particle_billboard"))
               .withFragmentShader(Identifier.of("cataclysm", "world/watercaustic/watercaustic"))
               .withVertexFormat(var0, DrawMode.TRIANGLES)
               .withUniform("Uniforms", UniformType.UNIFORM_BUFFER)
               .withUniform("WaterData", UniformType.UNIFORM_BUFFER)
               .withBlend(BlendFunction.TRANSLUCENT)
               .withDepthTestFunction(DepthTestFunction.LEQUAL_DEPTH_TEST)
               .withDepthWrite(false)
               .withCull(false)
               .build();
            uniformBuffer = RenderSystem.getDevice().createBuffer(() -> "WaterCaustic3D Uniforms", 136, 128L);
            waterDataBuffer = RenderSystem.getDevice().createBuffer(() -> "WaterCaustic3D Data", 136, 80L);
            vertexBuffer = RenderSystem.getDevice().createBuffer(() -> "WaterCaustic3D Vertices", 40, 393216L);
         } catch (Exception var1) {
            var1.printStackTrace();
         }
      }
   }

   public static void mHJqiBcjR5H(ByteBuffer var0, Matrix4f var1) {
      var0.putFloat(var1.m00()).putFloat(var1.m01()).putFloat(var1.m02()).putFloat(var1.m03());
      var0.putFloat(var1.m10()).putFloat(var1.m11()).putFloat(var1.m12()).putFloat(var1.m13());
      var0.putFloat(var1.m20()).putFloat(var1.m21()).putFloat(var1.m22()).putFloat(var1.m23());
      var0.putFloat(var1.m30()).putFloat(var1.m31()).putFloat(var1.m32()).putFloat(var1.m33());
   }

   public static void setMatrices(Matrix4f var0, Matrix4f var1) {
      projectionMatrix.set(var0);
      viewMatrix.set(var1);
   }

   public static void ZNrjHOIqmuKj(float var0, float var1, float var2, float var3, float var4) {
      if (vertexCount < 16384 && Float.isFinite(var0) && Float.isFinite(var1) && Float.isFinite(var2) && Float.isFinite(var3) && Float.isFinite(var4)) {
         int var5 = vertexCount++ * 5;
         vertices[var5] = var0;
         vertices[var5 + 1] = var1;
         vertices[var5 + 2] = var2;
         vertices[var5 + 3] = var3;
         vertices[var5 + 4] = var4;
      }
   }
}
