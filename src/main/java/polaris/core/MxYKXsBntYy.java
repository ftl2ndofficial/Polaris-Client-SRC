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


import java.util.function.Supplier;

@VaQXV
public enum MxYKXsBntYy {
   HEART("Heart", 0.7F, 0.7F, 0.45F, 6.0F, 6.0F, 6.0F, MxYKXsBntYy::je7Jz1dTG),
   TETRAHEDRON("Tetrahedron", 0.72F, 0.65F, 0.55F, 7.0F, 7.0F, 7.0F, vzc12Cma41Hd3B::proceduralTetrahedron),
   CRESCENT("Crescent", 0.72F, 0.7F, 0.45F, 6.0F, 6.0F, 6.0F, vzc12Cma41Hd3B::proceduralCrescent),
   PYRAMIDS("Pyramids", 0.75F, 0.65F, 0.55F, 7.0F, 7.0F, 7.0F, vzc12Cma41Hd3B::unitPyramid),
   TOTEM(
      "Totem",
      0.78F,
      0.75F,
      0.35F,
      5.0F,
      8.0F,
      5.0F,
      () -> vzc12Cma41Hd3B.loadClasspath("/assets/cataclysm/models/particles/totem_undying.obj", false, -0.75F)
   ),
   HELIX("Helix", 0.8F, 0.7F, 0.45F, 3.0F, 8.0F, 3.0F, vzc12Cma41Hd3B::proceduralHelix),
   ICOSAHEDRON("Icosahedron", 0.72F, 0.7F, 0.45F, 6.0F, 6.0F, 6.0F, vzc12Cma41Hd3B::proceduralIcosahedron),
   CUBES("Cubes", 0.6F, 0.6F, 0.6F, 6.0F, 6.0F, 6.0F, vzc12Cma41Hd3B::unitCube),
   GEM("Gem", 0.75F, 0.7F, 0.45F, 4.0F, 9.0F, 4.0F, vzc12Cma41Hd3B::proceduralGem),
   TORUS("Torus", 0.8F, 0.7F, 0.45F, 6.0F, 6.0F, 6.0F, () -> vzc12Cma41Hd3B.proceduralTorus(16, 6)),
   OCTAHEDRON("Octahedron", 0.7F, 0.7F, 0.45F, 6.0F, 6.0F, 6.0F, vzc12Cma41Hd3B::proceduralOctahedron),
   STARS(
      "Stars",
      0.9F,
      0.7F,
      0.45F,
      6.0F,
      6.0F,
      6.0F,
      () -> vzc12Cma41Hd3B.loadClasspath("/assets/cataclysm/models/particles/fire_nether_star.obj", true, 0.0F)
   ),
   ROCK(
      "Rock",
      0.85F,
      0.7F,
      0.45F,
      6.0F,
      6.0F,
      6.0F,
      () -> vzc12Cma41Hd3B.loadClasspath("/assets/cataclysm/models/particles/meteor.obj", true, 0.0F)
   ),
   GYRO("Gyro", 0.8F, 0.7F, 0.45F, 8.0F, 8.0F, 8.0F, vzc12Cma41Hd3B::proceduralGyro);

   public final float base;
   public final float growAge;
   public final float growBase;
   public final float ry;
   public final String displayName;
   public final float rz;
   public static final MxYKXsBntYy[] VALUES = values();
   public final float rx;
   public final Supplier<vzc12Cma41Hd3B> loader;

   MxYKXsBntYy(String var3, float var4, float var5, float var6, float var7, float var8, float var9, Supplier<vzc12Cma41Hd3B> var10) {
      this.displayName = var3;
      this.base = var4;
      this.growBase = var5;
      this.growAge = var6;
      this.rx = var7;
      this.ry = var8;
      this.rz = var9;
      this.loader = var10;
   }

   public static String[] displayNames() {
      String[] var0 = new String[VALUES.length];

      for (int var1 = 0; var1 < VALUES.length; var1++) {
         var0[var1] = VALUES[var1].displayName;
      }

      return var0;
   }

   public static vzc12Cma41Hd3B je7Jz1dTG() {
      vzc12Cma41Hd3B var0 = vzc12Cma41Hd3B.loadClasspath("/assets/cataclysm/models/particles/heart.gltf", true, 0.0F);
      return var0 != null && !var0.isEmpty() ? var0 : vzc12Cma41Hd3B.proceduralHeart();
   }
}
