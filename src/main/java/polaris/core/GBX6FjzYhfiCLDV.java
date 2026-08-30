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
import com.mojang.blaze3d.textures.GpuTexture;
import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.blaze3d.textures.TextureFormat;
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
import org.joml.Matrix4f;
import org.joml.Vector3f;
import org.lwjgl.system.MemoryUtil;

@VaQXV
@esYAbDw
public final class GBX6FjzYhfiCLDV {
   public static int vertexCount;
   public static final MinecraftClient MC = MinecraftClient.getInstance();
   public static int copyH;
   public static boolean initedOnce;
   public static RenderPipeline pipeline;
   public static float lastBlur;
   public static final int SEGMENTS = 20;
   private static final float[] worldX = new float[48000];
   public static final Matrix4f model = new Matrix4f();
   public static final Vector3f tmp = new Vector3f();
   public static final int MAX_VERTICES = 48000;
   private static final float[] worldZ = new float[48000];
   public static float lastReflect;
   public static int errorCount;
   public static boolean disabled;
   public static final int VERTEX_SIZE = 16;
   public static GpuTexture sceneCopy;
   public static int copyW;
   public static final Matrix4f view = new Matrix4f();
   public static GpuTextureView sceneCopyView;
   public static float lastNoise;
   public static final Matrix4f projection = new Matrix4f();
   private static final float[] worldY = new float[48000];
   private static final int[] colors = new int[48000];
   public static final Matrix4f mvp = new Matrix4f();
   public static GpuBuffer uniformBuffer;
   public static GpuBuffer vertexBuffer;
   public static final int UNIFORM_SIZE = 112;

   public GBX6FjzYhfiCLDV() {
   }

   public static void begin() {
      if (!disabled) {
         if (pipeline == null) {
            xwhbcpzOUmEo();
         }

         vertexCount = 0;
      }
   }

   public static void setMatrices(Matrix4f var0, Matrix4f var1) {
      if (var0 != null) {
         projection.set(var0);
      }

      if (var1 != null) {
         view.set(var1);
      }
   }

   public static void xwhbcpzOUmEo() {
      try {
         VertexFormat var0 = VertexFormat.builder()
            .add("inPosition", VertexFormatElement.POSITION)
            .add("inColor", VertexFormatElement.COLOR)
            .build();
         pipeline = RenderPipeline.builder(new Snippet[0])
            .withLocation(Identifier.of("cataclysm", "pipeline/world/glass_torus"))
            .withVertexShader(Identifier.of("cataclysm", "world/glass_torus/glass_torus"))
            .withFragmentShader(Identifier.of("cataclysm", "world/glass_torus/glass_torus"))
            .withVertexFormat(var0, DrawMode.TRIANGLES)
            .withUniform("Uniforms", UniformType.UNIFORM_BUFFER)
            .withSampler("SceneSampler")
            .withBlend(BlendFunction.TRANSLUCENT)
            .withDepthTestFunction(DepthTestFunction.LEQUAL_DEPTH_TEST)
            .withDepthWrite(false)
            .withCull(false)
            .build();
         if (uniformBuffer == null) {
            uniformBuffer = RenderSystem.getDevice().createBuffer(() -> "GlassTorus Uniforms", 136, 112L);
         }

         if (vertexBuffer == null) {
            vertexBuffer = RenderSystem.getDevice().createBuffer(() -> "GlassTorus Vertices", 40, 768000L);
         }

         initedOnce = true;
      } catch (Throwable var1) {
         var1.printStackTrace();
         pipeline = null;
         disabled = true;
      }
   }

   public static void nLmnVod1a() {
      if (sceneCopyView != null) {
         sceneCopyView.close();
         sceneCopyView = null;
      }

      if (sceneCopy != null) {
         sceneCopy.close();
         sceneCopy = null;
      }

      copyW = -1;
      copyH = -1;
   }

   public static void end() {
      if (!disabled && pipeline != null && vertexCount != 0) {
         Framebuffer var0 = MC.getFramebuffer();
         if (var0 != null && var0.getColorAttachment() != null && var0.getColorAttachmentView() != null && var0.getDepthAttachmentView() != null) {
            try {
               MN0zkxbklvV(var0.textureWidth, var0.textureHeight);
               CommandEncoder var1 = RenderSystem.getDevice().createCommandEncoder();
               var1.copyTextureToTexture(var0.getColorAttachment(), sceneCopy, 0, 0, 0, 0, 0, var0.textureWidth, var0.textureHeight);
               ByteBuffer var2 = MemoryUtil.memAlloc(vertexCount * 16);
               ByteBuffer var3 = MemoryUtil.memAlloc(112);

               try {
                  for (int var4 = 0; var4 < vertexCount; var4++) {
                     var2.putFloat(worldX[var4]);
                     var2.putFloat(worldY[var4]);
                     var2.putFloat(worldZ[var4]);
                     var2.putInt(colors[var4]);
                  }

                  var2.flip();
                  mvp.set(projection).mul(view);
                  ZhVcs8(var3, mvp);
                  var3.putFloat(Math.max(0.001F, lastNoise) * 0.01F);
                  var3.putFloat(Math.max(1.0F, lastReflect));
                  var3.putFloat(Math.max(0.0F, lastBlur));
                  var3.putFloat(0.0F);
                  var3.putFloat(1.0F).putFloat(1.0F).putFloat(1.0F).putFloat(0.85F);
                  var3.putFloat(var0.textureWidth).putFloat(var0.textureHeight).putFloat(0.0F).putFloat(0.0F);
                  var3.flip();
                  var1.writeToBuffer(uniformBuffer.slice(), var3);
                  var1.writeToBuffer(vertexBuffer.slice(0L, var2.remaining()), var2);
                  RenderPass var24 = var1.createRenderPass(
                     () -> "GlassTorus3D",
                     var0.getColorAttachmentView(),
                     OptionalInt.empty(),
                     var0.getDepthAttachmentView(),
                     OptionalDouble.empty()
                  );

                  try {
                     var24.setPipeline(pipeline);
                     var24.setUniform("Uniforms", uniformBuffer);
                     var24.bindTexture("SceneSampler", sceneCopyView, mxMIgaaD70e0s.linear());
                     var24.setVertexBuffer(0, vertexBuffer);
                     var24.draw(0, vertexCount);
                  } catch (Throwable var20) {
                     if (var24 != null) {
                        try {
                           var24.close();
                        } catch (Throwable var19) {
                           var20.addSuppressed(var19);
                        }
                     }

                     throw var20;
                  }

                  if (var24 != null) {
                     var24.close();
                  }

                  errorCount = 0;
               } finally {
                  MemoryUtil.memFree(var2);
                  MemoryUtil.memFree(var3);
               }
            } catch (Throwable var22) {
               var22.printStackTrace();
               errorCount++;
               if (errorCount >= 5) {
                  disabled = true;
                  nLmnVod1a();
               }
            } finally {
               vertexCount = 0;
            }
         } else {
            vertexCount = 0;
         }
      } else {
         vertexCount = 0;
      }
   }

