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
import java.nio.file.StandardOpenOption;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.Optional;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ThreadLocalRandom;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Consumer;
import java.util.stream.Stream;
import net.minecraft.util.PlayerInput;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import net.minecraft.client.MinecraftClient;
import net.minecraft.util.math.MathHelper;

@nGBvL
@SRt3sbY
public final class AaIaeWV9fwmjabWI {
   public static final AtomicReference<tWkTHKkNyjDY> ATOMIC_REFERENCE = new AtomicReference<>(tWkTHKkNyjDY.idle());
   public static final float FLOAT_VALUE_4 = 0.05F;
   public static final int INT_VALUE = 3;
   public static float floatValue15;
   public static int intValue6;
   public static float floatValue14;
   public static final float FLOAT_VALUE_10 = 12.0F;
   public static float floatValue16;
   private static final float[] FLOATS_2 = new float[160];
   public static final float FLOAT_VALUE_12 = 0.3F;
   public static final float FLOAT_VALUE_17 = 3.0F;
   public static volatile int intValue10;
   public static final float FLOAT_VALUE_2 = 0.3F;
   public static final double DOUBLE_VALUE_2 = 0.14;
   public static float floatValue13;
   private static final float[] FLOATS_3 = new float[160];
   public static volatile float floatValue18;
   public static float silentPitch;
   public static volatile boolean flag7;
   public static float floatValue9;
   public static float floatValue5;
   public static int intValue11;
   public static boolean flag3;
   public static Thread thread;
   public static final float FLOAT_VALUE_13 = 180.0F;
   public static double doubleValue;
   public static int intValue3 = -1;
   public static float floatValue12;
   private static volatile float[] floats;
   public static final float FLOAT_VALUE_16 = 6.0F;
   public static int intValue9;
   public static float floatValue4;
   public static final float FLOAT_VALUE = 0.85F;
   public static boolean flag4;
   public static boolean flag;
   public static long timestamp4;
   public static int intValue;
   public static final int INT_VALUE_3 = 2;
   public static float floatValue11;
   public static float silentYaw;
   private static volatile float[] floats2;
   public static int intValue7;
   public static LivingEntity livingEntity;
   public static final float FLOAT_VALUE_22 = 18.0F;
   public static float floatValue3;
   public static final double DOUBLE_VALUE = 8.0;
   public static String defaultValue = "default";
   public static volatile float floatValue19;
   public static final int INT_VALUE_8 = 160;
   public static final int INT_VALUE_4 = 48;
   public static final float FLOAT_VALUE_19 = 10.0F;
   public static final float FLOAT_VALUE_23 = 0.5F;
   public static volatile float floatValue20;
   public static final float FLOAT_VALUE_7 = 0.45F;
   public static final float FLOAT_VALUE_18 = 0.6F;
   public static int intValue5 = Integer.MIN_VALUE;
   public static float floatValue2;
   public static final int INT_VALUE_6 = 2;
   public static long timestamp;
   public static final float FLOAT_VALUE_3 = 0.09F;
   private static final float[] FLOATS = new float[16];
   public static final float FLOAT_VALUE_9 = 24.0F;
   public static boolean flag2;
   public static int intValue4;
   public static float floatValue8;
   public static volatile boolean flag6;
   public static final int INT_VALUE_2 = 16;
   public static final CopyOnWriteArrayList<Consumer<tWkTHKkNyjDY>> COPY_ON_WRITE_ARRAY_LIST = new CopyOnWriteArrayList<>();
   private static final int[] INTS = new int[3];
   public static boolean silentReady;
   public static final float FLOAT_VALUE_21 = 35.0F;
   public static volatile boolean flag5;
   public static volatile NamJstLiYnLQYJMf0 aiRotationDataset;
   public static final float FLOAT_VALUE_14 = 90.0F;
   public static float floatValue7;
   public static final double DOUBLE_VALUE_3 = 0.08;
   public static volatile pIVkvUooooKIK aiRotationTrainerState = new pIVkvUooooKIK();
   public static final float FLOAT_VALUE_8 = 38.0F;
   public static VWR9fPimURa2X1m aiRotationTrainerState2;
   public static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
   public static int intValue8;
   public static int intValue2 = -1;
   public static final float FLOAT_VALUE_20 = 0.55F;
   public static final float FLOAT_VALUE_6 = 1.5F;
   public static final float FLOAT_VALUE_11 = 8.0F;
   public static float floatValue10;
   public static volatile float floatValue17 = -1.0F;
   public static final int INT_VALUE_5 = 32;
   public static long timestamp2 = -1L;
   public static final float FLOAT_VALUE_15 = 30.0F;
   public static final int INT_VALUE_7 = 3;
   public static volatile long timestamp5;
   public static float floatValue;
   public static float floatValue6;
   public static final float FLOAT_VALUE_5 = 0.35F;
   public static long timestamp3;

   public AaIaeWV9fwmjabWI() {
   }

   public static Path uqynNiohW() {
      return Tsmano().resolve(resolve24(defaultValue) + ".json");
   }

   public static void lZo9avB4(String var0, boolean var1) {
      if (DXYNNVmMjkKW()) {
         long var2 = System.currentTimeMillis();
         String var4 = "[AI] " + var0;

         try {
            Path var5 = resolve10();
            Files.createDirectories(var5.getParent());
            Files.writeString(var5, var2 + " " + var4 + System.lineSeparator(), StandardCharsets.UTF_8, StandardOpenOption.CREATE, StandardOpenOption.APPEND);
         } catch (Throwable var6) {
         }

         if (var1 && var2 - timestamp5 >= 1500L) {
            timestamp5 = var2;
            vgyNmWZgGeCBq.brandmessage(var4);
         }
      }
   }

   public static void invoke13(Consumer<tWkTHKkNyjDY> var0) {
      if (var0 != null) {
         COPY_ON_WRITE_ARRAY_LIST.add(var0);
         var0.accept(ATOMIC_REFERENCE.get());
      }
   }

   private static float[][] md5cdSow58eR(List<List<Float>> var0) {
      float[][] var1 = new float[var0.size()][];

      for (int var2 = 0; var2 < var0.size(); var2++) {
         List var3 = (List)var0.get(var2);
         float[] var4 = new float[var3.size()];

         for (int var5 = 0; var5 < var4.length; var5++) {
            var4[var5] = (Float)var3.get(var5);
         }

         var1[var2] = var4;
      }

      return var1;
   }

   public static Vec3d bYlO7mr(LivingEntity var0, VWR9fPimURa2X1m var1) {
      Box var2 = var0.getBoundingBox();
      double var3;
      double var5;
      double var7;
      if (var1.flag) {
         var3 = CRCMQu9(var1.doubleValue, 0.14);
         var5 = CRCMQu9(var1.doubleValue2, 0.08);
         var7 = CRCMQu9(var1.doubleValue3, 0.14);
      } else {
         var3 = 0.5;
         var5 = MathHelper.clamp(0.5 + var1.floatValue6 / 180.0, 0.25, 0.75);
         var7 = 0.5;
      }

      Vec3d var9 = jgNIdY9(var0);
      double var10 = MathHelper.clamp(W8byXpDp().player.distanceTo(var0) / 4.0, 0.25, 0.85);
      var3 += var9.x * var10 / Math.max(0.01, var2.getLengthX());
      var5 += var9.y * var10 / Math.max(0.01, var2.getLengthY());
      var7 += var9.z * var10 / Math.max(0.01, var2.getLengthZ());
      var3 = CRCMQu9(var3, 0.14);
      var5 = CRCMQu9(var5, 0.08);
      var7 = CRCMQu9(var7, 0.14);
      return new Vec3d(
         MathHelper.lerp(var3, var2.minX, var2.maxX),
         MathHelper.lerp(var5, var2.minY, var2.maxY),
         MathHelper.lerp(var7, var2.minZ, var2.maxZ)
      );
   }

   public static PlayerInput bvRODo() {
      if (W8byXpDp().player == null) {
         return new PlayerInput(false, false, false, false, false, false, false);
      } else {
         return W8byXpDp().player.input != null && W8byXpDp().player.input.playerInput != null
            ? W8byXpDp().player.input.playerInput
            : new PlayerInput(
               W8byXpDp().options.forwardKey.isPressed(),
               W8byXpDp().options.backKey.isPressed(),
               W8byXpDp().options.leftKey.isPressed(),
               W8byXpDp().options.rightKey.isPressed(),
               W8byXpDp().options.jumpKey.isPressed(),
               W8byXpDp().options.sneakKey.isPressed(),
               W8byXpDp().options.sprintKey.isPressed()
            );
      }
   }

