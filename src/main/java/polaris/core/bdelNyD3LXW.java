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


import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.Map;
import net.minecraft.client.render.entity.state.EntityRenderState;
import net.minecraft.client.render.entity.state.LivingEntityRenderState;
import net.minecraft.util.Identifier;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.util.math.MathHelper;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.render.entity.EntityRenderer;
import org.joml.Quaternionf;
import org.joml.Vector3f;

@esYAbDw
@Ml5nP
@dtp3NYrM8Z
public final class bdelNyD3LXW extends KegLeDw92puhRVbx {
   public float startYaw;
   public RDsu7hLryr activeCategory = RDsu7hLryr.HATS;
   public kSdL9t6H4kV hoveredAvatar;
   public float previewPitch;
   public static final float CARD_W = 220.66667F;
   public static final float CARD_H = 178.0F;
   public double targetScroll;
   public static final float TAB_Y = 156.0F;
   public static final float PAGE_PAD = 16.0F;
   public static final int COLUMNS = 3;
   public kSdL9t6H4kV selectedAvatar;
   public static final float PREVIEW_W = 292.0F;
   public static final float CARD_GAP = 12.0F;
   public Sw4DPrJGq22pEVn4y selectedModel;
   public static final float TAB_H = 32.0F;
   public float startPitch;
   public boolean isDraggingPreview;
   public static final float GRID_PREVIEW_GAP = 14.0F;
   public final Map<RDsu7hLryr, List<Sw4DPrJGq22pEVn4y>> categoryModelsCache;
   public float scrollOffset = 0.0F;
   public static final float GRID_W = 686.0F;
   public final List<lB4NsLHuLxrAe> visibleCards;
   public float dragStartY;
   public int draggingSlider;
   public Sw4DPrJGq22pEVn4y hoveredModel;
   public static final float GRID_TOP = 200.0F;
   public float dragStartX;
   public float previewYaw;
   public static final float CARD_PAD = 6.0F;
   public static final float LIST_BOTTOM_PAD = 16.0F;

   public bdelNyD3LXW() {
      this.targetScroll = 0.0;
      this.previewYaw = 20.0F;
      this.previewPitch = 0.0F;
      this.isDraggingPreview = false;
      this.dragStartX = 0.0F;
      this.dragStartY = 0.0F;
      this.startYaw = 0.0F;
      this.startPitch = 0.0F;
      this.draggingSlider = -1;
      this.categoryModelsCache = new HashMap<>();
      this.visibleCards = new ArrayList<>();
      ILXNaB5Ob5vTFLV.rescan();
      a6PEQWgORg.getInstance().loadAll();
   }

   public int ZgyFKcooK(int var1, int var2) {
      int var3 = this.IDUDlzFVU();
      if (var3 == 0) {
         return -1;
      }

      float var4 = this.sx(this.N5LmCnAa());
      float var5 = this.px(this.GGsqvqOn7oD());

      for (int var6 = 0; var6 < var3; var6++) {
         float var7 = this.sy(this.BdZJRXigtV(var6)) - 10.0F;
         if (var2 >= var7 && var2 <= var7 + 20.0F && var1 >= var4 && var1 <= var4 + var5) {
            return var6;
         }
      }

      return -1;
   }

   @Override
   public void releasePointer() {
      if (this.draggingSlider >= 0) {
         this.bEFPHJSB();
      }

      this.draggingSlider = -1;
      this.isDraggingPreview = false;
   }

   public void gVr6ad(float var1, float var2, float var3, float var4) {
      float var5 = 10.0F;
      float var6 = var1 + var5;
      float var7 = var2 + 36.0F;
      float var8 = var3 - var5 * 2.0F;
      float var9 = var4 - 78.0F;
      int var10 = Math.max(18, Math.round(this.px(var9 * 0.34F)));
      this.lDLKYewj(var6, var7, var8, var9, this.previewYaw, this.previewPitch, 0.0625F, var10);
   }

   public void UzjhtJBFS(String var1, float var2, float var3, float var4, float var5, boolean var6) {
      float var7 = Math.min(var4, var5);
      float var8 = var2 + (var4 - var7) * 0.5F;
      float var9 = var3 + (var5 - var7) * 0.5F;
      long var10 = var1.hashCode() * 31L;
      float var12 = var6 ? 1.5F : 0.8F;
      float var13 = (float)(System.currentTimeMillis() + var10) / 1800.0F * var12;
      float var14 = MathHelper.sin(var13) * (var6 ? 8.0F : 5.0F);
      float var15 = this.sx(var8 + var7 / 2.0F);
      float var16 = this.sy(var9 + var7 / 2.0F);
      GuiRenderUtil.image(var1, this.sx(var8), this.sy(var9), this.px(var7), this.px(6.0F), var14, var15, var16, this.alpha(ColorUtil.WHITE, this.progress));
   }

