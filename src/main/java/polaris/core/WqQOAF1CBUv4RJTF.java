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
import java.io.IOException;
import java.io.InputStream;
import java.util.LinkedHashMap;
import java.util.Map.Entry;
import net.minecraft.client.texture.NativeImage;
import net.minecraft.client.texture.NativeImageBackedTexture;
import net.minecraft.util.Identifier;
import net.minecraft.client.MinecraftClient;

@SRt3sbY
@nGBvL
public final class WqQOAF1CBUv4RJTF {
   public Identifier staticId;
   public final LinkedHashMap<Long, Identifier> variants = new LinkedHashMap<Long, Identifier>(8, 0.75F, true) {
      @Override
      public boolean removeEldestEntry(Entry<Long, Identifier> var1) {
         return this.size() > 8;
      }
   };
   public volatile SVGDocument document;
   public final Identifier textureId;
   public boolean staticRegistered;

   public WqQOAF1CBUv4RJTF(Identifier var1) {
      this.textureId = var1;
   }

   public SVGDocument mgdHtbB8() {
      SVGDocument var1 = this.document;
      if (var1 == null) {
         var1 = QJfrKsqUBj.QYFUMq(this.textureId);
         this.document = var1;
      }

      return var1;
   }

   public Identifier kE6eDMz(long var1) {
      int var3 = Math.min(2048, QJfrKsqUBj.oolcrzM3W(var1) * 2);
      int var4 = Math.min(2048, QJfrKsqUBj.rqI8MX(var1) * 2);
      Identifier var5 = QJfrKsqUBj.otNMldTq(this.textureId, var1);
      NativeImage var6 = QJfrKsqUBj.ycNNvwRbLJLI(this.textureId, this.mgdHtbB8(), var3, var4);
      this.cjZnA1UWyzk(var5, var6);
      return var5;
   }

   public Identifier mfCMDYrSU(Identifier var1) {
      if (!this.staticRegistered) {
         try (InputStream var2 = MinecraftClient.getInstance().getResourceManager().open(var1)) {
            NativeImage var3 = NativeImage.read(var2);
            this.cjZnA1UWyzk(var1, var3);
            this.staticRegistered = true;
            this.staticId = var1;
         } catch (IOException var7) {
            return null;
         }
      }

      return this.staticId;
   }

   public void cjZnA1UWyzk(Identifier var1, NativeImage var2) {
      MinecraftClient var3 = MinecraftClient.getInstance();
      NativeImageBackedTexture var4 = new NativeImageBackedTexture(var1::toString, var2);
      var4.upload();
      var3.getTextureManager().registerTexture(var1, var4);
      GuiRenderUtil.invalidateImageTexture(var1);
   }

   public Identifier AS4oF0q(Identifier var1, float var2, float var3) {
      if (!this.textureId.getPath().endsWith(".svg")) {
         return this.mfCMDYrSU(var1);
      }

      long var4 = QJfrKsqUBj.L9lvFWcq(QJfrKsqUBj.ZhVeBqep(var2), QJfrKsqUBj.ZhVeBqep(var3));
      Identifier var6 = this.variants.get(var4);
      if (var6 != null) {
         return var6;
      }

      Identifier var7 = this.kE6eDMz(var4);
      this.variants.put(var4, var7);
      return var7;
   }
}
