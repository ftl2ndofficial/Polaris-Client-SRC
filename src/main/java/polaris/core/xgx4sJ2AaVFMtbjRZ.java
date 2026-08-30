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
import net.minecraft.util.math.Vec3d;
import net.minecraft.client.gl.Framebuffer;
import net.minecraft.util.Identifier;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.Camera;
import org.joml.Matrix4f;
import org.lwjgl.system.MemoryUtil;

@nGBvL
@esYAbDw
public final class xgx4sJ2AaVFMtbjRZ {
   public static final int MAX_GLOWS = 512;
   public static RenderPipeline pipelineNoDepth;
   public static GpuBuffer uniformBuffer;
   public static RenderPipeline pipeline;
   private static final float[] glows = new float[4608];
   public static final int GLOW_STRIDE = 9;
   public static GpuBuffer vertexBuffer;
   public static final int VERTEX_SIZE = 24;
   public static final Matrix4f viewInvMatrix = new Matrix4f();
   public static boolean ignoreDepth;
   public static int glowCount;
   public static final MinecraftClient MC = MinecraftClient.getInstance();
   public static final Matrix4f projectionMatrix = new Matrix4f();
   private static final float[] QUAD_UVS = new float[]{-1.0F, -1.0F, 1.0F, -1.0F, 1.0F, 1.0F, -1.0F, -1.0F, 1.0F, 1.0F, -1.0F, 1.0F};
   public static final Matrix4f combinedMatrix = new Matrix4f();
   public static final Matrix4f viewMatrix = new Matrix4f();
   public static final int UNIFORM_SIZE = 128;

   public xgx4sJ2AaVFMtbjRZ() {
   }

   public static void init() {
      if (pipeline == null) {
         VertexFormat var0 = VertexFormat.builder()
            .add("inPosition", VertexFormatElement.POSITION)
            .add("inColor", VertexFormatElement.COLOR)
            .add("inUV", VertexFormatElement.UV)
            .build();
         pipeline = RenderPipeline.builder(new Snippet[0])
            .withLocation(Identifier.of("cataclysm", "pipeline/world/glow3d"))
            .withVertexShader(Identifier.of("cataclysm", "world/glow3d/glow3d"))
            .withFragmentShader(Identifier.of("cataclysm", "world/glow3d/glow3d"))
            .withVertexFormat(var0, DrawMode.TRIANGLES)
            .withUniform("Uniforms", UniformType.UNIFORM_BUFFER)
            .withBlend(BlendFunction.TRANSLUCENT)
            .withDepthTestFunction(DepthTestFunction.LEQUAL_DEPTH_TEST)
            .withDepthWrite(false)
            .withCull(false)
            .build();
         pipelineNoDepth = RenderPipeline.builder(new Snippet[0])
            .withLocation(Identifier.of("cataclysm", "pipeline/world/glow3d_nodepth"))
            .withVertexShader(Identifier.of("cataclysm", "world/glow3d/glow3d"))
            .withFragmentShader(Identifier.of("cataclysm", "world/glow3d/glow3d"))
            .withVertexFormat(var0, DrawMode.TRIANGLES)
            .withUniform("Uniforms", UniformType.UNIFORM_BUFFER)
            .withBlend(BlendFunction.TRANSLUCENT)
            .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
            .withDepthWrite(false)
            .withCull(false)
            .build();
         uniformBuffer = RenderSystem.getDevice().createBuffer(() -> "Glow3D Uniforms", 136, 128L);
         vertexBuffer = RenderSystem.getDevice().createBuffer(() -> "Glow3D Vertices", 40, 73728L);
      }
   }

   public static void begin() {
      begin(false);
   }

   public static void core(double var0, double var2, double var4, float var6, int var7, float var8) {
      if (glowCount < 512) {
         Vec3d var9 = getCameraPos();
         float var10 = (float)(var0 - var9.x);
         float var11 = (float)(var2 - var9.y);
         float var12 = (float)(var4 - var9.z);
         float var13 = (var7 >> 16 & 0xFF) / 255.0F;
         float var14 = (var7 >> 8 & 0xFF) / 255.0F;
         float var15 = (var7 & 0xFF) / 255.0F;
         F4xXRi7cTTay(var10, var11, var12, var6 * 1.8F, var13, var14, var15, var8, 1.0F);
      }
   }

   public static void glow(double var0, double var2, double var4, float var6, int var7, float var8) {
      glow(var0, var2, var4, var6, var7, var8, 1.0F);
   }

   public static void setMatrices(Matrix4f var0, Matrix4f var1) {
      projectionMatrix.set(var0);
      viewMatrix.set(var1);
   }

   public static void begin(boolean var0) {
      if (pipeline == null) {
         init();
      }

      glowCount = 0;
      ignoreDepth = var0;
   }

   public static void shutdown() {
      if (uniformBuffer != null) {
         uniformBuffer.close();
         uniformBuffer = null;
      }

      if (vertexBuffer != null) {
         vertexBuffer.close();
         vertexBuffer = null;
      }

      pipeline = null;
   }