   public void yFbEgf(float var1, float var2, float var3, float var4, String var5, boolean var6, boolean var7) {
      int var8 = var7
         ? (var6 ? ColorUtil.multAlpha(ThemeColors.SYSTEM_RED, 0.38F) : ThemeColors.CARD)
         : (var6 ? ThemeColors.SURFACE_HOVER : ThemeColors.CARD);
      int var9 = var7 && var6 ? ThemeColors.SYSTEM_RED : ThemeColors.OUTLINES_SMALL;
      this.rect(var1, var2, var3, var4, var8, 6.0F, this.progress);
      this.outline(var1, var2, var3, var4, var9, 6.0F, 0.5F, this.progress);
      float var10 = this.lgXKXumkJ(FontFamily.SF_PRO_MEDIUM, var5, 10.0F);
      this.text(
         var1 + (var3 - var10) / 2.0F,
         this.centeredTextY(var2 + var4 / 2.0F, 10.0F),
         10.0F,
         var5,
         var6 ? ColorUtil.WHITE : ThemeColors.TEXT_TITLE,
         this.progress,
         FontFamily.SF_PRO_MEDIUM
      );
   }

   public float WACkaBKoHVP() {
      return 200.0F;
   }

   public void Aq9ChD9NugR(float var1, float var2, float var3, float var4) {
      Sw4DPrJGq22pEVn4y var5 = this.hoveredModel != null ? this.hoveredModel : this.selectedModel;
      if (var5 != null && var5.getTextureId() != null) {
         float var6 = 10.0F;
         float var7 = var1 + var6;
         float var8 = var2 + 36.0F;
         float var9 = var3 - var6 * 2.0F;
         float var10 = var4 - 78.0F;
         float var11 = Math.min(var9, var10) * 0.78F;
         float var12 = var7 + (var9 - var11) * 0.5F;
         float var13 = var8 + (var10 - var11) * 0.5F;
         float var14 = (float)System.currentTimeMillis() / 2200.0F;
         float var15 = MathHelper.sin(var14) * 28.0F;
         float var16 = this.sx(var12 + var11 / 2.0F);
         float var17 = this.sy(var13 + var11 / 2.0F);
         GuiRenderUtil.image(
            var5.getTextureId().toString(),
            this.sx(var12),
            this.sy(var13),
            this.px(var11),
            this.px(8.0F),
            var15,
            var16,
            var17,
            this.alpha(ColorUtil.WHITE, this.progress)
         );
      }
   }

   public float BdZJRXigtV(int var1) {
      return this.WACkaBKoHVP() + this.YdlZ4nWwwc() + 10.0F + var1 * 26.0F;
   }

   public void qvz2ecurHz() {
      vvriqliQmVYCivLw var1 = vvriqliQmVYCivLw.getInstance();

      for (Sw4DPrJGq22pEVn4y var3 : var1.getAllCosmetics().values()) {
         var3.setEquipped(false);
      }

      this.Egew59Cpzgs();
      toG8VW9ZTAMMtIh.clear();
      this.selectedModel = null;
      this.selectedAvatar = null;
   }

   public float YdlZ4nWwwc() {
      return this.height() - 200.0F - 72.0F;
   }

   public float eWJOZhsVf() {
      return 716.0F;
   }

   public void lDLKYewj(float var1, float var2, float var3, float var4, float var5, float var6, float var7, int var8) {
      MinecraftClient var9 = MinecraftClient.getInstance();
      DrawContext var10 = oDPBJrLzlTnpTJ.currentGuiGraphics;
      ClientPlayerEntity var11 = var9.player;
      if (var10 != null && var11 != null && !(var3 < 8.0F) && !(var4 < 8.0F)) {
         int var12 = Math.round(this.sx(var1));
         int var13 = Math.round(this.sy(var2));
         int var14 = Math.round(this.sx(var1 + var3));
         int var15 = Math.round(this.sy(var2 + var4));

         try {
            EntityRenderer var16 = var9.getEntityRenderDispatcher().getRenderer(var11);
            EntityRenderState var17 = var16.getAndUpdateRenderState(var11, 1.0F);
            var17.light = 15728880;
            var17.outlineColor = 0;
            var17.displayName = null;
            var17.onFire = false;
            var17.shadowRadius = 0.0F;
            var17.shadowPieces.clear();
            if (var17 instanceof LivingEntityRenderState var18) {
               var18.bodyYaw = 180.0F;
               var18.relativeHeadYaw = 0.0F;
               var18.pitch = 0.0F;
               var18.baseScale = 1.0F;
            }

            if (var17 instanceof ouiwqjRDQmwv18jFJ var21) {
               var21.polaris$setPreview(mrvEVcoJhv.peekPreviewModel(), mrvEVcoJhv.isPreviewSolo());
            }

            Quaternionf var22 = new Quaternionf().rotateZ((float) Math.PI);
            var22.rotateY((float)Math.toRadians(var5));
            var22.rotateX((float)Math.toRadians(var6));
            Vector3f var19 = new Vector3f(0.0F, var17.height * 0.5F + var7, 0.0F);
            var10.addEntity(var17, var8, var19, var22, new Quaternionf(), var12, var13, var14, var15);
         } catch (Throwable var20) {
         }
      }
   }

