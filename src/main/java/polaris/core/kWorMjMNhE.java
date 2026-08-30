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


import java.awt.AlphaComposite;
import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicBoolean;
import javax.imageio.ImageIO;
import javax.imageio.ImageReader;
import javax.imageio.metadata.IIOMetadata;
import javax.imageio.metadata.IIOMetadataNode;
import javax.imageio.stream.ImageInputStream;
import net.minecraft.client.texture.NativeImage;
import net.minecraft.client.texture.NativeImageBackedTexture;
import net.minecraft.util.Identifier;
import net.minecraft.client.MinecraftClient;
import net.minecraft.resource.Resource;
import net.minecraft.resource.ResourceManager;

@esYAbDw
public final class kWorMjMNhE implements AutoCloseable {
   public final Identifier textureId;
   public static final float DEFAULT_FPS = 30.0F;
   public long lastFrameNs;
   public long frameDurationNs;
   public int frameH;
   public final Identifier resourceId;
   public final AtomicBoolean loading = new AtomicBoolean(false);
   public NativeImage uploadImage;
   public int currentFrame;
   public int frameW;
   public volatile String failReason;
   public volatile boolean failed;
   public final float fps;
   private int[][] framePixels = new int[0][];
   public NativeImageBackedTexture texture;
   public volatile boolean ready;
   public static final long DECODE_BUDGET_BYTES = 201326592L;

   public kWorMjMNhE(Identifier var1, float var2) {
      this.currentFrame = -1;
      this.resourceId = var1;
      this.fps = Math.max(1.0F, var2);
      this.frameDurationNs = (long)(1.0E9F / this.fps);
      this.textureId = Identifier.of(var1.getNamespace(), "dynamic/gif/" + var1.getPath().replace('/', '_').replace('.', '_'));
   }

   public kWorMjMNhE(Identifier var1) {
      this(var1, 30.0F);
   }

   public static IIOMetadataNode KqoZpUSVUHK(IIOMetadataNode var0, String var1) {
      if (var0 == null) {
         return null;
      }

      if (var1.equals(var0.getNodeName())) {
         return var0;
      }

      for (int var2 = 0; var2 < var0.getLength(); var2++) {
         if (var0.item(var2) instanceof IIOMetadataNode var3) {
            if (var1.equals(var3.getNodeName())) {
               return var3;
            }

            IIOMetadataNode var5 = KqoZpUSVUHK(var3, var1);
            if (var5 != null) {
               return var5;
            }
         }
      }

      return null;
   }

   public void lHRBeYO(int[] var1, int var2, int var3) {
      MinecraftClient var4 = MinecraftClient.getInstance();
      if (var4 == null) {
         throw new IllegalStateException("no mc");
      }

      this.uploadImage = new NativeImage(var2, var3, false);
      GwwccInQ(var1, this.uploadImage);
      this.texture = new NativeImageBackedTexture(() -> "gif/" + this.resourceId.getPath(), this.uploadImage);
      var4.getTextureManager().registerTexture(this.textureId, this.texture);
      HYuWxb1Quo.invalidateTexture(this.textureId);
      this.currentFrame = 0;
   }

   public void ZnQBUc(String var1) {
      this.failed = true;
      this.failReason = var1;
      this.loading.set(false);
   }

   public boolean isFailed() {
      return this.failed;
   }

   public static void QGVjZfUy(Graphics2D var0, BufferedImage var1, BufferedImage var2, int var3, int var4, int var5, int var6, int var7, int var8, int var9) {
      switch (var3) {
         case 2:
            var0.setComposite(AlphaComposite.Clear);
            var0.fillRect(var4, var5, var6, var7);
            var0.setComposite(AlphaComposite.SrcOver);
            break;
         case 3:
            if (var2 != null) {
               var0.setComposite(AlphaComposite.Src);
               var0.drawImage(var2, 0, 0, null);
               var0.setComposite(AlphaComposite.SrcOver);
            }
      }
   }

