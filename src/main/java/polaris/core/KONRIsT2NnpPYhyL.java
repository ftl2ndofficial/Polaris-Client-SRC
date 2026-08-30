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
import java.nio.ByteBuffer;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import java.util.Map.Entry;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.minecraft.util.Formatting;
import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Identifier;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.hud.BossBarHud;
import net.minecraft.client.gui.hud.ClientBossBar;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.client.network.PlayerListEntry;
import org.lwjgl.opengl.GL11;
import polaris.mixin.accessor.BossHealthOverlayAccessor;

@Ml5nP
@nGBvL
public final class KONRIsT2NnpPYhyL extends qy08BEOirmQ {
   public final aRqZuJ93KGMBi52KC adaptBAnim;
   public static final float NOTIFICATION_PILL_H = 20.0F;
   public static final float BAR_MAX_H = 6.0F;
   public boolean useDark;
   public static final String AIRPLANE_ICON = "cataclysm:textures/ui/elements/airplane.png";
   public Oj2RdzXtqbxWooPx displayedNotif;
   public static final float ISLAND_Y = 7.0F;
   public static final float MIN_PILL_W = 48.0F;
   public final aRqZuJ93KGMBi52KC adaptRAnim;
   public static final float BAR_W = 2.0F;
   public final Set<String> warnedExpiringEffects;
   public final aRqZuJ93KGMBi52KC statusAnim;
   public static final float NOTIFICATION_RADIUS = 9.0F;
   public static final float TEXT_Y_NUDGE = -0.6F;
   public static final String DEFAULT_LABEL = "Polaris";
   public static final DateTimeFormatter TIME_FORMATTER = DateTimeFormatter.ofPattern("HH:mm");
   public static final int BAR_COUNT = 4;
   public static final float TIMER_LABEL_GAP = 3.5F;
   public static final float TEXT_SIZE = 7.0F;
   public static volatile long lastRenderMs;
   public static final float SIDE_GAP = 4.0F;
   public float pillRadius;
   public static final float PLANE_SIZE = 8.0F;
   public static final float DEFAULT_RADIUS = 7.0F;
   public static final float BAR_STEP = 2.7F;
   public static final ByteBuffer PIXEL_BUFFER = ByteBuffer.allocateDirect(4);
   public float pillW = 48.0F;
   public static final float TIMER_TEXT_SIZE = 6.0F;
   public boolean switchingNotif;
   public final aRqZuJ93KGMBi52KC adaptGAnim;
   public final ModeSetting durabilityWarnings;
   public long lastAdaptSampleAt;
   public static final long SHOW_MS = 1000L;
   public static volatile long activeRevision = 0L;
   public final aRqZuJ93KGMBi52KC showPingAnim;
   public static final float TIMER_CAP_PAD = 2.75F;
   public float pillH = 15.0F;
   public boolean pingSoundPlayed;
   public Oj2RdzXtqbxWooPx pendingNotif;
   public long lastSeenRevision;
   public static Boolean airplaneIconExists = null;
   public final aRqZuJ93KGMBi52KC notifAnim;
   public static volatile float lastBottomFixed;
   public static final Pattern TIME_MM_SS = Pattern.compile("\\b\\d{1,2}:\\d{2}\\b");
   public static final long WARNING_SHOW_MS = 2200L;
   public static volatile Oj2RdzXtqbxWooPx active = null;
   public static final float DEFAULT_PILL_H = 15.0F;
   public final ModeSetting showPingSetting;
   public final aRqZuJ93KGMBi52KC radiusAnim;
   public static final float BAR_GROUP_W = 10.1F;
   public final aRqZuJ93KGMBi52KC heightAnim;
   public final aRqZuJ93KGMBi52KC widthAnim;
   public long nextArmorCheckAt;
   public final ModeSetting effectWarnings;
   public final zxqxHGXdTV panelAnimation;
   public static final Pattern TIME_DIGITS = Pattern.compile("\\b\\d{1,3}\\b");
   public static volatile long activeEnd = 0L;

