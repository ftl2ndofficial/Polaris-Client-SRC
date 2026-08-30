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


import com.google.gson.JsonObject;
import com.zigythebird.playeranimcore.animation.Animation;
import com.zigythebird.playeranimcore.animation.ExtraAnimationData;
import com.zigythebird.playeranimcore.animation.Animation.LoopType;
import com.zigythebird.playeranimcore.animation.keyframe.BoneAnimation;
import com.zigythebird.playeranimcore.animation.keyframe.Keyframe;
import com.zigythebird.playeranimcore.animation.keyframe.KeyframeStack;
import com.zigythebird.playeranimcore.easing.EasingType;
import com.zigythebird.playeranimcore.loading.UniversalAnimLoader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Map.Entry;
import team.unnamed.mocha.parser.ast.FloatExpression;

@dtp3NYrM8Z
@SRt3sbY
@Ml5nP
public class CrunI6opddFY9GME8 {
   public static KeyframeStack zFFhaoA(Map<Integer, List<B5KBR2Ey6Kq06wz>> var0, float var1) {
      List var2 = k9PADCVpmHno((List<B5KBR2Ey6Kq06wz>)var0.get(0), var1);
      List var3 = k9PADCVpmHno((List<B5KBR2Ey6Kq06wz>)var0.get(1), var1);
      List var4 = k9PADCVpmHno((List<B5KBR2Ey6Kq06wz>)var0.get(2), var1);
      return new KeyframeStack(var2, var3, var4);
   }

   public static Animation parse(JsonObject var0) {
      if (var0 != null && var0.has("bobj")) {
         String var1 = var0.get("bobj").getAsString();
         boolean var2 = var0.has("looping") && var0.get("looping").getAsBoolean();
         float var3 = var0.has("duration") ? var0.get("duration").getAsFloat() : 30.0F;
         HashMap<String, vgdxp8HKKnjHuD> var4 = new HashMap<>();
         String var5 = null;
         String var6 = null;
         int var7 = 0;
         String[] var8 = var1.split("\r?\n");

         for (String var12 : var8) {
            String var13 = var12.trim();
            if (!var13.isEmpty() && !var13.startsWith("#") && !var13.startsWith("an ")) {
               if (var13.startsWith("ao ")) {
                  var5 = var13.substring(3).trim().toLowerCase(Locale.ROOT);
                  var6 = null;
               } else if (var13.startsWith("ag ")) {
                  String[] var14 = var13.split("\\s+");
                  if (var14.length >= 3) {
                     var6 = var14[1].toLowerCase(Locale.ROOT);

                     try {
                        var7 = Integer.parseInt(var14[2]);
                     } catch (NumberFormatException var20) {
                        var7 = 0;
                     }
                  }
               } else if (var13.startsWith("kf ") && var5 != null && var6 != null) {
                  String[] var34 = var13.split("\\s+");
                  if (var34.length >= 3) {
                     try {
                        float var15 = Float.parseFloat(var34[1]);
                        float var16 = Float.parseFloat(var34[2]);
                        EasingType var17 = EasingType.LINEAR;
                        if (var34.length >= 4) {
                           var17 = uEWxomfUUMN2(var34[3]);
                        }

                        vgdxp8HKKnjHuD var18 = (vgdxp8HKKnjHuD) var4.computeIfAbsent(var5, var0x -> new vgdxp8HKKnjHuD());
                        if (var6.equals("location")) {
                           var18.getPosChannel(var7).add(new B5KBR2Ey6Kq06wz(var15, var16, var17));
                        } else if (var6.equals("rotation")) {
                           var18.getRotChannel(var7).add(new B5KBR2Ey6Kq06wz(var15, var16, var17));
                        }
                     } catch (NumberFormatException var19) {
                     }
                  }
               }
            }
         }

         HashMap<String, vgdxp8HKKnjHuD> var21 = new HashMap<>();

         for (Map.Entry var24 : var4.entrySet()) {
            String var27 = GYVgxGZrW((String)var24.getKey());
            if (var27 != null && (!var21.containsKey(var27) || var27.equals(var24.getKey()))) {
               var21.put(var27, (vgdxp8HKKnjHuD)var24.getValue());
            }
         }

         HashMap var23 = new HashMap();
         float var25 = var3;

         for (Object var31Obj : var21.values()) { vgdxp8HKKnjHuD var31 = (vgdxp8HKKnjHuD) var31Obj;
            var25 = Math.max(var25, ONSrstpW(var31.posChannels));
            var25 = Math.max(var25, ONSrstpW(var31.rotChannels));
         }

         for (Map.Entry var32 : var21.entrySet()) {
            String var35 = (String)var32.getKey();
            vgdxp8HKKnjHuD var36 = (vgdxp8HKKnjHuD)var32.getValue();
            KeyframeStack var37 = "body".equals(var35) ? new KeyframeStack() : zFFhaoA(var36.posChannels, var25);
            KeyframeStack var38 = zFFhaoA(var36.rotChannels, var25);
            BoneAnimation var39 = new BoneAnimation(var38, var37, new KeyframeStack(), Collections.emptyList());
            var23.put(var35, var39);
         }

         LoopType var30 = var2 ? LoopType.LOOP : LoopType.PLAY_ONCE;
         ExtraAnimationData var33 = new ExtraAnimationData(Collections.emptyMap());
         return new Animation(var33, var25, var30, var23, UniversalAnimLoader.NO_KEYFRAMES, Collections.emptyMap(), Collections.emptyMap());
      } else {
         return null;
      }
   }

