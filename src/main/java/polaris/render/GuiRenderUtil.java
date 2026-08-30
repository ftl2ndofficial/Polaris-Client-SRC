package polaris.render;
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


import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;
import java.util.List;
import net.fabricmc.fabric.api.resource.v1.ResourceLoader;
import net.fabricmc.fabric.api.resource.v1.reloader.SimpleResourceReloader;
import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.util.Identifier;
import net.minecraft.client.MinecraftClient;
import net.minecraft.resource.ResourceType;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.resource.ResourceReloader.Store;
import org.joml.Matrix4f;

@SRt3sbY
@nGBvL
@dtp3NYrM8Z
public final class GuiRenderUtil {
   public static final Deque<kU5nbXLeJYDx> POINT_PROJECTORS = new ArrayDeque<>();
   public static final kU5nbXLeJYDx IDENTITY_PROJECTOR = hYvHIE8xmwDZ::new;
   public static boolean reloadListenerRegistered;
   public static final Deque<Matrix4f> PROJECTION_OVERRIDES = new ArrayDeque<>();

   public GuiRenderUtil() {
   }

   public static void blur(float var0, float var1, float var2, float var3, float var4) {
      blur(var0, var1, var2, var3, var4, 16.0F, 1.0F, ColorUtil.WHITE);
   }

   public static void imageUvNearest(
      String var0, float var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8, float var9, float var10, int... var11
   ) {
      o8ndigeXTZ5()
         .enqueue(
            new PNvNPtqsmPoQxZdf(var0, var1, var2, var3, var4, var5).withSmoothness(var6).withNearestFilter().withUv(var7, var8, var9, var10).withColors(var11)
         );
   }

   public static float A4Hcqi(float var0) {
      return Math.max(0.16F, Math.min(0.42F, var0 * 0.035F));
   }

   public static void arcOutline(float var0, float var1, float var2, float var3, float var4, float var5, float var6, int var7, int var8) {
      jcO4GN1sCm();
      bIlzdymYN89().enqueue(new gn2ASRHbbOqb(var0, var1, var2, var3, var4, var5, var6, var7, var8));
   }

   public static void arcOutline(gn2ASRHbbOqb var0) {
      jcO4GN1sCm();
      bIlzdymYN89().enqueue(var0);
   }

   public static void effectIcon(StatusEffectInstance var0, float var1, float var2, float var3) {
      if (var0 != null && var0.shouldShowIcon()) {
         ghfhsCTR7Lj().enqueue(new JkPaotQpjMX7JIRV(var0, var1, var2, var3));
      }
   }

   public static void imageUvSmooth(
      String var0, float var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8, float var9, float var10, int var11
   ) {
      o8ndigeXTZ5()
         .enqueue(new PNvNPtqsmPoQxZdf(var0, var1, var2, var3, var4, var5, var11).withSmoothness(Math.max(0.001F, var6)).withUv(var7, var8, var9, var10));
   }

   public static void outline(ydTCNobvCE var0) {
      jcO4GN1sCm();
      MQlrox7SjjlN().enqueue(var0);
   }

   public static VuB8aDyBACmFVAD J3ZLevtZoF0d() {
      return VuB8aDyBACmFVAD.getInstance();
   }

   public static void rect(DrawContext var0, float var1, float var2, float var3, float var4, float var5, int var6) {
      beginFrame(var0);
      rect(var1, var2, var3, var4, var5, var6);
      flush();
   }

   public static void text(
      String var0, String var1, float var2, float var3, float var4, int var5, int var6, int var7, int var8, float var9, float var10, float var11
   ) {
      jcO4GN1sCm();
      aRejJXBnviTb()
         .enqueue(new grmaxNqYkNnPQYQ7FG(var0, var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, false, false, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F));
   }

   public static void rippleIcon(float var0, float var1, float var2, float var3, float var4, float var5, float var6, float var7, int var8, int var9) {
      iPGOsdZN().enqueue(new E4UobSXBPlTddH(var0, var1, var2, var3, var4, var4, var4, var4, 0.5F, var5, var6, var7, 25.0F, var8, var9, true));
   }

   public static void glass(
      float var0,
      float var1,
      float var2,
      float var3,
      float var4,
      float var5,
      float var6,
      float var7,
      int var8,
      float var9,
      float var10,
      int var11,
      float var12,
      boolean var13,
      float var14,
      float var15,
      float var16,
      float var17
   ) {
      jcO4GN1sCm();
      axnIbjfCOTL()
         .enqueue(new CLEwIgl3PLJr(var0, var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, var12, var13, var14, var15, var16, var17));
   }

   public static void textFade(
      String var0, String var1, float var2, float var3, float var4, int var5, float var6, float var7, float var8, boolean var9, boolean var10
   ) {
      jcO4GN1sCm();
      aRejJXBnviTb().enqueue(new grmaxNqYkNnPQYQ7FG(var0, var1, var2, var3, var4, var5).withHorizontalFade(var6, var7, var8, var9, var10));
   }

   public static yrlYZfGNSf bIlzdymYN89() {
      return yrlYZfGNSf.getInstance();
   }

