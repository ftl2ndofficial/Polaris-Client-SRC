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


import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

@SRt3sbY
@Ml5nP
public final class NamJstLiYnLQYJMf0 {
   public int intValue3;
   public float floatValue4;
   public float floatValue5;
   public float floatValue2;
   public float floatValue3;
   public xebPE1LVSYyweaucH aiRotationNeuralNetwork;
   public float floatValue;
   public float[][] floats;
   public int intValue2;
   public int intValue;
   public static final Gson GSON = new GsonBuilder().create();
   public float[][] floats2;

   public NamJstLiYnLQYJMf0(int var1, int var2, int var3, xebPE1LVSYyweaucH var4, float[][] var5, float[][] var6) {
      this.intValue = var1;
      this.intValue2 = var2;
      this.intValue3 = var3;
      this.aiRotationNeuralNetwork = var4;
      this.floats = var5;
      this.floats2 = var6;
   }

   public NamJstLiYnLQYJMf0() {
   }

   public float measure(int var1, int var2) {
      return JcgUjU6u(this.floats, var1, var2);
   }

   public int compute(int var1) {
      return this.floats != null && var1 >= 0 && var1 < this.floats.length && this.floats[var1] != null ? this.floats[var1].length : 0;
   }

   public boolean check2(Path var1) {
      try {
         Files.createDirectories(var1.getParent());

         try (BufferedWriter var2 = Files.newBufferedWriter(var1, StandardCharsets.UTF_8)) {
            GSON.toJson(this, var2);
         }

         return true;
      } catch (Throwable var7) {
         return false;
      }
   }

   public boolean check(int var1, int var2) {
      return this.aiRotationNeuralNetwork != null
         && this.aiRotationNeuralNetwork.check2(var1, var2)
         && this.intValue == var1
         && this.intValue2 == var2
         && this.floats != null
         && this.floats2 != null;
   }

   public float measure2(int var1, int var2) {
      return JcgUjU6u(this.floats2, var1, var2);
   }

   public static NamJstLiYnLQYJMf0 resolve(Path var0) {
      try {
         if (!Files.isRegularFile(var0)) {
            return null;
         }

         try (BufferedReader var2 = Files.newBufferedReader(var0, StandardCharsets.UTF_8)) {
            return (NamJstLiYnLQYJMf0)GSON.fromJson(var2, NamJstLiYnLQYJMf0.class);
         }
      } catch (Throwable var7) {
         return null;
      }
   }

   public static float JcgUjU6u(float[][] var0, int var1, int var2) {
      if (var0 != null && var1 >= 0 && var1 < var0.length) {
         float[] var3 = var0[var1];
         return var3 != null && var3.length != 0 ? var3[Math.floorMod(var2, var3.length)] : 0.0F;
      } else {
         return 0.0F;
      }
   }
}