   public static String GYVgxGZrW(String var0) {
      String var1 = var0.toLowerCase(Locale.ROOT);

      return switch (var1) {
         case "head" -> "head";
         case "body", "torso", "anchor", "root" -> "body";
         case "left_arm" -> "leftArm";
         case "right_arm" -> "rightArm";
         case "left_leg" -> "leftLeg";
         case "right_leg" -> "rightLeg";
         case "low_body", "low_left_arm", "low_right_arm", "low_left_leg", "low_right_leg", "low_leg_left", "low_leg_right" -> null;
         default -> !var1.startsWith("low_")
               && !var1.startsWith("misc_")
               && !var1.endsWith(".end")
               && !var1.endsWith(".item")
            ? UniversalAnimLoader.restorePlayerBoneName(var0)
            : null;
      };
   }

   public static EasingType uEWxomfUUMN2(String var0) {
      String var1 = var0.toUpperCase(Locale.ROOT);

      if (var1.equals("BEZIER") || var1.equals("BEZIER_IN_OUT")) {
         return EasingType.LINEAR;
      } else if (var1.equals("CATMULLROM") || var1.equals("CATMULL_ROM")) {
         return EasingType.CATMULLROM;
      } else if (var1.equals("CONSTANT") || var1.equals("STEP")) {
         return EasingType.STEP;
      } else if (var1.equals("EASE_IN")) {
         return EasingType.EASE_IN_QUAD;
      } else if (var1.equals("EASE_OUT")) {
         return EasingType.EASE_OUT_QUAD;
      } else if (var1.equals("EASE_IN_OUT")) {
         return EasingType.EASE_IN_OUT_CUBIC;
      } else if (var1.equals("LINEAR")) {
         return EasingType.LINEAR;
      } else {
         EasingType var4 = EasingType.fromString(var0);
         return var4 == EasingType.BEZIER ? EasingType.LINEAR : var4;
      }
   }

   public static List<Keyframe> k9PADCVpmHno(List<B5KBR2Ey6Kq06wz> var0, float var1) {
      if (var0 != null && !var0.isEmpty()) {
         ArrayList<B5KBR2Ey6Kq06wz> var2 = new ArrayList<>(var0);
         var2.sort(Comparator.comparingDouble(var0x -> (double)((B5KBR2Ey6Kq06wz)var0x).tick));
         ArrayList var3 = new ArrayList();
         B5KBR2Ey6Kq06wz var4 = (B5KBR2Ey6Kq06wz)var2.get(0);
         if (var4.tick > 0.0F) {
            var2.add(0, new B5KBR2Ey6Kq06wz(0.0F, var4.value, EasingType.LINEAR));
         }

         float var5 = 0.0F;

         for (int var6 = 0; var6 < var2.size() - 1; var6++) {
            B5KBR2Ey6Kq06wz var7 = (B5KBR2Ey6Kq06wz)var2.get(var6);
            B5KBR2Ey6Kq06wz var8 = (B5KBR2Ey6Kq06wz)var2.get(var6 + 1);
            float var9 = var8.tick - var7.tick;
            if (!(var9 <= 0.0F)) {
               List var10 = Collections.singletonList(FloatExpression.of(var7.value));
               List var11 = Collections.singletonList(FloatExpression.of(var8.value));
               var3.add(new Keyframe(var9, var10, var11, var8.easing != null ? var8.easing : EasingType.LINEAR));
               var5 += var9;
            }
         }

         float var12 = var1 - var5;
         if (!var3.isEmpty() && var12 > 0.001F) {
            float var13 = ((B5KBR2Ey6Kq06wz)var2.get(var2.size() - 1)).value;
            List var15 = Collections.singletonList(FloatExpression.of(var13));
            var3.add(new Keyframe(var12, var15, var15, EasingType.LINEAR));
         }

         if (var3.isEmpty() && !var2.isEmpty()) {
            float var14 = ((B5KBR2Ey6Kq06wz)var2.get(0)).value;
            List var16 = Collections.singletonList(FloatExpression.of(var14));
            var3.add(new Keyframe(Math.max(1.0F, var1), var16, var16, EasingType.LINEAR));
         }

         return var3;
      } else {
         return Collections.emptyList();
      }
   }

   public static float ONSrstpW(Map<Integer, List<B5KBR2Ey6Kq06wz>> var0) {
      float var1 = 0.0F;

      for (List var3 : var0.values()) {
         for (Object var5Obj : var3) { B5KBR2Ey6Kq06wz var5 = (B5KBR2Ey6Kq06wz) var5Obj;
            if (var5.tick > var1) {
               var1 = var5.tick;
            }
         }
      }

      return var1;
   }
}