   public KONRIsT2NnpPYhyL() {
      super("dynamic_island", "DynamicIsland", 0.0F, 7.0F, 48.0F, 15.0F);
      this.pillRadius = 7.0F;
      this.displayedNotif = null;
      this.pendingNotif = null;
      this.switchingNotif = false;
      this.lastSeenRevision = -1L;
      this.widthAnim = new aRqZuJ93KGMBi52KC(500L, 48.0F, aRqZuJ93KGMBi52KC.SIZE);
      this.heightAnim = new aRqZuJ93KGMBi52KC(500L, 15.0F, aRqZuJ93KGMBi52KC.SIZE);
      this.radiusAnim = new aRqZuJ93KGMBi52KC(500L, 7.0F, aRqZuJ93KGMBi52KC.SIZE);
      this.statusAnim = new aRqZuJ93KGMBi52KC(500L, 1.0F, aRqZuJ93KGMBi52KC.SIZE);
      this.notifAnim = new aRqZuJ93KGMBi52KC(500L, 0.0F, aRqZuJ93KGMBi52KC.SIZE);
      this.showPingAnim = new aRqZuJ93KGMBi52KC(500L, 0.0F, aRqZuJ93KGMBi52KC.BAKEK);
      this.adaptRAnim = new aRqZuJ93KGMBi52KC(300L, 255.0F, aRqZuJ93KGMBi52KC.LINEAR);
      this.adaptGAnim = new aRqZuJ93KGMBi52KC(300L, 255.0F, aRqZuJ93KGMBi52KC.LINEAR);
      this.adaptBAnim = new aRqZuJ93KGMBi52KC(300L, 255.0F, aRqZuJ93KGMBi52KC.LINEAR);
      this.pingSoundPlayed = false;
      this.useDark = false;
      this.lastAdaptSampleAt = 0L;
      this.warnedExpiringEffects = new HashSet<>();
      this.nextArmorCheckAt = 0L;
      this.panelAnimation = new zxqxHGXdTV();
      this.showPingSetting = new ModeSetting("Показывать пинг", "show_ping", true);
      this.effectWarnings = new ModeSetting("Предупр. о зельях", "warn_effects", true);
      this.durabilityWarnings = new ModeSetting("Предупр. о брони", "warn_durability", true);
   }

   public static boolean oHqmyGH() {
      if (airplaneIconExists == null) {
         airplaneIconExists = hlU1nCHBaVD("cataclysm:textures/ui/elements/airplane.png");
      }

      return airplaneIconExists;
   }

   public int eoqOMFjB(int var1, float var2) {
      int var3 = PFglzC((int)(var1 * var2));
      int var4 = PFglzC(Math.round(this.adaptRAnim.get()));
      int var5 = PFglzC(Math.round(this.adaptGAnim.get()));
      int var6 = PFglzC(Math.round(this.adaptBAnim.get()));
      return var3 << 24 | var4 << 16 | var5 << 8 | var6;
   }

   public static Color XbzHnfGwYixR(float var0, float var1) {
      try {
         PIXEL_BUFFER.clear();
         GL11.glReadPixels((int)var0, (int)var1, 1, 1, 6408, 5121, PIXEL_BUFFER);
         int var2 = PIXEL_BUFFER.get(0) & 255;
         int var3 = PIXEL_BUFFER.get(1) & 255;
         int var4 = PIXEL_BUFFER.get(2) & 255;
         return new Color(var2, var3, var4);
      } catch (Throwable var5) {
         return null;
      }
   }

   public static boolean YhNLY2Di(Oj2RdzXtqbxWooPx var0, Oj2RdzXtqbxWooPx var1) {
      if (var0 == var1) {
         return true;
      } else {
         return var0 != null && var1 != null
            ? Objects.equals(var0.text(), var1.text()) && Objects.equals(var0.icon(), var1.icon()) && var0.type() == var1.type()
            : false;
      }
   }

   public String urslEEgGm(String var1) {
      if (var1 == null) {
         return null;
      }

      Matcher var2 = TIME_MM_SS.matcher(var1);
      if (var2.find()) {
         return var2.group();
      }

      Matcher var3 = TIME_DIGITS.matcher(var1);
      return var3.find() ? var3.group() + "s" : null;
   }