   private static int[] psipr8FlWRsX(BufferedImage var0) {
      int var1 = var0.getWidth();
      int var2 = var0.getHeight();
      int[] var3 = new int[var1 * var2];
      var0.getRGB(0, 0, var1, var2, var3, 0, var1);

      for (int var4 = 0; var4 < var3.length; var4++) {
         int var5 = var3[var4] >>> 24 & 0xFF;
         if (var5 >= 250) {
            var3[var4] = 0xFF000000 | var3[var4] & 16777215;
         } else if (var5 <= 5) {
            var3[var4] = 0;
         }
      }

      return var3;
   }

   public static XYHiOTuHevUOrNo v8UPnkLYvjd(ImageReader var0, int var1) {
      byte var2 = 0;
      int var3 = 0;
      int var4 = 0;

      try {
         IIOMetadata var5 = var0.getImageMetadata(var1);
         if (var5 == null) {
            return new XYHiOTuHevUOrNo(0, 0, 0);
         }

         String var6 = var5.getNativeMetadataFormatName();
         IIOMetadataNode var7 = (IIOMetadataNode)var5.getAsTree(var6);
         IIOMetadataNode var8 = KqoZpUSVUHK(var7, "GraphicControlExtension");
         if (var8 != null) {
            String var9 = var8.getAttribute("disposalMethod");
            if ("restoreToBackgroundColor".equals(var9)) {
               var2 = 2;
            } else if ("restoreToPrevious".equals(var9)) {
               var2 = 3;
            } else if ("doNotDispose".equals(var9)) {
               var2 = 1;
            } else {
               var2 = 0;
            }
         }

         IIOMetadataNode var13 = KqoZpUSVUHK(var7, "ImageDescriptor");
         if (var13 != null) {
            String var10 = var13.getAttribute("imageLeftPosition");
            String var11 = var13.getAttribute("imageTopPosition");
            if (var10 != null && !var10.isEmpty()) {
               var3 = Integer.parseInt(var10);
            }

            if (var11 != null && !var11.isEmpty()) {
               var4 = Integer.parseInt(var11);
            }
         }
      } catch (Throwable var12) {
      }

      return new XYHiOTuHevUOrNo(var2, var3, var4);
   }

   public String failReason() {
      return this.failReason;
   }

   public boolean isReady() {
      return this.ready && this.framePixels.length > 0 && this.texture != null;
   }

   public void tick() {
      this.ensureLoaded();
      if (this.isReady() && this.framePixels.length > 1) {
         long var1 = System.nanoTime();
         if (this.lastFrameNs == 0L) {
            this.lastFrameNs = var1;
         } else {
            long var3 = var1 - this.lastFrameNs;
            if (var3 >= this.frameDurationNs) {
               int var5 = (int)(var3 / this.frameDurationNs);
               this.lastFrameNs = this.lastFrameNs + var5 * this.frameDurationNs;
               int var6 = (this.currentFrame + var5) % this.framePixels.length;
               if (var6 != this.currentFrame) {
                  this.N2Pop0Gd(var6);
               }
            }
         }
      }
   }

   public static BufferedImage xuyAm4dUPP3(BufferedImage var0) {
      BufferedImage var1 = new BufferedImage(var0.getWidth(), var0.getHeight(), 2);
      Graphics2D var2 = var1.createGraphics();
      var2.setComposite(AlphaComposite.Src);
      var2.drawImage(var0, 0, 0, null);
      var2.dispose();
      return var1;
   }

   @Override
   public void close() {
      this.PLTcffRhV4();
      this.framePixels = new int[0][];
      this.failed = false;
      this.failReason = null;
      this.loading.set(false);
   }