   public static void end() {
      if (pipeline != null && uniformBuffer != null && vertexBuffer != null && glowCount != 0) {
         Matrix4f var0 = combinedMatrix.set(projectionMatrix).mul(viewMatrix);
         Matrix4f var1 = viewInvMatrix.set(viewMatrix).invert();
         float var2 = var1.m00();
         float var3 = var1.m01();
         float var4 = var1.m02();
         float var5 = var1.m10();
         float var6 = var1.m11();
         float var7 = var1.m12();
         ByteBuffer var8 = MemoryUtil.memAlloc(128);
         ByteBuffer var9 = null;

         try {
            ifT0lNNUNMZ(var8, var0);
            var8.flip();
            int var10 = Math.min(glowCount, 512);
            var9 = MemoryUtil.memAlloc(var10 * 6 * 24);

            for (int var11 = 0; var11 < var10; var11++) {
               int var12 = var11 * 9;
               float var13 = glows[var12];
               float var14 = glows[var12 + 1];
               float var15 = glows[var12 + 2];
               float var16 = glows[var12 + 3];
               float var17 = glows[var12 + 4];
               float var18 = glows[var12 + 5];
               float var19 = glows[var12 + 6];
               float var20 = glows[var12 + 7];
               float var21 = glows[var12 + 8];
               float var22 = var21 > 0.5F ? Math.min(1.0F, var20 * 1.5F) : var20;

               for (int var23 = 0; var23 < 6; var23++) {
                  int var24 = var23 * 2;
                  float var25 = QUAD_UVS[var24];
                  float var26 = QUAD_UVS[var24 + 1];
                  var9.putFloat(var13 + (var2 * var25 + var5 * var26) * var16);
                  var9.putFloat(var14 + (var3 * var25 + var6 * var26) * var16);
                  var9.putFloat(var15 + (var4 * var25 + var7 * var26) * var16);
                  var9.put((byte)(var17 * 255.0F)).put((byte)(var18 * 255.0F)).put((byte)(var19 * 255.0F)).put((byte)(var22 * 255.0F));
                  var9.putFloat(var25).putFloat(var26);
               }
            }

            var9.flip();
            CommandEncoder var34 = RenderSystem.getDevice().createCommandEncoder();
            var34.writeToBuffer(uniformBuffer.slice(), var8);
            var34.writeToBuffer(vertexBuffer.slice(), var9);
            Framebuffer var35 = MC.getFramebuffer();
            if (var35 == null || var35.getColorAttachmentView() == null || var35.getDepthAttachmentView() == null) {
               return;
            }

            RenderPass var36 = var34.createRenderPass(
               () -> "Glow3D", var35.getColorAttachmentView(), OptionalInt.empty(), var35.getDepthAttachmentView(), OptionalDouble.empty()
            );

            try {
               var36.setPipeline(ignoreDepth ? pipelineNoDepth : pipeline);
               var36.setUniform("Uniforms", uniformBuffer);
               var36.setVertexBuffer(0, vertexBuffer);
               var36.draw(0, var10 * 6);
            } catch (Throwable var32) {
               if (var36 != null) {
                  try {
                     var36.close();
                  } catch (Throwable var31) {
                     var32.addSuppressed(var31);
                  }
               }

               throw var32;
            }

            if (var36 != null) {
               var36.close();
            }
         } finally {
            MemoryUtil.memFree(var8);
            if (var9 != null) {
               MemoryUtil.memFree(var9);
            }

            glowCount = 0;
         }
      }
   }

   public static void F4xXRi7cTTay(float var0, float var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8) {
      int var9 = glowCount++ * 9;
      glows[var9] = var0;
      glows[var9 + 1] = var1;
      glows[var9 + 2] = var2;
      glows[var9 + 3] = var3;
      glows[var9 + 4] = var4;
      glows[var9 + 5] = var5;
      glows[var9 + 6] = var6;
      glows[var9 + 7] = var7;
      glows[var9 + 8] = var8;
   }

   public static void glow(double var0, double var2, double var4, float var6, int var7, float var8, float var9) {
      if (glowCount < 512) {
         Vec3d var10 = getCameraPos();
         float var11 = (float)(var0 - var10.x);
         float var12 = (float)(var2 - var10.y);
         float var13 = (float)(var4 - var10.z);
         float var14 = (var7 >> 16 & 0xFF) / 255.0F;
         float var15 = (var7 >> 8 & 0xFF) / 255.0F;
         float var16 = (var7 & 0xFF) / 255.0F;
         F4xXRi7cTTay(var11, var12, var13, var6, var14, var15, var16, var8 * var9, 0.0F);
      }
   }

   public static void ifT0lNNUNMZ(ByteBuffer var0, Matrix4f var1) {
      var0.putFloat(var1.m00()).putFloat(var1.m01()).putFloat(var1.m02()).putFloat(var1.m03());
      var0.putFloat(var1.m10()).putFloat(var1.m11()).putFloat(var1.m12()).putFloat(var1.m13());
      var0.putFloat(var1.m20()).putFloat(var1.m21()).putFloat(var1.m22()).putFloat(var1.m23());
      var0.putFloat(var1.m30()).putFloat(var1.m31()).putFloat(var1.m32()).putFloat(var1.m33());
   }

   public static Vec3d getCameraPos() {
      Camera var0 = MC.gameRenderer.getCamera();
      return var0.getCameraPos();
   }
}
