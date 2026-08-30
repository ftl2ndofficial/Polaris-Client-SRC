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
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.client.gui.Click;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.ChatScreen;

@SRt3sbY
@nGBvL
@esYAbDw
public final class NWjyHf4OjQs {
   public static final float HIT_PADDING = 3.0F;
   public vCSHtlC24eI7J active;
   public static final NWjyHf4OjQs INSTANCE = new NWjyHf4OjQs();
   public final Map<String, vCSHtlC24eI7J> components = new LinkedHashMap<>();
   public long lastFrameNs;
   public int nextOrder;
   public static final Gson GSON = new GsonBuilder().setPrettyPrinting().disableHtmlEscaping().create();
   public static final String FILE_NAME = "drags.polaris";
   public final List<vCSHtlC24eI7J> sortedScratch;
   public boolean loaded;
   public final Map<String, MmZfJqgTkPmROlkiO> pendingStates = new LinkedHashMap<>();
   public q2y9iFDJBK8G0EVxSF screen;

   public NWjyHf4OjQs() {
      this.sortedScratch = new ArrayList<>();
      this.screen = new q2y9iFDJBK8G0EVxSF(1.0F, 1.0F, 1.0F);
      this.lastFrameNs = System.nanoTime();
   }

   public void cancelActiveElement() {
      HygqDUnF34VNfwhK.getInstance().close();
      if (this.active != null) {
         this.active.endMove();
         this.active.commitClamp(this.screen);
         this.active = null;
         this.save();
      }
   }

   public void bringToFront(vCSHtlC24eI7J var1) {
      if (var1 != null) {
         var1.order(this.nextOrder++);
         this.save();
      }
   }

   public Path DotRnfQXLVuv() {
      return lOCoq7SFAn.systemDirectory().resolve("drags.polaris");
   }

   public static String aQ4bukc(String var0) {
      return var0.trim().toLowerCase().replace(' ', '_');
   }

   public boolean uIxdRHCSiA() {
      MinecraftClient var1 = MinecraftClient.getInstance();
      return var1 != null
         && var1.player != null
         && var1.world != null
         && var1.currentScreen instanceof ChatScreen
         && !sWLsyZCdr9smWDd.shouldSuppressHud(var1);
   }

   public boolean handleMouseReleased(Click var1) {
      if (this.active == null) {
         return false;
      }

      boolean var2 = this.uIxdRHCSiA();
      this.active.endMove();
      this.active.commitClamp(this.screen);
      this.active = null;
      this.save();
      return var2;
   }

   public void load() {
      this.loaded = true;
      Path var1 = this.DotRnfQXLVuv();
      if (Files.exists(var1)) {
         try (BufferedReader var2 = Files.newBufferedReader(var1, StandardCharsets.UTF_8)) {
            JsonObject var3 = JsonParser.parseReader(var2).getAsJsonObject();
            if (var3 != null && var3.has("components") && var3.get("components").isJsonObject()) {
               JsonObject var4 = var3.getAsJsonObject("components");

               for (String var6 : var4.keySet()) {
                  MmZfJqgTkPmROlkiO var7 = (MmZfJqgTkPmROlkiO)GSON.fromJson(var4.get(var6), MmZfJqgTkPmROlkiO.class);
                  if (var7 != null && var7.oYIUTrZu1T()) {
                     String var8 = aQ4bukc(var6);
                     this.pendingStates.put(var8, var7);
                     vCSHtlC24eI7J var9 = this.components.get(var8);
                     if (var9 != null) {
                        var9.applyState(var7.x, var7.y, var7.width, var7.height, var7.visible, var7.order);
                        this.nextOrder = Math.max(this.nextOrder, var7.order + 1);
                     }
                  }
               }
            }
         } catch (Exception var12) {
            System.err.println("Failed to load element config: " + var1 + " (" + var12.getMessage() + ")");
         }
      }
   }

   public boolean canEditCurrentScreen() {
      return this.uIxdRHCSiA();
   }

   public void renderEditorOverlay(DrawContext var1, q2y9iFDJBK8G0EVxSF var2) {
      if (!this.uIxdRHCSiA()) {
         HygqDUnF34VNfwhK.getInstance().close();
      } else {
         this.frame(var2);

         for (vCSHtlC24eI7J var4 : this.ROrJesgR()) {
            if (var4.visible()) {
               this.D6Bqx1tZdMrc(var4);
            }
         }

         HygqDUnF34VNfwhK var5 = HygqDUnF34VNfwhK.getInstance();
         if (var5.isOpen()) {
            GuiRenderUtil.beginFrame(var1);
            float[] var6 = this.Hbsqp1sf();
            var5.render(var6[0], var6[1]);
            GuiRenderUtil.flush();
         }
      }
   }

   public float[] Hbsqp1sf() {
      MinecraftClient var1 = MinecraftClient.getInstance();
      if (var1 != null && var1.mouse != null && var1.getWindow() != null) {
         float var2 = Math.max(1.0E-4F, q2y9iFDJBK8G0EVxSF.current().coordinateScale());
         return new float[]{(float)var1.mouse.getScaledX(var1.getWindow()) / var2, (float)var1.mouse.getScaledY(var1.getWindow()) / var2};
      } else {
         return new float[]{-1.0F, -1.0F};
      }
   }

   public List<vCSHtlC24eI7J> ROrJesgR() {
      this.sortedScratch.clear();
      this.sortedScratch.addAll(this.components.values());
      this.sortedScratch.sort(Comparator.comparingInt(vCSHtlC24eI7J::order));
      return this.sortedScratch;
   }