   public static boolean DXYNNVmMjkKW() {
      AuraModule var0 = AuraModule.getInstance();
      return var0 != null && var0.getAiDebugLog().getValue();
   }

   public static void invoke14(Consumer<tWkTHKkNyjDY> var0) {
      COPY_ON_WRITE_ARRAY_LIST.remove(var0);
   }

   public static Vec3d VCfbaMPGXX(LivingEntity var0) {
      Vec3d var1 = pX3ZGetdxDTqRYyv.resolve4(var0.getBoundingBox(), false);
      return var1 != null ? var1 : jblRAIF(var0.getBoundingBox(), var0.getBoundingBox().getCenter());
   }

   public static vDSkQZjtar RPIo4POW(Vec3d var0) {
      if (var0 != null && W8byXpDp().player != null) {
         Vec3d var1 = var0.subtract(W8byXpDp().player.getEyePos());
         if (var1.lengthSquared() < 1.0E-8) {
            return null;
         }

         float var2 = (float)Math.toDegrees(Math.atan2(-var1.x, var1.z));
         float var3 = (float)MathHelper.clamp(-Math.toDegrees(Math.atan2(var1.y, Math.hypot(var1.x, var1.z))), -90.0, 90.0);
         return new vDSkQZjtar(var2, var3);
      } else {
         return null;
      }
   }

   public static int compute3() {
      return 160;
   }

   public static synchronized String resolve2() {
      if (flag) {
         flag = false;
         livingEntity = null;
         if (aiRotationTrainerState.items.isEmpty()) {
            SIUoTwjdH5("AI recording empty");
            return "Запись остановлена: паттерн пуст.";
         } else if (!UDfWDkQf()) {
            SIUoTwjdH5("AI save failed");
            return "Не удалось сохранить паттерн.";
         } else {
            intValue7 = aiRotationTrainerState.items.size();
            SIUoTwjdH5("AI ready: " + intValue7 + " frames");
            return "Профиль '" + defaultValue + "' сохранён: " + intValue7 + " тиков, ударов: " + intValue6 + ".";
         }
      } else if (flag2) {
         flag2 = false;
         flag5 = false;
         flag4 = false;
         aiRotationTrainerState2 = null;
         clearSilent();
         QxLPoCdIn();
         SIUoTwjdH5("AI stopped");
         return "Воспроизведение остановлено.";
      } else {
         return "AI уже остановлен.";
      }
   }

   public static pIVkvUooooKIK QvyAMwb9ht() {
      try {
         Path var0 = uqynNiohW();
         if (!Files.isRegularFile(var0)) {
            Path var1 = Hw22CjqO();
            if (!"default".equals(resolve24(defaultValue)) || !Files.isRegularFile(var1)) {
               return null;
            }

            var0 = var1;
         }

         try (BufferedReader var2 = Files.newBufferedReader(var0, StandardCharsets.UTF_8)) {
            return (pIVkvUooooKIK)GSON.fromJson(var2, pIVkvUooooKIK.class);
         }
      } catch (Throwable var7) {
         return null;
      }
   }

   public static synchronized void invoke12() {
      if (flag && aiRotationTrainerState.items != null && !aiRotationTrainerState.items.isEmpty()) {
         UDfWDkQf();
      }

      flag = false;
      flag2 = false;
   }

   public static int WyedQQRwL(double var0, float var2, float var3) {
      if (var0 < var2) {
         return 0;
      } else {
         return var0 < var3 ? 1 : 2;
      }
   }

   private static float[] BtgqgAYIXzT0() {
      if (!silentReady) {
         AoE3L6jZfsNi4Co var0 = RotationManager.INSTANCE.getCurrentAngle();
         if (var0 != null) {
            silentYaw = var0.getYaw();
            silentPitch = var0.getPitch();
         } else if (W8byXpDp().player != null) {
            silentYaw = W8byXpDp().player.getYaw();
            silentPitch = W8byXpDp().player.getPitch();
         }

         silentReady = true;
      }

      return new float[]{silentYaw, silentPitch};
   }

   public static Path resolve10() {
      return resolve13().resolve("logs").resolve(resolve24(defaultValue) + ".log");
   }

   public static synchronized void invoke(Entity var0) {
      if (var0 instanceof LivingEntity var1 && var1 != W8byXpDp().player) {
         if (flag) {
            if (livingEntity == null || livingEntity.getId() != var1.getId()) {
               livingEntity = var1;
               floatValue = W8byXpDp().player.getYaw();
               floatValue2 = W8byXpDp().player.getPitch();
               floatValue3 = 0.0F;
               floatValue4 = 0.0F;
               doubleValue = W8byXpDp().player.getVelocity().y;
            }

            long var2 = System.currentTimeMillis();
            flag3 = true;
            intValue3 = intValue2 < 0 ? -1 : Math.max(0, intValue - intValue2);
            timestamp2 = timestamp == 0L ? -1L : Math.max(0L, var2 - timestamp);
            intValue2 = intValue;
            timestamp = var2;
            intValue6++;
            SIUoTwjdH5("AI recording: " + aiRotationTrainerState.items.size() + " frames");
         }

         if (flag2) {
            flag4 = false;
            timestamp3 = System.currentTimeMillis();
            timestamp4 = 0L;
            lZo9avB4(
               String.format(
                  Locale.ROOT, "ATTACK target=%d dist=%.2f", var1.getId(), W8byXpDp().player.distanceTo(var1)
               ),
               false
            );
         }
      }
   }

   public static synchronized String createNextProfile() {
      List var0 = resolve27();
      String var1 = "profile";
      String var2 = var1;
      int var3 = 2;

      while (true) {
         String var4 = var2;
         boolean var5 = false;

         for (String var7 : (List<String>) (Object) var0) {
            if (var7 != null && var7.equalsIgnoreCase(var4)) {
               var5 = true;
               break;
            }
         }

         if (!var5) {
            break;
         }

         var2 = var1 + var3;
         if (++var3 > 999) {
            var2 = "profile_" + System.currentTimeMillis() % 100000L;
            break;
         }
      }

      return createProfile(var2);
   }

   public static String resolve24(String var0) {
      String var1 = var0 != null && !var0.isBlank() ? var0.trim() : "default";
      var1 = var1.replace('\\', '/');
      int var2 = var1.lastIndexOf(47);
      if (var2 >= 0) {
         var1 = var1.substring(var2 + 1);
      }

      if (var1.endsWith(".json")) {
         var1 = var1.substring(0, var1.length() - 5);
      }

      var1 = var1.replaceAll("[^a-zA-Z0-9._-]", "_");
      if (var1.isBlank() || var1.equals(".") || var1.equals("..")) {
         var1 = "default";
      }

      return var1;
   }

   public static void HIzHzg31(tWkTHKkNyjDY var0) {
      for (Consumer var2 : COPY_ON_WRITE_ARRAY_LIST) {
         try {
            var2.accept(var0);
         } catch (Throwable var4) {
         }
      }
   }

   public static float[] getFLOATS_3() {
      return FLOATS_3;
   }

   public static void SIUoTwjdH5(String var0) {
      pIVkvUooooKIK var1 = aiRotationTrainerState;

      long var2;
      try {
         var2 = var1 != null && var1.items != null ? var1.items.size() : 0L;
      } catch (RuntimeException var5) {
         var2 = 0L;
      }

      tWkTHKkNyjDY var4 = new tWkTHKkNyjDY(var0, flag, flag6, var2, intValue7, 0L, System.currentTimeMillis());
      ATOMIC_REFERENCE.set(var4);
      TrByWM(var4);
   }

   public static Path Tsmano() {
      return resolve13().resolve("profiles");
   }

   public static boolean isFlag() {
      return flag;
   }

