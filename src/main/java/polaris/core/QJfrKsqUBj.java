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


import com.github.weisj.jsvg.SVGDocument;
import com.github.weisj.jsvg.parser.LoaderContext;
import com.github.weisj.jsvg.parser.SVGLoader;
import com.github.weisj.jsvg.view.ViewBox;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.io.InputStream;
import java.net.URI;
import java.util.Collection;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import net.minecraft.client.texture.NativeImage;
import net.minecraft.util.Identifier;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.texture.NativeImage.Format;

@Ml5nP
@esYAbDw
@dtp3NYrM8Z
public final class QJfrKsqUBj {
   public static final int MAX_TEXTURE_SIZE = 2048;
   public static final Map<Identifier, WqQOAF1CBUv4RJTF> CACHE = new ConcurrentHashMap<>();
   public static final int MAX_VARIANTS = 8;
   public static final int SUPERSAMPLE = 2;

   public QJfrKsqUBj() {
   }

   public static int ZhVeBqep(float var0) {
      return Math.max(1, (int)Math.ceil(var0));
   }

   public static Identifier otNMldTq(Identifier var0, long var1) {
      return var0.withPath(var2 -> var2 + "/" + oolcrzM3W(var1) + "x" + rqI8MX(var1));
   }

   public static void invalidate() {
      CACHE.clear();
   }

   public static long L9lvFWcq(int var0, int var1) {
      return (long)var0 << 32 | var1 & 4294967295L;
   }

   public static void prewarm(Collection<String> var0) {
      Thread var1 = new Thread(() -> {
         for (String var2 : var0) {
            try {
               Identifier var3 = Identifier.tryParse("cataclysm:" + var2);
               if (var3 != null && var3.getPath().endsWith(".svg")) {
                  CACHE.computeIfAbsent(var3, WqQOAF1CBUv4RJTF::new).mgdHtbB8();
               }
            } catch (Throwable var4) {
            }
         }
      }, "Polairis SVG Prewarm");
      var1.setDaemon(true);
      var1.start();
   }

   public static int oolcrzM3W(long var0) {
      return (int)(var0 >>> 32);
   }

   public static NativeImage ycNNvwRbLJLI(Identifier var0, SVGDocument var1, int var2, int var3) {
      BufferedImage var4 = new BufferedImage(var2, var3, 3);
      Graphics2D var5 = var4.createGraphics();

      try {
         var5.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
         var5.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
         var5.setRenderingHint(RenderingHints.KEY_ALPHA_INTERPOLATION, RenderingHints.VALUE_ALPHA_INTERPOLATION_QUALITY);
         var5.setRenderingHint(RenderingHints.KEY_STROKE_CONTROL, RenderingHints.VALUE_STROKE_PURE);
         var1.render(null, var5, new ViewBox(0.0F, 0.0F, var2, var3));
      } finally {
         var5.dispose();
      }

      int var6 = var0.getPath().contains("logo_boot") ? Math.max(1, Math.round(4.0F * var2 / 512.0F)) : 0;
      NativeImage var7 = new NativeImage(Format.RGBA, var2, var3, false);

      for (int var8 = 0; var8 < var3; var8++) {
         for (int var9 = 0; var9 < var2; var9++) {
            if (var6 <= 0 || var9 >= var6 && var9 < var2 - var6 && var8 >= var6 && var8 < var3 - var6) {
               int var10 = var4.getRGB(var9, var8);
               if ((var10 >> 24 & 0xFF) == 0) {
                  var10 = 16777215;
               }

               var7.setColorArgb(var9, var8, var10);
            } else {
               var7.setColorArgb(var9, var8, 16777215);
            }
         }
      }

      return var7;
   }

   public static SVGDocument QYFUMq(Identifier var0) {
      try (InputStream var1 = MinecraftClient.getInstance().getResourceManager().open(var0)) {
         URI var2 = URI.create("resource://" + var0.getNamespace() + "/" + var0.getPath());
         SVGDocument var3 = new SVGLoader().load(var1, var2, LoaderContext.createDefault());
         if (var3 == null) {
            throw new IOException("Failed to parse SVG document: " + var0);
         } else {
            return var3;
         }
      } catch (IOException var7) {
         throw new IllegalStateException("Failed to read GUI texture: " + var0, var7);
      }
   }

   public static int rqI8MX(long var0) {
      return (int)var0;
   }

   public static Identifier get(String var0, float var1, float var2) {
      Identifier var3 = Identifier.tryParse(var0.startsWith("cataclysm:") ? var0 : "cataclysm:" + var0);
      if (var3 == null) {
         return null;
      }

      WqQOAF1CBUv4RJTF var4 = CACHE.computeIfAbsent(var3, WqQOAF1CBUv4RJTF::new);
      return var4.AS4oF0q(var3, var1, var2);
   }
}