   public static float pETescKA(float var0, float var1, float var2) {
      return var0 + (var1 - var2) * 0.5F + -0.6F * (var2 / 7.0F);
   }

   public static float a3nYEgfI(float var0, float var1, float var2) {
      return pETescKA(var0, var1, var2);
   }

   public void UqfGKbL() {
      long var1 = System.currentTimeMillis();
      if (var1 >= this.nextArmorCheckAt) {
         this.nextArmorCheckAt = var1 + 1200L;
         this.TEPMiZWAM();
      }
   }

   public static int QO9F1KMvtI2(int var0, float var1) {
      int var2 = var0 >>> 24 & 0xFF;
      int var3 = PFglzC((int)(var2 * var1));
      return var0 & 16777215 | var3 << 24;
   }

   public static boolean isLive() {
      return System.currentTimeMillis() - lastRenderMs < 250L;
   }

   public float BhPswSVRPn(String var1, String var2) {
      float var3 = GuiRenderUtil.textWidth(TEXT_FONT, var1, 7.0F);
      float var4 = GuiRenderUtil.textWidth(TEXT_FONT, hmHKrPdASGFX(var2), 6.0F);
      return 17.0F + var3 + var4;
   }

   public static boolean WJDuYbLIhOK(String var0) {
      return var0.contains("pvp")
         || var0.contains("пвп")
         || var0.contains("режим боя")
         || var0.contains("в бою")
         || var0.contains("бой:")
         || var0.contains("combat");
   }

   public void ffvJNS(float var1, float var2, int var3) {
      if (oHqmyGH()) {
         float var4 = var2;
         GuiRenderUtil.image("cataclysm:textures/ui/elements/airplane.png", var1, var4, 8.0F, 8.0F, 0.0F, var3);
      }
   }

   public static boolean GSJLBfDbx84(String var0) {
      return var0.contains("телепортац")
         || var0.contains("телепорт")
         || var0.contains("перемещ")
         || var0.contains("teleport")
         || var0.contains("tp ");
   }

   public void Ui2EuQjb4() {
      long var1 = System.currentTimeMillis();
      if (var1 - this.lastAdaptSampleAt >= 500L && this.mc.currentScreen == null) {
         this.lastAdaptSampleAt = var1;

         try {
            float var3 = this.mc.getWindow().getFramebufferWidth() / 2.0F;
            float var4 = this.mc.getWindow().getFramebufferHeight() - 12.0F;
            Color var5 = XbzHnfGwYixR(var3, var4);
            if (var5 != null) {
               float var6 = (var5.getRed() + var5.getGreen() + var5.getBlue()) / 3.0F;
               this.useDark = var6 > 70.0F;
            }
         } catch (Throwable var7) {
         }
      }

      float var8 = this.useDark ? 0.0F : 255.0F;
      this.adaptRAnim.update(var8);
      this.adaptGAnim.update(var8);
      this.adaptBAnim.update(var8);
   }

   public static float bossbarPushDown() {
      if (!isLive()) {
         return 0.0F;
      }

      float var0 = GuiRenderUtil.guiToFixed(1.0F);
      float var1 = Math.abs(var0) <= 1.0E-4F ? lastBottomFixed : lastBottomFixed / var0;
      return Math.max(0.0F, var1 + 4.0F - 12.0F);
   }

   public int nBdSvm(int var1) {
      int var2 = PFglzC(Math.round(this.adaptRAnim.get()));
      return var1 << 24 | var2 << 16 | var2 << 8 | var2;
   }

   public void FdJSPkFN8(float var1, float var2, int var3, float var4) {
      Color var5 = HQYMOA2zFW.current().accentColor();
      Color var6 = lLS8ahkE(var5, Color.BLACK, 0.55F);
      int var7 = withAlpha(var6.getRGB(), var3);
      int var8 = withAlpha(var5.getRGB(), var3);
      float var9 = 7.0F;
      float var10 = var1 - 6.0F + 10.0F * var4;
      float var11 = var2 + (this.pillH - var9) * 0.5F;
      GuiRenderUtil.rect(var10, var11, var9, var9, 3.0F, var7, var7, var7, var8);
      GuiRenderUtil.text(
         TEXT_FONT,
         "Polaris",
         var1 + 25.0F - 10.0F * var4,
         a3nYEgfI(var2, this.pillH, 7.0F),
         7.0F,
         HQYMOA2zFW.current().textWithAlpha(var3)
      );
   }

