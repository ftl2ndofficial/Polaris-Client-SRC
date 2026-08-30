package polaris.module.visual;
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
import java.util.Collections;
import java.util.Comparator;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.decoration.ArmorStandEntity;
import net.minecraft.entity.ItemEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import net.minecraft.text.Text;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.util.math.MathHelper;
import net.minecraft.client.option.Perspective;
import net.minecraft.entity.decoration.DisplayEntity.TextDisplayEntity;

@dtp3NYrM8Z
public final class EspModule extends Module {
   public static EspModule instance;
   public final List<Entity> trackedEntities;
   public final ResEP8QfBXPg healthTracker;
   public final BooleanSetting elements;
   public final List<dhlJOxrSTTNu2O> compactItemClusters;
   public final BooleanSetting tagElements;
   public final N0B9bafn4YVauqTLpO tagRenderer;
   public static final Comparator<ZbDVWZKTBlhZnyKqRW> COMPACT_ITEM_ROW_COMPARATOR = Comparator.comparing(ZbDVWZKTBlhZnyKqRW::Ah8NSfwV)
      .thenComparing(ZbDVWZKTBlhZnyKqRW::pomG5LZbPoCO);
   public final List<iTgykDcklljMvDNh> compactItemEntries;
   public final KeybindSetting itemMode;
   public static final Comparator<iTgykDcklljMvDNh> RENDER_DISTANCE_COMPARATOR = Comparator.comparingDouble(iTgykDcklljMvDNh::distanceSqr).reversed();
   public final FlguVsEmLJTJaDo playerTagResolver;
   private final BooleanSetting targets = this.register(
      new BooleanSetting(
         "Targets",
         "Entities rendered by ESP.",
         new String[]{"Players", "Items"},
         "Players",
         "Items"
      )
   );
   public final StringSetting range;
   public final ListSetting playerColor;
   public final Set<Entity> seenEntities;
   public final List<iTgykDcklljMvDNh> renderEntries;
   public final ListSetting friendColor;

   public EspModule() {
      super(
         "ESP",
         "Highlights players and items through walls.",
         Category.VISUAL
      );
      this.elements = this.register(
         new BooleanSetting(
            "Render",
            "ESP parts to draw.",
            new String[]{
               "Name",
               "2D Box",
               "3D Box",
               "Skeleton",
               "Potions",
               "Equipment"
            },
            "Name",
            "2D Box",
            "Potions",
            "Equipment"
         )
      );
      this.tagElements = this.register(
         new BooleanSetting(
            "Tag Elements",
            "Parts shown inside player name tags.",
            new String[]{
               "Head",
               "Friend Prefix",
               "Donation",
               "Prefix",
               "Suffix",
               "Health"
            },
            "Head",
            "Friend Prefix",
            "Donation",
            "Prefix",
            "Suffix",
            "Health"
         )
      );
      this.itemMode = this.register(
         new KeybindSetting(
            "Items Mode",
            "Ground item ESP label style.",
            "Normal",
            "Normal",
            "Compact"
         )
      );
      this.range = this.register(
         new StringSetting(
            "Range", "Maximum ESP render distance.", 128.0, 16.0, 256.0, 1.0
         )
      );
      this.playerColor = this.register(
         new ListSetting(
            "Player Color", "Player ESP color.", new Color(127, 242, 255, 210)
         )
      );
      this.friendColor = this.register(
         new ListSetting(
            "Friend Color",
            "Friend ESP color.",
            new Color(70, 255, 120, 220)
         )
      );
      this.trackedEntities = new ArrayList<>();
      this.seenEntities = Collections.newSetFromMap(new IdentityHashMap<>());
      this.renderEntries = new ArrayList<>();
      this.compactItemEntries = new ArrayList<>();
      this.compactItemClusters = new ArrayList<>();
      this.healthTracker = new ResEP8QfBXPg();
      this.playerTagResolver = new FlguVsEmLJTJaDo();
      this.tagRenderer = new N0B9bafn4YVauqTLpO(this.playerTagResolver, this.healthTracker);
      instance = this;
   }