   public static synchronized void invoke6(LivingEntity var0) {
      if (intValue5 != var0.getId()) {
         intValue5 = var0.getId();
         QxLPoCdIn();
      }

      Vec3d var1 = VCfbaMPGXX(var0);
      vDSkQZjtar var2 = RPIo4POW(var1);
      if (var2 != null) {
         float[] var3 = BtgqgAYIXzT0();
         float var4 = var3[0];
         float var5 = var3[1];
         float var6 = MathHelper.wrapDegrees(var2.floatValue - var4);
         float var7 = var2.floatValue2 - var5;
         Vec3d var8 = W8byXpDp().player.getVelocity();
         double var9 = Math.hypot(var8.x, var8.z);
         Vec3d var11 = jgNIdY9(var0);
         double var12 = Math.hypot(var11.x, var11.z);
         double var14 = W8byXpDp().player.distanceTo(var0);
         fzV0KYBWc(
            FLOATS,
            var6,
            var7,
            floatValue9,
            floatValue10,
            floatValue11,
            floatValue12,
            var14,
            var0.getY() - W8byXpDp().player.getY(),
            var9,
            var12,
            var11.x,
            var11.z,
            W8byXpDp().player.isOnGround(),
            W8byXpDp().player.isSprinting(),
            W8byXpDp().player.getAttackCooldownProgress(0.5F),
            var0.hurtTime
         );
         float[] var16 = aiRotationDataset.aiRotationNeuralNetwork.resolve(FLOATS);
         float var17 = var16[0] * 30.0F;
         float var18 = var16[1] * 30.0F;
         float var19 = aiRotationDataset.floatValue > 0.0F ? aiRotationDataset.floatValue : 1.6F;
         float var20 = aiRotationDataset.floatValue2 > var19 ? aiRotationDataset.floatValue2 : var19 + 0.8F;
         int var21 = WyedQQRwL(var14, var19, var20);
         float var22 = aiRotationDataset.measure(var21, INTS[var21]);
         float var23 = aiRotationDataset.measure2(var21, INTS[var21]);
         if (aiRotationDataset.compute(var21) > 0) {
            INTS[var21]++;
         }

         AuraModule var24 = AuraModule.getInstance();
         float var25 = var24 == null ? 0.0F : MathHelper.clamp(var24.getAiJitter().getFloat(), 0.0F, 2.0F);
         floatValue13 = floatValue13 + (var22 * var25 - floatValue13) * 0.55F;
         floatValue14 = floatValue14 + (var23 * var25 - floatValue14) * 0.55F;
         float var26 = MathHelper.clamp(var17 + floatValue13, -35.0F, 35.0F);
         float var27 = MathHelper.clamp(var18 + floatValue14, -35.0F, 35.0F);
         var26 = klNWOV2eZ(var26, var6);
         var27 = klNWOV2eZ(var27, var7);
         if (var24 != null && var24.getAiHumanMisses().getValue() && aiRotationDataset.floatValue4 > 0.001F) {
            if (intValue8 > 0) {
               var26 = MathHelper.clamp(var26 + floatValue15, -35.0F, 35.0F);
               var27 = MathHelper.clamp(var27 + floatValue16, -35.0F, 35.0F);
               intValue8--;
            } else if (ThreadLocalRandom.current().nextFloat() < aiRotationDataset.floatValue4 * 0.015F) {
               float var28 = Math.max(2.0F, aiRotationDataset.floatValue5);
               floatValue15 = (ThreadLocalRandom.current().nextBoolean() ? 1.0F : -1.0F) * var28 * 0.5F;
               floatValue16 = (ThreadLocalRandom.current().nextBoolean() ? 1.0F : -1.0F) * var28 * 0.3F;
               intValue8 = ThreadLocalRandom.current().nextInt(2, 5);
            }
         }

         floatValue11 = floatValue9;
         floatValue12 = floatValue10;
         floatValue9 = var26;
         floatValue10 = var27;
         TzVEgJrULat(var26, var27, true);
         floatValue18 = var6;
         floatValue19 = var7;
         floatValue20 = Math.abs(floatValue13) + Math.abs(floatValue14);
         if ((++intValue11 & 7) == 0) {
            lZo9avB4(
               String.format(
                  Locale.ROOT,
                  cAyujzNKropfjv.ZIypYFh8Y8gyTu(
                     "AbgO6h/7PJ+o3Hvq2zCsiY4GIekn/mu5/JK5tlbppWgh4ge+VeSZEc4MqwxeRUaYKMZWvgj0Iw3IUudgm1aqIocB7584iSOgv4HMjWKr6aQl7bb6PW1iSSg1SB2a"
                  ),
                  var6,
                  var7,
                  var17,
                  var18,
                  floatValue13,
                  floatValue14,
                  var26,
                  var27,
                  var14,
                  var21
               ),
               true
            );
         }

         float var34 = var4 + var26;
         float var29 = MathHelper.clamp(var5 + var27, -90.0F, 90.0F);
         float var30 = Math.max(0.25F, Math.abs(var26));
         float var31 = Math.max(0.2F, Math.abs(var27));
         HuAIWIMr(new vDSkQZjtar(var34, var29), var30, var31);
      }
   }

   public static float[] getFloats() {
      return floats;
   }

   public static double fuxXMXP(double var0, double var2, double var4, double var6) {
      double var8 = var4 - var2;
      if (var8 <= 1.0E-6) {
         return var2;
      }

      double var10 = var8 * var6;
      return MathHelper.clamp(var0, var2 + var10, var4 - var10);
   }

   public static boolean isFlag2() {
      return flag2;
   }

   public static float[] getFLOATS_2() {
      return FLOATS_2;
   }

   public static boolean check5() {
      return Files.isRegularFile(QAQgWzctR());
   }

   public static float nhBggFBfMlM4(float var0, boolean var1) {
      float var2 = (ThreadLocalRandom.current().nextFloat() * 2.0F - 1.0F) * var0;
      if (var1) {
         floatValue5 = floatValue5 + (var2 - floatValue5) * 0.35F;
         return MathHelper.clamp(floatValue5, -1.5F, 1.5F);
      } else {
         floatValue6 = floatValue6 + (var2 - floatValue6) * 0.35F;
         return MathHelper.clamp(floatValue6, -1.5F, 1.5F);
      }
   }

   public static void HuAIWIMr(vDSkQZjtar var0, float var1, float var2) {
      if (var0 != null) {
         BtgqgAYIXzT0();
         float var3 = MathHelper.wrapDegrees(var0.floatValue - silentYaw);
         float var4 = var0.floatValue2 - silentPitch;
         float var5 = Math.max(0.05F, var1);
         float var6 = Math.max(0.05F, var2);
         silentYaw = silentYaw + MathHelper.clamp(var3, -var5, var5);
         silentPitch = MathHelper.clamp(silentPitch + MathHelper.clamp(var4, -var6, var6), -90.0F, 90.0F);
      }
   }

   public static Path Hw22CjqO() {
      return resolve13().resolve("rotation_pattern.json");
   }

   public static Vec3d jblRAIF(Box var0, Vec3d var1) {
      return new Vec3d(
         fuxXMXP(var1.x, var0.minX, var0.maxX, 0.14),
         fuxXMXP(var1.y, var0.minY, var0.maxY, 0.08),
         fuxXMXP(var1.z, var0.minZ, var0.maxZ, 0.14)
      );
   }

   public static boolean xmUXmzAbB(String var0) {
      try {
         Path var1 = Tsmano().resolve(resolve24(var0) + ".json");
         Files.createDirectories(var1.getParent());
         if (!Files.isRegularFile(var1)) {
            pIVkvUooooKIK var2 = new pIVkvUooooKIK();
            var2.intValue = 3;
            var2.items = new ArrayList<>();

            try (BufferedWriter var3 = Files.newBufferedWriter(var1, StandardCharsets.UTF_8)) {
               GSON.toJson(var2, var3);
            }
         }

         return true;
      } catch (Throwable var8) {
         return false;
      }
   }

   public static String getDefaultValue() {
      return defaultValue;
   }

   public static void LWlfzrKr() {
      floatValue5 = 0.0F;
      floatValue6 = 0.0F;
      floatValue7 = 0.0F;
      floatValue8 = 0.0F;
   }

   public static synchronized String deleteProfile(String var0) {
      if (flag) {
         return "Нельзя удалять профиль во время записи.";
      }

      String var1 = resolve24(var0);
      if ("default".equals(var1)) {
         return "Профиль default нельзя удалить.";
      }

      try {
         Path var2 = Tsmano().resolve(var1 + ".json");
         Path var3 = TeGTALjIZvF().resolve(var1 + ".json");
         Files.deleteIfExists(var2);
         Files.deleteIfExists(var3);
         if (var1.equals(defaultValue)) {
            defaultValue = "default";
            xmUXmzAbB("default");
         }

         return "Профиль '" + var1 + "' удалён.";
      } catch (Throwable var4) {
         return "Не удалось удалить профиль '" + var1 + "'.";
      }
   }