   public String zuyFtsckcT() {
      if (this.mc != null && this.mc.inGameHud != null) {
         try {
            BossBarHud var1 = this.mc.inGameHud.getBossBarHud();
            if (var1 == null) {
               return null;
            }

            Map var2 = ((BossHealthOverlayAccessor)var1).cataclysm$getEvents();
            if (var2 == null) {
               return null;
            }

            for (Map.Entry var4 : ((Map<?,?>)var2).entrySet()) {
               ClientBossBar var5 = (ClientBossBar)var4.getValue();
               if (var5 != null && var5.getName() != null) {
                  String var6 = Formatting.strip(var5.getName().getString());
                  if (var6 != null && !var6.isEmpty()) {
                     String var7 = var6.toLowerCase(Locale.ROOT);
                     if (WJDuYbLIhOK(var7)) {
                        return var6;
                     }
                  }
               }
            }
         } catch (Exception var8) {
         }

         return null;
      } else {
         return null;
      }
   }

   @Override
   public void render() {
      if (this.mc != null && this.mc.player != null && this.mc.getWindow() != null) {
         if (!this.selected()) {
            this.contentVisible(false);
         } else {
            this.panelAnimation.update();
            this.panelAnimation.run(1.0, 0.24F, iWqUxwe7xRJ2JQOd.EXPO_OUT, true);
            float var1 = this.panelAnimation.get();
            this.contentVisible(var1 > 0.01F);
            if (!(var1 <= 0.01F)) {
               if (this.effectWarnings.getValue()) {
                  this.ceIfvsB4UJuS();
               }

               if (this.durabilityWarnings.getValue()) {
                  this.UqfGKbL();
               }

               if (active != null && System.currentTimeMillis() >= activeEnd) {
                  active = null;
                  activeEnd = 0L;
               }

               if (this.lastSeenRevision != activeRevision) {
                  this.UlRKtVJ8();
                  this.lastSeenRevision = activeRevision;
               }

               float var2 = GuiRenderUtil.getFixedScaledWidth();
               boolean var3 = active != null && System.currentTimeMillis() < activeEnd;
               if (var3 && this.displayedNotif == null && !this.switchingNotif) {
                  this.displayedNotif = active;
               }

               if (this.switchingNotif && this.notifAnim.get() <= 0.02F) {
                  this.displayedNotif = this.pendingNotif;
                  this.pendingNotif = null;
                  this.switchingNotif = false;
               }

               boolean var4 = !this.switchingNotif && var3;
               float var5 = this.notifAnim.update(var4);
               Oj2RdzXtqbxWooPx var6 = !(var5 > 0.02F) && !var4 ? null : this.displayedNotif;
               if (!var4 && var5 <= 0.02F && !this.switchingNotif) {
                  this.displayedNotif = null;
               }

               boolean var7 = var6 != null && var5 > 0.02F;
               String var8 = this.phvTR7lNg();
               boolean var9 = var8 != null && !var8.isEmpty();
               String var10 = this.zuyFtsckcT();
               boolean var11 = var10 != null && !var10.isEmpty();
               float var12;
               if (var7) {
                  var12 = this.statusAnim.update(1.0F);
               } else if (!var9 && !var11) {
                  var12 = this.statusAnim.update(1.0F);
               } else {
                  var12 = this.statusAnim.update(1.0F);
               }

               float var14 = var7 ? 20.0F : 15.0F;
               float var15 = var7 ? 9.0F : 7.0F;
               float var13;
               if (var7) {
                  float var16 = GuiRenderUtil.textWidth(TEXT_FONT, var6.text(), 7.0F);
                  var13 = 21.0F + var16 + 7.0F;
               } else if (var9) {
                  var13 = this.BhPswSVRPn("Телепорт", this.urslEEgGm(var8));
                  var14 = 15.0F;
                  var15 = 7.0F;
               } else if (var11) {
                  var13 = this.BhPswSVRPn("Вы в PVP режиме", this.urslEEgGm(var10));
                  var14 = 15.0F;
                  var15 = 7.0F;
               } else {
                  float var30 = GuiRenderUtil.textWidth(TEXT_FONT, "Polaris", 7.0F);
                  var13 = 20.0F + var30;
               }

               var13 = Math.max(var13, 48.0F);
               this.pillW = this.widthAnim.update(var13);
               this.pillH = this.heightAnim.update(var14);
               this.pillRadius = this.radiusAnim.update(var15);
               String var31 = LocalTime.now().format(TIME_FORMATTER);
               float var17 = GuiRenderUtil.textWidth(TEXT_FONT, var31, 7.0F);
               float var18 = var2 / 2.0F - this.pillW / 2.0F;
               float var19 = 7.0F;
               float var20 = a3nYEgfI(var19, this.pillH, 7.0F);
               float var21 = this.pillW + var17 + 8.0F;
               this.size(var21, this.pillH + 2.0F);
               this.drag.position(var18 - var17 - 4.0F, var19);
               this.drag.locked(true);
               float var22 = this.showPingAnim.get();
               if (this.showPingSetting.getValue()) {
                  float var23 = 14.1F + 4.0F * var22;
                  this.size(var21 + var23, this.pillH + 2.0F);
               }

               int var32 = (int)(255.0F * var1);
               this.Ui2EuQjb4();
               int var24 = this.eoqOMFjB(var32, 1.0F);
               GuiRenderUtil.text(TEXT_FONT, var31, var18 - var17 - 4.0F, var20, 7.0F, var24);
               int var25 = PFglzC((int)(var32 * HQYMOA2zFW.current().hudOpacity));
               int var26 = PFglzC((int)(var32 * 0.1F));
               int var27 = this.nBdSvm(var26);
               GuiRenderUtil.rect(var18 - 1.0F, var19 - 1.0F, this.pillW + 2.0F, this.pillH + 2.0F, this.pillRadius + 1.0F, var27);
               frjNbUbs2zkFZF.background(
                  var18,
                  var19,
                  this.pillW,
                  this.pillH,
                  this.pillRadius,
                  Math.max(8.0F, HQYMOA2zFW.BLUR_RADIUS * 0.85F),
                  2.0F,
                  HQYMOA2zFW.current().backgroundWithAlpha(var25)
               );
               drawShine(var18, var19, this.pillW, this.pillH, this.pillRadius, var32 / 255.0F);
               if (var7) {
                  this.DgGvwgMg(var18, var19, var6, var32, var5);
               } else if (var9) {
                  String var28 = this.urslEEgGm(var8);
                  this.MDcTOFjJW(var18, var19, new Color(1798116), "Телепорт", var28, var32, var12);
               } else if (var11) {
                  String var33 = this.urslEEgGm(var10);
                  this.MDcTOFjJW(var18, var19, new Color(185, 28, 28), "Вы в PVP режиме", var33, var32, var12);
               } else {
                  this.FdJSPkFN8(var18, var19, var32, var12);
               }

               if (this.showPingSetting.getValue()) {
                  this.By3rMNk9L(var18, this.pillW, var19, var24, var32);
               }

               lastBottomFixed = var19 + this.pillH;
               lastRenderMs = System.currentTimeMillis();
            }
         }
      }
   }

