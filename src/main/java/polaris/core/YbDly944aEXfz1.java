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


import java.awt.Color;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.world.GameMode;
import net.minecraft.text.Text;
import net.minecraft.scoreboard.Team;
import net.minecraft.client.network.PlayerListEntry;
import net.minecraft.client.network.AbstractClientPlayerEntity;

@VaQXV
@dtp3NYrM8Z
@esYAbDw
public final class YbDly944aEXfz1 extends qy08BEOirmQ {
   public float animatedHeight;
   public static final float PANEL_ANIM = 0.3F;
   public final Set<String> activeStaffIds;
   public static final float FACE_SIZE = 10.0F;
   public static final float HEADER_HEIGHT = 20.0F;
   public float animatedWidth;
   public final Map<String, GQNTTnfvPs> staffMap = new LinkedHashMap<>();
   public static final float ROW_HEIGHT = 16.0F;
   public long lastUpdateTime;
   public final zxqxHGXdTV panelAnimation;
   public final Map<String, Float> staffAnimations = new LinkedHashMap<>();

   public YbDly944aEXfz1() {
      super("staff", "Staff", 300.0F, 150.0F, 140.0F, 20.0F);
      this.activeStaffIds = new HashSet<>();
      this.lastUpdateTime = System.currentTimeMillis();
      this.animatedWidth = 120.0F;
      this.animatedHeight = 20.0F;
      this.panelAnimation = new zxqxHGXdTV();
   }

   public void mcLVXrO(String var1, float var2, float var3, int var4) {
      int var5 = ColorUtil.rgba(255, 255, 255, var4);
      String var6 = var1 != null && !var1.isBlank() ? var1 : this.tiiQIlO("default");
      boolean var7 = this.pJSAud(var6, var2, var3, 10.0F, 0.125F, 0.125F, 0.25F, 0.25F, var5);
      boolean var8 = this.pJSAud(var6, var2, var3, 10.0F, 0.625F, 0.125F, 0.75F, 0.25F, var5);
      if (!var7 && !var8) {
         GuiRenderUtil.image(var6, var2, var3, 10.0F, 2.0F, var5);
      }
   }

   public void gGVJZW2WoQF(
      float var1, float var2, float var3, String var4, Color var5, String var6, String var7, String var8, Color var9, float var10, int var11
   ) {
      float var12 = var2 + 8.0F;
      int var13 = withAlpha(TEXT_COLOR, var11);
      float var14 = 8.0F;
      float var15 = 6.0F;
      float var16 = 5.0F;
      float var17 = 26.0F;
      if (var4 != null) {
         var17 = Math.max(var17, GuiRenderUtil.textWidth(TEXT_FONT, var4, 5.5F) + 8.0F);
      }

      float var18 = var1 + 8.0F;
      float var19 = var18 + var17 + 6.0F;
      float var20 = var19 + 10.0F + 5.0F;
      String var21 = var7 != null && !var7.isEmpty() ? var7 : "Игрок";
      float var22 = GuiRenderUtil.textWidth(TEXT_FONT, var8, 5.5F) + 14.0F;
      float var23 = var1 + var3 - var22 - 8.0F;
      GuiRenderUtil.text(TEXT_FONT, var21, var20, var12 - 3.0F, 7.0F, var13);
      int var24 = (int)(var11 * 0.22F);
      int var25 = var4 != null
         ? new Color(var5.getRed(), var5.getGreen(), var5.getBlue(), var24).getRGB()
         : new Color(50, 50, 55, (int)(var11 * 0.4F)).getRGB();
      GuiRenderUtil.rect(var18, var12 - 4.5F, var17, 9.0F, 2.5F, var25);
      if (var4 != null) {
         float var26 = GuiRenderUtil.textWidth(TEXT_FONT, var4, 5.5F);
         GuiRenderUtil.text(
            TEXT_FONT, var4, var18 + (var17 - var26) / 2.0F, var12 - 3.0F, 5.5F, new Color(var5.getRed(), var5.getGreen(), var5.getBlue(), var11).getRGB()
         );
      }

      int var27 = (int)(var11 * 0.18F);
      GuiRenderUtil.rect(var23, var12 - 4.5F, var22, 9.0F, 2.5F, new Color(var9.getRed(), var9.getGreen(), var9.getBlue(), var27).getRGB());
      GuiRenderUtil.rect(var23 + 4.0F, var12 - 1.5F, 3.0F, 3.0F, 1.5F, new Color(var9.getRed(), var9.getGreen(), var9.getBlue(), var11).getRGB());
      GuiRenderUtil.text(TEXT_FONT, var8, var23 + 11.0F, var12 - 3.0F, 5.5F, new Color(var9.getRed(), var9.getGreen(), var9.getBlue(), var11).getRGB());
      this.mcLVXrO(var6, var19, var12 - 5.0F, var11);
   }