   public UUMLGiIOca0A decodeFrom(ResourceManager var1) throws Exception {
      Optional var2 = var1.getResource(this.resourceId);
      if (var2.isEmpty()) {
         throw new IllegalStateException("Resource missing: " + this.resourceId);
      }

      try (
         InputStream var3 = ((Resource)var2.get()).getInputStream();
         ImageInputStream var4 = ImageIO.createImageInputStream(var3);
      ) {
         if (var4 == null) {
            throw new IllegalStateException("Cannot open image stream");
         }

         Iterator var5 = ImageIO.getImageReadersByFormatName("gif");
         if (!var5.hasNext()) {
            var5 = ImageIO.getImageReaders(var4);
            var4.seek(0L);
         }

         if (!var5.hasNext()) {
            throw new IllegalStateException("No GIF ImageReader available");
         }

         ImageReader var6 = (ImageReader)var5.next();

         try {
            var6.setInput(var4, false, false);
            int var7 = var6.getNumImages(true);
            if (var7 <= 0) {
               throw new IllegalStateException("GIF has no frames");
            }

            int var8 = var6.getWidth(0);
            int var9 = var6.getHeight(0);

            try {
               IIOMetadata var10 = var6.getStreamMetadata();
               if (var10 != null) {
                  IIOMetadataNode var11 = (IIOMetadataNode)var10.getAsTree(var10.getNativeMetadataFormatName());
                  IIOMetadataNode var12 = KqoZpUSVUHK(var11, "LogicalScreenDescriptor");
                  if (var12 != null) {
                     var8 = Integer.parseInt(var12.getAttribute("logicalScreenWidth"));
                     var9 = Integer.parseInt(var12.getAttribute("logicalScreenHeight"));
                  }
               }
            } catch (Throwable var22) {
            }

            List var26 = vZg6kS(var6, var7, var8, var9);
            if (var26 == null || var26.isEmpty()) {
               throw new IllegalStateException("No frames decoded");
            } else {
               return new UUMLGiIOca0A(var8, var9, (int[][])var26.toArray(new int[0][]));
            }
         } finally {
            var6.dispose();
         }
      }
   }

   public int width() {
      return this.frameW;
   }

   public void renderCover(float var1, float var2, float var3, float var4) {
      this.renderCover(var1, var2, var3, var4, -1);
   }

   public Identifier textureId() {
      return this.textureId;
   }

   public void markFailed(String var1) {
      this.ZnQBUc(var1);
   }

   public void applyDecoded(UUMLGiIOca0A var1) {
      if (var1 != null && var1.frames != null && var1.frames.length != 0) {
         try {
            this.PLTcffRhV4();
            this.failed = false;
            this.failReason = null;
            this.frameW = var1.width;
            this.frameH = var1.height;
            this.framePixels = var1.frames;
            this.lHRBeYO(var1.frames[0], var1.width, var1.height);
            this.ready = true;
            this.lastFrameNs = System.nanoTime();
            this.loading.set(false);
         } catch (Throwable var3) {
            this.ZnQBUc(var3.getMessage() != null ? var3.getMessage() : var3.getClass().getSimpleName());
         }
      } else {
         this.ZnQBUc("No frames decoded");
      }
   }

   public boolean isLoading() {
      return this.loading.get();
   }

   private static List<int[]> vZg6kS(ImageReader var0, int var1, int var2, int var3) throws Exception {
      long var4 = (long)var2 * var3 * 4L;
      int var6 = var4 <= 0L ? var1 : (int)Math.max(1L, 201326592L / var4);
      if (var6 < var1) {
         System.err
            .println(
               "[Polaris] GIF has " + var1 + " frames at " + var2 + "x" + var3 + "; keeping the first " + var6 + " to stay inside the 192 MB decode budget."
            );
         var1 = var6;
      }

      ArrayList var7 = new ArrayList(var1);
      BufferedImage var8 = new BufferedImage(var2, var3, 2);
      Graphics2D var9 = var8.createGraphics();
      var9.setComposite(AlphaComposite.SrcOver);
      var9.setBackground(new Color(0, 0, 0, 0));
      var9.clearRect(0, 0, var2, var3);
      BufferedImage var10 = null;
      int var11 = 0;
      int var12 = 0;
      int var13 = 0;
      int var14 = 0;
      int var15 = 0;

      for (int var16 = 0; var16 < var1; var16++) {
         BufferedImage var17 = var0.read(var16);
         if (var17 != null) {
            XYHiOTuHevUOrNo var18 = v8UPnkLYvjd(var0, var16);
            int var19 = var18.x;
            int var20 = var18.y;
            int var21 = var17.getWidth();
            int var22 = var17.getHeight();
            if (var16 > 0) {
               QGVjZfUy(var9, var8, var10, var11, var12, var13, var14, var15, var2, var3);
            }

            if (var18.disposal == 3) {
               var10 = xuyAm4dUPP3(var8);
            } else {
               var10 = null;
            }

            var9.setComposite(AlphaComposite.SrcOver);
            var9.drawImage(var17, var19, var20, null);
            var7.add(psipr8FlWRsX(var8));
            var11 = var18.disposal;
            var12 = var19;
            var13 = var20;
            var14 = var21;
            var15 = var22;
         }
      }

      var9.dispose();
      return var7;
   }