   public boolean Klufog7Os6(Entity var1, PlayerEntity var2) {
      double var3 = var1.getX() - var2.getX();
      double var5 = var1.getZ() - var2.getZ();
      double var7 = 0.95;
      if (var3 * var3 + var5 * var5 > var7 * var7) {
         return false;
      }

      double var9 = var1.getY() - var2.getY();
      return var9 >= 1.25 && var9 <= 3.35;
   }

   public List<iTgykDcklljMvDNh> ASwxyKh(TbqiMNfauA var1) {
      this.renderEntries.clear();

      for (Entity var3 : this.trackedEntities) {
         if (this.R3ZiKM(var3)) {
            rS0YRGISU1peLIMR var4 = cbVtGwBSrmoK0pSjvo.projectEntityBox(var3, var1);
            if (var4 != null && cbVtGwBSrmoK0pSjvo.isOnScreen(var4, var1)) {
               MSZlWfR5yBABhhWr var5 = cbVtGwBSrmoK0pSjvo.resolveTopAnchor(var3, var1, var4);
               Vec3d var6 = var3.getLerpedPos(var1.tickDelta());
               this.renderEntries.add(new iTgykDcklljMvDNh(var3, var4, var5, var1.cameraPos().squaredDistanceTo(var6), this.xMqroKPox(var3)));
            }
         }
      }

      return this.renderEntries;
   }

   public boolean UsjcR7zEfIUl(Entity var1, PlayerEntity var2, String var3) {
      return this.nyIGbPaKqkx(var3, var2) ? this.XgrFjzhWz9(var1, var2) : this.q80bjW5RVin(var3) && this.Klufog7Os6(var1, var2);
   }

   public boolean Qx6kXpCI(Entity var1) {
      return this.m1NTLIT() && this.iNctoSEKTau(var1) ? this.a3oqBOCA(var1) : false;
   }

   public boolean m1NTLIT() {
      return this.elements.isSelected("Name")
         && this.targets.isSelected("Players")
         && mc.player != null
         && mc.world != null;
   }

   public void EsLTvb2tZ9JG(List<iTgykDcklljMvDNh> var1, DrawContext var2, TbqiMNfauA var3) {
      this.compactItemClusters.clear();

      for (iTgykDcklljMvDNh var5 : var1) {
         if (var5.entity() instanceof ItemEntity var6) {
            Vec3d var15 = var6.getLerpedPos(var3.tickDelta());
            if (cbVtGwBSrmoK0pSjvo.isFinite(var15)) {
               dhlJOxrSTTNu2O var8 = null;

               for (dhlJOxrSTTNu2O var10 : this.compactItemClusters) {
                  if (var10.Dy5LVHQ8lAhz(var15)) {
                     var8 = var10;
                     break;
                  }
               }

               if (var8 == null) {
                  var8 = new dhlJOxrSTTNu2O(var15);
                  this.compactItemClusters.add(var8);
               }

               var8.OpAulvNROdy(var6, var15, this.ddXlSgVVfQEq(var5.distanceSqr()));
            }
         }
      }

      for (dhlJOxrSTTNu2O var13 : this.compactItemClusters) {
         Vec3d var14 = var13.vOB2j6B();
         j3vDeeXg4AL8wrx var16 = cbVtGwBSrmoK0pSjvo.projectWorldToScreenSpace(var14, var3);
         if (var16 != null && !(var16.z < 0.0) && !(var16.z > 1.0)) {
            double var17 = var3.screenWidth() * 0.35;
            double var18 = var3.screenHeight() * 0.35;
            if (!(var16.x < -var17) && !(var16.x > var3.screenWidth() + var17) && !(var16.y < -var18) && !(var16.y > var3.screenHeight() + var18)) {
               r1vVNRKR1UzXHJHu.drawCompactItemTag(var13.TZHXgC4hwThj(), var16.x, var16.y, var13.apDCviAo(), var2);
            }
         }
      }
   }

   public String sj4fCr(Entity var1) {
      Text var2 = null;
      if (var1 instanceof TextDisplayEntity var3) {
         var2 = var3.getCustomName();
      }

      if (var2 == null) {
         var2 = var1.getCustomName();
      }

      return this.LLwe6qywpqI(var2 == null ? "" : var2.getString());
   }

   public static boolean shouldHideVanillaName(Entity var0) {
      return instance != null && instance.isEnabled() && instance.YNC1ZAkDg(var0);
   }