   public void UlRKtVJ8() {
      Oj2RdzXtqbxWooPx var1 = active;
      if (var1 == null) {
         this.pendingNotif = null;
         this.switchingNotif = false;
      } else if (this.displayedNotif == null || this.notifAnim.get() <= 0.02F) {
         this.displayedNotif = var1;
         this.pendingNotif = null;
         this.switchingNotif = false;
      } else if (YhNLY2Di(this.displayedNotif, var1)) {
         this.pendingNotif = null;
         this.switchingNotif = false;
      } else {
         this.pendingNotif = var1;
         this.switchingNotif = true;
      }
   }

   public static int PFglzC(int var0) {
      return Math.max(0, Math.min(255, var0));
   }

   public void MDcTOFjJW(float var1, float var2, Color var3, String var4, String var5, int var6, float var7) {
      String var8 = var5 == null ? "" : var5;
      float var9 = GuiRenderUtil.textWidth(TEXT_FONT, hmHKrPdASGFX(var8), 6.0F);
      float var10 = 5.5F + var9;
      float var11 = 8.0F;
      float var12 = var1 - 16.0F + 20.0F * var7;
      float var13 = var2 + (this.pillH - var11) * 0.5F;
      int var14 = PFglzC((int)(var6 * var7));
      Color var15 = new Color(var3.getRed(), var3.getGreen(), var3.getBlue(), var14);
      GuiRenderUtil.rect(var12, var13, var10, var11, 3.0F, var15.getRGB());
      int var16 = PFglzC(var14) << 24 | 16777215;
      if (!var8.isEmpty()) {
         float var17 = GuiRenderUtil.textWidth(TEXT_FONT, var8, 6.0F);
         float var18 = var12 + (var10 - var17) * 0.5F;
         float var19 = pETescKA(var13, var11, 6.0F);
         BfiHipK8rTQTEezTx.draw(TEXT_FONT, "island_timer_" + var4, var8, var18, var19, 6.0F, var16);
      }

      float var20 = var12 + var10 + 3.5F;
      GuiRenderUtil.text(TEXT_FONT, var4, var20, a3nYEgfI(var2, this.pillH, 7.0F), 7.0F, HQYMOA2zFW.current().textWithAlpha(PFglzC((int)(var6 * var7))));
   }