   public void ensureLoaded() {
      if (!this.ready && !this.failed && this.loading.compareAndSet(false, true)) {
         Thread var1 = new Thread(this::yF7dK4r, "gif-load-" + this.resourceId.getPath());
         var1.setDaemon(true);
         var1.start();
      }
   }

   public int height() {
      return this.frameH;
   }

   public void N2Pop0Gd(int var1) {
      if (this.texture != null && this.framePixels.length != 0) {
         var1 = Math.floorMod(var1, this.framePixels.length);
         NativeImage var2 = this.texture.getImage();
         if (var2 == null) {
            var2 = this.uploadImage;
         }

         if (var2 != null) {
            GwwccInQ(this.framePixels[var1], var2);
            this.texture.upload();
            HYuWxb1Quo.invalidateTexture(this.textureId);
            this.currentFrame = var1;
         }
      }
   }

   public void PLTcffRhV4() {
      this.ready = false;
      MinecraftClient var1 = MinecraftClient.getInstance();
      if (var1 != null && var1.getTextureManager() != null && this.texture != null) {
         try {
            var1.getTextureManager().destroyTexture(this.textureId);
         } catch (Throwable var3) {
         }
      }

      HYuWxb1Quo.invalidateTexture(this.textureId);
      this.texture = null;
      this.uploadImage = null;
      this.currentFrame = -1;
   }

   public void yF7dK4r() {
      try {
         MinecraftClient var1 = MinecraftClient.getInstance();
         if (var1 == null || var1.getResourceManager() == null) {
            this.ZnQBUc("Minecraft not ready");
            return;
         }

         UUMLGiIOca0A var2 = this.decodeFrom(var1.getResourceManager());
         MinecraftClient.getInstance().execute(() -> this.applyDecoded(var2));
      } catch (Throwable var3) {
         this.ZnQBUc(var3.getMessage() != null ? var3.getMessage() : var3.getClass().getSimpleName());
      }
   }

   public static void GwwccInQ(int[] var0, NativeImage var1) {
      int var2 = var1.getWidth();
      int var3 = var1.getHeight();
      int var4 = Math.min(var0.length, var2 * var3);

      for (int var5 = 0; var5 < var4; var5++) {
         int var6 = var0[var5];
         int var7 = var6 >>> 24 & 0xFF;
         int var8 = var6 >>> 16 & 0xFF;
         int var9 = var6 >>> 8 & 0xFF;
         int var10 = var6 & 0xFF;
         int var11 = var7 << 24 | var10 << 16 | var9 << 8 | var8;
         var1.setColor(var5 % var2, var5 / var2, var11);
      }
   }

   public int frameCount() {
      return this.framePixels.length;
   }

   public void renderCover(float var1, float var2, float var3, float var4, int var5) {
      this.tick();
      if (this.isReady() && this.frameW > 0 && this.frameH > 0) {
         float var6 = Math.max(var3 / this.frameW, var4 / this.frameH);
         float var7 = var3 / var6;
         float var8 = var4 / var6;
         float var9 = (this.frameW - var7) * 0.5F;
         float var10 = (this.frameH - var8) * 0.5F;
         float var11 = var9 / this.frameW;
         float var12 = var10 / this.frameH;
         float var13 = (var9 + var7) / this.frameW;
         float var14 = (var10 + var8) / this.frameH;
         String var15 = this.textureId.toString();
         GuiRenderUtil.imageUvSmooth(var15, var1, var2, var3, var4, 0.0F, 0.001F, var11, var12, var13, var14, var5);
      }
   }
}
