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


import net.minecraft.util.Identifier;

@esYAbDw
@Ml5nP
@nGBvL
@dtp3NYrM8Z
public enum UQRVzWVCNjYDE {
   GALAXY("Galaxy", "sirius_galaxy", false),
   HOMIE("Homie", "sirius_homie", false),
   HOLYFUCK("HolyFuck", "sirius_holyfuck", true),
   FLOW("Flow", "sirius_flow", false),
   SMOKE("Smoke", "sirius_smoke", false),
   GANG("Gang", "sirius_gang", true),
   SHELDON("Sheldon", "sirius_sheldon", false),
   GUI_SHADER("GuiShader", "sirius_guishader", false),
   SMOKY("Smoky", "sirius_smoky", false),
   PURPLE("Purple", "sirius_purple", false),
   HIDEF("HiDef", "sirius_hidef", false),
   AQUA("Aqua", "sirius_aqua", false),
   TECHNO("Techno", "sirius_techno", false),
   GOLDEN("Golden", "sirius_golden", false),
   YIPPIE_OWNS("YippieOwns", "sirius_yippieowns", false),
   GAMER("Gamer", "sirius_gamer", false);

   public final boolean patterned;
   public final Identifier fragmentShader;
   public final String displayName;
   public final Identifier pipelineId;
   private static final UQRVzWVCNjYDE[] VALUES = values();

   UQRVzWVCNjYDE(String var3, String var4, boolean var5) {
      this.displayName = var3;
      this.fragmentShader = Identifier.of("cataclysm", "effects/shaderhand/" + var4);
      this.pipelineId = Identifier.of("cataclysm", "pipeline/effects/shaderhand/" + var4);
      this.patterned = var5;
   }

   public static UQRVzWVCNjYDE byDisplayName(String var0) {
      for (UQRVzWVCNjYDE var4 : VALUES) {
         if (var4.displayName.equalsIgnoreCase(var0)) {
            return var4;
         }
      }

      return AQUA;
   }

   public static int count() {
      return VALUES.length;
   }

   public boolean isPatterned() {
      return this.patterned;
   }

   public static UQRVzWVCNjYDE byIndex(int var0) {
      return var0 >= 0 && var0 < VALUES.length ? VALUES[var0] : AQUA;
   }

   public static String[] displayNames() {
      String[] var0 = new String[VALUES.length];

      for (int var1 = 0; var1 < VALUES.length; var1++) {
         var0[var1] = VALUES[var1].displayName;
      }

      return var0;
   }

   public Identifier fragmentShader() {
      return this.fragmentShader;
   }

   public String displayName() {
      return this.displayName;
   }

   public Identifier pipelineId() {
      return this.pipelineId;
   }
}