   public static Color lLS8ahkE(Color var0, Color var1, float var2) {
      int var3 = (int)(var0.getRed() * (1.0F - var2) + var1.getRed() * var2);
      int var4 = (int)(var0.getGreen() * (1.0F - var2) + var1.getGreen() * var2);
      int var5 = (int)(var0.getBlue() * (1.0F - var2) + var1.getBlue() * var2);
      return new Color(PFglzC(var3), PFglzC(var4), PFglzC(var5));
   }

   public void ceIfvsB4UJuS() {
      if (this.mc.player != null) {
         HashSet var1 = new HashSet();

         for (StatusEffectInstance var3 : this.mc.player.getStatusEffects()) {
            String var4 = ((StatusEffect)var3.getEffectType().value()).getName().getString();
            int var5 = var3.getAmplifier() + 1;
            String var6 = var4 + ":" + var5;
            var1.add(var6);
            int var7 = var3.getDuration() / 20;
            if (var7 > 0 && var7 <= 30 && !this.warnedExpiringEffects.contains(var6)) {
               addNotification("Зелье " + var4 + " " + var5 + " заканчивается (" + var7 + "s)", Dzg3oSMhlqpSx3MlZy.WARNING);
               this.warnedExpiringEffects.add(var6);
            }
         }

         Iterator var8 = this.warnedExpiringEffects.iterator();

         while (var8.hasNext()) {
            String var9 = (String)var8.next();
            if (!var1.contains(var9)) {
               var8.remove();
            }
         }
      }
   }