   public static void beginFrame(DrawContext var0) {
      Lb9Jwh5VZ().beginFrame(var0);
      axnIbjfCOTL().beginFrame(var0);
      J3ZLevtZoF0d().beginFrame(var0);
      KKOukGg0GaI().beginFrame(var0);
      ODasayZ().beginFrame(var0);
      eZcYePQn().beginFrame(var0);
      iM7VwXPcL().beginFrame(var0);
      Mq1jdxpzF().beginFrame(var0);
      bIlzdymYN89().beginFrame(var0);
      MQlrox7SjjlN().beginFrame(var0);
      rOG5Q0LHSmF().beginFrame(var0);
      aRejJXBnviTb().beginFrame(var0);
      NJPEHnplmk().beginFrame(var0);
      o8ndigeXTZ5().beginFrame(var0);
      ghfhsCTR7Lj().beginFrame(var0);
      iPGOsdZN().beginFrame(var0);
      MhFihH().beginFrame(var0);
   }

   public static void invalidateImageTexture(Identifier var0) {
      HYuWxb1Quo.invalidateTexture(var0);
   }

   public static void shine(
      float var0, float var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8, float var9, float var10, int var11
   ) {
      jcO4GN1sCm();
      MhFihH().enqueue(new bMRVQiGTxQKF12o(var0, var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11));
   }

   public static void image(String var0, float var1, float var2, float var3, float var4, int var5) {
      o8ndigeXTZ5().enqueue(new PNvNPtqsmPoQxZdf(var0, var1, var2, var3, var4, var5));
   }

   public static void outline360(float var0, float var1, float var2, float var3, float var4, float var5, int var6, List<TcG1IgJNvbF> var7) {
      jcO4GN1sCm();
      rOG5Q0LHSmF().enqueue(new AiISD8BPsMaR(var0, var1, var2, var3, var4, var5, var6, var7));
   }

   public static void textFade(
      FontFamily var0, String var1, float var2, float var3, float var4, int var5, float var6, float var7, float var8, boolean var9, boolean var10
   ) {
      if (MrOszoGQbv(var0, var1)) {
         jcO4GN1sCm();
         NJPEHnplmk()
            .draw(
               var0, var1, var2, var3, var4, var5, var5, var5, var5, 0.0F, var2, var3, var9, var10, var6, var7, var8, var9 ? 1.0F : 0.0F, var10 ? 1.0F : 0.0F
            );
      } else {
         textFade(ACRCAexbU1(var0), var1, var2, var3, var4, var5, var6, var7, var8, var9, var10);
         if (var0 == FontFamily.BOLD) {
            textFade(ACRCAexbU1(var0), var1, var2 + A4Hcqi(var4), var3, var4, var5, var6, var7, var8, var9, var10);
         }
      }
   }

   public static void text(FontFamily var0, String var1, float var2, float var3, float var4, int var5) {
      if (MrOszoGQbv(var0, var1)) {
         jcO4GN1sCm();
         NJPEHnplmk().draw(var0, var1, var2, var3, var4, var5);
      } else {
         text(ACRCAexbU1(var0), var1, var2, var3, var4, var5);
         if (var0 == FontFamily.BOLD) {
            text(ACRCAexbU1(var0), var1, var2 + A4Hcqi(var4), var3, var4, var5);
         }
      }
   }

   public static void withProjection(Matrix4f var0, kU5nbXLeJYDx var1, Runnable var2) {
      PROJECTION_OVERRIDES.addLast(new Matrix4f(var0));
      POINT_PROJECTORS.addLast(var1 == null ? IDENTITY_PROJECTOR : var1);

      try {
         var2.run();
      } finally {
         PROJECTION_OVERRIDES.removeLast();
         POINT_PROJECTORS.removeLast();
      }
   }

   public static void halfIconRect(
      float var0,
      float var1,
      float var2,
      float var3,
      float var4,
      float var5,
      float var6,
      float var7,
      int var8,
      int var9,
      String var10,
      String var11,
      float var12,
      float var13,
      float var14,
      float var15,
      float var16,
      float var17,
      float var18,
      float var19,
      long var20
   ) {
      halfIconRect(
         new qCHsAQoEVFvsL3deKc(
            var0,
            var1,
            var2,
            var3,
            var4,
            var5,
            var6,
            var7,
            var8,
            var8,
            var8,
            var8,
            1.0F,
            var10,
            var11,
            var12,
            var9,
            var13,
            var14,
            var15,
            var16,
            var17,
            var18,
            var19,
            var20
         )
      );
   }

   public static EnCaYyUvCCYwiK KKOukGg0GaI() {
      return EnCaYyUvCCYwiK.getInstance();
   }

   public static void blur(float var0, float var1, float var2, float var3, float var4, float var5, float var6, int var7) {
      jcO4GN1sCm();
      Lb9Jwh5VZ().enqueue(new GKtZViVewNPta6(var0, var1, var2, var3, var4, var6, var5).withColor(var7));
   }

   public static void outline(float var0, float var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8, int var9) {
      jcO4GN1sCm();
      MQlrox7SjjlN().enqueue(new ydTCNobvCE(var0, var1, var2, var3, var4, var5, var6, var7, var8, var9));
   }