   public void mgqCfssiJ7N(Set<Entity> var1, Entity var2) {
      if (this.R3ZiKM(var2) && var1.add(var2)) {
         this.trackedEntities.add(var2);
      }
   }

   public boolean a3oqBOCA(Entity var1) {
      if (var1 != null && cbVtGwBSrmoK0pSjvo.isFinite(var1.getEntityPos())) {
         String var2 = this.sj4fCr(var1);
         if (var2.isBlank()) {
            return false;
         }

         for (PlayerEntity var4 : mc.world.getPlayers()) {
            if (this.QXgvGUj(var4) && this.UsjcR7zEfIUl(var1, var4, var2)) {
               return true;
            }
         }

         return false;
      } else {
         return false;
      }
   }

   public boolean iNctoSEKTau(Entity var1) {
      if (var1 == null || var1 instanceof PlayerEntity) {
         return false;
      } else if (var1 instanceof TextDisplayEntity) {
         return true;
      } else {
         return var1 instanceof ArmorStandEntity var2 ? var2.hasCustomName() || var2.shouldRenderName() || var2.isMarker() : var1.hasCustomName() && var1.shouldRenderName();
      }
   }

   public boolean nyIGbPaKqkx(String var1, PlayerEntity var2) {
      String var3 = this.TJZUY3UCptZ(var1);
      String var4 = this.TJZUY3UCptZ(var2.getNameForScoreboard());
      String var5 = this.TJZUY3UCptZ(var2.getName().getString());
      return !var4.isBlank() && var3.contains(var4) || !var5.isBlank() && var3.contains(var5);
   }

   public static boolean shouldSuppressServerTagEntity(Entity var0) {
      return instance != null && instance.isEnabled() && instance.Qx6kXpCI(var0);
   }

   public static void captureServerHealth(Entity var0, Text var1) {
      if (instance != null && instance.isEnabled()) {
         instance.healthTracker.capture(var0, var1);
      }
   }

   public static String qNHJLybQFFw(String var0) {
      if (var0 != null && !var0.isBlank()) {
         StringBuilder var1 = new StringBuilder(var0.length());
         boolean var2 = false;

         for (int var3 = 0; var3 < var0.length(); var3++) {
            char var4 = var0.charAt(var3);
            if (var2) {
               var2 = false;
            } else if (var4 == 167) {
               var2 = true;
            } else if (!Character.isISOControl(var4)) {
               var1.append(var4);
            }
         }

         return var1.toString().trim();
      } else {
         return "";
      }
   }

   public boolean R3ZiKM(Entity var1) {
      if (var1 != null && !var1.isRemoved() && mc.player != null && mc.world != null) {
         if (var1 == mc.player && mc.options.getPerspective() == Perspective.FIRST_PERSON) {
            return false;
         } else if (this.range.getFloat() > 0.0F && var1 != mc.player && mc.player.squaredDistanceTo(var1) > this.range.getFloat() * this.range.getFloat()) {
            return false;
         } else if (!cbVtGwBSrmoK0pSjvo.isFinite(var1.getEntityPos())) {
            return false;
         } else if (var1 instanceof PlayerEntity var3) {
            return this.targets.isSelected("Players") && !var3.isSpectator() && !AntiBotModule.shouldIgnore(var3);
         } else {
            return !(var1 instanceof ItemEntity var2)
               ? false
               : this.targets.isSelected("Items") && !var2.getStack().isEmpty();
         }
      } else {
         return false;
      }
   }

   @F2Bz9ynN4nZas
   public void qLmnjc(eCxp6c9nLhwvCfxAZ var1) {
      if (mc.player != null && mc.world != null) {
         boolean var2 = this.elements.isSelected("3D Box");
         boolean var3 = this.elements.isSelected("Skeleton");
         if (var2 || var3) {
            for (Entity var5 : this.trackedEntities) {
               if (this.R3ZiKM(var5)) {
                  int var6 = this.xMqroKPox(var5);
                  if (var2) {
                     Box var7 = cbVtGwBSrmoK0pSjvo.interpolatedBox(var5, var1.getPartialTicks()).expand(0.02);
                     r1vVNRKR1UzXHJHu.draw3DCornerBox(var7, var6, r1vVNRKR1UzXHJHu.resolve3DLineWidth(mc, var7));
                  }

                  if (var3 && var5 instanceof LivingEntity var8) {
                     r1vVNRKR1UzXHJHu.drawSkeleton(var8, var1.getPartialTicks(), var6, 1.8F);
                  }
               }
            }
         }
      }
   }