   public static void fzV0KYBWc(
      float[] var0,
      float var1,
      float var2,
      float var3,
      float var4,
      float var5,
      float var6,
      double var7,
      double var9,
      double var11,
      double var13,
      double var15,
      double var17,
      boolean var19,
      boolean var20,
      float var21,
      float var22
   ) {
      var0[0] = MathHelper.clamp(var1 / 180.0F, -1.0F, 1.0F);
      var0[1] = MathHelper.clamp(var2 / 90.0F, -1.0F, 1.0F);
      var0[2] = MathHelper.clamp(var3 / 30.0F, -1.0F, 1.0F);
      var0[3] = MathHelper.clamp(var4 / 30.0F, -1.0F, 1.0F);
      var0[4] = MathHelper.clamp(var5 / 30.0F, -1.0F, 1.0F);
      var0[5] = MathHelper.clamp(var6 / 30.0F, -1.0F, 1.0F);
      var0[6] = MathHelper.clamp((float)(var7 / 6.0), 0.0F, 1.5F);
      var0[7] = MathHelper.clamp((float)(var9 / 3.0), -1.0F, 1.0F);
      var0[8] = MathHelper.clamp((float)(var11 / 0.6F), 0.0F, 1.5F);
      var0[9] = MathHelper.clamp((float)(var13 / 0.6F), 0.0F, 1.5F);
      var0[10] = MathHelper.clamp((float)(var15 / 0.6F), -1.5F, 1.5F);
      var0[11] = MathHelper.clamp((float)(var17 / 0.6F), -1.5F, 1.5F);
      var0[12] = var19 ? 1.0F : 0.0F;
      var0[13] = var20 ? 1.0F : 0.0F;
      var0[14] = MathHelper.clamp(var21, 0.0F, 1.0F);
      var0[15] = MathHelper.clamp(var22 / 10.0F, 0.0F, 1.0F);
   }

   public static void TzVEgJrULat(float var0, float var1, boolean var2) {
      FLOATS_2[intValue9] = var0;
      FLOATS_3[intValue9] = var1;
      intValue9 = (intValue9 + 1) % 160;
      flag7 = var2;
   }

   public static Vec3d UQ42xGt(LivingEntity var0, float var1, float var2) {
      Vec3d var3 = W8byXpDp().player.getEyePos();
      Vec3d var4 = hOJcTUNamDESUIG.resolve4(var2, var1);
      Box var5 = var0.getBoundingBox();
      Optional var6 = var5.expand(0.05).raycast(var3, var3.add(var4.multiply(8.0)));
      if (var6.isPresent()) {
         return jblRAIF(var5, (Vec3d)var6.get());
      }

      Vec3d var7 = var5.getCenter();
      double var8 = Math.max(0.1, var7.subtract(var3).dotProduct(var4));
      Vec3d var10 = var3.add(var4.multiply(var8));
      return jblRAIF(var5, var10);
   }

   public static long y8sQ5loY(VWR9fPimURa2X1m var0) {
      if (var0.timestamp > 0L) {
         return var0.timestamp;
      } else {
         return var0.intValue2 > 0 ? var0.intValue2 * 50L : 0L;
      }
   }

   public static synchronized void invoke2() {
      if (flag && W8byXpDp().player != null && W8byXpDp().world != null && livingEntity != null && !livingEntity.isRemoved()) {
         Vec3d var0 = UQ42xGt(livingEntity, W8byXpDp().player.getYaw(), W8byXpDp().player.getPitch());
         vDSkQZjtar var1 = RPIo4POW(var0);
         if (var1 != null) {
            float var2 = W8byXpDp().player.getYaw();
            float var3 = W8byXpDp().player.getPitch();
            Vec3d var4 = W8byXpDp().player.getVelocity();
            PlayerInput var5 = bvRODo();
            VWR9fPimURa2X1m var6 = new VWR9fPimURa2X1m();
            var6.intValue = intValue;
            var6.floatValue = var2;
            var6.floatValue2 = var3;
            var6.floatValue3 = var1.floatValue;
            var6.floatValue4 = var1.floatValue2;
            var6.floatValue5 = MathHelper.wrapDegrees(var2 - var1.floatValue);
            var6.floatValue6 = var3 - var1.floatValue2;
            Box var7 = livingEntity.getBoundingBox();
            var6.doubleValue = kCqsTKNvHt(var0.x, var7.minX, var7.maxX, 0.14);
            var6.doubleValue2 = kCqsTKNvHt(var0.y, var7.minY, var7.maxY, 0.08);
            var6.doubleValue3 = kCqsTKNvHt(var0.z, var7.minZ, var7.maxZ, 0.14);
            var6.flag = true;
            var6.floatValue7 = MathHelper.wrapDegrees(var2 - floatValue);
            var6.floatValue8 = var3 - floatValue2;
            var6.floatValue9 = var6.floatValue7 - floatValue3;
            var6.floatValue10 = var6.floatValue8 - floatValue4;
            var6.flag2 = kJ1NiqepD(floatValue3, var6.floatValue7);
            var6.flag3 = kJ1NiqepD(floatValue4, var6.floatValue8);
            var6.flag4 = Math.abs(var6.floatValue7) < 0.035F && Math.abs(var6.floatValue8) < 0.035F;
            var6.floatValue11 = (var5.forward() ? 1.0F : 0.0F) - (var5.backward() ? 1.0F : 0.0F);
            var6.floatValue12 = (var5.left() ? 1.0F : 0.0F) - (var5.right() ? 1.0F : 0.0F);
            var6.flag5 = var5.jump();
            var6.flag6 = var5.sneak();
            var6.flag7 = var5.sprint() || W8byXpDp().player.isSprinting();
            var6.flag8 = W8byXpDp().player.isOnGround();
            var6.doubleValue4 = var4.x;
            var6.doubleValue5 = var4.y;
            var6.doubleValue6 = var4.z;
            var6.doubleValue7 = Math.hypot(var4.x, var4.z);
            var6.doubleValue8 = var4.y - doubleValue;
            var6.doubleValue9 = W8byXpDp().player.distanceTo(livingEntity);
            var6.doubleValue10 = livingEntity.getY() - W8byXpDp().player.getY();
            Vec3d var8 = jgNIdY9(livingEntity);
            var6.doubleValue11 = var8.x;
            var6.doubleValue12 = var8.y;
            var6.doubleValue13 = var8.z;
            var6.doubleValue14 = Math.hypot(var8.x, var8.z);
            var6.flag9 = flag3;
            var6.flag10 = flag3 && hOJcTUNamDESUIG.check4(var2, var3, W8byXpDp().player.distanceTo(livingEntity) + 1.0, livingEntity, true);
            var6.intValue2 = flag3 ? intValue3 : -1;
            var6.timestamp = flag3 ? timestamp2 : -1L;
            var6.floatValue13 = W8byXpDp().player.getAttackCooldownProgress(0.5F);
            var6.flag11 = W8byXpDp().player.handSwinging;
            var6.floatValue14 = W8byXpDp().player.handSwingProgress;
            var6.intValue3 = livingEntity.hurtTime;
            aiRotationTrainerState.items.add(var6);
            TzVEgJrULat(var6.floatValue7, var6.floatValue8, false);
            if (var6.flag9) {
               lZo9avB4(
                  String.format(
                     Locale.ROOT,
                     "%s point=(%.2f,%.2f,%.2f) dist=%.2f yawOff=%.2f pitchOff=%.2f int=%dt/%dms",
                     var6.flag10 ? "HIT" : "MISS",
                     var6.doubleValue,
                     var6.doubleValue2,
                     var6.doubleValue3,
                     var6.doubleValue9,
                     var6.floatValue5,
                     var6.floatValue6,
                     var6.intValue2,
                     var6.timestamp
                  ),
                  true
               );
            } else if ((var6.intValue & 7) == 0) {
               lZo9avB4(
                  String.format(
                     Locale.ROOT,
                     cAyujzNKropfjv.PpA7vmPvkL6e(
                        "gn7g1f+RsLrldzwHRlFjKcbuL1VbR0a8s+yPobTihYges/v+Yhe1SFzVOQV4i5iGXRfD+NU2mSbo42mh51xwdglXhIRbYrzZrAPQF2ExwHsyaSYfN+FcqvM="
                     ),
                     var6.intValue,
                     var6.doubleValue,
                     var6.doubleValue2,
                     var6.floatValue7,
                     var6.floatValue8,
                     var6.doubleValue7,
                     var6.doubleValue9,
                     var6.flag8,
                     var6.flag7
                  ),
                  true
               );
            }

            flag3 = false;
            intValue3 = -1;
            timestamp2 = -1L;
            floatValue = var2;
            floatValue2 = var3;
            floatValue3 = var6.floatValue7;
            floatValue4 = var6.floatValue8;
            doubleValue = var4.y;
            intValue++;
            if ((intValue & 15) == 0) {
               SIUoTwjdH5("AI recording: " + aiRotationTrainerState.items.size() + " frames");
            }
         }
      }
   }