   public static void textFade(
      FontFamily var0, String var1, float var2, float var3, float var4, int var5, float var6, float var7, float var8, float var9, float var10
   ) {
      if (MrOszoGQbv(var0, var1)) {
         jcO4GN1sCm();
         NJPEHnplmk()
            .draw(var0, var1, var2, var3, var4, var5, var5, var5, var5, 0.0F, var2, var3, var9 > 0.001F, var10 > 0.001F, var6, var7, var8, var9, var10);
      } else {
         textFade(ACRCAexbU1(var0), var1, var2, var3, var4, var5, var6, var7, var8, var9, var10);
         if (var0 == FontFamily.BOLD) {
            textFade(ACRCAexbU1(var0), var1, var2 + A4Hcqi(var4), var3, var4, var5, var6, var7, var8, var9, var10);
         }
      }
   }

   public static void init() {
      jQIMAPE();
   }

   public static float textWidth(String var0, String var1, float var2) {
      return aRejJXBnviTb().width(var0, var1, var2);
   }

   public static void textFade(
      String var0, String var1, float var2, float var3, float var4, int var5, float var6, float var7, float var8, float var9, float var10
   ) {
      jcO4GN1sCm();
      aRejJXBnviTb().enqueue(new grmaxNqYkNnPQYQ7FG(var0, var1, var2, var3, var4, var5).withHorizontalFade(var6, var7, var8, var9, var10));
   }

   public static void text(String var0, String var1, float var2, float var3, float var4, int var5) {
      jcO4GN1sCm();
      aRejJXBnviTb().enqueue(new grmaxNqYkNnPQYQ7FG(var0, var1, var2, var3, var4, var5));
   }

   public static pb2kdRnOjhXDVXvCp blurBuilder() {
      return new pb2kdRnOjhXDVXvCp();
   }

   public static void halfIconRect(
      float var0,
      float var1,
      float var2,
      float var3,
      float var4,
      int var5,
      int var6,
      String var7,
      String var8,
      float var9,
      float var10,
      float var11,
      float var12
   ) {
      halfIconRect(new qCHsAQoEVFvsL3deKc(var0, var1, var2, var3, var4, var5, var7, var8, var9, var6, var10, var11, var12));
   }

   public static ES0ut9iISA9Scj projectRect(float var0, float var1, float var2, float var3) {
      kU5nbXLeJYDx var4 = getCurrentProjector();
      if (var4 == null) {
         return new ES0ut9iISA9Scj(var0, var1, var2, var3);
      }

      hYvHIE8xmwDZ[] var5 = new hYvHIE8xmwDZ[]{
         var4.project(var0, var1), var4.project(var0 + var2, var1), var4.project(var0 + var2, var1 + var3), var4.project(var0, var1 + var3)
      };
      float var6 = Float.POSITIVE_INFINITY;
      float var7 = Float.POSITIVE_INFINITY;
      float var8 = Float.NEGATIVE_INFINITY;
      float var9 = Float.NEGATIVE_INFINITY;
      boolean var10 = false;

      for (hYvHIE8xmwDZ var14 : var5) {
         if (var14 != null) {
            var10 = true;
            var6 = Math.min(var6, var14.x);
            var7 = Math.min(var7, var14.y);
            var8 = Math.max(var8, var14.x);
            var9 = Math.max(var9, var14.y);
         }
      }

      return !var10 ? null : new ES0ut9iISA9Scj(var6, var7, Math.max(0.0F, var8 - var6), Math.max(0.0F, var9 - var7));
   }

   public static void halfIconRect(qCHsAQoEVFvsL3deKc var0) {
      jcO4GN1sCm();
      if (var0 != null && var0.backgroundVisible()) {
         rect(
            var0.x,
            var0.y,
            var0.width(),
            var0.height(),
            var0.radiusTopLeft(),
            var0.radiusTopRight(),
            var0.radiusBottomRight(),
            var0.radiusBottomLeft(),
            var0.colorTopLeft(),
            var0.colorTopRight(),
            var0.colorBottomRight(),
            var0.colorBottomLeft()
         );
      }

      if (var0 != null && var0.iconsVisible()) {
         ODasayZ().enqueue(var0);
      }
   }

   public static void arc(float var0, float var1, float var2, float var3, float var4, float var5, int var6) {
      jcO4GN1sCm();
      Mq1jdxpzF().enqueue(new eha1DUGJERJ(var0, var1, var2, var3, var4, var5, var6));
   }

   public static void image(String var0, float var1, float var2, float var3, float var4, float var5, float var6, float var7, int var8) {
      o8ndigeXTZ5().enqueue(new PNvNPtqsmPoQxZdf(var0, var1, var2, var3, var4, var8).withRotation(var5, var6, var7));
   }

   public static void flush() {
      Lb9Jwh5VZ().flush();
      axnIbjfCOTL().flush();
      J3ZLevtZoF0d().flush();
      KKOukGg0GaI().flush();
      ODasayZ().flush();
      eZcYePQn().flush();
      iM7VwXPcL().flush();
      Mq1jdxpzF().flush();
      bIlzdymYN89().flush();
      MQlrox7SjjlN().flush();
      rOG5Q0LHSmF().flush();
      aRejJXBnviTb().flush();
      NJPEHnplmk().flush();
      o8ndigeXTZ5().flush();
      ghfhsCTR7Lj().flush();
      iPGOsdZN().flush();
      MhFihH().flush();
   }