   @Override
   public void onTick(MinecraftClient var1) {
      this.healthTracker.prune();
      this.uGDHdAu6qP(var1);
   }

   public static Float resolveHudHealth(LivingEntity var0) {
      return resolveHudHealth(var0, true);
   }

   public boolean q80bjW5RVin(String var1) {
      String var2 = this.LLwe6qywpqI(var1).toLowerCase(Locale.ROOT);
      if (var2.isBlank()) {
         return false;
      }

      boolean var3 = var2.contains("hp") || var2.contains("хп") || var2.indexOf(10084) >= 0 || var2.indexOf(9829) >= 0;
      int var4 = 0;
      int var5 = 0;

      for (int var6 = 0; var6 < var2.length(); var6++) {
         char var7 = var2.charAt(var6);
         if (Character.isDigit(var7)) {
            var4++;
         } else if (!Character.isWhitespace(var7)
            && var7 != '.'
            && var7 != ','
            && var7 != '/'
            && var7 != 10084
            && var7 != 9829
            && var7 != '['
            && var7 != ']'
            && var7 != '('
            && var7 != ')'
            && var7 != 'h'
            && var7 != 'p'
            && var7 != 1093
            && var7 != 1087) {
            var5++;
         }
      }

      return var4 > 0 && var5 == 0 && (var3 || var2.trim().length() <= 4);
   }

   public void uGDHdAu6qP(MinecraftClient var1) {
      this.trackedEntities.clear();
      if (var1 != null && var1.world != null && var1.player != null) {
         this.seenEntities.clear();
         if (this.targets.isSelected("Players")) {
            for (PlayerEntity var3 : var1.world.getPlayers()) {
               this.mgqCfssiJ7N(this.seenEntities, var3);
            }
         }

         if (this.targets.isSelected("Items")) {
            for (Entity var5 : var1.world.getEntities()) {
               if (!(var5 instanceof PlayerEntity)) {
                  this.mgqCfssiJ7N(this.seenEntities, var5);
               }
            }
         }
      }
   }

   public String LLwe6qywpqI(String var1) {
      if (var1 != null && !var1.isBlank()) {
         StringBuilder var2 = new StringBuilder(var1.length());
         boolean var3 = false;

         for (int var4 = 0; var4 < var1.length(); var4++) {
            char var5 = var1.charAt(var4);
            if (var3) {
               var3 = false;
            } else if (var5 == 167) {
               var3 = true;
            } else if (!Character.isISOControl(var5)) {
               var2.append(var5);
            }
         }

         return var2.toString().trim();
      } else {
         return "";
      }
   }

   @F2Bz9ynN4nZas
   public void xQ66heNh(Render3DEvent var1) {
      if (mc.player != null && mc.world != null && mc.getWindow() != null) {
         TbqiMNfauA var2 = cbVtGwBSrmoK0pSjvo.createProjectionContext(mc, var1.getPartialTicks());
         if (var2 != null) {
            boolean var3 = this.elements.isSelected("2D Box");
            boolean var4 = this.elements.isSelected("Name");
            boolean var5 = this.tagElements.isSelected("Health");
            boolean var6 = this.elements.isSelected("Potions");
            boolean var7 = this.elements.isSelected("Equipment");
            if (var3 || var4 || var6 || var7) {
               List var8 = this.ASwxyKh(var2);
               if (!var8.isEmpty()) {
                  if (var8.size() > 1) {
                     var8.sort(RENDER_DISTANCE_COMPARATOR);
                  }

                  DrawContext var9 = var1.getGraphics();
                  if (var7 || var4) {
                     hZGBvzNjAA4.beginFrame(var9);
                  }

                  boolean var10 = this.itemMode.is("Compact");
                  this.compactItemEntries.clear();

                  for (iTgykDcklljMvDNh var12 : (java.util.List<iTgykDcklljMvDNh>)(java.util.List<?>)var8) {
                     Entity var13 = var12.entity();
                     rS0YRGISU1peLIMR var14 = var12.screenBox();
                     float var15 = this.ddXlSgVVfQEq(var12.distanceSqr());
                     if (var3) {
                        r1vVNRKR1UzXHJHu.draw2DBox(var14, var12.color(), var15);
                     }

                     if (var7 && var13 instanceof PlayerEntity var16) {
                        this.tagRenderer.drawEquipment(var16, var14, var12.topAnchor(), var15);
                     }

                     if (var6 && var13 instanceof LivingEntity var17) {
                        this.tagRenderer.drawPotions(var17, var14, var15);
                     }

                     if (var10 && var4 && var13 instanceof ItemEntity) {
                        this.compactItemEntries.add(var12);
                     } else if (var4) {
                        this.tagRenderer.drawTag(var13, var14, var12.topAnchor(), var5, var15, this.tagElements, mc, var9);
                     }
                  }

                  if (!this.compactItemEntries.isEmpty()) {
                     this.EsLTvb2tZ9JG(this.compactItemEntries, var9, var2);
                  }

                  if (var7 || var4) {
                     hZGBvzNjAA4.flush();
                  }
               }
            }
         }
      }
   }