   public static void MN0zkxbklvV(int var0, int var1) {
      if (sceneCopy == null || copyW != var0 || copyH != var1) {
         nLmnVod1a();
         sceneCopy = RenderSystem.getDevice()
            .createTexture(() -> "GlassTorus SceneCopy", 5, TextureFormat.RGBA8, var0, var1, 1, 1);
         sceneCopyView = RenderSystem.getDevice().createTextureView(sceneCopy);
         copyW = var0;
         copyH = var1;
      }
   }

   public static void wbY8Zc(float var0, float var1, float var2, int var3) {
      if (vertexCount < 48000) {
         tmp.set(var0, var1, var2);
         model.transformPosition(tmp);
         worldX[vertexCount] = tmp.x;
         worldY[vertexCount] = tmp.y;
         worldZ[vertexCount] = tmp.z;
         colors[vertexCount] = var3;
         vertexCount++;
      }
   }

   public static void ZhVcs8(ByteBuffer var0, Matrix4f var1) {
      var0.putFloat(var1.m00()).putFloat(var1.m01()).putFloat(var1.m02()).putFloat(var1.m03());
      var0.putFloat(var1.m10()).putFloat(var1.m11()).putFloat(var1.m12()).putFloat(var1.m13());
      var0.putFloat(var1.m20()).putFloat(var1.m21()).putFloat(var1.m22()).putFloat(var1.m23());
      var0.putFloat(var1.m30()).putFloat(var1.m31()).putFloat(var1.m32()).putFloat(var1.m33());
   }

   public static void renderRockstar(Vec3d var0, float var1, float var2, float var3, float var4, float var5, float var6, float var7) {
      if (!disabled && pipeline != null) {
         if (!(var3 < 0.01F) || !(var4 < 0.005F)) {
            if (vertexCount + 2400 < 48000) {
               lastNoise = var5;
               lastReflect = var6;
               lastBlur = Math.max(0.0F, var7);
               Vec3d var8 = MC.gameRenderer.getCamera().getCameraPos();
               model.identity()
                  .translate((float)(var0.x - var8.x), (float)(var0.y - var8.y), (float)(var0.z - var8.z))
                  .rotateY((float)Math.toRadians(-var1))
                  .rotateX((float)Math.toRadians(var2 - 90.0F));
               byte var9 = -1;

               for (int var10 = 0; var10 < 20; var10++) {
                  double var11 = (Math.PI * 2) * var10 / 20.0;
                  double var13 = (Math.PI * 2) * (var10 + 1) / 20.0;

                  for (int var15 = 0; var15 < 20; var15++) {
                     double var16 = (Math.PI * 2) * var15 / 20.0;
                     double var18 = (Math.PI * 2) * (var15 + 1) / 20.0;
                     float var20 = (float)((var3 + var4 * Math.cos(var16)) * Math.cos(var11));
                     float var21 = (float)(var4 * Math.sin(var16));
                     float var22 = (float)((var3 + var4 * Math.cos(var16)) * Math.sin(var11));
                     float var23 = (float)((var3 + var4 * Math.cos(var18)) * Math.cos(var11));
                     float var24 = (float)(var4 * Math.sin(var18));
                     float var25 = (float)((var3 + var4 * Math.cos(var18)) * Math.sin(var11));
                     float var26 = (float)((var3 + var4 * Math.cos(var18)) * Math.cos(var13));
                     float var27 = (float)(var4 * Math.sin(var18));
                     float var28 = (float)((var3 + var4 * Math.cos(var18)) * Math.sin(var13));
                     float var29 = (float)((var3 + var4 * Math.cos(var16)) * Math.cos(var13));
                     float var30 = (float)(var4 * Math.sin(var16));
                     float var31 = (float)((var3 + var4 * Math.cos(var16)) * Math.sin(var13));
                     wbY8Zc(var20, var21, var22, var9);
                     wbY8Zc(var23, var24, var25, var9);
                     wbY8Zc(var26, var27, var28, var9);
                     wbY8Zc(var20, var21, var22, var9);
                     wbY8Zc(var26, var27, var28, var9);
                     wbY8Zc(var29, var30, var31, var9);
                  }
               }
            }
         }
      }
   }
}