   public static void image(String var0, float var1, float var2, float var3, float var4, float var5, float var6, float var7, int... var8) {
      o8ndigeXTZ5().enqueue(new PNvNPtqsmPoQxZdf(var0, var1, var2, var3, var4).withColors(var8).withRotation(var5, var6, var7));
   }

   public static void rect(
      float var0, float var1, float var2, float var3, float var4, float var5, float var6, float var7, int var8, int var9, int var10, int var11
   ) {
      jcO4GN1sCm();
      KKOukGg0GaI().enqueue(new rRSjBaW9jH3s(var0, var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, 1.0F));
   }

   public static void glassOutline(cHjvutlevAVNxLYwVB var0) {
      jcO4GN1sCm();
      J3ZLevtZoF0d().enqueue(var0);
   }

   public static void outline(float var0, float var1, float var2, float var3, float var4, float var5, int var6, int var7, int var8, int var9) {
      outline(var0, var1, var2, var3, var4, var4, var4, var4, var5, var6, var7, var8, var9);
   }

   public static void warmupText(FontFamily var0, String var1, float var2) {
      if (MrOszoGQbv(var0, var1)) {
         NJPEHnplmk().width(var0, var1, var2);
      } else {
         warmupText(ACRCAexbU1(var0), var1, var2);
      }
   }

   public static boolean MrOszoGQbv(FontFamily var0, String var1) {
      return var0 != null && var0.msdf() && NJPEHnplmk().canRender(var0, var1);
   }

   public static void outline360(
      float var0, float var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8, int var9, List<TcG1IgJNvbF> var10
   ) {
      jcO4GN1sCm();
      rOG5Q0LHSmF().enqueue(new AiISD8BPsMaR(var0, var1, var2, var3, var4, var5, var6, var7, var8, var9, var10));
   }

   public static void rectHalftone(float var0, float var1, float var2, float var3, float var4, int var5, int var6, float var7, float var8) {
      halftoneRect(var0, var1, var2, var3, var4, var5, var6, var7, var8);
   }

   public static void ripple(float var0, float var1, float var2, float var3, float var4, float var5, float var6, float var7, int var8, int var9) {
      ripple(var0, var1, var2, var3, var4, 0.5F, var5, var6, var7, 25.0F, var8, var9);
   }

   public static void text(FontFamily var0, String var1, float var2, float var3, float var4, int var5, float var6, float var7, float var8) {
      if (MrOszoGQbv(var0, var1)) {
         jcO4GN1sCm();
         NJPEHnplmk().draw(var0, var1, var2, var3, var4, var5, var5, var5, var5, var6, var7, var8, false, false, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F);
      } else {
         text(ACRCAexbU1(var0), var1, var2, var3, var4, var5, var6, var7, var8);
         if (var0 == FontFamily.BOLD) {
            text(ACRCAexbU1(var0), var1, var2 + A4Hcqi(var4), var3, var4, var5, var6, var7, var8);
         }
      }
   }

   public static void outline(
      float var0, float var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8, int var9, int var10, int var11, int var12
   ) {
      jcO4GN1sCm();
      MQlrox7SjjlN().enqueue(new ydTCNobvCE(var0, var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, var12, 1.0F));
   }

   public static void halftoneRect(
      float var0, float var1, float var2, float var3, float var4, float var5, float var6, float var7, int var8, int var9, float var10, float var11
   ) {
      jcO4GN1sCm();
      eZcYePQn().enqueue(new qadKGVELvTAXwy(var0, var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11));
   }

   public static void zippy(Ab3oKJKaoSsT4LuT var0) {
      jcO4GN1sCm();
      iM7VwXPcL().enqueue(var0);
   }

   public static CZAyN8ZzqKQMDziItx iM7VwXPcL() {
      return CZAyN8ZzqKQMDziItx.getInstance();
   }

   public static void halftoneRect(float var0, float var1, float var2, float var3, float var4, int var5, int var6, float var7, float var8) {
      jcO4GN1sCm();
      eZcYePQn().enqueue(new qadKGVELvTAXwy(var0, var1, var2, var3, var4, var5, var6, var7, var8));
   }

   public static void outline(DrawContext var0, float var1, float var2, float var3, float var4, float var5, float var6, int var7) {
      beginFrame(var0);
      outline(var1, var2, var3, var4, var5, var6, var7);
      flush();
   }

   public static void effectIcon(RegistryEntry<StatusEffect> var0, float var1, float var2, float var3, int var4) {
      ghfhsCTR7Lj().enqueue(new JkPaotQpjMX7JIRV(var0, var1, var2, var3, var4));
   }

   public static void blur(GKtZViVewNPta6 var0) {
      jcO4GN1sCm();
      Lb9Jwh5VZ().enqueue(var0);
   }