   public void CSVcKjM() {
      int var1 = this.IDUDlzFVU();
      if (var1 != 0) {
         Sw4DPrJGq22pEVn4y var2 = this.DespfEUz();
         if (var2 != null) {
            float var3 = this.N5LmCnAa();
            float var4 = this.GGsqvqOn7oD();
            int var5 = AccentManager.getAccent();

            for (int var6 = 0; var6 < var1; var6++) {
               float var7 = this.BdZJRXigtV(var6);
               String var8;
               float var9;
               if (this.activeCategory == RDsu7hLryr.HATS) {
                  var8 = "Высота";
                  var9 = var2.getAdjustY() * 16.0F;
               } else if (var6 == 0) {
                  var8 = "Смещение X";
                  var9 = var2.getAdjustX() * 16.0F;
               } else {
                  var8 = "Смещение Y";
                  var9 = var2.getAdjustY() * 16.0F;
               }

               this.text(this.eWJOZhsVf() + 10.0F, var7 - 4.0F, 11.0F, var8, ThemeColors.TEXT_TITLE, this.progress, FontFamily.SF_PRO_MEDIUM);
               this.rect(var3, var7 - 3.0F, var4, 6.0F, ThemeColors.CONTROL, 3.0F, this.progress);
               float var10 = Math.max(0.0F, Math.min(1.0F, (var9 + 16.0F) / 32.0F));
               this.rect(var3, var7 - 3.0F, var4 * var10, 6.0F, var5, 3.0F, this.progress);
               this.rect(var3 + var10 * var4 - 4.0F, var7 - 7.0F, 8.0F, 14.0F, -1, 2.0F, this.progress);
               this.text(
                  var3 + var4 + 6.0F, var7 - 3.0F, 10.0F, String.valueOf(Math.round(var9)), ThemeColors.TEXT_TITLE, this.progress, FontFamily.SF_PRO_MEDIUM
               );
            }
         }
      }
   }

   public float OpO0mGl3Lp(int var1) {
      return 16.0F + var1 % 3 * 232.66667F;
   }

   public float lJpc4wqhyPv() {
      return this.eWJOZhsVf() + 292.0F - 52.0F - 10.0F;
   }

   public int IDUDlzFVU() {
      if (this.activeCategory == RDsu7hLryr.HATS) {
         return 1;
      } else {
         return this.activeCategory == RDsu7hLryr.PETS ? 2 : 0;
      }
   }

   public float N5LmCnAa() {
      return this.eWJOZhsVf() + 78.0F;
   }

   public void bEFPHJSB() {
      vvriqliQmVYCivLw var1 = vvriqliQmVYCivLw.getInstance();
      HashMap var2 = new HashMap();

      for (Sw4DPrJGq22pEVn4y var4 : var1.getAllCosmetics().values()) {
         float var5 = var4.getAdjustX();
         float var6 = var4.getAdjustY();
         if (var5 != 0.0F || var6 != 0.0F) {
            var2.put(var4.getId(), new float[]{var5, var6});
         }
      }

      CVSl0VQSHZVk.save(var2);
   }

   public float O4hWPsR0lMHR() {
      return this.lJpc4wqhyPv() - 8.0F - 86.0F;
   }

   @Override
   public void onLayout() {
   }

   public void TcnU7lSa0(int var1, int var2) {
      Sw4DPrJGq22pEVn4y var3 = this.DespfEUz();
      if (var3 != null) {
         float var4 = this.sx(this.N5LmCnAa());
         float var5 = this.px(this.GGsqvqOn7oD());
         float var6 = (var2 - var4) / var5;
         var6 = Math.max(0.0F, Math.min(1.0F, var6));
         float var7 = -16.0F + var6 * 32.0F;
         var7 = Math.round(var7) / 16.0F;
         if (this.activeCategory == RDsu7hLryr.HATS) {
            var3.setAdjustY(var7);
         } else if (this.activeCategory == RDsu7hLryr.PETS) {
            if (var1 == 0) {
               var3.setAdjustX(var7);
            } else {
               var3.setAdjustY(var7);
            }
         }
      }
   }