   public String TJZUY3UCptZ(String var1) {
      String var2 = this.LLwe6qywpqI(var1).toLowerCase(Locale.ROOT);
      if (var2.isBlank()) {
         return "";
      }

      StringBuilder var3 = new StringBuilder(var2.length());

      for (int var4 = 0; var4 < var2.length(); var4++) {
         char var5 = var2.charAt(var4);
         if (Character.isLetterOrDigit(var5) || var5 == '_') {
            var3.append(var5);
         }
      }

      return var3.toString();
   }

   public static Float resolveHudHealth(LivingEntity var0, boolean var1) {
      return instance != null && instance.isEnabled() && var0 != null ? instance.healthTracker.resolveDisplayHealth(var0, var1) : null;
   }

   public float ddXlSgVVfQEq(double var1) {
      double var3 = Math.sqrt(Math.max(0.0, var1));
      return (float)MathHelper.clamp(1.0 - (var3 - 96.0) / 80.0, 0.48, 1.0);
   }

   public boolean XgrFjzhWz9(Entity var1, PlayerEntity var2) {
      double var3 = var1.getX() - var2.getX();
      double var5 = var1.getZ() - var2.getZ();
      double var7 = 1.1;
      if (var3 * var3 + var5 * var5 > var7 * var7) {
         return false;
      }

      double var9 = var1.getY() - var2.getY();
      return var9 >= 1.2 && var9 <= 4.4;
   }

   public int xMqroKPox(Entity var1) {
      if (var1 instanceof PlayerEntity var2) {
         return XLOymh3OITXWHWZBBe.isFriend(var2) ? this.friendColor.getValue().getRGB() : this.playerColor.getValue().getRGB();
      } else {
         return oaWHJ5Iwyvk46b.ITEM;
      }
   }

   @Override
   public void onDisable() {
      this.trackedEntities.clear();
      this.healthTracker.clear();
      this.seenEntities.clear();
      this.renderEntries.clear();
      this.compactItemEntries.clear();
      this.compactItemClusters.clear();
   }

   public boolean YNC1ZAkDg(Entity var1) {
      if (!this.m1NTLIT()) {
         return false;
      } else {
         return var1 instanceof PlayerEntity var2 ? this.QXgvGUj(var2) : this.iNctoSEKTau(var1) && this.a3oqBOCA(var1);
      }
   }

   public boolean QXgvGUj(PlayerEntity var1) {
      if (var1 != null && !var1.isRemoved() && !var1.isSpectator() && !AntiBotModule.shouldIgnore(var1)) {
         if (var1 == mc.player && mc.options.getPerspective() == Perspective.FIRST_PERSON) {
            return false;
         } else {
            return this.range.getFloat() > 0.0F && var1 != mc.player && mc.player.squaredDistanceTo(var1) > this.range.getFloat() * this.range.getFloat()
               ? false
               : cbVtGwBSrmoK0pSjvo.isFinite(var1.getEntityPos());
         }
      } else {
         return false;
      }
   }
}
