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
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.entity.LivingEntity;
import net.minecraft.util.math.MathHelper;

@Ml5nP
@dtp3NYrM8Z
@VaQXV
@esYAbDw
@SRt3sbY
@nGBvL
public final class LEIcf0MF99wWm2U extends Module {
   public final ModeSetting showDamage;
   public final StringSetting range;
   public final Map<UUID, Float> prevAbsorption;
   public final StringSetting riseSpeed;
   public final ModeSetting showHeal;
   public final StringSetting spread;
   public final ModeSetting outline;
   public static LEIcf0MF99wWm2U instance;
   public long lastFrameNs;
   public final StringSetting lifetime;
   public final StringSetting textSize = this.register(
      new StringSetting("Text Size", "Damage number size.", 9.0, 4.0, 22.0, 0.5)
   );
   public final List<aPk3WxKqKeUo70Yt> texts;
   public final Map<UUID, Float> prevHealth;

   public LEIcf0MF99wWm2U() {
      super("DamageParticles", "Floating damage/heal numbers.", Category.VISUAL);
      this.riseSpeed = this.register(
         new StringSetting(
            "Rise Speed", "How fast numbers rise.", 0.55, 0.1, 2.0, 0.05
         )
      );
      this.lifetime = this.register(
         new StringSetting("Lifetime", "Number lifetime ms.", 1400.0, 400.0, 4000.0, 50.0)
      );
      this.spread = this.register(
         new StringSetting(
            "Spread", "Horizontal spawn spread.", 0.35, 0.0, 1.2, 0.05
         )
      );
      this.showHeal = this.register(
         new ModeSetting("Show Heal", "Show heal numbers.", true)
      );
      this.showDamage = this.register(
         new ModeSetting("Show Damage", "Show damage numbers.", true)
      );
      this.outline = this.register(
         new ModeSetting("Outline", "Draw dark outline behind numbers.", true)
      );
      this.range = this.register(
         new StringSetting(
            "Range", "Track entities within blocks.", 48.0, 8.0, 96.0, 1.0
         )
      );
      this.texts = new ArrayList<>();
      this.prevHealth = new HashMap<>();
      this.prevAbsorption = new HashMap<>();
      this.lastFrameNs = System.nanoTime();
      instance = this;
   }

   public static String kuoqJMFRFV(float var0, boolean var1) {
      String var2 = var1 ? "-" : "+";
      return !(var0 >= 10.0F) && !(Math.abs(var0 - Math.round(var0)) < 0.05F)
         ? var2 + String.format(Locale.US, "%.1f", var0)
         : var2 + Math.round(var0);
   }

   @F2Bz9ynN4nZas
   public void CCFkXjlo7ff(x5k0diISQJim5igAr var1) {
      if (mc.world != null && mc.player != null) {
         double var2 = this.range.getValue();

         for (LivingEntity var5 : mc.world
            .getEntitiesByClass(LivingEntity.class, mc.player.getBoundingBox().expand(var2), var0 -> var0 != null && var0.isAlive())) {
            UUID var6 = var5.getUuid();
            float var7 = var5.getHealth();
            float var8 = var5.getAbsorptionAmount();
            float var9 = var7 + var8;
            Float var10 = null;
            Float var11 = this.prevHealth.get(var6);
            Float var12 = this.prevAbsorption.get(var6);
            if (var11 != null && var12 != null) {
               var10 = var11 + var12;
            }

            if (var10 != null) {
               float var13 = var9 - var10;
               if (var13 < -0.05F && this.showDamage.getValue()) {
                  float var15 = -var13;
                  if (var15 >= 0.25F) {
                     this.BfZEygaTDbX(var5, kuoqJMFRFV(var15, true), -46518, true);
                  }
               } else if (var13 > 0.05F && this.showHeal.getValue()) {
                  float var14 = var13;
                  if (var14 >= 0.25F) {
                     this.BfZEygaTDbX(var5, kuoqJMFRFV(var14, false), -11731078, false);
                  }
               }
            }

            this.prevHealth.put(var6, var7);
            this.prevAbsorption.put(var6, var8);
         }

         this.prevHealth
            .keySet()
            .removeIf(
               var3 -> {
                  if (mc.world
                     .getEntitiesByClass(LivingEntity.class, mc.player.getBoundingBox().expand(var2 + 4.0), var1xx -> var1xx.getUuid().equals(var3))
                     .isEmpty()) {
                     this.prevAbsorption.remove(var3);
                     return true;
                  } else {
                     return false;
                  }
               }
            );
      } else {
         this.prevHealth.clear();
         this.prevAbsorption.clear();
         this.texts.clear();
      }
   }

   public static float RQHljdfy6Fi(float var0) {
      float var1 = 1.0F - var0;
      return 1.0F - var1 * var1 * var1;
   }

