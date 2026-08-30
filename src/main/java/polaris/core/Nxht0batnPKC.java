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
import com.google.gson.annotations.SerializedName;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Base64;
import java.util.List;
import net.minecraft.client.MinecraftClient;

@VaQXV
@SRt3sbY
public final class Nxht0batnPKC {
   @SerializedName("returnSpeed")
   public float floatValue13;
   @SerializedName("name")
   public String funtime = "FunTime";
   @SerializedName("pitchSpeedMax")
   public float floatValue4;
   public static final String[] CYCLE = new String[]{
      "Cycle", "Closest", "Random"
   };
   public static Nxht0batnPKC instance;
   @SerializedName("pitchMin")
   public float floatValue17;
   @SerializedName("pitchFollow")
   public String smooth;
   @SerializedName("preset")
   public String funtime3;
   @SerializedName("overlayAimSpeed")
   public float floatValue21;
   public static final String WILD_ROT = "WILD-ROT:";
   @SerializedName("pitchRandom")
   public float floatValue8;
   @SerializedName("pointSwitchSpeed")
   public float floatValue22;
   @SerializedName("oscillateX")
   public float floatValue9;
   @SerializedName("overlayLerp")
   public float floatValue20;
   @SerializedName("points")
   public List<CoQ8qNdGxiR0ZEJf> items;
   @SerializedName("multipointMode")
   public String cycle;
   @SerializedName("lookAway")
   public boolean flag2;
   @SerializedName("yawSpeedMax")
   public float floatValue2;
   @SerializedName("yawOffset")
   public float floatValue15;
   public static final String[] SMOOTH = new String[]{
      "Smooth", "Static", "Locked"
   };
   public static final String CUSTOM = "Custom";
   public static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
   @SerializedName("attackYawSpeed")
   public float floatValue5;
   public static final String[] MULTIPOINT = new String[]{
      "Multipoint",
      "Center",
      "Eyes",
      "Closest"
   };
   @SerializedName("engine")
   public String funtime2 = "FunTime";
   @SerializedName("pointDwell")
   public float floatValue14;
   @SerializedName("pitchSpeedMin")
   public float floatValue3;
   @SerializedName("attackPitchSpeed")
   public float floatValue6;
   @SerializedName("yawRandom")
   public float floatValue7;
   public static final String[] FUNTIME = new String[]{
      "FunTime",
      "Holy",
      "Matrix",
      "Smooth",
      "Snap"
   };
   @SerializedName("moveHead")
   public boolean flag;
   @SerializedName("sidePointOffset")
   public float floatValue12;
   public static final int INT_VALUE = 12;
   @SerializedName("yawSpeedMin")
   public float floatValue;
   @SerializedName("oscillateSpeed")
   public float floatValue11;
   @SerializedName("pointMode")
   public String multipoint;
   @SerializedName("headLead")
   public float floatValue19;
   @SerializedName("pitchOffset")
   public float floatValue16;
   @SerializedName("lookAwayAngle")
   public float floatValue23;
   @SerializedName("lookAwayInterval")
   public float floatValue24;
   @SerializedName("oscillateY")
   public float floatValue10;
   @SerializedName("pitchMax")
   public float floatValue18;

   public Nxht0batnPKC() {
      this.funtime3 = "FunTime";
      this.multipoint = "Multipoint";
      this.floatValue = 35.0F;
      this.floatValue2 = 55.0F;
      this.floatValue3 = 6.0F;
      this.floatValue4 = 12.0F;
      this.floatValue5 = 65.0F;
      this.floatValue6 = 22.0F;
      this.floatValue7 = 4.0F;
      this.floatValue8 = 3.0F;
      this.floatValue9 = 0.2F;
      this.floatValue10 = 0.12F;
      this.floatValue11 = 1.0F;
      this.floatValue12 = 0.0F;
      this.floatValue13 = 30.0F;
      this.flag = false;
      this.cycle = "Cycle";
      this.floatValue14 = 0.9F;
      this.smooth = "Smooth";
      this.floatValue15 = 0.0F;
      this.floatValue16 = 0.0F;
      this.floatValue17 = -90.0F;
      this.floatValue18 = 90.0F;
      this.floatValue19 = 0.0F;
      this.floatValue20 = 0.35F;
      this.floatValue21 = 1.0F;
      this.floatValue22 = 1.0F;
      this.flag2 = false;
      this.floatValue23 = 80.0F;
      this.floatValue24 = 5.0F;
      this.items = new ArrayList<>();
   }