   public void save() {
      if (this.loaded) {
         Path var1 = this.DotRnfQXLVuv();

         try {
            Files.createDirectories(var1.getParent());
            Path var2 = var1.resolveSibling(var1.getFileName() + ".tmp");

            try (BufferedWriter var3 = Files.newBufferedWriter(var2, StandardCharsets.UTF_8)) {
               JsonObject var4 = new JsonObject();
               var4.addProperty("version", 1);
               JsonObject var5 = new JsonObject();

               for (vCSHtlC24eI7J var7 : this.components.values()) {
                  var5.add(var7.id(), GSON.toJsonTree(MmZfJqgTkPmROlkiO.AgqmQu4Ki(var7)));
               }

               var4.add("components", var5);
               GSON.toJson(var4, var3);
            }

            try {
               Files.move(var2, var1, StandardCopyOption.REPLACE_EXISTING, StandardCopyOption.ATOMIC_MOVE);
            } catch (AtomicMoveNotSupportedException var9) {
               Files.move(var2, var1, StandardCopyOption.REPLACE_EXISTING);
            }
         } catch (IOException var11) {
            System.err.println("Failed to save element config: " + var1 + " (" + var11.getMessage() + ")");
         }
      }
   }

   public void updateActiveElementFromMouse() {
      if (this.active != null && this.uIxdRHCSiA()) {
         MinecraftClient var1 = MinecraftClient.getInstance();
         if (var1 != null && var1.mouse != null && var1.getWindow() != null) {
            q2y9iFDJBK8G0EVxSF var2 = q2y9iFDJBK8G0EVxSF.current();
            this.frame(var2);
            float var3 = Math.max(1.0E-4F, var2.coordinateScale());
            float var4 = (float)var1.mouse.getScaledX(var1.getWindow()) / var3;
            float var5 = (float)var1.mouse.getScaledY(var1.getWindow()) / var3;
            this.active.moveTo(var4, var5, this.screen);
         }
      }
   }

   public static NWjyHf4OjQs getInstance() {
      return INSTANCE;
   }

   public vCSHtlC24eI7J jYBcML(float var1, float var2) {
      vCSHtlC24eI7J var3 = null;
      int var4 = Integer.MIN_VALUE;

      for (vCSHtlC24eI7J var6 : this.components.values()) {
         int var7 = var6.order();
         if (var7 > var4 && var6.hit(var1, var2, 3.0F)) {
            var3 = var6;
            var4 = var7;
         }
      }

      return var3;
   }

   public vCSHtlC24eI7J register(String var1, String var2, float var3, float var4) {
      if (var1 != null && !var1.isBlank()) {
         String var5 = aQ4bukc(var1);
         vCSHtlC24eI7J var6 = this.components.get(var5);
         if (var6 != null) {
            return var6;
         }

         vCSHtlC24eI7J var7 = new vCSHtlC24eI7J(var5, var2 != null && !var2.isBlank() ? var2 : var5, var3, var4, this.nextOrder++);
         MmZfJqgTkPmROlkiO var8 = this.pendingStates.get(var5);
         if (var8 != null) {
            var7.applyState(var8.x, var8.y, var8.width, var8.height, var8.visible, var8.order);
            this.nextOrder = Math.max(this.nextOrder, var8.order + 1);
         }

         this.components.put(var5, var7);
         return var7;
      } else {
         throw new IllegalArgumentException("Element id cannot be empty");
      }
   }

   public void frame(q2y9iFDJBK8G0EVxSF var1) {
      if (var1 != null && var1.valid()) {
         this.screen = var1;
      }

      long var2 = System.nanoTime();
      float var4 = Math.min(0.05F, Math.max(0.0F, (float)(var2 - this.lastFrameNs) / 1.0E9F));
      this.lastFrameNs = var2;

      for (vCSHtlC24eI7J var6 : this.components.values()) {
         var6.clamp(this.screen);
         var6.tickMotion(var4);
      }
   }

   public boolean handleMouseDragged(Click var1) {
      if (var1 != null && this.active != null && this.uIxdRHCSiA()) {
         this.active.moveTo((float)var1.x(), (float)var1.y(), this.screen);
         return true;
      } else {
         return false;
      }
   }

   public boolean handleMouseClicked(Click var1) {
      if (var1 != null && this.uIxdRHCSiA()) {
         float var2 = (float)var1.x();
         float var3 = (float)var1.y();
         HygqDUnF34VNfwhK var4 = HygqDUnF34VNfwhK.getInstance();
         if (var4.isOpen() && var4.mouseClicked(var2, var3, var1.button())) {
            return true;
         }

         this.frame(q2y9iFDJBK8G0EVxSF.current());
         vCSHtlC24eI7J var5 = this.jYBcML(var2, var3);
         if (var1.button() == 1) {
            var4.close();
            return false;
         }

         if (var1.button() != 0) {
            return false;
         }

         var4.close();
         if (var5 == null) {
            return false;
         }

         if (var5.locked()) {
            return true;
         }

         this.active = var5;
         this.active.order(this.nextOrder++);
         this.active.beginMove(var2, var3);
         return true;
      } else {
         return false;
      }
   }

   public void resetAllPositions() {
      for (vCSHtlC24eI7J var2 : this.components.values()) {
         var2.resetPosition();
         var2.clamp(this.screen);
      }

      this.save();
   }

   public List<vCSHtlC24eI7J> components() {
      return List.copyOf(this.components.values());
   }

   public void D6Bqx1tZdMrc(vCSHtlC24eI7J var1) {
   }
}