   public static float getFloatValue19() {
      return floatValue19;
   }

   public static synchronized String resolve4() {
      if (flag) {
         return "Сначала завершите запись командой .ai stop.";
      }

      if (flag6) {
         return "Обучение уже идёт. Дождитесь завершения.";
      }

      pIVkvUooooKIK var0 = QvyAMwb9ht();
      if (var0 != null && var0.items != null && var0.items.size() >= 16) {
         FFe9jq(var0);
         List var1 = var0.items;
         int var2 = var1.size();
         float[] var3 = new float[var2];
         float[] var4 = new float[var2];

         for (int var5 = 0; var5 < var2; var5++) {
            VWR9fPimURa2X1m var6 = (VWR9fPimURa2X1m)var1.get(var5);
            var3[var5] = var6 == null ? 0.0F : var6.floatValue7;
            var4[var5] = var6 == null ? 0.0F : var6.floatValue8;
         }

         float[] var34 = XMdJoq2X(var3, 2);
         float[] var35 = XMdJoq2X(var4, 2);
         float[] var7 = new float[var2];
         int var8 = 0;

         for (int var9 = 0; var9 < var2; var9++) {
            VWR9fPimURa2X1m var10 = (VWR9fPimURa2X1m)var1.get(var9);
            if (var10 != null) {
               var7[var8++] = (float)var10.doubleValue9;
            }
         }

         float[] var36 = Arrays.copyOf(var7, var8);
         Arrays.sort(var36);
         float var37 = a5rjs49R(var36, 0.34F);
         float var11 = a5rjs49R(var36, 0.67F);
         float var12 = var37;
         float var13 = var11 <= var37 ? var37 + 0.5F : var11;
         int var14 = 0;
         int var15 = 0;
         int var16 = 0;
         float var17 = 0.0F;

         for (VWR9fPimURa2X1m var19 : (List<VWR9fPimURa2X1m>) (Object) var1) {
            if (var19 != null && var19.flag9) {
               var14++;
               if (var19.flag10) {
                  var15++;
               } else {
                  var16++;
                  var17 += Math.abs(var19.floatValue5) + Math.abs(var19.floatValue6);
               }
            }
         }

         float var38 = var14 > 0 ? (float)(var14 - var15) / var14 : 0.0F;
         float var39 = var16 > 0 ? var17 / var16 : 0.0F;
         float var20 = var0.floatValue;
         ArrayList var21 = new ArrayList();
         ArrayList var22 = new ArrayList();

         for (int var23 = 0; var23 < 3; var23++) {
            var21.add(new ArrayList());
            var22.add(new ArrayList());
         }

         for (int var40 = 0; var40 < var2; var40++) {
            VWR9fPimURa2X1m var24 = (VWR9fPimURa2X1m)var1.get(var40);
            if (var24 != null) {
               int var25 = WyedQQRwL(var24.doubleValue9, var12, var13);
               ((List)var21.get(var25)).add(var3[var40] - var34[var40]);
               ((List)var22.get(var25)).add(var4[var40] - var35[var40]);
            }
         }

         ArrayList var41 = new ArrayList();
         ArrayList var42 = new ArrayList();

         for (int var43 = 0; var43 < var2 - 1; var43++) {
            VWR9fPimURa2X1m var26 = (VWR9fPimURa2X1m)var1.get(var43);
            VWR9fPimURa2X1m var27 = (VWR9fPimURa2X1m)var1.get(var43 + 1);
            if (var26 != null && var27 != null) {
               float var28 = MathHelper.wrapDegrees(var26.floatValue3 - var26.floatValue);
               float var29 = var26.floatValue4 - var26.floatValue2;
               float var30 = 0.0F;
               float var31 = 0.0F;
               if (var43 >= 1) {
                  VWR9fPimURa2X1m var32 = (VWR9fPimURa2X1m)var1.get(var43 - 1);
                  if (var32 != null) {
                     var30 = var32.floatValue7;
                     var31 = var32.floatValue8;
                  }
               }

               float[] var51 = new float[16];
               fzV0KYBWc(
                  var51,
                  var28,
                  var29,
                  var26.floatValue7,
                  var26.floatValue8,
                  var30,
                  var31,
                  var26.doubleValue9,
                  var26.doubleValue10,
                  var26.doubleValue7,
                  var26.doubleValue14,
                  var26.doubleValue11,
                  var26.doubleValue13,
                  var26.flag8,
                  var26.flag7,
                  var26.floatValue13,
                  var26.intValue3
               );
               float[] var33 = new float[]{
                  MathHelper.clamp(var3[var43 + 1] / 30.0F, -1.0F, 1.0F), MathHelper.clamp(var4[var43 + 1] / 30.0F, -1.0F, 1.0F)
               };
               var41.add(var51);
               var42.add(var33);
            }
         }

         if (var41.size() < 8) {
            return "Слишком мало пар для обучения.";
         }

         float[][] var44 = (float[][]) (Object) var41.toArray(new float[0][]);
         float[][] var45 = (float[][]) (Object) var42.toArray(new float[0][]);
         float[][] var46 = md5cdSow58eR(var21);
         float[][] var47 = md5cdSow58eR(var22);
         floats = OviZqv(var3, 160);
         floats2 = OviZqv(var4, 160);
         intValue10 = var44.length;
         floatValue17 = -1.0F;
         int var48 = MathHelper.clamp(500000 / var44.length, 300, 1500);
         String var49 = defaultValue;
         Path var50 = QAQgWzctR();
         lZo9avB4(
            String.format(
               Locale.ROOT,
               cAyujzNKropfjv.PpA7vmPvkL6e(
                  "EDWPgwF7xaeGw6UuiLHu7OdyzRXYEDL9iqev2otOhonOQX6pt0H7Jde1DpBeHNOriVrUTEGbYGsXzY77FML5So0DTX7oOBq3DtPrr+RuFdvOlnDrVLIxU1qS9IL5U4w="
               ),
               var44.length,
               var2,
               var46[0].length,
               var46[1].length,
               var46[2].length,
               var12,
               var13,
               var38 * 100.0F,
               var20,
               var48
            ),
            true
         );
         flag6 = true;
         SIUoTwjdH5("AI training: " + var44.length + " pairs");
         thread = new Thread(
            () -> {
               xebPE1LVSYyweaucH var12x = new xebPE1LVSYyweaucH(16, 48, 32, 2);

               try {
                  var12x.invoke2(var44, var45, var48, 0.002F);
                  float var13x = var12x.measure(var44, var45);
                  floatValue17 = var13x;
                  lZo9avB4("LEARN done loss=" + String.format(Locale.ROOT, "%.5f", var13x), false);
                  NamJstLiYnLQYJMf0 var14x = new NamJstLiYnLQYJMf0(16, 2, 3, var12x, var46, var47);
                  var14x.floatValue = var12;
                  var14x.floatValue2 = var13;
                  var14x.floatValue3 = var20;
                  var14x.floatValue4 = var38;
                  var14x.floatValue5 = var39;
                  boolean var15x = var14x.check2(var50);
                  synchronized (AaIaeWV9fwmjabWI.class) {
                     if (var15x && var49.equals(defaultValue)) {
                        aiRotationDataset = var14x;
                        flag5 = true;
                     }
                  }

                  SIUoTwjdH5(
                     var15x
                        ? "AI brain ready (loss " + String.format(Locale.ROOT, "%.4f", var13x) + ")"
                        : "AI train save failed"
                  );
               } catch (Throwable var23x) {
                  SIUoTwjdH5("AI train failed");
               } finally {
                  flag6 = false;
               }
            },
            "Wild-AI-Train"
         );
         thread.setDaemon(true);
         thread.start();
         return "Обучение профиля '" + var49 + "' запущено в фоне: " + var44.length + " пар, эпох: " + var48 + ".";
      } else {
         return cAyujzNKropfjv.ZIypYFh8Y8gyTu(
            "/8tXdb85tgYh0/tZ1CoN+g6torDyW5sPleeykhFJpQpUzd6MxZDbikct8/SIbtcS1jyoml3/0iP6/BLY73BkYRxD5fCIl1XyHLvJavumId750hdM2YiQiWmltKvaM+3AQVk="
         );
      }
   }

   public static double CRCMQu9(double var0, double var2) {
      return MathHelper.clamp(var0, var2, 1.0 - var2);
   }