   public void By3rMNk9L(float var1, float var2, float var3, int var4, int var5) {
      float var6 = var3 + (this.pillH - 8.0F) * 0.5F;
      float var7 = var1 + var2 + 4.0F + 1.0500002F;
      if (!this.mc.isConnectedToLocalServer() && this.mc.getNetworkHandler() != null) {
         int var8 = 0;

         try {
            ClientPlayNetworkHandler var9 = this.mc.getNetworkHandler();
            if (var9 != null && this.mc.player != null) {
               for (PlayerListEntry var11 : var9.getPlayerList()) {
                  if (var11.getProfile().id().equals(this.mc.player.getUuid())) {
                     var8 = var11.getLatency();
                     break;
                  }
               }
            }
         } catch (Exception var31) {
            this.ffvJNS(var7, var6, var4);
            return;
         }

         if (var8 > 200) {
            if (!this.pingSoundPlayed) {
               this.pingSoundPlayed = true;
               vqvJiHgFexTE4hcl.playSoundDirect(vqvJiHgFexTE4hcl.PLAYERPING, 1.0F, 1.0F);
            }
         } else {
            this.pingSoundPlayed = false;
         }

         float var32 = var3 + this.pillH * 0.5F;
         float var33 = a3nYEgfI(var3, this.pillH, 7.0F);
         float var34 = var32 + 3.0F;
         float var12 = this.showPingAnim.get();
         float var13 = var1 + var2 + 4.0F - 2.0F + 4.0F * var12;
         float var14 = var3 + 2.0F;
         float var15 = 14.1F;
         float var16 = this.pillH - 2.0F;
         double var17 = (double)this.mc.getWindow().getScaledWidth() / this.mc.getWindow().getWidth();
         double var19 = (double)this.mc.getWindow().getScaledHeight() / this.mc.getWindow().getHeight();
         float var21 = (float)(this.mc.mouse.getX() * var17);
         float var22 = (float)(this.mc.mouse.getY() * var19);
         boolean var23 = var21 >= var13 && var21 <= var13 + var15 && var22 >= var14 && var22 <= var14 + var16;
         float var24 = this.showPingAnim.update(var23);
         float var25 = var1 + var2 + 4.0F + 4.0F * var24;
         if (var24 > 0.01F) {
            GuiRenderUtil.text(TEXT_FONT, var8 + " ms", var25, var33, 7.0F, QO9F1KMvtI2(var4, var24));
         }

         int[] var26 = new int[]{450, 300, 150, 75};

         for (int var27 = 0; var27 < 4; var27++) {
            float var28 = var25 + var27 * 2.7F;
            float var29 = 3.0F + var27;
            int var30 = QO9F1KMvtI2(var4, 0.2F * (1.0F - var24));
            GuiRenderUtil.rect(var28, var34 - var29, 2.0F, var29, 0.1F, var30);
         }

         for (int var35 = 0; var35 < 4; var35++) {
            if (var8 < var26[var35]) {
               float var36 = var25 + var35 * 2.7F;
               float var37 = 3.0F + var35;
               int var38 = QO9F1KMvtI2(var4, 1.0F - var24);
               GuiRenderUtil.rect(var36, var34 - var37, 2.0F, var37, 0.1F, var38);
            }
         }
      } else {
         this.ffvJNS(var7, var6, var4);
      }
   }

   public void TEPMiZWAM() {
      if (this.mc != null && this.mc.player != null) {
         EquipmentSlot[] var1 = new EquipmentSlot[]{EquipmentSlot.HEAD, EquipmentSlot.CHEST, EquipmentSlot.LEGS, EquipmentSlot.FEET};
         String[] var2 = new String[]{
            "Шлем",
            "Нагрудник",
            "Поножи",
            "Ботинки"
         };

         for (int var3 = 0; var3 < var1.length; var3++) {
            ItemStack var4 = this.mc.player.getEquippedStack(var1[var3]);
            if (!var4.isEmpty() && var4.isDamageable()) {
               float var5 = (float)(var4.getMaxDamage() - var4.getDamage()) / var4.getMaxDamage();
               if (var5 <= 0.1F && var5 > 0.0F) {
                  addNotification(var2[var3] + " скоро сломается!", Dzg3oSMhlqpSx3MlZy.WARNING);
                  vqvJiHgFexTE4hcl.playSoundDirect(vqvJiHgFexTE4hcl.LOW, 1.0F, 1.0F);
               }
            }
         }
      }
   }

   public static String hmHKrPdASGFX(String var0) {
      return var0 != null && !var0.isEmpty() ? var0 : "0:00";
   }

   public static void addNotification(String var0, Dzg3oSMhlqpSx3MlZy var1) {
      if (var0 != null && !var0.isEmpty()) {
         Oj2RdzXtqbxWooPx var2 = new Oj2RdzXtqbxWooPx(var0, var1 == null ? Dzg3oSMhlqpSx3MlZy.INFO : var1);
         active = var2;
         activeEnd = System.currentTimeMillis() + (var1 == Dzg3oSMhlqpSx3MlZy.WARNING ? 2200L : 1000L);
         activeRevision++;
      }
   }