   @Override
   public void render() {
      if (!this.selected()) {
         this.contentVisible(false);
      } else {
         HQpzZLJ78klBUBB5mi var1 = this.qKWaca7p();
         if (var1 != null) {
            this.O0t8LqcAAoXr(var1);
         }
      }
   }

   public boolean GOcoxqYS(String var1) {
      String var2 = var1.toLowerCase();
      return var2.contains("стажер")
         || var2.contains("хелпер")
         || var2.contains("админ")
         || var2.contains("модер")
         || var2.contains("ютубер")
         || var2.contains("владелец")
         || var2.contains("куратор")
         || var2.contains("owner")
         || var2.contains("admin")
         || var2.contains("mod")
         || var2.contains("helper")
         || var2.contains("support");
   }

   public HQpzZLJ78klBUBB5mi qKWaca7p() {
      if (this.mc.player != null && this.mc.world != null) {
         this.activeStaffIds.clear();
         if (this.mc.getNetworkHandler() != null) {
            for (PlayerListEntry var2 : this.mc.getNetworkHandler().getPlayerList()) {
               String var3 = var2.getProfile().name();
               String var4 = "";
               Team var5 = var2.getScoreboardTeam();
               if (var5 != null) {
                  var4 = var5.getDisplayName().getString().toLowerCase();
               }

               Text var6 = var2.getDisplayName();
               if (var6 != null) {
                  String var7 = var6.getString().toLowerCase();
                  if (this.GOcoxqYS(var7)) {
                     this.activeStaffIds.add(var3);
                     String var8 = this.kIYolUNbo2mW(var7);
                     Color var9 = this.rRjvvPyiBsN(var7);
                     String var10 = "ИГРАЕТ";
                     Color var11 = new Color(50, 200, 50);
                     GameMode var12 = var2.getGameMode();
                     if (var12 != null && var12 == GameMode.SPECTATOR) {
                        var10 = "СПЕК";
                        var11 = new Color(255, 75, 75);
                     }

                     String var13 = this.EaVd6tQleVn(null, var2, var3);
                     if (!this.staffMap.containsKey(var3)) {
                        this.staffMap.put(var3, new GQNTTnfvPs(var3, var8, var9, var13, var10, var11));
                     } else {
                        GQNTTnfvPs var14 = this.staffMap.get(var3);
                        var14.skin = var13;
                        var14.status = var10;
                        var14.statusColor = var11;
                        var14.role = var8;
                        var14.roleColor = var9;
                     }

                     this.staffAnimations.putIfAbsent(var3, 0.0F);
                  }
               }

               for (String var29 : ObGGz5tegdTliU.getStaffNames()) {
                  String var33 = ObGGz5tegdTliU.normalizeName(var29).toLowerCase();
                  if (ObGGz5tegdTliU.normalizeName(var3).toLowerCase().equals(var33)) {
                     this.activeStaffIds.add(var3);
                     String var37 = this.EaVd6tQleVn(null, var2, var3);
                     String var40 = "Active";
                     Color var43 = new Color(50, 200, 50);
                     GameMode var48 = var2.getGameMode();
                     if (var48 != null && var48 == GameMode.SPECTATOR) {
                        var40 = "СПЕК";
                        var43 = new Color(255, 75, 75);
                     }

                     if (!this.staffMap.containsKey(var3)) {
                        this.staffMap.put(var3, new GQNTTnfvPs(var3, "Staff", new Color(150, 150, 150), var37, var40, var43));
                     } else {
                        GQNTTnfvPs var52 = this.staffMap.get(var3);
                        var52.skin = var37;
                        var52.status = var40;
                        var52.statusColor = var43;
                     }

                     this.staffAnimations.putIfAbsent(var3, 0.0F);
                  }
               }
            }
         }

         boolean var20 = !this.activeStaffIds.isEmpty() || !this.staffAnimations.isEmpty();
         boolean var21 = !var20 && this.editPreview();
         this.panelAnimation.update();
         this.panelAnimation.run(!var20 && !var21 ? 0.0 : 1.0, 0.3F, !var20 && !var21 ? iWqUxwe7xRJ2JQOd.EXPO_IN : iWqUxwe7xRJ2JQOd.EXPO_OUT, true);
         float var22 = this.panelAnimation.get();
         this.contentVisible(var20 || var21 || var22 > 0.01F);
         if (var22 <= 0.0F && !this.panelAnimation.isAlive() && !var20 && !var21) {
            return null;
         }

         long var24 = System.currentTimeMillis();
         float var25 = (float)(var24 - this.lastUpdateTime) / 1000.0F;
         this.lastUpdateTime = var24;
         var25 = Math.min(var25, 0.1F);
         ArrayList var28 = new ArrayList();

         for (java.util.Map.Entry var34 : ((java.util.Map<?,?>)this.staffAnimations).entrySet()) {
            String var38 = (String)var34.getKey();
            float var41 = (Float)var34.getValue();
            float var44 = this.activeStaffIds.contains(var38) ? 1.0F : 0.0F;
            float var49 = var44 > var41 ? 11.0F : 8.5F;
            float var53 = smooth(var41, var44, var25, var49);
            if (Math.abs(var53 - var44) < 0.01F) {
               var53 = var44;
            }

            if (var53 <= 0.01F && var44 == 0.0F) {
               var28.add(var38);
            } else {
               this.staffAnimations.put(var38, var53);
            }
         }

         for (String var35 : (java.util.List<String>)(java.util.List<?>)var28) {
            this.staffAnimations.remove(var35);
            this.staffMap.remove(var35);
         }

         float var32 = this.drag.x;
         float var36 = this.drag.y;
         float var39 = 120.0F;
         float var42 = 0.0F;
         if (var21) {
            var42 = 1.0F;
            float var45 = Math.max(26.0F, GuiRenderUtil.textWidth(TEXT_FONT, "Хелпер", 5.5F) + 8.0F);
            float var50 = GuiRenderUtil.textWidth(TEXT_FONT, "Toffixxx ", 7.0F);
            float var54 = GuiRenderUtil.textWidth(TEXT_FONT, "ИГРАЕТ", 5.5F) + 14.0F;
            var39 = Math.max(8.0F + var45 + 6.0F + 10.0F + 5.0F + var50 + 8.0F + var54 + 8.0F, var39);
         } else {
            for (java.util.Map.Entry var51 : ((java.util.Map<?,?>)this.staffAnimations).entrySet()) {
               float var55 = (Float)var51.getValue();
               if (!(var55 <= 0.0F)) {
                  GQNTTnfvPs var15 = this.staffMap.get(var51.getKey());
                  if (var15 != null) {
                     var42 += var55;
                     float var16 = 26.0F;
                     if (var15.role != null) {
                        var16 = Math.max(var16, GuiRenderUtil.textWidth(TEXT_FONT, var15.role, 5.5F) + 8.0F);
                     }

                     float var17 = GuiRenderUtil.textWidth(TEXT_FONT, var15.name, 7.0F);
                     float var18 = GuiRenderUtil.textWidth(TEXT_FONT, var15.status, 5.5F) + 14.0F;
                     float var19 = 8.0F + var16 + 6.0F + 10.0F + 5.0F + var17 + 8.0F + var18 + 8.0F;
                     var39 = Math.max(var19, var39);
                  }
               }
            }
         }

         float var47 = 20.0F + var42 * 16.0F + 4.0F;
         this.animatedWidth = smooth(this.animatedWidth, var39, var25, 8.0F);
         this.animatedHeight = smooth(this.animatedHeight, var47, var25, 8.0F);
         if (Math.abs(this.animatedWidth - var39) < 0.3F) {
            this.animatedWidth = var39;
         }

         if (Math.abs(this.animatedHeight - var47) < 0.3F) {
            this.animatedHeight = var47;
         }

         this.size(this.animatedWidth, this.animatedHeight);
         return new HQpzZLJ78klBUBB5mi(var21, var22, var32, var36, this.animatedWidth, this.animatedHeight);
      } else {
         this.staffMap.clear();
         this.activeStaffIds.clear();
         this.contentVisible(false);
         return null;
      }
   }