   public void BfZEygaTDbX(LivingEntity var1, String var2, int var3, boolean var4) {
      ThreadLocalRandom var5 = ThreadLocalRandom.current();
      double var6 = this.spread.getValue();
      double var8 = var1.getX() + (var5.nextDouble() - 0.5) * var6 * 2.0;
      double var10 = var1.getY() + var1.getHeight() * (0.75 + var5.nextDouble() * 0.35);
      double var12 = var1.getZ() + (var5.nextDouble() - 0.5) * var6 * 2.0;
      long var14 = this.lifetime.getValue().longValue() + var5.nextLong(0L, 280L);
      float var16 = (float)((var5.nextDouble() - 0.5) * 0.25);
      float var17 = (float)((var5.nextDouble() - 0.5) * 0.25);
      float var18 = var4 ? 1.18F : 1.08F;
      this.texts.add(new aPk3WxKqKeUo70Yt(var8, var10, var12, var16, var17, var2, var3, var14, var18));
   }

   @Override
   public void onDisable() {
      this.texts.clear();
      this.prevHealth.clear();
      this.prevAbsorption.clear();
   }

   @F2Bz9ynN4nZas
   public void RJtETBXUfM(Render3DEvent var1) {
      if (!this.texts.isEmpty() && mc.world != null && mc.player != null) {
         if (var1.getLayer() == PaO3kDfKOoHekHFY.GAME || var1.getLayer() == PaO3kDfKOoHekHFY.CHAT_OVERLAY) {
            long var2 = System.nanoTime();
            float var4 = Math.min(0.05F, (float)(var2 - this.lastFrameNs) / 1.0E9F);
            this.lastFrameNs = var2;
            float var5 = this.riseSpeed.getFloat() * var4;
            Iterator var6 = this.texts.iterator();

            while (var6.hasNext()) {
               aPk3WxKqKeUo70Yt var7 = (aPk3WxKqKeUo70Yt)var6.next();
               var7.ageMs += var4 * 1000.0F;
               var7.y += var5;
               var7.x = var7.x + var7.vx * var4;
               var7.z = var7.z + var7.vz * var4;
               if (var7.ageMs >= var7.lifetimeMs) {
                  var6.remove();
               }
            }

            TbqiMNfauA var24 = cbVtGwBSrmoK0pSjvo.createProjectionContext(mc, var1.getPartialTicks());
            if (var24 != null) {
               float var8 = this.textSize.getFloat();

               for (aPk3WxKqKeUo70Yt var10 : this.texts) {
                  float var11 = MathHelper.clamp(var10.ageMs / var10.lifetimeMs, 0.0F, 1.0F);
                  float var12 = MathHelper.clamp(var11 / 0.12F, 0.0F, 1.0F);
                  float var13 = 1.0F - MathHelper.clamp((var11 - 0.55F) / 0.45F, 0.0F, 1.0F);
                  float var14 = var12 * var13;
                  if (!(var14 <= 0.02F)) {
                     j3vDeeXg4AL8wrx var15 = cbVtGwBSrmoK0pSjvo.projectWorldToScreenSpace(var10.x, var10.y, var10.z, var24);
                     if (var15 != null) {
                        float var16 = 1.0F + (var10.popScale - 1.0F) * (1.0F - RQHljdfy6Fi(Math.min(1.0F, var11 / 0.2F)));
                        float var17 = var8 * var16 * (1.0F - var11 * 0.12F);
                        float var18 = GuiRenderUtil.textWidth(FontFamily.SEMIBOLD, var10.text, var17);
                        float var19 = (float)var15.x - var18 * 0.5F;
                        float var20 = (float)var15.y - var17 * 0.5F - var11 * 18.0F;
                        int var21 = Math.round(255.0F * var14);
                        int var22 = var10.color & 16777215 | var21 << 24;
                        if (this.outline.getValue()) {
                           int var23 = Math.round(var21 * 0.75F) << 24;
                           GuiRenderUtil.text(FontFamily.SEMIBOLD, var10.text, var19 + 0.8F, var20 + 0.8F, var17, var23);
                           GuiRenderUtil.text(FontFamily.SEMIBOLD, var10.text, var19 - 0.6F, var20, var17, var23);
                           GuiRenderUtil.text(FontFamily.SEMIBOLD, var10.text, var19 + 0.6F, var20, var17, var23);
                           GuiRenderUtil.text(FontFamily.SEMIBOLD, var10.text, var19, var20 - 0.6F, var17, var23);
                        }

                        GuiRenderUtil.text(FontFamily.SEMIBOLD, var10.text, var19, var20, var17, var22);
                     }
                  }
               }
            }
         }
      }
   }

   public static LEIcf0MF99wWm2U getInstance() {
      return instance;
   }
}