   private synchronized void T3YyRlgsoE(Nxht0batnPKC var1) {
      this.funtime = var1.funtime;
      this.funtime2 = var1.funtime2;
      this.funtime3 = var1.funtime3;
      this.multipoint = var1.multipoint;
      this.floatValue = var1.floatValue;
      this.floatValue2 = var1.floatValue2;
      this.floatValue3 = var1.floatValue3;
      this.floatValue4 = var1.floatValue4;
      this.floatValue5 = var1.floatValue5;
      this.floatValue6 = var1.floatValue6;
      this.floatValue7 = var1.floatValue7;
      this.floatValue8 = var1.floatValue8;
      this.floatValue9 = var1.floatValue9;
      this.floatValue10 = var1.floatValue10;
      this.floatValue11 = var1.floatValue11;
      this.floatValue12 = var1.floatValue12;
      this.floatValue13 = var1.floatValue13;
      this.flag = var1.flag;
      this.cycle = var1.cycle;
      this.floatValue14 = var1.floatValue14;
      this.smooth = var1.smooth;
      this.floatValue15 = var1.floatValue15;
      this.floatValue16 = var1.floatValue16;
      this.floatValue17 = var1.floatValue17;
      this.floatValue18 = var1.floatValue18;
      this.floatValue19 = var1.floatValue19;
      this.floatValue20 = var1.floatValue20;
      this.floatValue21 = var1.floatValue21;
      this.floatValue22 = var1.floatValue22;
      this.flag2 = var1.flag2;
      this.floatValue23 = var1.floatValue23;
      this.floatValue24 = var1.floatValue24;
      this.items = new ArrayList<>();
      if (var1.items != null) {
         for (CoQ8qNdGxiR0ZEJf var3 : var1.items) {
            if (var3 != null) {
               this.items.add(new CoQ8qNdGxiR0ZEJf(var3.floatValue, var3.floatValue2));
            }
         }
      }
   }

   public static float VvtsPxf(float var0, float var1, float var2) {
      return !Float.isFinite(var0) ? var1 : Math.max(var1, Math.min(var2, var0));
   }

   public static boolean LfTxziDYkzt(String[] var0, String var1) {
      for (String var5 : var0) {
         if (var5.equals(var1)) {
            return true;
         }
      }

      return false;
   }

   private synchronized void MyafmfznhAM2() {
      this.smooth = "Smooth";
      this.floatValue15 = 0.0F;
      this.floatValue16 = 0.0F;
      this.floatValue17 = -90.0F;
      this.floatValue18 = 90.0F;
      this.floatValue19 = 0.0F;
      this.floatValue20 = 0.35F;
      this.floatValue21 = 1.0F;
      this.flag2 = false;
      this.floatValue23 = 80.0F;
      this.floatValue24 = 5.0F;
   }

   public synchronized void invoke4(CoQ8qNdGxiR0ZEJf var1) {
      this.items.remove(var1);
      invoke10();
   }

   public static Nxht0batnPKC nTBdugtwhxUs() {
      File var0 = wJxail25t();
      if (var0 != null && var0.exists()) {
         try (FileReader var2 = new FileReader(var0)) {
            Nxht0batnPKC var3 = (Nxht0batnPKC)GSON.fromJson(var2, Nxht0batnPKC.class);
            return var3 == null ? new Nxht0batnPKC() : var3;
         } catch (Throwable var7) {
            return new Nxht0batnPKC();
         }
      } else {
         Nxht0batnPKC var1 = new Nxht0batnPKC();
         var1.invoke();
         return var1;
      }
   }