   public static synchronized String resolve26(String var0) {
      if (flag) {
         return cAyujzNKropfjv.jwvbW7YkpjX42L(
            "16SR9zNuk8tDru1B+j983p1YRVrsvvC5lrtnVuKvueheZSO0KIPOf03s9/kZZ3Q+OgRPf83y3F+KzbNnN4H6bEZoKA+2rkOPKuqhxU6fRMUUWQVehlR67CKFBBDZZb8e/ooySQ=="
         );
      }

      defaultValue = resolve24(var0);
      xmUXmzAbB(defaultValue);
      SIUoTwjdH5("AI profile: " + defaultValue);
      return "Активный профиль: " + defaultValue;
   }

   public static void TrByWM(tWkTHKkNyjDY var0) {
      MinecraftClient var1 = MinecraftClient.getInstance();
      if (var1 != null && !var1.isOnThread()) {
         var1.execute(() -> HIzHzg31(var0));
      } else {
         HIzHzg31(var0);
      }
   }

   public static synchronized AoE3L6jZfsNi4Co getSilentAngle() {
      return silentReady ? new AoE3L6jZfsNi4Co(silentYaw, silentPitch) : null;
   }

   public static String e3UePCtzw1v(String var0) {
      return var0 != null && var0.endsWith(".json") ? var0.substring(0, var0.length() - 5) : var0;
   }

   public static float a5rjs49R(float[] var0, float var1) {
      if (var0.length == 0) {
         return 0.0F;
      }

      int var2 = MathHelper.clamp((int)(var1 * var0.length), 0, var0.length - 1);
      return var0[var2];
   }

   public static float getFloatValue18() {
      return floatValue18;
   }

   public static boolean kJ1NiqepD(float var0, float var1) {
      return Math.abs(var0) > 0.02F && Math.abs(var1) > 0.02F && Math.signum(var0) != Math.signum(var1);
   }

   public static double kCqsTKNvHt(double var0, double var2, double var4, double var6) {
      double var8 = var4 - var2;
      return var8 <= 1.0E-6 ? 0.5 : CRCMQu9((var0 - var2) / var8, var6);
   }

   public static Vec3d jgNIdY9(LivingEntity var0) {
      Vec3d var1 = var0.getVelocity();
      Vec3d var2 = new Vec3d(var0.getX() - var0.lastX, var0.getY() - var0.lastY, var0.getZ() - var0.lastZ);
      return var2.lengthSquared() > var1.lengthSquared() ? var2 : var1;
   }

   public static synchronized String resolve() {
      if (W8byXpDp().player != null && W8byXpDp().world != null) {
         flag = true;
         flag2 = false;
         aiRotationTrainerState = new pIVkvUooooKIK();
         aiRotationTrainerState.timestamp = System.currentTimeMillis();
         aiRotationTrainerState.floatValue = grahyYnKx();
         livingEntity = null;
         flag3 = false;
         flag4 = false;
         intValue = 0;
         intValue2 = -1;
         intValue3 = -1;
         timestamp = 0L;
         timestamp2 = -1L;
         intValue6 = 0;
         floatValue = W8byXpDp().player.getYaw();
         floatValue2 = W8byXpDp().player.getPitch();
         floatValue3 = 0.0F;
         floatValue4 = 0.0F;
         doubleValue = W8byXpDp().player.getVelocity().y;
         lZo9avB4(
            "TRAIN start profile="
               + defaultValue
               + " sens="
               + String.format(Locale.ROOT, "%.3f", aiRotationTrainerState.floatValue),
            false
         );
         SIUoTwjdH5("AI recording: waiting target");
         return "Запись начата в профиль '" + defaultValue + "'. Ударьте игрока, моба или WildBot.";
      } else {
         return "Игрок не готов.";
      }
   }

   public static float getFloatValue17() {
      return floatValue17;
   }

   public static synchronized tlYQTznmAeWs resolve7() {
      tlYQTznmAeWs var0 = new tlYQTznmAeWs();
      var0.text = defaultValue;
      pIVkvUooooKIK var1 = QvyAMwb9ht();
      if (var1 != null && var1.items != null && var1.items.size() >= 4) {
         FFe9jq(var1);
         List var2 = var1.items;
         int var3 = var2.size();
         var0.intValue = var3;
         var0.intValue2 = lgMgobuFG(var2);
         var0.floatValue2 = var1.floatValue;
         int var4 = 0;

         for (VWR9fPimURa2X1m var6 : (List<VWR9fPimURa2X1m>) (Object) var2) {
            if (var6 != null && var6.flag9 && var6.flag10) {
               var4++;
            }
         }

         var0.intValue3 = var4;
         var0.intValue4 = Math.max(0, var0.intValue2 - var4);
         var0.floatValue = var0.intValue2 > 0 ? (float)var0.intValue4 / var0.intValue2 : 0.0F;
         float[] var31 = new float[var3];
         int var32 = 0;
         float var7 = Float.MAX_VALUE;
         float var8 = 0.0F;

         for (VWR9fPimURa2X1m var10 : (List<VWR9fPimURa2X1m>) (Object) var2) {
            if (var10 != null) {
               float var11 = (float)var10.doubleValue9;
               var31[var32++] = var11;
               if (var11 < var7) {
                  var7 = var11;
               }

               if (var11 > var8) {
                  var8 = var11;
               }
            }
         }

         float[] var33 = Arrays.copyOf(var31, var32);
         Arrays.sort(var33);
         var0.floatValue5 = a5rjs49R(var33, 0.34F);
         var0.floatValue6 = a5rjs49R(var33, 0.67F);
         if (var0.floatValue6 <= var0.floatValue5) {
            var0.floatValue6 = var0.floatValue5 + 0.5F;
         }

         var0.floatValue3 = var7 == Float.MAX_VALUE ? 0.0F : var7;
         var0.floatValue4 = var8;
         byte var34 = 20;
         var0.intValue5 = var34;
         float[] var35 = new float[var34];
         int[] var12 = new int[var34];
         byte var13 = 21;
         var0.ints2 = new int[var13];
         var0.ints3 = new int[var13];
         var0.floatValue8 = 25.0F;
         float var14 = var0.floatValue4 - var0.floatValue3;
         if (var14 < 0.001F) {
            var14 = 1.0F;
         }

         for (VWR9fPimURa2X1m var16 : (List<VWR9fPimURa2X1m>) (Object) var2) {
            if (var16 != null) {
               int var17 = WyedQQRwL(var16.doubleValue9, var0.floatValue5, var0.floatValue6);
               var0.ints[var17]++;
               float var18 = Math.abs(var16.floatValue7) + Math.abs(var16.floatValue8);
               int var19 = MathHelper.clamp((int)(((float)var16.doubleValue9 - var0.floatValue3) / var14 * var34), 0, var34 - 1);
               var35[var19] += var18;
               var12[var19]++;
               var0.ints2[P2gohdpVQv(var16.floatValue7, var0.floatValue8, var13)]++;
               var0.ints3[P2gohdpVQv(var16.floatValue8, var0.floatValue8, var13)]++;
               if (Math.abs(var16.floatValue7) > 8.0F) {
                  var0.intValue8++;
               } else {
                  var0.intValue9++;
               }
            }
         }

         var0.floats = new float[var34];
         float var36 = 0.0F;

         for (int var37 = 0; var37 < var34; var37++) {
            var0.floats[var37] = var12[var37] > 0 ? var35[var37] / var12[var37] : 0.0F;
            if (var0.floats[var37] > var36) {
               var36 = var0.floats[var37];
            }
         }

         var0.floatValue7 = var36;
         int var38 = 1;
         int var39 = 1;

         for (int var40 = 0; var40 < var13; var40++) {
            if (var0.ints2[var40] > var38) {
               var38 = var0.ints2[var40];
            }

            if (var0.ints3[var40] > var39) {
               var39 = var0.ints3[var40];
            }
         }

         var0.intValue6 = var38;
         var0.intValue7 = var39;
         float[] var41 = new float[var3];
         float[] var42 = new float[var3];

         for (int var20 = 0; var20 < var3; var20++) {
            VWR9fPimURa2X1m var21 = (VWR9fPimURa2X1m)var2.get(var20);
            var41[var20] = var21 == null ? 0.0F : var21.floatValue7;
            var42[var20] = var21 == null ? 0.0F : var21.floatValue8;
         }

         var0.floats2 = OviZqv(var41, 160);
         var0.floats3 = OviZqv(var42, 160);
         NamJstLiYnLQYJMf0 var43 = NamJstLiYnLQYJMf0.resolve(QAQgWzctR());
         if (var43 != null && var43.check(16, 2)) {
            var0.flag2 = true;
            var0.floatValue9 = floatValue17;
            float[] var44 = new float[var3];
            float[] var22 = new float[var3];
            float[] var23 = new float[16];

            for (int var24 = 0; var24 < var3 - 1; var24++) {
               VWR9fPimURa2X1m var25 = (VWR9fPimURa2X1m)var2.get(var24);
               if (var25 != null) {
                  float var26 = MathHelper.wrapDegrees(var25.floatValue3 - var25.floatValue);
                  float var27 = var25.floatValue4 - var25.floatValue2;
                  float var28 = 0.0F;
                  float var29 = 0.0F;
                  if (var24 >= 1) {
                     VWR9fPimURa2X1m var30 = (VWR9fPimURa2X1m)var2.get(var24 - 1);
                     if (var30 != null) {
                        var28 = var30.floatValue7;
                        var29 = var30.floatValue8;
                     }
                  }

                  fzV0KYBWc(
                     var23,
                     var26,
                     var27,
                     var25.floatValue7,
                     var25.floatValue8,
                     var28,
                     var29,
                     var25.doubleValue9,
                     var25.doubleValue10,
                     var25.doubleValue7,
                     var25.doubleValue14,
                     var25.doubleValue11,
                     var25.doubleValue13,
                     var25.flag8,
                     var25.flag7,
                     var25.floatValue13,
                     var25.intValue3
                  );
                  float[] var45 = var43.aiRotationNeuralNetwork.resolve(var23);
                  var44[var24] = var45[0] * 30.0F;
                  var22[var24] = var45[1] * 30.0F;
               }
            }

            var0.floats4 = OviZqv(var44, 160);
            var0.floats5 = OviZqv(var22, 160);
         }

         var0.flag = true;
         return var0;
      } else {
         var0.flag = false;
         return var0;
      }
   }

