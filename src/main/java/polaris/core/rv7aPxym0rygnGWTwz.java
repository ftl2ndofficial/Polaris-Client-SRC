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


import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import java.awt.image.BufferedImage;
import net.minecraft.client.texture.NativeImage;
import net.minecraft.client.texture.NativeImageBackedTexture;
import net.minecraft.client.texture.TextureSetup;

@nGBvL
public final class rv7aPxym0rygnGWTwz implements AutoCloseable {
   public final int size;
   public int rowHeight;
   public int cursorX = 1;
   public final NativeImageBackedTexture texture;
   public int cursorY = 1;
   public final NativeImage image;
   public final TextureSetup textureSetup;
   public boolean dirty;
   public static int nextId;

   public rv7aPxym0rygnGWTwz(int var1) {
      this.size = var1;
      this.image = new NativeImage(var1, var1, true);
      this.texture = new NativeImageBackedTexture(() -> "cataclysm_font_atlas_" + nextId++, this.image);
      this.textureSetup = TextureSetup.of(this.texture.getGlTextureView(), RenderSystem.getSamplerCache().get(FilterMode.LINEAR));
   }

   @Override
   public void close() {
      this.texture.close();
   }

   public static int x2OjmyUF(int var0) {
      int var1 = var0 >>> 24 & 0xFF;
      int var2 = var0 >>> 16 & 0xFF;
      int var3 = var0 >>> 8 & 0xFF;
      int var4 = var0 & 0xFF;
      return var1 << 24 | var4 << 16 | var3 << 8 | var2;
   }

   public void copy(BufferedImage var1, int var2, int var3) {
      int var4 = var1.getWidth();
      int var5 = var1.getHeight();

      for (int var6 = 0; var6 < var5; var6++) {
         for (int var7 = 0; var7 < var4; var7++) {
            this.image.setColor(var2 + var7, var3 + var6, x2OjmyUF(var1.getRGB(var7, var6)));
         }
      }

      this.dirty = true;
   }

   public void uploadIfDirty() {
      if (this.dirty) {
         this.texture.upload();
         this.dirty = false;
      }
   }

   public wSpWdvEvntioaYAB allocate(int var1, int var2) {
      int var3 = var1 + 2;
      int var4 = var2 + 2;
      if (var3 <= this.size && var4 <= this.size) {
         if (this.cursorX + var3 > this.size) {
            this.cursorX = 1;
            this.cursorY = this.cursorY + this.rowHeight;
            this.rowHeight = 0;
         }

         if (this.cursorY + var4 > this.size) {
            return null;
         }

         int var5 = this.cursorX;
         int var6 = this.cursorY;
         this.cursorX += var3;
         this.rowHeight = Math.max(this.rowHeight, var4);
         return new wSpWdvEvntioaYAB(
            this, var5, var6, (float)var5 / this.size, (float)var6 / this.size, (float)(var5 + var1) / this.size, (float)(var6 + var2) / this.size
         );
      } else {
         return null;
      }
   }

   public TextureSetup textureSetup() {
      return this.textureSetup;
   }
}