   @Override
   public void render(float var1, float var2) {
      if (this.progress <= 0.001F) {
         mrvEVcoJhv.setPreviewOverride(null);
      } else {
         float var3 = (float)(this.targetScroll - this.scrollOffset);
         if (Math.abs(var3) < 0.05F) {
            this.scrollOffset = (float)this.targetScroll;
         } else {
            this.scrollOffset += var3 * 0.25F;
         }

         this.pageHeader(
            "Кастомизация и косметика",
            BtnmU3az.thZyOpIbncOoit(
               "ya9hpKio4cSrXCu7OLAI9KvNGC3gPOXZpBa1S9M1OG5v3T0o2hHd5N2Yvy9k1MSx4lV3Q24q7H1nME2l+nBWeUTDBzYv7QjjIQGc8uHIT1/whAwTe82Zr4efYsbcy4rqzrW8HfcZ85uhkGYNPv7V2wBlGQJ/"
            )
         );
         this.fvmvEyKsFrQp(var1, var2);
         float var4 = this.QoNVrCF7();
         this.hoveredModel = null;
         this.hoveredAvatar = null;
         this.visibleCards.clear();
         this.bdmOt7va(var1, var2, var4);
         DrawContext var5 = oDPBJrLzlTnpTJ.currentGuiGraphics;
         GuiRenderUtil.pushScissor(var5, this.sx(16.0F), this.sy(200.0F), this.px(686.0F), this.px(var4));
         if (this.visibleCards.isEmpty()) {
            String var6 = this.activeCategory == RDsu7hLryr.AVATARS
               ? "Нет аватаров в папке Polaris/cosmetics"
               : "Нет предметов в этой категории";
            this.text(24.0F, 224.0F, 13.0F, var6, ThemeColors.SECONDARY, this.progress, FontFamily.SF_PRO_REGULAR);
         } else {
            for (lB4NsLHuLxrAe var7 : this.visibleCards) {
               this.gv2jVE(var7);
            }
         }

         GuiRenderUtil.popScissor(var5);
         float var14 = this.eWJOZhsVf();
         float var15 = this.WACkaBKoHVP();
         float var8 = this.YdlZ4nWwwc();
         this.KW9ydtASECLe(var14, var15, 292.0F, var8, var1, var2);
         GuiRenderUtil.flush();
         if (var5 != null) {
            GuiRenderUtil.beginFrame(var5);
         }

         GuiRenderUtil.pushScissor(var5, this.sx(16.0F), this.sy(200.0F), this.px(686.0F), this.px(var4));

         for (lB4NsLHuLxrAe var10 : this.visibleCards) {
            this.gsAILI(var10);
         }

         GuiRenderUtil.popScissor(var5);
         Sw4DPrJGq22pEVn4y var16 = this.hoveredModel != null ? this.hoveredModel : this.selectedModel;
         boolean var17 = this.activeCategory == RDsu7hLryr.GRAFFITI || var16 != null && var16.isGraffiti();
         if (var17) {
            mrvEVcoJhv.setPreviewOverride(null);
         } else {
            mrvEVcoJhv.setPreviewOverride(var16, false);
            this.gVr6ad(var14, var15, 292.0F, var8);
         }

         if (var17) {
            this.Aq9ChD9NugR(var14, var15, 292.0F, var8);
         }

         GuiRenderUtil.pushScissor(var5, this.sx(16.0F), this.sy(200.0F), this.px(686.0F), this.px(var4));

         for (lB4NsLHuLxrAe var12 : this.visibleCards) {
            this.EJXsYCU(var12);
         }

         GuiRenderUtil.popScissor(var5);
         this.qhlugMOauv(var14, var15, 292.0F, var8);
         this.CSVcKjM();
         mrvEVcoJhv.setPreviewOverride(null);
      }
   }

   public List<Sw4DPrJGq22pEVn4y> kkRau0Ben(RDsu7hLryr var1) {
      return this.categoryModelsCache.computeIfAbsent(var1, var0 -> {
         a6PEQWgORg var1x = a6PEQWgORg.getInstance();
         if (!var1x.isLoaded()) {
            var1x.loadAll();
         }

         vvriqliQmVYCivLw var2 = vvriqliQmVYCivLw.getInstance();
         ArrayList var3 = new ArrayList();
         Map var4 = var1x.getTexturesByType(var0.apiType());

         for (Integer var6 : ((Set<Integer>) (Object) var4.keySet())) {
            Sw4DPrJGq22pEVn4y var7 = var2.getCosmetic(var6);
            if (var7 != null) {
               var3.add(var7);
            }
         }

         for (Sw4DPrJGq22pEVn4y var9 : var2.getAllCosmetics().values()) {
            if (!var3.contains(var9) && (var9.getName().toLowerCase().contains(var0.apiType()) || var0.apiType().equalsIgnoreCase(var9.getPosition().name()))) {
               var3.add(var9);
            }
         }

         return var3;
      });
   }

   @Override
   public void drag(int var1, int var2) {
      if (this.draggingSlider >= 0) {
         this.TcnU7lSa0(this.draggingSlider, var1);
      } else {
         if (this.isDraggingPreview) {
            this.previewYaw = this.startYaw + (var1 - this.dragStartX) * 1.5F;
            this.previewPitch = Math.max(-45.0F, Math.min(45.0F, this.startPitch + (var2 - this.dragStartY) * 1.0F));
         }
      }
   }