   public static void glass(
      float var0,
      float var1,
      float var2,
      float var3,
      float var4,
      int var5,
      float var6,
      float var7,
      int var8,
      float var9,
      boolean var10,
      float var11,
      float var12,
      float var13,
      float var14
   ) {
      jcO4GN1sCm();
      axnIbjfCOTL().enqueue(new CLEwIgl3PLJr(var0, var1, var2, var3, var4, var4, var4, var4, var5, var6, var7, var8, var9, var10, var11, var12, var13, var14));
   }

   public static void jQIMAPE() {
      if (!reloadListenerRegistered) {
         Identifier var0 = Identifier.of("cataclysm", "ui_renderers");
         ResourceLoader.get(ResourceType.CLIENT_RESOURCES).registerReloader(var0, new SimpleResourceReloader<Void>() {
            public void apply(Void var1, Store var2) {
               GuiRenderUtil.close();
            }

            public Void prepare(Store var1) {
               return null;
            }
         });
         reloadListenerRegistered = true;
      }
   }

   public static RYBxVaWKzq7svcH rOG5Q0LHSmF() {
      return RYBxVaWKzq7svcH.getInstance();
   }

   public static void ripple(
      float var0, float var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8, float var9, int var10, int var11
   ) {
      iPGOsdZN().enqueue(new E4UobSXBPlTddH(var0, var1, var2, var3, var4, var4, var4, var4, var5, var6, var7, var8, var9, var10, var11, false));
   }

   public static void image(String var0, float var1, float var2, float var3, float var4, int... var5) {
      o8ndigeXTZ5().enqueue(new PNvNPtqsmPoQxZdf(var0, var1, var2, var3, var4).withColors(var5));
   }

   public static void zippy(float var0, float var1, float var2, float var3, float var4, int var5) {
      jcO4GN1sCm();
      iM7VwXPcL().enqueue(new Ab3oKJKaoSsT4LuT(var0, var1, var2, var3, var4, var5));
   }

   public static void text(
      FontFamily var0, String var1, float var2, float var3, float var4, int var5, int var6, int var7, int var8, float var9, float var10, float var11
   ) {
      if (MrOszoGQbv(var0, var1)) {
         jcO4GN1sCm();
         NJPEHnplmk().draw(var0, var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, false, false, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F);
      } else {
         text(ACRCAexbU1(var0), var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11);
         if (var0 == FontFamily.BOLD) {
            text(ACRCAexbU1(var0), var1, var2 + A4Hcqi(var4), var3, var4, var5, var6, var7, var8, var9, var10, var11);
         }
      }
   }

   public static void rect(float var0, float var1, float var2, float var3, float var4, int var5, int var6, int var7, int var8) {
      rect(var0, var1, var2, var3, var4, var4, var4, var4, var5, var6, var7, var8);
   }

   public static void text(DrawContext var0, String var1, String var2, float var3, float var4, float var5, int var6) {
      beginFrame(var0);
      text(var1, var2, var3, var4, var5, var6);
      flush();
   }

   public static void text(grmaxNqYkNnPQYQ7FG var0) {
      jcO4GN1sCm();
      aRejJXBnviTb().enqueue(var0);
   }

   public static void blur(float var0, float var1, float var2, float var3, float var4, float var5, float var6, int var7, int var8, int var9, int var10) {
      jcO4GN1sCm();
      Lb9Jwh5VZ().enqueue(new GKtZViVewNPta6(var0, var1, var2, var3, var4, var6, var5).withColors(var7, var8, var9, var10));
   }

   public static void liquidGlassOutline(float var0, float var1, float var2, float var3, float var4, float var5, float var6, float var7, int var8) {
      glassOutline(
         var0,
         var1,
         var2,
         var3,
         var6 * var4 / 2.0F,
         var6 * var4 / 2.0F,
         var6 * var4 / 2.0F,
         var6 * var4 / 2.0F,
         var7,
         var8,
         (var8 >>> 24 & 0xFF) / 255.0F,
         var3 == 240.0F ? 100.0F : 50.0F,
         var8 | 0xFF000000,
         1.0F,
         true,
         0.0F,
         var5,
         var4,
         0.0F
      );
   }

   public static double guiToFixed(double var0) {
      float var2 = kGFfU7tSDUVk.guiIndependentScale();
      return Math.abs(var2) <= 1.0E-4F ? var0 : var0 / var2;
   }

   public static ZFGJlKWoCkHWfYKiZF MhFihH() {
      return ZFGJlKWoCkHWfYKiZF.getInstance();
   }

   public static void glassOutline(
      float var0,
      float var1,
      float var2,
      float var3,
      float var4,
      float var5,
      float var6,
      float var7,
      float var8,
      int var9,
      float var10,
      float var11,
      int var12,
      float var13,
      boolean var14,
      float var15,
      float var16,
      float var17,
      float var18
   ) {
      jcO4GN1sCm();
      J3ZLevtZoF0d()
         .enqueue(
            new cHjvutlevAVNxLYwVB(
               var0, var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, var12, var13, var14, var15, var16, var17, 1.0F, var18
            )
         );
   }

   public static void rect(float var0, float var1, float var2, float var3, float var4, int var5) {
      jcO4GN1sCm();
      KKOukGg0GaI().enqueue(new rRSjBaW9jH3s(var0, var1, var2, var3, var4, var5));
   }

