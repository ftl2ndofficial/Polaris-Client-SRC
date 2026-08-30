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


@SRt3sbY
@dtp3NYrM8Z
public final class WiOGBcsT4VFTbov {
   public static String safeWorldEffectsReason = "unresolved";
   public static Boolean disableFragEffectScanShader;
   public static Boolean safeWorldEffects;
   public static final String SAFE_WORLD_EFFECTS_ENV = "cataclysm_SAFE_WORLD_EFFECTS";
   public static final String SAFE_WORLD_EFFECTS_PROPERTY = "cataclysm.safeWorldEffects";
   public static String disableFragEffectScanShaderReason = "unresolved";
   public static final String DISABLE_FRAG_EFFECT_SCAN_PROPERTY = "cataclysm.disableFragEffectScanShader";
   public static final String DISABLE_FRAG_EFFECT_SCAN_ENV = "cataclysm_DISABLE_FRAG_EFFECT_SCAN_SHADER";

   public WiOGBcsT4VFTbov() {
   }

   public static void primeFromCurrentContext() {
      useSafeWorldEffects();
      shouldDisableFragEffectScanShader();
   }

   public static boolean useSafeWorldEffects() {
      Boolean var0 = wrFdfezlRtG(System.getProperty("cataclysm.safeWorldEffects"));
      if (var0 == null) {
         var0 = wrFdfezlRtG(System.getenv("cataclysm_SAFE_WORLD_EFFECTS"));
      }

      if (var0 != null) {
         safeWorldEffects = var0;
         safeWorldEffectsReason = "manual override";
         return var0;
      }

      if (safeWorldEffects == null) {
         safeWorldEffects = false;
         safeWorldEffectsReason = "default-path";
      }

      return safeWorldEffects;
   }

   public static String getSafeWorldEffectsReason() {
      return safeWorldEffectsReason;
   }

   public static Boolean wrFdfezlRtG(String var0) {
      if (var0 == null) {
         return null;
      } else {
         String var1 = var0.trim().toLowerCase();
         if (var1.equals("1") || var1.equals("true") || var1.equals("yes") || var1.equals("on")) {
            return true;
         } else {
            return !var1.equals("0") && !var1.equals("false") && !var1.equals("no") && !var1.equals("off") ? null : false;
         }
      }
   }

   public static boolean shouldDisableFragEffectScanShader() {
      Boolean var0 = wrFdfezlRtG(System.getProperty("cataclysm.disableFragEffectScanShader"));
      if (var0 == null) {
         var0 = wrFdfezlRtG(System.getenv("cataclysm_DISABLE_FRAG_EFFECT_SCAN_SHADER"));
      }

      if (var0 != null) {
         disableFragEffectScanShader = var0;
         disableFragEffectScanShaderReason = "manual override";
         return var0;
      }

      if (disableFragEffectScanShader == null) {
         disableFragEffectScanShader = false;
         disableFragEffectScanShaderReason = "depth-copy shader path enabled";
      }

      return disableFragEffectScanShader;
   }

   public static String getDisableFragEffectScanShaderReason() {
      return disableFragEffectScanShaderReason;
   }
}