   @Override
   public boolean handleClick(int var1, int var2) {
      if (!this.contentContains(var1, var2)) {
         return false;
      }

      RDsu7hLryr[] var3 = RDsu7hLryr.values();
      float var4 = 156.0F;
      float var5 = 686.0F / var3.length;

      for (int var6 = 0; var6 < var3.length; var6++) {
         if (this.hit(var1, var2, 16.0F + var6 * var5, var4, var5, 32.0F)) {
            this.activeCategory = var3[var6];
            this.scrollOffset = 0.0F;
            this.targetScroll = 0.0;
            this.selectedModel = null;
            this.selectedAvatar = null;
            return true;
         }
      }

      float var16 = this.eWJOZhsVf();
      float var7 = this.WACkaBKoHVP();
      float var8 = this.YdlZ4nWwwc();
      if (this.hit(var1, var2, this.O4hWPsR0lMHR(), var7 + 10.0F, 86.0F, 22.0F)) {
         this.qvz2ecurHz();
         return true;
      }

      if (this.hit(var1, var2, this.lJpc4wqhyPv(), var7 + 10.0F, 52.0F, 22.0F)) {
         this.previewYaw = 20.0F;
         this.previewPitch = 0.0F;
         return true;
      }

      int var9 = this.ZgyFKcooK(var1, var2);
      if (var9 >= 0) {
         this.draggingSlider = var9;
         this.TcnU7lSa0(var9, var1);
         return true;
      }

      if (this.hit(var1, var2, var16, var7, 292.0F, var8) && this.activeCategory != RDsu7hLryr.GRAFFITI) {
         this.isDraggingPreview = true;
         this.dragStartX = var1;
         this.dragStartY = var2;
         this.startYaw = this.previewYaw;
         this.startPitch = this.previewPitch;
         return true;
      }

      float var10 = this.QoNVrCF7();
      if (!(var2 < this.sy(200.0F)) && !(var2 > this.sy(200.0F + var10)) && !(var1 < this.sx(16.0F)) && !(var1 > this.sx(702.0F))) {
         if (this.activeCategory == RDsu7hLryr.AVATARS) {
            List var11 = ILXNaB5Ob5vTFLV.all();

            for (int var12 = 0; var12 < var11.size(); var12++) {
               float var13 = this.OpO0mGl3Lp(var12);
               float var14 = this.cDDlUXdJh(var12);
               if (!(var14 + 178.0F < 200.0F) && !(var14 > 200.0F + var10) && this.hit(var1, var2, var13, var14, 220.66667F, 178.0F)) {
                  kSdL9t6H4kV var15 = (kSdL9t6H4kV)var11.get(var12);
                  this.selectedAvatar = var15;
                  if (toG8VW9ZTAMMtIh.isApplied(var15)) {
                     toG8VW9ZTAMMtIh.clear();
                  } else {
                     toG8VW9ZTAMMtIh.apply(var15);
                  }

                  return true;
               }
            }
         } else {
            List var17 = this.kkRau0Ben(this.activeCategory);

            for (int var18 = 0; var18 < var17.size(); var18++) {
               float var19 = this.OpO0mGl3Lp(var18);
               float var20 = this.cDDlUXdJh(var18);
               if (!(var20 + 178.0F < 200.0F) && !(var20 > 200.0F + var10) && this.hit(var1, var2, var19, var20, 220.66667F, 178.0F)) {
                  Sw4DPrJGq22pEVn4y var21 = (Sw4DPrJGq22pEVn4y)var17.get(var18);
                  this.selectedModel = var21;
                  if (this.activeCategory != RDsu7hLryr.GRAFFITI && !var21.isGraffiti()) {
                     var21.setEquipped(!var21.isEquipped());
                     this.Egew59Cpzgs();
                     return true;
                  }

                  if (soinFbHLQvKvW.isSelected(var21.getId())) {
                     soinFbHLQvKvW.setSelectedId(0);
                  } else {
                     soinFbHLQvKvW.setSelectedId(var21.getId());
                  }

                  return true;
               }
            }
         }

         return true;
      } else {
         return true;
      }
   }