   public static d1Vwc9idovsWJcKuBk Mq1jdxpzF() {
      return d1Vwc9idovsWJcKuBk.getInstance();
   }

   public static void glassOutline(
      float var0,
      float var1,
      float var2,
      float var3,
      float[] var4,
      float var5,
      int var6,
      float var7,
      float var8,
      int var9,
      float var10,
      boolean var11,
      float var12,
      float var13,
      float var14,
      float var15
   ) {
      jcO4GN1sCm();
      J3ZLevtZoF0d().enqueue(new cHjvutlevAVNxLYwVB(var0, var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, var12, var13, var14, var15));
   }

   public static void jcO4GN1sCm() {
      HYuWxb1Quo.getInstance().barrier();
      JxqMiiynCHO.getInstance().barrier();
   }

   public static void liquidGlass(float var0, float var1, float var2, float var3, float var4, float var5, float var6, int var7) {
      glass(
         var0,
         var1,
         var2,
         var3,
         var6 * var4 / 2.0F,
         var6 * var4 / 2.0F,
         var6 * var4 / 2.0F,
         var6 * var4 / 2.0F,
         var7,
         (var7 >>> 24 & 0xFF) / 255.0F,
         var3 == 240.0F ? 100.0F : 50.0F,
         var7 | 0xFF000000,
         1.0F,
         true,
         0.0F,
         var5,
         var4,
         0.0F
      );
   }

   public static nMLdqTOGAvMdW axnIbjfCOTL() {
      return nMLdqTOGAvMdW.getInstance();
   }

   public static void rect(float var0, float var1, float var2, float var3, int var4) {
      rect(var0, var1, var2, var3, 0.0F, var4);
   }

   public static void pushScissor(DrawContext var0, float var1, float var2, float var3, float var4) {
      float var5 = var1;
      float var6 = var2;
      float var7 = var3;
      float var8 = var4;
      if (hasProjectionOverride()) {
         ES0ut9iISA9Scj var9 = projectRect(var1, var2, var3, var4);
         if (var9 == null) {
            var9 = new ES0ut9iISA9Scj(0.0F, 0.0F, 0.0F, 0.0F);
         }

         var5 = var9.x;
         var6 = var9.y;
         var7 = var9.width();
         var8 = var9.height();
      }

      int var13 = kGFfU7tSDUVk.toGuiInt(var5);
      int var10 = kGFfU7tSDUVk.toGuiInt(var6);
      int var11 = kGFfU7tSDUVk.toGuiInt(var5 + var7);
      int var12 = kGFfU7tSDUVk.toGuiInt(var6 + var8);
      xIowZV9SYX0UZEsris.push(var13, var10, var11, var12);
      if (var0 != null) {
         var0.enableScissor(var13, var10, var11, var12);
      }
   }

   public static void glass(CLEwIgl3PLJr var0) {
      jcO4GN1sCm();
      axnIbjfCOTL().enqueue(var0);
   }

   public static void outline360(
      float var0, float var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8, int var9, TcG1IgJNvbF... var10
   ) {
      jcO4GN1sCm();
      outline360(var0, var1, var2, var3, var4, var5, var6, var7, var8, var9, Arrays.asList(var10));
   }

   public static float textWidth(FontFamily var0, String var1, float var2) {
      return MrOszoGQbv(var0, var1)
         ? NJPEHnplmk().width(var0, var1, var2)
         : textWidth(ACRCAexbU1(var0), var1, var2) + (var0 == FontFamily.BOLD ? A4Hcqi(var2) : 0.0F);
   }

   public static void text(FontFamily var0, String var1, float var2, float var3, float var4, int var5, int var6, int var7, int var8) {
      if (MrOszoGQbv(var0, var1)) {
         jcO4GN1sCm();
         NJPEHnplmk().draw(var0, var1, var2, var3, var4, var5, var6, var7, var8, 0.0F, var2, var3, false, false, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F);
      } else {
         text(ACRCAexbU1(var0), var1, var2, var3, var4, var5, var6, var7, var8);
         if (var0 == FontFamily.BOLD) {
            text(ACRCAexbU1(var0), var1, var2 + A4Hcqi(var4), var3, var4, var5, var6, var7, var8);
         }
      }
   }

   public static void text(String var0, String var1, float var2, float var3, float var4, int var5, int var6, int var7, int var8) {
      jcO4GN1sCm();
      aRejJXBnviTb().enqueue(new grmaxNqYkNnPQYQ7FG(var0, var1, var2, var3, var4, var5, var6, var7, var8));
   }

   public static void text(DrawContext var0, FontFamily var1, String var2, float var3, float var4, float var5, int var6) {
      beginFrame(var0);
      text(var1, var2, var3, var4, var5, var6);
      flush();
   }

   public static void effectIcon(StatusEffectInstance var0, float var1, float var2, float var3, int var4) {
      if (var0 != null && var0.shouldShowIcon()) {
         ghfhsCTR7Lj().enqueue(new JkPaotQpjMX7JIRV(var0, var1, var2, var3, var4));
      }
   }