   public synchronized void invoke5(String var1) {
      if ("FunTime".equals(var1)) {
            this.multipoint = "Multipoint";
            this.floatValue = 35.0F;
            this.floatValue2 = 55.0F;
            this.floatValue3 = 5.0F;
            this.floatValue4 = 10.0F;
            this.floatValue5 = 65.0F;
            this.floatValue6 = 22.0F;
            this.floatValue7 = 4.3F;
            this.floatValue8 = 3.6F;
            this.floatValue9 = 0.2F;
            this.floatValue10 = 0.13F;
            this.floatValue11 = 1.0F;
            this.floatValue12 = 0.0F;
            this.floatValue13 = 30.0F;
      } else if ("Holy".equals(var1)) {
            this.multipoint = "Center";
            this.floatValue = 50.0F;
            this.floatValue2 = 70.0F;
            this.floatValue3 = 10.0F;
            this.floatValue4 = 20.0F;
            this.floatValue5 = 70.0F;
            this.floatValue6 = 24.0F;
            this.floatValue7 = 2.0F;
            this.floatValue8 = 2.0F;
            this.floatValue9 = 0.2F;
            this.floatValue10 = 0.3F;
            this.floatValue11 = 0.7F;
            this.floatValue12 = 0.0F;
            this.floatValue13 = 30.0F;
      } else if ("Matrix".equals(var1)) {
            this.multipoint = "Eyes";
            this.floatValue = 38.0F;
            this.floatValue2 = 43.0F;
            this.floatValue3 = 3.0F;
            this.floatValue4 = 5.0F;
            this.floatValue5 = 43.0F;
            this.floatValue6 = 6.0F;
            this.floatValue7 = 3.0F;
            this.floatValue8 = 4.0F;
            this.floatValue9 = 0.4F;
            this.floatValue10 = 0.02F;
            this.floatValue11 = 1.4F;
            this.floatValue12 = 0.0F;
            this.floatValue13 = 30.0F;
      } else if ("Smooth".equals(var1)) {
            this.multipoint = "Center";
            this.floatValue = 18.0F;
            this.floatValue2 = 26.0F;
            this.floatValue3 = 4.0F;
            this.floatValue4 = 8.0F;
            this.floatValue5 = 30.0F;
            this.floatValue6 = 12.0F;
            this.floatValue7 = 0.5F;
            this.floatValue8 = 0.5F;
            this.floatValue9 = 0.0F;
            this.floatValue10 = 0.0F;
            this.floatValue11 = 1.0F;
            this.floatValue12 = 0.0F;
            this.floatValue13 = 20.0F;
      } else if ("Snap".equals(var1)) {
            this.multipoint = "Closest";
            this.floatValue = 120.0F;
            this.floatValue2 = 180.0F;
            this.floatValue3 = 80.0F;
            this.floatValue4 = 120.0F;
            this.floatValue5 = 200.0F;
            this.floatValue6 = 160.0F;
            this.floatValue7 = 1.0F;
            this.floatValue8 = 1.0F;
            this.floatValue9 = 0.0F;
            this.floatValue10 = 0.0F;
            this.floatValue11 = 1.0F;
            this.floatValue12 = 0.0F;
            this.floatValue13 = 40.0F;
      }

      this.funtime = var1;
      if ("Custom".equals(var1)) {
         this.funtime2 = "Custom";
         this.funtime3 = "Custom";
      } else if (LfTxziDYkzt(FUNTIME, var1)) {
         this.funtime2 = var1;
         this.funtime3 = var1;
      } else {
         this.funtime2 = "Custom";
         this.funtime3 = "Custom";
      }

      this.invoke();
      invoke10();
   }

   public static String HTvGdfJwhpr(String var0) {
      if (var0 != null && !var0.isBlank()) {
         String var1 = var0.trim();
         if (!"Custom".equalsIgnoreCase(var1) && !"custom".equalsIgnoreCase(var1)) {
            for (String var5 : FUNTIME) {
               if (var5.equalsIgnoreCase(var1)) {
                  return var5;
               }
            }

            return null;
         } else {
            return null;
         }
      } else {
         return null;
      }
   }