   public void fvmvEyKsFrQp(float var1, float var2) {
      RDsu7hLryr[] var3 = RDsu7hLryr.values();
      float var4 = 156.0F;
      float var5 = 686.0F / var3.length;
      this.rect(16.0F, var4, 686.0F, 32.0F, ThemeColors.BACKGROUND_SURFACE_S, 8.0F, this.progress);
      this.outline(16.0F, var4, 686.0F, 32.0F, ThemeColors.OUTLINES_SMALL, 8.0F, 0.5F, this.progress);

      for (int var6 = 0; var6 < var3.length; var6++) {
         RDsu7hLryr var7 = var3[var6];
         boolean var8 = var7 == this.activeCategory;
         float var9 = 16.0F + var6 * var5;
         boolean var10 = this.hit(var1, var2, var9, var4, var5, 32.0F);
         if (var8) {
            this.rect(var9 + 3.0F, var4 + 3.0F, var5 - 6.0F, 26.0F, AccentManager.getAccent(), 6.0F, this.progress);
         } else if (var10) {
            this.rect(var9 + 3.0F, var4 + 3.0F, var5 - 6.0F, 26.0F, ThemeColors.SURFACE_HOVER, 6.0F, this.progress);
         }

         float var11 = this.lgXKXumkJ(FontFamily.SF_PRO_MEDIUM, var7.title(), 11.0F);
         this.text(
            var9 + (var5 - var11) / 2.0F,
            this.centeredTextY(var4 + 16.0F, 11.0F),
            11.0F,
            var7.title(),
            var8 ? ColorUtil.WHITE : ThemeColors.TEXT_TITLE,
            this.progress,
            FontFamily.SF_PRO_MEDIUM
         );
      }
   }

   public void qhlugMOauv(float var1, float var2, float var3, float var4) {
      if (this.activeCategory == RDsu7hLryr.GRAFFITI) {
         this.textCentered(
            var1 + var3 / 2.0F,
            var2 + var4 - 50.0F,
            9.0F,
            "Медленный поворот туда-сюда",
            ThemeColors.SECONDARY,
            this.progress,
            FontFamily.SF_PRO_REGULAR
         );
      } else {
         this.textCentered(
            var1 + var3 / 2.0F,
            var2 + var4 - 50.0F,
            9.0F,
            "ЛКМ — вращение 360°",
            ThemeColors.SECONDARY,
            this.progress,
            FontFamily.SF_PRO_REGULAR
         );
      }

      Sw4DPrJGq22pEVn4y var5 = this.hoveredModel != null ? this.hoveredModel : this.selectedModel;
      kSdL9t6H4kV var6 = this.hoveredAvatar != null ? this.hoveredAvatar : this.selectedAvatar;
      float var7 = var2 + var4 - 36.0F;
      float var8 = var3 - 24.0F;
      if (var5 != null) {
         this.text(
            var1 + 12.0F,
            var7,
            11.0F,
            ellipsize(FontFamily.SF_PRO_MEDIUM, var5.getName(), var8, 11.0F),
            ThemeColors.TEXT_TITLE,
            this.progress,
            FontFamily.SF_PRO_MEDIUM
         );
         String var9 = var5.isGraffiti()
            ? "Граффити  ·  "
               + (
                  soinFbHLQvKvW.isSelected(var5.getId())
                     ? "Выбрано"
                     : "Не выбрано"
               )
            : var5.getPosition().name()
               + "  ·  "
               + (var5.isEquipped() ? "Надето" : "Не надето");
         this.text(
            var1 + 12.0F,
            var7 + 15.0F,
            10.0F,
            ellipsize(FontFamily.SF_PRO_REGULAR, var9, var8, 10.0F),
            (var5.isGraffiti() ? !soinFbHLQvKvW.isSelected(var5.getId()) : !var5.isEquipped()) ? ThemeColors.SECONDARY : AccentManager.getAccent(),
            this.progress,
            FontFamily.SF_PRO_REGULAR
         );
      } else if (var6 != null) {
         this.text(
            var1 + 12.0F,
            var7,
            11.0F,
            ellipsize(FontFamily.SF_PRO_MEDIUM, var6.displayName(), var8, 11.0F),
            ThemeColors.TEXT_TITLE,
            this.progress,
            FontFamily.SF_PRO_MEDIUM
         );
         boolean var11 = toG8VW9ZTAMMtIh.isApplied(var6);
         String var10 = var6.kind().tabName()
            + "  ·  "
            + (var11 ? "Надето" : "Не надето");
         this.text(
            var1 + 12.0F,
            var7 + 15.0F,
            10.0F,
            ellipsize(FontFamily.SF_PRO_REGULAR, var10, var8, 10.0F),
            var11 ? AccentManager.getAccent() : ThemeColors.SECONDARY,
            this.progress,
            FontFamily.SF_PRO_REGULAR
         );
      } else {
         this.text(
            var1 + 12.0F,
            var7 + 8.0F,
            10.0F,
            "Наведите или выберите предмет",
            ThemeColors.SECONDARY,
            this.progress,
            FontFamily.SF_PRO_REGULAR
         );
      }
   }

   public float cDDlUXdJh(int var1) {
      return 200.0F + var1 / 3 * 190.0F - this.scrollOffset;
   }