   public static TGwnYjIqMBiVHgY ODasayZ() {
      return TGwnYjIqMBiVHgY.getInstance();
   }

   public static void halftoneRect(qadKGVELvTAXwy var0) {
      jcO4GN1sCm();
      eZcYePQn().enqueue(var0);
   }

   public static void image(String var0, float var1, float var2, float var3, float var4) {
      o8ndigeXTZ5().enqueue(new PNvNPtqsmPoQxZdf(var0, var1, var2, var3, var4));
   }

   public static void image(String var0, float var1, float var2, float var3, float var4, float var5, int var6) {
      o8ndigeXTZ5().enqueue(new PNvNPtqsmPoQxZdf(var0, var1, var2, var3, var4, var5, var6));
   }

   public static void outline360(AiISD8BPsMaR var0) {
      jcO4GN1sCm();
      rOG5Q0LHSmF().enqueue(var0);
   }

   public static PgDfGHilKnQuaCiVvD aRejJXBnviTb() {
      return PgDfGHilKnQuaCiVvD.getInstance();
   }

   public static void halftoneRect(
      float var0,
      float var1,
      float var2,
      float var3,
      float var4,
      float var5,
      float var6,
      float var7,
      int var8,
      int var9,
      int var10,
      int var11,
      int var12,
      float var13,
      float var14
   ) {
      jcO4GN1sCm();
      eZcYePQn().enqueue(new qadKGVELvTAXwy(var0, var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, 1.0F, var12, var13, var14));
   }

   public static pwMSPGBvHbvpu eZcYePQn() {
      return pwMSPGBvHbvpu.getInstance();
   }

   public static void close() {
      hWZ4KGkjnAsD.closeInstance();
      nMLdqTOGAvMdW.closeInstance();
      VuB8aDyBACmFVAD.closeInstance();
      EnCaYyUvCCYwiK.closeInstance();
      TGwnYjIqMBiVHgY.closeInstance();
      pwMSPGBvHbvpu.closeInstance();
      CZAyN8ZzqKQMDziItx.closeInstance();
      d1Vwc9idovsWJcKuBk.closeInstance();
      yrlYZfGNSf.closeInstance();
      LACghIyMz6v.closeInstance();
      RYBxVaWKzq7svcH.closeInstance();
      PgDfGHilKnQuaCiVvD.closeInstance();
      UGRxFyFCOMW24x.closeInstance();
      HYuWxb1Quo.closeInstance();
      JxqMiiynCHO.closeInstance();
      zQO6ezf9ggnHiY.closeInstance();
      ZFGJlKWoCkHWfYKiZF.closeInstance();
   }

   public static void imageUv(
      String var0, float var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8, float var9, int... var10
   ) {
      o8ndigeXTZ5().enqueue(new PNvNPtqsmPoQxZdf(var0, var1, var2, var3, var4, var5).withUv(var6, var7, var8, var9).withColors(var10));
   }

   public static void blur(DrawContext var0, float var1, float var2, float var3, float var4, float var5, float var6) {
      beginFrame(var0);
      blur(var1, var2, var3, var4, var5, var6);
      flush();
   }

   public static HYuWxb1Quo o8ndigeXTZ5() {
      return HYuWxb1Quo.getInstance();
   }

   public static void arc(float var0, float var1, float var2, float var3, float var4, float var5, int... var6) {
      jcO4GN1sCm();
      Mq1jdxpzF().enqueue(new eha1DUGJERJ(var0, var1, var2, var3, var4, var5, var6));
   }

   public static void halftoneRect(
      float var0, float var1, float var2, float var3, float var4, int var5, int var6, int var7, int var8, int var9, float var10, float var11
   ) {
      halftoneRect(var0, var1, var2, var3, var4, var4, var4, var4, var5, var6, var7, var8, var9, var10, var11);
   }

   public static float guiToFixed(float var0) {
      float var1 = kGFfU7tSDUVk.guiIndependentScale();
      return Math.abs(var1) <= 1.0E-4F ? var0 : var0 / var1;
   }

   public static void effectIcon(RegistryEntry<StatusEffect> var0, float var1, float var2, float var3) {
      ghfhsCTR7Lj().enqueue(new JkPaotQpjMX7JIRV(var0, var1, var2, var3));
   }

   public static JxqMiiynCHO ghfhsCTR7Lj() {
      return JxqMiiynCHO.getInstance();
   }

   public static hWZ4KGkjnAsD Lb9Jwh5VZ() {
      return hWZ4KGkjnAsD.getInstance();
   }

   public static void text(String var0, String var1, float var2, float var3, float var4, int var5, float var6, float var7, float var8) {
      jcO4GN1sCm();
      aRejJXBnviTb()
         .enqueue(new grmaxNqYkNnPQYQ7FG(var0, var1, var2, var3, var4, var5, var5, var5, var5, var6, var7, var8, false, false, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F));
   }

   public static void image(String var0, float var1, float var2, float var3, float var4, float var5, int... var6) {
      o8ndigeXTZ5().enqueue(new PNvNPtqsmPoQxZdf(var0, var1, var2, var3, var4, var5).withColors(var6));
   }