   public static synchronized void invoke10() {
      if (instance != null) {
         File var0 = wJxail25t();
         if (var0 != null) {
            try {
               File var1 = var0.getParentFile();
               if (var1 != null && !var1.exists()) {
                  var1.mkdirs();
               }

               try (FileWriter var2 = new FileWriter(var0)) {
                  GSON.toJson(instance, var2);
               }
            } catch (Throwable var7) {
            }
         }
      }
   }

   public synchronized void invoke2(float var1, float var2) {
      if (this.items.size() < 12) {
         this.items.add(new CoQ8qNdGxiR0ZEJf(VvtsPxf(var1, -0.5F, 0.5F), VvtsPxf(var2, 0.0F, 1.0F)));
         invoke10();
      }
   }

   public static synchronized Nxht0batnPKC resolve() {
      if (instance == null) {
         instance = nTBdugtwhxUs();
      }

      instance.invoke();
      return instance;
   }

   public static String ry8i4a3(String var0) {
      return var0 == null ? "" : var0.trim();
   }

   public static synchronized boolean check3(String var0) {
      if (var0 == null) {
         return false;
      }

      String var1 = var0.trim();
      if (var1.startsWith("POLARIS-ROT:")) {
         var1 = var1.substring("POLARIS-ROT:".length());
      } else if (var1.startsWith("WILD-ROT:")) {
         var1 = var1.substring("WILD-ROT:".length());
      }

      var1 = var1.trim();
      if (var1.isEmpty()) {
         return false;
      }

      try {
         byte[] var2 = Base64.getUrlDecoder().decode(var1);
         String var3 = new String(var2, StandardCharsets.UTF_8);
         Nxht0batnPKC var4 = (Nxht0batnPKC)GSON.fromJson(var3, Nxht0batnPKC.class);
         if (var4 == null) {
            return false;
         }

         Nxht0batnPKC var5 = resolve();
         var5.T3YyRlgsoE(var4);
         var5.invoke();
         invoke10();
         return true;
      } catch (Throwable var6) {
         return false;
      }
   }

   public synchronized void invoke3() {
      this.items.clear();
      invoke10();
   }

   public synchronized void invoke7() {
      this.invoke5("FunTime");
      this.items.clear();
      this.cycle = "Cycle";
      this.floatValue14 = 0.9F;
      this.floatValue22 = 1.0F;
      this.flag = false;
      this.MyafmfznhAM2();
      this.invoke();
      invoke10();
   }

   public boolean ovDuPVr() {
      return "Custom".equalsIgnoreCase(ry8i4a3(this.funtime3))
         || "Custom".equalsIgnoreCase(ry8i4a3(this.funtime))
         || "custom".equalsIgnoreCase(ry8i4a3(this.funtime));
   }

   public synchronized String resolve4() {
      this.invoke();
      String var1 = GSON.toJson(this);
      String var2 = Base64.getUrlEncoder().withoutPadding().encodeToString(var1.getBytes(StandardCharsets.UTF_8));
      return "POLARIS-ROT:" + var2;
   }

   public static File wJxail25t() {
      File var0 = null;

      try {
         MinecraftClient var1 = MinecraftClient.getInstance();
         if (var1 != null && var1.runDirectory != null) {
            var0 = new File(var1.runDirectory, "polaris/AI");
         }
      } catch (Throwable var2) {
      }

      if (var0 == null) {
         return null;
      }

      if (!var0.exists()) {
         var0.mkdirs();
      }

      return new File(var0, "custom-rotation.json");
   }

   private synchronized void KVk9YnL() {
      String var1 = HTvGdfJwhpr(this.funtime3);
      if (var1 == null) {
         var1 = HTvGdfJwhpr(this.funtime);
      }

      if (var1 == null) {
         var1 = HTvGdfJwhpr(this.funtime2);
      }

      if (var1 != null) {
         this.funtime3 = var1;
         this.funtime = var1;
         this.funtime2 = var1;
      } else if (this.ovDuPVr()) {
         this.funtime = "Custom";
         this.funtime2 = "Custom";
         this.funtime3 = "Custom";
      } else {
         if (this.funtime2 == null || this.funtime2.isBlank()) {
            this.funtime2 = "Custom";
         }

         if (!"Custom".equals(this.funtime2) && !LfTxziDYkzt(FUNTIME, this.funtime2)) {
            this.funtime2 = "Custom";
         }

         if (this.funtime == null || this.funtime.isBlank()) {
            this.funtime = this.funtime2;
         }

         if (this.funtime3 == null || this.funtime3.isBlank()) {
            this.funtime3 = "Custom".equals(this.funtime2) ? "Custom" : this.funtime2;
         }
      }
   }