   public void KW9ydtASECLe(float var1, float var2, float var3, float var4, float var5, float var6) {
      this.glassPanel(this.sx(var1), this.sy(var2), this.px(var3), this.px(var4), this.px(12.0F), this.px(16.0F), this.progress);
      String var7 = this.activeCategory == RDsu7hLryr.GRAFFITI
         ? "Предпросмотр"
         : "Предпросмотр 3D";
      this.text(var1 + 12.0F, var2 + 12.0F, 13.0F, var7, ThemeColors.TEXT_TITLE, this.progress, FontFamily.SF_PRO_SEMIBOLD);
      this.yFbEgf(
         this.O4hWPsR0lMHR(),
         var2 + 10.0F,
         86.0F,
         22.0F,
         "Снять все",
         this.hit(var5, var6, this.O4hWPsR0lMHR(), var2 + 10.0F, 86.0F, 22.0F),
         true
      );
      this.yFbEgf(
         this.lJpc4wqhyPv(),
         var2 + 10.0F,
         52.0F,
         22.0F,
         "Сброс",
         this.hit(var5, var6, this.lJpc4wqhyPv(), var2 + 10.0F, 52.0F, 22.0F),
         false
      );
      float var8 = 10.0F;
      this.q80iyDENWbj(var1 + var8, var2 + 36.0F, var3 - var8 * 2.0F, var4 - 78.0F);
   }

   public void bdmOt7va(float var1, float var2, float var3) {
      if (this.activeCategory == RDsu7hLryr.AVATARS) {
         List var11 = ILXNaB5Ob5vTFLV.all();

         for (int var12 = 0; var12 < var11.size(); var12++) {
            float var13 = this.OpO0mGl3Lp(var12);
            float var14 = this.cDDlUXdJh(var12);
            if (!(var14 + 178.0F < 200.0F) && !(var14 > 200.0F + var3)) {
               kSdL9t6H4kV var15 = (kSdL9t6H4kV)var11.get(var12);
               boolean var16 = this.hit(var1, var2, var13, var14, 220.66667F, 178.0F);
               if (var16) {
                  this.hoveredAvatar = var15;
               }

               boolean var17 = toG8VW9ZTAMMtIh.isApplied(var15) || var15 == this.selectedAvatar;
               this.visibleCards.add(new lB4NsLHuLxrAe(var12, var13, var14, null, var15, var16, var17));
            }
         }
      } else {
         List var4 = this.kkRau0Ben(this.activeCategory);

         for (int var5 = 0; var5 < var4.size(); var5++) {
            float var6 = this.OpO0mGl3Lp(var5);
            float var7 = this.cDDlUXdJh(var5);
            if (!(var7 + 178.0F < 200.0F) && !(var7 > 200.0F + var3)) {
               Sw4DPrJGq22pEVn4y var8 = (Sw4DPrJGq22pEVn4y)var4.get(var5);
               boolean var9 = this.hit(var1, var2, var6, var7, 220.66667F, 178.0F);
               if (var9) {
                  this.hoveredModel = var8;
               }

               boolean var10 = var8.isEquipped() || var8 == this.selectedModel;
               this.visibleCards.add(new lB4NsLHuLxrAe(var5, var6, var7, var8, null, var9, var10));
            }
         }
      }
   }

   public void q80iyDENWbj(float var1, float var2, float var3, float var4) {
      this.rect(var1, var2, var3, var4, ThemeColors.BACKGROUND_SURFACE_S, 8.0F, this.progress);
      this.outline(var1, var2, var3, var4, ThemeColors.OUTLINES_SMALL, 8.0F, 0.45F, this.progress);
   }

   @Override
   public void handleScroll(int var1, int var2, double var3) {
      float var5 = this.QoNVrCF7();
      if (this.contains(var1, var2) && !(var2 < this.sy(200.0F)) && !(var2 > this.sy(200.0F + var5)) && !(var1 > this.sx(702.0F))) {
         int var6 = this.activeCategory == RDsu7hLryr.AVATARS ? ILXNaB5Ob5vTFLV.all().size() : this.kkRau0Ben(this.activeCategory).size();
         int var7 = (var6 + 3 - 1) / 3;
         float var8 = var7 * 178.0F + Math.max(0, var7 - 1) * 12.0F;
         int var9 = Math.max(0, Math.round(var8 - var5));
         this.targetScroll = Math.max(0.0, Math.min(var9, this.targetScroll - var3 * 40.0));
      }
   }

   public float DxQPgLhh(int var1, float var2) {
      long var3 = 8000L;
      return (float)((System.currentTimeMillis() + var1 * 173L) % var3) / (float)var3 * Math.max(0.35F, var2);
   }

   public float GGsqvqOn7oD() {
      return 184.0F;
   }