   public void O0t8LqcAAoXr(HQpzZLJ78klBUBB5mi var1) {
      float var2 = var1.x;
      float var3 = var1.y;
      float var4 = var1.width;
      float var5 = var1.height;
      int var6 = (int)(255.0F * var1.alpha);
      drawPanel(var2, var3, var4, var5, var6, 5.0F);
      drawIosIndicator(var2, var3, var4, var5, var6);
      drawPanelHeader(var2, var3, var4, "Staff list", "c", var6);
      float var7 = var3 + 20.0F;
      if (var1.preview) {
         String var8 = this.tiiQIlO("Moderator");
         this.gGVJZW2WoQF(
            var2,
            var7,
            this.animatedWidth,
            "Хелпер",
            new Color(100, 100, 255),
            var8,
            "Toffixxx ",
            "ИГРАЕТ",
            new Color(50, 200, 50),
            1.0F,
            (int)(255.0F * var1.alpha)
         );
      } else {
         for (java.util.Map.Entry var9 : ((java.util.Map<?,?>)this.staffAnimations).entrySet()) {
            float var10 = (Float)var9.getValue();
            if (!(var10 <= 0.0F)) {
               GQNTTnfvPs var11 = this.staffMap.get(var9.getKey());
               if (var11 != null) {
                  int var12 = (int)(255.0F * var10 * var1.alpha);
                  float var13 = (1.0F - var10) * -16.0F;
                  float var14 = rowAppearLift(var10);
                  this.gGVJZW2WoQF(
                     var2 + var13,
                     var7 + var14,
                     this.animatedWidth,
                     var11.role,
                     var11.roleColor,
                     var11.skin,
                     var11.name,
                     var11.status,
                     var11.statusColor,
                     var10,
                     var12
                  );
                  var7 += var10 * 16.0F;
               }
            }
         }
      }
   }