   public synchronized void invoke() {
      this.KVk9YnL();
      if (this.multipoint == null || !LfTxziDYkzt(MULTIPOINT, this.multipoint)) {
         this.multipoint = "Multipoint";
      }

      if (this.cycle == null || !LfTxziDYkzt(CYCLE, this.cycle)) {
         this.cycle = "Cycle";
      }

      if (this.smooth == null || !LfTxziDYkzt(SMOOTH, this.smooth)) {
         this.smooth = "Smooth";
      }

      if (this.items == null) {
         this.items = new ArrayList<>();
      }

      while (this.items.size() > 12) {
         this.items.remove(this.items.size() - 1);
      }

      for (CoQ8qNdGxiR0ZEJf var2 : this.items) {
         var2.floatValue = VvtsPxf(var2.floatValue, -0.5F, 0.5F);
         var2.floatValue2 = VvtsPxf(var2.floatValue2, 0.0F, 1.0F);
      }

      this.floatValue = VvtsPxf(this.floatValue, 0.0F, 200.0F);
      this.floatValue2 = VvtsPxf(this.floatValue2, 0.0F, 200.0F);
      if (this.floatValue2 < this.floatValue) {
         this.floatValue2 = this.floatValue;
      }

      this.floatValue3 = VvtsPxf(this.floatValue3, 0.0F, 200.0F);
      this.floatValue4 = VvtsPxf(this.floatValue4, 0.0F, 200.0F);
      if (this.floatValue4 < this.floatValue3) {
         this.floatValue4 = this.floatValue3;
      }

      this.floatValue5 = VvtsPxf(this.floatValue5, 0.0F, 240.0F);
      this.floatValue6 = VvtsPxf(this.floatValue6, 0.0F, 240.0F);
      this.floatValue7 = VvtsPxf(this.floatValue7, 0.0F, 20.0F);
      this.floatValue8 = VvtsPxf(this.floatValue8, 0.0F, 20.0F);
      this.floatValue9 = VvtsPxf(this.floatValue9, 0.0F, 1.0F);
      this.floatValue10 = VvtsPxf(this.floatValue10, 0.0F, 1.0F);
      this.floatValue11 = VvtsPxf(this.floatValue11, 0.2F, 3.0F);
      this.floatValue12 = VvtsPxf(this.floatValue12, 0.0F, 0.6F);
      this.floatValue13 = VvtsPxf(this.floatValue13, 5.0F, 120.0F);
      this.floatValue14 = VvtsPxf(this.floatValue14, 0.1F, 3.0F);
      this.floatValue15 = VvtsPxf(this.floatValue15, -30.0F, 30.0F);
      this.floatValue16 = VvtsPxf(this.floatValue16, -30.0F, 30.0F);
      this.floatValue17 = VvtsPxf(this.floatValue17, -90.0F, 0.0F);
      this.floatValue18 = VvtsPxf(this.floatValue18, 0.0F, 90.0F);
      this.floatValue19 = VvtsPxf(this.floatValue19, 0.0F, 0.6F);
      this.floatValue20 = VvtsPxf(this.floatValue20, 0.05F, 1.0F);
      this.floatValue21 = VvtsPxf(this.floatValue21, 0.2F, 3.0F);
      this.floatValue22 = VvtsPxf(this.floatValue22, 0.1F, 3.0F);
      this.floatValue23 = VvtsPxf(this.floatValue23, 0.0F, 90.0F);
      this.floatValue24 = VvtsPxf(this.floatValue24, 1.5F, 15.0F);
   }
}