   public void gsAILI(lB4NsLHuLxrAe var1) {
      float var2 = var1.x + 6.0F;
      float var3 = var1.y + 6.0F;
      float var4 = 208.66667F;
      float var5 = 166.0F;
      if (var1.model() != null && var1.model().isGraffiti()) {
         Identifier var12 = var1.model().getTextureId();
         if (var12 != null) {
            this.UzjhtJBFS(var12.toString(), var2 + 10.0F, var3 + 10.0F, var4 - 20.0F, var5 - 36.0F, var1.hovered() || var1.active());
         }
      } else if (var1.model() != null) {
         float var11 = this.DxQPgLhh(var1.model().getId(), !var1.hovered() && !var1.active() ? 1.0F : 1.8F);
         float var7 = var11 * 360.0F;
         float var8 = 8.0F + MathHelper.sin(var11 * (float) (Math.PI * 2)) * 6.0F;
         float var9 = var5 - 36.0F;
         int var10 = Math.max(18, Math.round(this.px(var9 * 0.58F)));
         mrvEVcoJhv.setPreviewOverride(var1.model(), true);
         this.lDLKYewj(var2, var3, var4, var9, var7, var8, 0.0F, var10);
      } else {
         Identifier var6 = ILXNaB5Ob5vTFLV.preview(var1.avatar());
         if (var6 != null) {
            this.UzjhtJBFS(var6.toString(), var2 + 10.0F, var3 + 10.0F, var4 - 20.0F, var5 - 36.0F, var1.hovered() || var1.active());
         }
      }
   }

   public void Egew59Cpzgs() {
      vvriqliQmVYCivLw var1 = vvriqliQmVYCivLw.getInstance();
      HashSet var2 = new HashSet();

      for (Sw4DPrJGq22pEVn4y var4 : var1.getAllCosmetics().values()) {
         if (var4.isEquipped()) {
            var2.add(var4.getId());
         }
      }

      Wvhxn6ldSRHps.saveEquippedIds(var2);
      QeipTjZrSyZkVF.getInstance().publishEquippedNow();
   }

   public float QoNVrCF7() {
      return this.height() - 200.0F - 16.0F;
   }

   public float lgXKXumkJ(FontFamily var1, String var2, float var3) {
      return GuiRenderUtil.textWidth(var1, var2, this.px(var3)) / Math.max(0.001F, this.scale);
   }

   public void gv2jVE(lB4NsLHuLxrAe var1) {
      boolean var2 = var1.model() != null
         ? (var1.model().isGraffiti() ? soinFbHLQvKvW.isSelected(var1.model().getId()) : var1.model().isEquipped())
         : var1.avatar() != null && toG8VW9ZTAMMtIh.isApplied(var1.avatar());
      int var3 = var2 ? ColorUtil.multAlpha(AccentManager.getAccent(), 0.16F) : (var1.hovered() ? ThemeColors.CARD_HOVER : ThemeColors.CARD);
      int var4 = var2 ? AccentManager.getAccent() : (!var1.active() && !var1.hovered() ? ThemeColors.OUTLINES_SMALL : ThemeColors.OUTLINES_LARGE);
      this.rect(var1.x, var1.y, 220.66667F, 178.0F, var3, 12.0F, this.progress);
      this.outline(var1.x, var1.y, 220.66667F, 178.0F, var4, 12.0F, var2 ? 1.0F : 0.6F, this.progress);
      this.q80iyDENWbj(var1.x + 6.0F, var1.y + 6.0F, 208.66667F, 166.0F);
   }

   public Sw4DPrJGq22pEVn4y DespfEUz() {
      return this.hoveredModel != null ? this.hoveredModel : this.selectedModel;
   }

   public void EJXsYCU(lB4NsLHuLxrAe var1) {
      String var2 = var1.model() != null ? var1.model().getName() : var1.avatar().displayName();
      boolean var3 = var1.model() != null
         ? (var1.model().isGraffiti() ? soinFbHLQvKvW.isSelected(var1.model().getId()) : var1.model().isEquipped())
         : toG8VW9ZTAMMtIh.isApplied(var1.avatar());
      String var4;
      if (var1.model() != null && var1.model().isGraffiti()) {
         var4 = var3 ? "Выбрано" : "Выбрать";
      } else {
         var4 = var3
            ? "Надето"
            : (var1.model() != null ? "Надеть" : var1.avatar().kind().tabName());
      }

      float var5 = 30.0F;
      float var6 = var1.y + 178.0F - var5 - 4.0F;
      this.rect(var1.x + 8.0F, var6, 204.66667F, var5, ColorUtil.multAlpha(ThemeColors.BACKGROUND_SURFACE_S, 0.92F), 8.0F, this.progress);
      float var7 = 192.66667F;
      this.text(
         var1.x + 14.0F,
         var6 + 3.0F,
         11.0F,
         ellipsize(FontFamily.SF_PRO_SEMIBOLD, var2, var7, 11.0F),
         ThemeColors.TEXT_TITLE,
         this.progress,
         FontFamily.SF_PRO_SEMIBOLD
      );
      int var8 = var3 ? AccentManager.getAccent() : ThemeColors.SECONDARY;
      this.text(var1.x + 14.0F, var6 + 16.0F, 9.0F, var4, var8, this.progress, FontFamily.SF_PRO_MEDIUM);
   }
}