   public static boolean isIntegratedBossbar(ClientBossBar var0) {
      if (isLive() && var0 != null && var0.getName() != null) {
         String var1 = Formatting.strip(var0.getName().getString());
         if (var1 != null && !var1.isEmpty()) {
            String var2 = var1.toLowerCase(Locale.ROOT);
            return WJDuYbLIhOK(var2) || GSJLBfDbx84(var2);
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   public void DgGvwgMg(float var1, float var2, Oj2RdzXtqbxWooPx var3, int var4, float var5) {
      var5 = Math.max(0.0F, Math.min(1.0F, var5));
      float var6 = 6.0F * (1.0F - var5);
      int var7 = PFglzC((int)(var4 * var5));
      float var8 = 10.0F;
      float var9 = 6.0F;
      float var10 = 5.0F;
      float var11 = var1 + var9 + var6;
      float var12 = var2 + (this.pillH - var8) * 0.5F;
      float var13 = var8 / 2.0F - 1.0F;
      Color var14 = var3.color1();
      Color var15 = var3.color2();
      int var16 = withAlpha(var14.getRGB(), var7);
      int var17 = withAlpha(var15.getRGB(), var7);
      GuiRenderUtil.rect(var11, var12, var8, var8, var13, var17, var17, var17, var16);
      String var18 = var3.icon();
      if (var18 != null && hlU1nCHBaVD(var18)) {
         float var19 = var11 + 2.0F;
         float var20 = var12 + 2.0F;
         int var21 = QO9F1KMvtI2(-1, var7 / 255.0F);
         GuiRenderUtil.image(var18, var19, var20, 6.0F, 6.0F, 0.0F, var21);
      }

      GuiRenderUtil.text(TEXT_FONT, var3.text(), var11 + var8 + var10, a3nYEgfI(var2, this.pillH, 7.0F), 7.0F, HQYMOA2zFW.current().textWithAlpha(var7));
   }

   public static boolean hlU1nCHBaVD(String var0) {
      try {
         Identifier var1 = Identifier.tryParse(var0);
         if (var1 == null) {
            return false;
         }

         Optional var2 = MinecraftClient.getInstance().getResourceManager().getResource(var1);
         return var2.isPresent();
      } catch (Exception var3) {
         return false;
      }
   }

   public static void notifyModuleToggle(String var0, boolean var1) {
      if (var0 != null && !var0.isEmpty()) {
         String var2 = var0.replace(" ", "");
         String var3 = var2 + (var1 ? " включен" : " выключен");
         Dzg3oSMhlqpSx3MlZy var4 = var1 ? Dzg3oSMhlqpSx3MlZy.SUCCESS : Dzg3oSMhlqpSx3MlZy.ERROR;
         active = new Oj2RdzXtqbxWooPx(var3, var4);
         activeEnd = System.currentTimeMillis() + 1000L;
         activeRevision++;
      }
   }

   public String phvTR7lNg() {
      if (this.mc != null && this.mc.inGameHud != null) {
         try {
            BossBarHud var1 = this.mc.inGameHud.getBossBarHud();
            if (var1 == null) {
               return null;
            }

            Map var2 = ((BossHealthOverlayAccessor)var1).cataclysm$getEvents();
            if (var2 == null) {
               return null;
            }

            for (Map.Entry var4 : ((Map<?,?>)var2).entrySet()) {
               ClientBossBar var5 = (ClientBossBar)var4.getValue();
               if (var5 != null && var5.getName() != null) {
                  String var6 = Formatting.strip(var5.getName().getString());
                  if (var6 != null && !var6.isEmpty()) {
                     String var7 = var6.toLowerCase(Locale.ROOT);
                     if (GSJLBfDbx84(var7)) {
                        return var6;
                     }
                  }
               }
            }
         } catch (Exception var8) {
         }

         return null;
      } else {
         return null;
      }
   }
}