   public boolean pJSAud(String var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8, int var9) {
      if (var1 != null && !var1.isBlank() && var9 >>> 24 != 0) {
         GuiRenderUtil.imageUvNearest(var1, var2, var3, var4, var4, 2.0F, 1.0F, var5, var6, var7, var8, var9);
         return true;
      } else {
         return false;
      }
   }

   public String EaVd6tQleVn(PlayerEntity var1, PlayerListEntry var2, String var3) {
      try {
         if (var1 instanceof AbstractClientPlayerEntity var4) {
            return var4.getSkin().body().texturePath().toString();
         }

         if (var2 != null) {
            return var2.getSkinTextures().body().texturePath().toString();
         }
      } catch (RuntimeException var5) {
      }

      return this.tiiQIlO(var3);
   }

   public String kIYolUNbo2mW(String var1) {
      if (var1.contains("владелец") || var1.contains("owner")) {
         return "Владелец";
      } else if (var1.contains("админ") || var1.contains("admin")) {
         return "Админ";
      } else if (var1.contains("модер") || var1.contains("mod")) {
         return "Модер";
      } else if (var1.contains("хелпер") || var1.contains("helper")) {
         return "Хелпер";
      } else if (var1.contains("стажер")) {
         return "Стажёр";
      } else if (var1.contains("ютубер") || var1.contains("youtube")) {
         return "ЮТубер";
      } else if (var1.contains("куратор")) {
         return "Куратор";
      } else {
         return var1.contains("support") ? "Саппорт" : "Staff";
      }
   }

   public String tiiQIlO(String var1) {
      return ((var1 == null ? 0 : var1.hashCode()) & 1) == 0
         ? "minecraft:textures/entity/player/wide/steve.png"
         : "minecraft:textures/entity/player/slim/alex.png";
   }

   public Color rRjvvPyiBsN(String var1) {
      if (var1.contains("владелец") || var1.contains("owner")) {
         return new Color(255, 50, 50);
      } else if (var1.contains("админ") || var1.contains("admin")) {
         return new Color(255, 75, 75);
      } else if (var1.contains("модер") || var1.contains("mod")) {
         return new Color(75, 150, 255);
      } else if (var1.contains("хелпер") || var1.contains("helper")) {
         return new Color(100, 100, 255);
      } else if (var1.contains("стажер")) {
         return new Color(150, 255, 150);
      } else if (var1.contains("ютубер")) {
         return new Color(255, 50, 50);
      } else {
         return var1.contains("куратор") ? new Color(255, 150, 50) : new Color(150, 150, 150);
      }
   }
}