   public static synchronized String createProfile(String var0) {
      if (flag) {
         return cAyujzNKropfjv.Uq9k9eUX(
            "Qqcgw0RyxaD6oo+X64Vkp6jMaw/wuUCZUxrI4LZQdt7Lq5Et84W2TZ+Shn7M3za7tyxq9L05+40rclK1+5/aJXhM4AZM1W/Eknu9QpguoEi5KDr4wy/RdQdkxkw1E9WPQdhFF9l1RtmiNg=="
         );
      }

      String var1 = resolve24(var0);
      if (!xmUXmzAbB(var1)) {
         return "Не удалось создать профиль '" + var1 + "'.";
      }

      defaultValue = var1;
      SIUoTwjdH5("AI profile created: " + defaultValue);
      return "Профиль '" + defaultValue + "' создан и выбран.";
   }

   public static Path QAQgWzctR() {
      return TeGTALjIZvF().resolve(resolve24(defaultValue) + ".json");
   }

   public static int P2gohdpVQv(float var0, float var1, int var2) {
      float var3 = (var0 + var1) / (2.0F * var1);
      return MathHelper.clamp((int)(var3 * var2), 0, var2 - 1);
   }

   private static float[] OviZqv(float[] var0, int var1) {
      float[] var2 = new float[var1];
      int var3 = var0.length;
      if (var3 == 0) {
         return var2;
      }

      for (int var4 = 0; var4 < var1; var4++) {
         int var5 = (int)((long)var4 * var3 / var1);
         if (var5 >= var3) {
            var5 = var3 - 1;
         }

         var2[var4] = var0[var5];
      }

      return var2;
   }

   public static float[] getFloats2() {
      return floats2;
   }

   public static float klNWOV2eZ(float var0, float var1) {
      if (Math.abs(var1) < 18.0F) {
         return var0;
      }

      boolean var2 = Math.signum(var0) != Math.signum(var1);
      boolean var3 = Math.abs(var0) < 1.0F;
      return !var2 && !var3 ? var0 : MathHelper.clamp(var1 * 0.5F, -35.0F, 35.0F);
   }

   public static void FFe9jq(pIVkvUooooKIK var0) {
      int var1 = var0.intValue;
      var0.intValue = 3;
      if (var0.items == null) {
         var0.items = new ArrayList<>();
      }

      if (var1 < 2) {
         for (VWR9fPimURa2X1m var3 : var0.items) {
            if (var3 != null) {
               var3.flag = false;
            }
         }
      }

      if (var1 < 3) {
         float var8 = 0.0F;
         float var9 = 0.0F;
         double var4 = 0.0;

         for (VWR9fPimURa2X1m var7 : var0.items) {
            if (var7 != null) {
               var7.floatValue9 = var7.floatValue7 - var8;
               var7.floatValue10 = var7.floatValue8 - var9;
               var7.doubleValue8 = var7.doubleValue5 - var4;
               var7.flag2 = kJ1NiqepD(var8, var7.floatValue7);
               var7.flag3 = kJ1NiqepD(var9, var7.floatValue8);
               var7.flag4 = Math.abs(var7.floatValue7) < 0.035F && Math.abs(var7.floatValue8) < 0.035F;
               if (var7.timestamp <= 0L && var7.intValue2 > 0) {
                  var7.timestamp = var7.intValue2 * 50L;
               }

               var8 = var7.floatValue7;
               var9 = var7.floatValue8;
               var4 = var7.doubleValue5;
            }
         }
      }

      var0.intValue2 = var0.items.size();
      var0.intValue3 = lgMgobuFG(var0.items);
   }

   private static float[] XMdJoq2X(float[] var0, int var1) {
      int var2 = var0.length;
      float[] var3 = new float[var2];

      for (int var4 = 0; var4 < var2; var4++) {
         int var5 = Math.max(0, var4 - var1);
         int var6 = Math.min(var2 - 1, var4 + var1);
         float var7 = 0.0F;

         for (int var8 = var5; var8 <= var6; var8++) {
            var7 += var0[var8];
         }

         var3[var4] = var7 / (var6 - var5 + 1);
      }

      return var3;
   }

   public static void QxLPoCdIn() {
      floatValue9 = 0.0F;
      floatValue10 = 0.0F;
      floatValue11 = 0.0F;
      floatValue12 = 0.0F;
      floatValue13 = 0.0F;
      floatValue14 = 0.0F;
      intValue8 = 0;
      floatValue15 = 0.0F;
      floatValue16 = 0.0F;

      for (int var0 = 0; var0 < INTS.length; var0++) {
         INTS[var0] = 0;
      }
   }

   public static Path TeGTALjIZvF() {
      return resolve13().resolve("models");
   }

   public static int getIntValue10() {
      return intValue10;
   }

   public static synchronized boolean check3() {
      if (!flag2 || flag) {
         return false;
      } else if (flag5 && aiRotationDataset != null) {
         return W8byXpDp().player != null && W8byXpDp().player.getAttackCooldownProgress(0.0F) >= 0.9F;
      } else if (aiRotationTrainerState2 == null) {
         return false;
      } else {
         return intValue6 == 0
            ? W8byXpDp().player != null && W8byXpDp().player.getAttackCooldownProgress(0.0F) >= 0.92F
            : flag4 && System.currentTimeMillis() >= timestamp4;
      }
   }

   public static boolean check2() {
      return DXYNNVmMjkKW();
   }

   public static boolean UDfWDkQf() {
      try {
         FFe9jq(aiRotationTrainerState);
         Path var0 = uqynNiohW();
         Files.createDirectories(var0.getParent());

         try (BufferedWriter var1 = Files.newBufferedWriter(var0, StandardCharsets.UTF_8)) {
            GSON.toJson(aiRotationTrainerState, var1);
         }

         return true;
      } catch (Throwable var6) {
         return false;
      }
   }

   public static String resolve12() {
      return ATOMIC_REFERENCE.get().text();
   }

   public static synchronized String resolve28() {
      List var0 = resolve27();
      return var0.isEmpty()
         ? "Профили не найдены. Активный: " + defaultValue
         : "Профили (" + var0.size() + "): " + String.join(", ", var0) + " | активный: " + defaultValue;
   }

   public static synchronized void invoke10() {
      intValue4 = 0;
      intValue5 = Integer.MIN_VALUE;
      flag4 = false;
      timestamp3 = 0L;
      timestamp4 = 0L;
      aiRotationTrainerState2 = null;
      clearSilent();
      QxLPoCdIn();
      LWlfzrKr();
   }

   public static boolean isFlag6() {
      return flag6;
   }