   public static void imageUv(
      String var0, float var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8, float var9, int var10
   ) {
      o8ndigeXTZ5().enqueue(new PNvNPtqsmPoQxZdf(var0, var1, var2, var3, var4, var5, var10).withUv(var6, var7, var8, var9));
   }

   public static void outline(float var0, float var1, float var2, float var3, float var4, float var5, int var6) {
      jcO4GN1sCm();
      MQlrox7SjjlN().enqueue(new ydTCNobvCE(var0, var1, var2, var3, var4, var5, var6));
   }

   public static void blur(float var0, float var1, float var2, float var3, float var4, float var5) {
      blur(var0, var1, var2, var3, var4, var5, 1.0F, ColorUtil.WHITE);
   }

   public static void arc(eha1DUGJERJ var0) {
      jcO4GN1sCm();
      Mq1jdxpzF().enqueue(var0);
   }

   public static void rect(rRSjBaW9jH3s var0) {
      KKOukGg0GaI().enqueue(var0);
   }

   public static zQO6ezf9ggnHiY iPGOsdZN() {
      return zQO6ezf9ggnHiY.getInstance();
   }

   public static void warmupText(String var0, String var1, float var2) {
      aRejJXBnviTb().glyphLayout(var0, var1, var2);
   }

   public static LACghIyMz6v MQlrox7SjjlN() {
      return LACghIyMz6v.getInstance();
   }

   public static UGRxFyFCOMW24x NJPEHnplmk() {
      return UGRxFyFCOMW24x.getInstance();
   }

   public static boolean hasProjectionOverride() {
      return !PROJECTION_OVERRIDES.isEmpty();
   }

   public static void popScissor(DrawContext var0) {
      if (var0 != null) {
         var0.disableScissor();
      }

      xIowZV9SYX0UZEsris.pop();
   }

   public static void outline360(float var0, float var1, float var2, float var3, float var4, float var5, int var6, TcG1IgJNvbF... var7) {
      jcO4GN1sCm();
      outline360(var0, var1, var2, var3, var4, var5, var6, Arrays.asList(var7));
   }

   public static void zippy(float var0, float var1, float var2, float var3, float var4, float var5, float var6, float var7, int var8) {
      jcO4GN1sCm();
      iM7VwXPcL().enqueue(new Ab3oKJKaoSsT4LuT(var0, var1, var2, var3, var4, var5, var6, var7, var8));
   }

   public static int getFixedScaledWidth() {
      MinecraftClient var0 = MinecraftClient.getInstance();
      return var0 != null && var0.getWindow() != null ? Math.max(1, (int)Math.ceil(var0.getWindow().getFramebufferWidth() / kGFfU7tSDUVk.designGuiScale())) : 1;
   }

   public static void rect(float var0, float var1, float var2, float var3, float var4, float var5, float var6, float var7, int var8) {
      jcO4GN1sCm();
      KKOukGg0GaI().enqueue(new rRSjBaW9jH3s(var0, var1, var2, var3, var4, var5, var6, var7, var8));
   }

   public static TcG1IgJNvbF outline360Range(float var0, float var1, int var2) {
      return TcG1IgJNvbF.of(var0, var1, var2);
   }

   public static void glass(
      float var0,
      float var1,
      float var2,
      float var3,
      float[] var4,
      int var5,
      float var6,
      float var7,
      int var8,
      float var9,
      boolean var10,
      float var11,
      float var12,
      float var13,
      float var14
   ) {
      jcO4GN1sCm();
      axnIbjfCOTL().enqueue(new CLEwIgl3PLJr(var0, var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, var12, var13, var14));
   }

   public static kU5nbXLeJYDx getCurrentProjector() {
      return POINT_PROJECTORS.peekLast();
   }

   public static int getFixedScaledHeight() {
      MinecraftClient var0 = MinecraftClient.getInstance();
      return var0 != null && var0.getWindow() != null ? Math.max(1, (int)Math.ceil(var0.getWindow().getFramebufferHeight() / kGFfU7tSDUVk.designGuiScale())) : 1;
   }

   public static void glassOutline(
      float var0,
      float var1,
      float var2,
      float var3,
      float var4,
      float var5,
      int var6,
      float var7,
      float var8,
      int var9,
      float var10,
      boolean var11,
      float var12,
      float var13,
      float var14,
      float var15
   ) {
      jcO4GN1sCm();
      J3ZLevtZoF0d()
         .enqueue(
            new cHjvutlevAVNxLYwVB(var0, var1, var2, var3, var4, var4, var4, var4, var5, var6, var7, var8, var9, var10, var11, var12, var13, var14, 1.0F, var15)
         );
   }

   public static String ACRCAexbU1(FontFamily var0) {
      return var0 == null ? FontFamily.DEFAULT.fontName() : var0.fontName();
   }

   public static void imageUvNearest(
      String var0, float var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8, float var9, float var10, int var11
   ) {
      o8ndigeXTZ5()
         .enqueue(new PNvNPtqsmPoQxZdf(var0, var1, var2, var3, var4, var5, var11).withSmoothness(var6).withNearestFilter().withUv(var7, var8, var9, var10));
   }
}
