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


import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import java.io.File;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.MinecraftClient;

@nGBvL
@SRt3sbY
public final class qvmtB1xPwi {
   public final List<oBBsB1lerLZQQu> customParticles = new ArrayList<>();
   public boolean loaded;
   public static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
   public static final qvmtB1xPwi INSTANCE = new qvmtB1xPwi();

   public qvmtB1xPwi() {
   }

   public void adBrBvpKSl6() {
      File var1 = ZhVE1MzUmXTB();
      if (var1 != null) {
         try {
            if (var1.getParentFile() != null) {
               Files.createDirectories(var1.getParentFile().toPath());
            }

            Files.writeString(var1.toPath(), GSON.toJson(new j7MKnn1UKFo(1, this.customParticles)), StandardCharsets.UTF_8);
         } catch (Throwable var3) {
         }
      }
   }

   public synchronized oBBsB1lerLZQQu getById(String var1) {
      this.wfwpTcbTeh();

      for (oBBsB1lerLZQQu var3 : this.customParticles) {
         if (var3.getId().equals(var1)) {
            return var3;
         }
      }

      return null;
   }

   public synchronized void saveParticle(oBBsB1lerLZQQu var1) {
      this.wfwpTcbTeh();
      boolean var2 = false;

      for (int var3 = 0; var3 < this.customParticles.size(); var3++) {
         if (this.customParticles.get(var3).getId().equals(var1.getId())) {
            this.customParticles.set(var3, var1);
            var2 = true;
            break;
         }
      }

      if (!var2) {
         this.customParticles.add(var1);
      }

      this.adBrBvpKSl6();
   }

   public synchronized void removeParticle(String var1) {
      this.wfwpTcbTeh();
      this.customParticles.removeIf(var1x -> var1x.getId().equals(var1));
      this.adBrBvpKSl6();
   }

   public static File ZhVE1MzUmXTB() {
      try {
         MinecraftClient var0 = MinecraftClient.getInstance();
         if (var0 != null && var0.runDirectory != null) {
            File var1 = new File(var0.runDirectory, "polaris/particles");
            if (!var1.exists()) {
               var1.mkdirs();
            }

            return new File(var1, "custom_particles.json");
         }
      } catch (Throwable var2) {
      }

      return null;
   }

   public void wfwpTcbTeh() {
      if (!this.loaded) {
         this.loaded = true;
         File var1 = ZhVE1MzUmXTB();
         if (var1 != null && var1.isFile()) {
            try {
               String var2 = Files.readString(var1.toPath(), StandardCharsets.UTF_8);
               j7MKnn1UKFo var3 = (j7MKnn1UKFo)GSON.fromJson(var2, j7MKnn1UKFo.class);
               if (var3 != null && var3.particles != null) {
                  this.customParticles.addAll(var3.particles);
               }
            } catch (Throwable var4) {
            }
         }

         if (this.customParticles.isEmpty()) {
            this.customParticles.add(oBBsB1lerLZQQu.createStar("custom_star", "3D Star"));
            this.customParticles.add(oBBsB1lerLZQQu.createRing("custom_ring", "Energy Ring"));
            this.customParticles.add(oBBsB1lerLZQQu.createPyramid("custom_pyramid", "Pyramid 3D"));
            this.adBrBvpKSl6();
         }
      }
   }

   public static qvmtB1xPwi getInstance() {
      return INSTANCE;
   }

   public synchronized List<oBBsB1lerLZQQu> getCustomParticles() {
      this.wfwpTcbTeh();
      return new ArrayList<>(this.customParticles);
   }
}