   public static synchronized String resolve3() {
      if (flag) {
         return "Сначала завершите запись командой .ai stop.";
      }

      NamJstLiYnLQYJMf0 var0 = NamJstLiYnLQYJMf0.resolve(QAQgWzctR());
      boolean var1 = var0 != null && !var0.check(16, 2);
      if (var1) {
         var0 = null;
      }

      pIVkvUooooKIK var2 = QvyAMwb9ht();
      boolean var3 = var2 != null && var2.items != null && !var2.items.isEmpty();
      if (var0 == null && !var3) {
         SIUoTwjdH5("AI pattern missing");
         return var1
            ? cAyujzNKropfjv.jwvbW7YkpjX42L(
               "m5ACXUyLgAT6l8c0ZNwxHMG7LA26oxVfoRdB3Mt1oqyIOmxtX28nT8kUMgTxyAg2UHmok1MmURC/cMppYQVe1Rp0Yd8ZyIetV5LlfaBcS/knWM5JxoGxHs8W/x/W4x0="
            )
            : cAyujzNKropfjv.ZIypYFh8Y8gyTu(
               "vM5q0UOc82bub53r2toUT9vdYbWVHA0TTus36lS6mGtTde/AnPomNzNf0mRB6xfub2efqWHRICCvomAeRA7/Le66rS1eIgxaycFJsOUt0+p8gZGcomI6SgSAouM="
            );
      }

      if (var3) {
         FFe9jq(var2);
         aiRotationTrainerState = var2;
      } else {
         var2 = new pIVkvUooooKIK();
         aiRotationTrainerState = var2;
      }

      intValue7 = var2.items.size();
      intValue6 = lgMgobuFG(var2.items);
      aiRotationDataset = var0;
      flag5 = var0 != null;
      QxLPoCdIn();
      flag2 = true;
      intValue4 = 0;
      intValue5 = Integer.MIN_VALUE;
      flag4 = false;
      timestamp3 = 0L;
      timestamp4 = 0L;
      aiRotationTrainerState2 = null;
      if (flag5) {
         lZo9avB4("RUN model profile=" + defaultValue, false);
         SIUoTwjdH5("AI brain ready");
         return "Нейромодель профиля '" + defaultValue + "' запущена.";
      } else {
         lZo9avB4("RUN replay profile=" + defaultValue + " frames=" + intValue7, false);
         SIUoTwjdH5("AI ready: " + intValue7 + " frames");
         return "Воспроизведение профиля '" + defaultValue + "' запущено: " + intValue7 + " тиков (модель не обучена, .ai learn).";
      }
   }

   public static List<String> resolve27() {
      ArrayList var0 = new ArrayList();
      var0.add("default");
      if (defaultValue != null && !var0.contains(defaultValue)) {
         var0.add(defaultValue);
      }

      try {
         Path var1 = Tsmano();
         if (Files.isDirectory(var1)) {
            try (Stream var2 = Files.list(var1)) {
               ((java.util.stream.Stream<java.nio.file.Path>)(Object)var2).filter(var0x -> Files.isRegularFile(var0x) && var0x.getFileName().toString().endsWith(".json"))
                  .forEach(var1x -> {
                     String var2x = e3UePCtzw1v(var1x.getFileName().toString());
                     if (!var0.contains(var2x)) {
                        var0.add(var2x);
                     }
                  });
            }
         }

         Path var11 = TeGTALjIZvF();
         if (Files.isDirectory(var11)) {
            try (Stream var3 = Files.list(var11)) {
               ((java.util.stream.Stream<java.nio.file.Path>)(Object)var3).filter(var0x -> Files.isRegularFile(var0x) && var0x.getFileName().toString().endsWith(".json"))
                  .forEach(var1x -> {
                     String var2x = e3UePCtzw1v(var1x.getFileName().toString());
                     if (!var0.contains(var2x)) {
                        var0.add(var2x);
                     }
                  });
            }
         }
      } catch (Throwable var10) {
      }

      var0.sort((Object a, Object b) -> ((String) a).compareToIgnoreCase((String) b));
      return var0;
   }

   public static tWkTHKkNyjDY resolve11() {
      return ATOMIC_REFERENCE.get();
   }

   public static synchronized void invoke3(LivingEntity var0) {
      if (flag2 && !flag && W8byXpDp().player != null && W8byXpDp().world != null && var0 != null) {
         if (flag5 && aiRotationDataset != null) {
            invoke6(var0);
         } else if (aiRotationTrainerState.items != null && !aiRotationTrainerState.items.isEmpty()) {
            if (intValue5 != var0.getId()) {
               intValue5 = var0.getId();
               intValue4 = ThreadLocalRandom.current().nextInt(aiRotationTrainerState.items.size());
               flag4 = false;
               timestamp3 = 0L;
               timestamp4 = 0L;
               LWlfzrKr();
            }

            VWR9fPimURa2X1m var1 = aiRotationTrainerState.items.get(intValue4);
            aiRotationTrainerState2 = var1;
            if (var1.flag9 && !flag4) {
               flag4 = true;
               long var2 = y8sQ5loY(var1);
               timestamp4 = timestamp3 == 0L ? System.currentTimeMillis() : timestamp3 + var2;
            }

            Vec3d var22 = bYlO7mr(var0, var1);
            vDSkQZjtar var3 = RPIo4POW(var22);
            if (var3 == null) {
               jeNwunVHHl();
            } else {
               float[] var4 = BtgqgAYIXzT0();
               float var5 = var4[0];
               float var6 = var4[1];
               boolean var7 = hOJcTUNamDESUIG.check4(
                  W8byXpDp().player.getYaw(),
                  W8byXpDp().player.getPitch(),
                  Math.max(8.0, W8byXpDp().player.distanceTo(var0) + 1.0),
                  var0,
                  true
               );
               float var8 = var7 ? 0.85F : 0.3F;
               float var9 = Math.abs(var1.floatValue7) + Math.abs(var1.floatValue8);
               float var10 = 0.09F + var9 * 0.05F;
               float var11 = nhBggFBfMlM4(var10, true);
               float var12 = nhBggFBfMlM4(var10, false);
               float var13 = MathHelper.clamp(var1.floatValue5 * var8 + var11, -12.0F, 12.0F);
               float var14 = MathHelper.clamp(var1.floatValue6 * var8 + var12, -8.0F, 8.0F);
               floatValue7 = floatValue7 + (var13 - floatValue7) * 0.3F;
               floatValue8 = floatValue8 + (var14 - floatValue8) * 0.3F;
               float var15 = var3.floatValue + floatValue7;
               float var16 = MathHelper.clamp(var3.floatValue2 + floatValue8, -90.0F, 90.0F);
               vDSkQZjtar var17 = new vDSkQZjtar(var15, var16);
               float var18;
               float var19;
               if (var7) {
                  var18 = Math.max(0.45F, keoXxe(var1.floatValue7, var1.flag4));
                  var19 = Math.max(0.45F, keoXxe(var1.floatValue8, var1.flag4));
               } else {
                  float var20 = Math.abs(MathHelper.wrapDegrees(var15 - var5));
                  float var21 = Math.abs(var16 - var6);
                  var18 = Math.min(var20, 38.0F);
                  var19 = Math.min(var21, 24.0F);
               }

               HuAIWIMr(var17, var18, var19);
               jeNwunVHHl();
               if ((intValue4 & 15) == 0) {
                  SIUoTwjdH5("AI replay: " + intValue4 + "/" + aiRotationTrainerState.items.size());
               }
            }
         }
      }
   }

   public static int lgMgobuFG(List<VWR9fPimURa2X1m> var0) {
      int var1 = 0;
      if (var0 != null) {
         for (VWR9fPimURa2X1m var3 : var0) {
            if (var3 != null && var3.flag9) {
               var1++;
            }
         }
      }

      return var1;
   }

   public static boolean isFlag7() {
      return flag7;
   }

   public static boolean check() {
      return flag5 && aiRotationDataset != null;
   }

   public static synchronized void clearSilent() {
      silentReady = false;
   }

   public static MinecraftClient W8byXpDp() {
      return MinecraftClient.getInstance();
   }

   public static int getIntValue9() {
      return intValue9;
   }

   public static float getFloatValue20() {
      return floatValue20;
   }

   public static void jeNwunVHHl() {
      intValue4++;
      if (intValue4 >= aiRotationTrainerState.items.size()) {
         intValue4 = 0;
         LWlfzrKr();
      }
   }

   public static float grahyYnKx() {
      try {
         return ((Double)W8byXpDp().options.getMouseSensitivity().getValue()).floatValue();
      } catch (Throwable var1) {
         return -1.0F;
      }
   }

   public static float keoXxe(float var0, boolean var1) {
      float var2 = Math.abs(var0);
      return var1 ? 0.0F : var2;
   }

   public static Path resolve13() {
      MinecraftClient var0 = MinecraftClient.getInstance();
      return var0.runDirectory.toPath().resolve("polaris").resolve("AI");
   }
}
