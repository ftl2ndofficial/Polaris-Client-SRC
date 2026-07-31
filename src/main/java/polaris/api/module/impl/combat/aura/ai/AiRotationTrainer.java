package polaris.api.module.impl.combat.aura.ai;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.Reader;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.nio.file.attribute.FileAttribute;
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
import polaris.api.module.impl.combat.AuraModule;
import polaris.api.module.impl.combat.aura.Angle;
import polaris.api.module.impl.combat.aura.AngleConnection;
import polaris.api.module.impl.combat.aura.ai.AiRotationDataset;
import polaris.api.module.impl.combat.aura.ai.AiRotationNeuralNetwork;
import polaris.api.module.impl.combat.aura.ai.AiRotationStatus;
import polaris.api.module.impl.combat.aura.ai.AiRotationTelemetry;
import polaris.api.module.impl.combat.aura.ai.EntityRaycastUtils;
import polaris.api.module.impl.combat.aura.ai.PlayerPoseUtils;
import polaris.utils.modules.warden.rotation.Rotation;
import polaris.utils.string.chat.ChatMessage;

public final class AiRotationTrainer {
    private static final int INT_VALUE = 3;
    private static final double DOUBLE_VALUE = 8.0;
    private static final double DOUBLE_VALUE_2 = 0.14;
    private static final double DOUBLE_VALUE_3 = 0.08;
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private static final AtomicReference<AiRotationStatus> ATOMIC_REFERENCE = new AtomicReference<AiRotationStatus>(AiRotationStatus.idle());
    private static final CopyOnWriteArrayList<Consumer<AiRotationStatus>> COPY_ON_WRITE_ARRAY_LIST = new CopyOnWriteArrayList();
    private static volatile AiRotationTrainerState aiRotationTrainerState = new AiRotationTrainerState();
    private static LivingEntity livingEntity;
    private static boolean flag;
    private static boolean flag2;
    private static boolean flag3;
    private static boolean flag4;
    private static int intValue;
    private static int intValue2;
    private static int intValue3;
    private static long timestamp;
    private static long timestamp2;
    private static int intValue4;
    private static int intValue5;
    private static long timestamp3;
    private static long timestamp4;
    private static int intValue6;
    private static int intValue7;
    private static float floatValue;
    private static float floatValue2;
    private static float floatValue3;
    private static float floatValue4;
    private static double doubleValue;
    private static AiRotationTrainerState2 aiRotationTrainerState2;
    private static final float FLOAT_VALUE = 0.85f;
    private static final float FLOAT_VALUE_2 = 0.3f;
    private static final float FLOAT_VALUE_3 = 0.09f;
    private static final float FLOAT_VALUE_4 = 0.05f;
    private static final float FLOAT_VALUE_5 = 0.35f;
    private static final float FLOAT_VALUE_6 = 1.5f;
    private static final float FLOAT_VALUE_7 = 0.45f;
    private static final float FLOAT_VALUE_8 = 38.0f;
    private static final float FLOAT_VALUE_9 = 24.0f;
    private static final float FLOAT_VALUE_10 = 12.0f;
    private static final float FLOAT_VALUE_11 = 8.0f;
    private static final float FLOAT_VALUE_12 = 0.3f;
    private static float floatValue5;
    private static float floatValue6;
    private static float floatValue7;
    private static float floatValue8;
    private static String defaultValue;
    private static final int INT_VALUE_2 = 16;
    private static final int INT_VALUE_3 = 2;
    private static final int INT_VALUE_4 = 48;
    private static final int INT_VALUE_5 = 32;
    private static final int INT_VALUE_6 = 2;
    private static final int INT_VALUE_7 = 3;
    private static final float FLOAT_VALUE_13 = 180.0f;
    private static final float FLOAT_VALUE_14 = 90.0f;
    private static final float FLOAT_VALUE_15 = 30.0f;
    private static final float FLOAT_VALUE_16 = 6.0f;
    private static final float FLOAT_VALUE_17 = 3.0f;
    private static final float FLOAT_VALUE_18 = 0.6f;
    private static final float FLOAT_VALUE_19 = 10.0f;
    private static final float FLOAT_VALUE_20 = 0.55f;
    private static final float FLOAT_VALUE_21 = 35.0f;
    private static final float FLOAT_VALUE_22 = 18.0f;
    private static final float FLOAT_VALUE_23 = 0.5f;
    private static final float[] FLOATS;
    private static volatile AiRotationDataset aiRotationDataset;
    private static volatile boolean flag5;
    private static volatile boolean flag6;
    private static Thread thread;
    private static float floatValue9;
    private static float floatValue10;
    private static float floatValue11;
    private static float floatValue12;
    private static float floatValue13;
    private static float floatValue14;
    private static int intValue8;
    private static float floatValue15;
    private static boolean silentReady;
    private static float silentYaw;
    private static float silentPitch;
    private static float floatValue16;
    private static final int[] INTS;
    private static final int INT_VALUE_8 = 160;
    private static final float[] FLOATS_2;
    private static final float[] FLOATS_3;
    private static int intValue9;
    private static volatile boolean flag7;
    private static volatile float[] floats;
    private static volatile float[] floats2;
    private static volatile float floatValue17;
    private static volatile int intValue10;
    private static volatile float floatValue18;
    private static volatile float floatValue19;
    private static volatile float floatValue20;
    private static volatile long timestamp5;
    private static int intValue11;

    private AiRotationTrainer() {
    }

    private static MinecraftClient mc() {
        return MinecraftClient.getInstance();
    }

    private static PlayerInput resolvePlayerInput() {
        if (AiRotationTrainer.mc().player == null) {
            return new PlayerInput(false, false, false, false, false, false, false);
        }
        if (AiRotationTrainer.mc().player.input != null && AiRotationTrainer.mc().player.input.playerInput != null) {
            return AiRotationTrainer.mc().player.input.playerInput;
        }
        return new PlayerInput(AiRotationTrainer.mc().options.forwardKey.isPressed(), AiRotationTrainer.mc().options.backKey.isPressed(), AiRotationTrainer.mc().options.leftKey.isPressed(), AiRotationTrainer.mc().options.rightKey.isPressed(), AiRotationTrainer.mc().options.jumpKey.isPressed(), AiRotationTrainer.mc().options.sneakKey.isPressed(), AiRotationTrainer.mc().options.sprintKey.isPressed());
    }

    public static synchronized String resolve() {
        if (AiRotationTrainer.mc().player != null && AiRotationTrainer.mc().world != null) {
            flag = true;
            flag2 = false;
            aiRotationTrainerState = new AiRotationTrainerState();
            AiRotationTrainer.aiRotationTrainerState.timestamp = System.currentTimeMillis();
            AiRotationTrainer.aiRotationTrainerState.floatValue = AiRotationTrainer.measure3();
            livingEntity = null;
            flag3 = false;
            flag4 = false;
            intValue = 0;
            intValue2 = -1;
            intValue3 = -1;
            timestamp = 0L;
            timestamp2 = -1L;
            intValue6 = 0;
            floatValue = AiRotationTrainer.mc().player.getYaw();
            floatValue2 = AiRotationTrainer.mc().player.getPitch();
            floatValue3 = 0.0f;
            floatValue4 = 0.0f;
            doubleValue = AiRotationTrainer.mc().player.getVelocity().y;
            AiRotationTrainer.invoke8("TRAIN start profile=" + defaultValue + " sens=" + String.format(Locale.ROOT, "%.3f", Float.valueOf(AiRotationTrainer.aiRotationTrainerState.floatValue)), false);
            AiRotationTrainer.invoke16("AI recording: waiting target");
            return "\u0417\u0430\u043f\u0438\u0441\u044c \u043d\u0430\u0447\u0430\u0442\u0430 \u0432 \u043f\u0440\u043e\u0444\u0438\u043b\u044c '" + defaultValue + "'. \u0423\u0434\u0430\u0440\u044c\u0442\u0435 \u0438\u0433\u0440\u043e\u043a\u0430, \u043c\u043e\u0431\u0430 \u0438\u043b\u0438 WildBot.";
        }
        return "\u0418\u0433\u0440\u043e\u043a \u043d\u0435 \u0433\u043e\u0442\u043e\u0432.";
    }

    public static synchronized String resolve2() {
        if (flag) {
            flag = false;
            livingEntity = null;
            if (AiRotationTrainer.aiRotationTrainerState.items.isEmpty()) {
                AiRotationTrainer.invoke16("AI recording empty");
                return "\u0417\u0430\u043f\u0438\u0441\u044c \u043e\u0441\u0442\u0430\u043d\u043e\u0432\u043b\u0435\u043d\u0430: \u043f\u0430\u0442\u0442\u0435\u0440\u043d \u043f\u0443\u0441\u0442.";
            }
            if (!AiRotationTrainer.check6()) {
                AiRotationTrainer.invoke16("AI save failed");
                return "\u041d\u0435 \u0443\u0434\u0430\u043b\u043e\u0441\u044c \u0441\u043e\u0445\u0440\u0430\u043d\u0438\u0442\u044c \u043f\u0430\u0442\u0442\u0435\u0440\u043d.";
            }
            intValue7 = AiRotationTrainer.aiRotationTrainerState.items.size();
            AiRotationTrainer.invoke16("AI ready: " + intValue7 + " frames");
            return "\u041f\u0440\u043e\u0444\u0438\u043b\u044c '" + defaultValue + "' \u0441\u043e\u0445\u0440\u0430\u043d\u0451\u043d: " + intValue7 + " \u0442\u0438\u043a\u043e\u0432, \u0443\u0434\u0430\u0440\u043e\u0432: " + intValue6 + ".";
        }
        if (flag2) {
            flag2 = false;
            flag5 = false;
            flag4 = false;
            aiRotationTrainerState2 = null;
            AiRotationTrainer.clearSilent();
            AiRotationTrainer.invoke11();
            AiRotationTrainer.invoke16("AI stopped");
            return "\u0412\u043e\u0441\u043f\u0440\u043e\u0438\u0437\u0432\u0435\u0434\u0435\u043d\u0438\u0435 \u043e\u0441\u0442\u0430\u043d\u043e\u0432\u043b\u0435\u043d\u043e.";
        }
        return "AI \u0443\u0436\u0435 \u043e\u0441\u0442\u0430\u043d\u043e\u0432\u043b\u0435\u043d.";
    }

    public static synchronized String resolve3() {
        AiRotationTrainerState patternState;
        boolean hasPattern;
        boolean staleModel;
        if (flag) {
            return "\u0421\u043d\u0430\u0447\u0430\u043b\u0430 \u0437\u0430\u0432\u0435\u0440\u0448\u0438\u0442\u0435 \u0437\u0430\u043f\u0438\u0441\u044c \u043a\u043e\u043c\u0430\u043d\u0434\u043e\u0439 .ai stop.";
        }
        AiRotationDataset loadedDataset = AiRotationDataset.resolve(AiRotationTrainer.resolve22());
        boolean bl = staleModel = loadedDataset != null && !loadedDataset.check(16, 2);
        if (staleModel) {
            loadedDataset = null;
        }
        boolean bl2 = hasPattern = (patternState = AiRotationTrainer.resolve29()) != null && patternState.items != null && !patternState.items.isEmpty();
        if (loadedDataset == null && !hasPattern) {
            AiRotationTrainer.invoke16("AI pattern missing");
            return staleModel ? "\u041c\u043e\u0434\u0435\u043b\u044c \u0443\u0441\u0442\u0430\u0440\u0435\u043b\u0430 (\u043d\u043e\u0432\u044b\u0439 \u0444\u043e\u0440\u043c\u0430\u0442). \u041f\u0435\u0440\u0435\u043e\u0431\u0443\u0447\u0438\u0442\u0435: .ai learn." : "\u041d\u0435\u0442 \u043c\u043e\u0434\u0435\u043b\u0438 \u0438 \u043f\u0430\u0442\u0442\u0435\u0440\u043d\u0430. \u0421\u043d\u0430\u0447\u0430\u043b\u0430 .ai train, \u0437\u0430\u0442\u0435\u043c .ai learn.";
        }
        if (hasPattern) {
            AiRotationTrainer.invoke15(patternState);
            aiRotationTrainerState = patternState;
        } else {
            aiRotationTrainerState = patternState = new AiRotationTrainerState();
        }
        intValue7 = patternState.items.size();
        intValue6 = AiRotationTrainer.compute5(patternState.items);
        aiRotationDataset = loadedDataset;
        flag5 = loadedDataset != null;
        AiRotationTrainer.invoke11();
        flag2 = true;
        intValue4 = 0;
        intValue5 = Integer.MIN_VALUE;
        flag4 = false;
        timestamp3 = 0L;
        timestamp4 = 0L;
        aiRotationTrainerState2 = null;
        if (flag5) {
            AiRotationTrainer.invoke8("RUN model profile=" + defaultValue, false);
            AiRotationTrainer.invoke16("AI brain ready");
            return "\u041d\u0435\u0439\u0440\u043e\u043c\u043e\u0434\u0435\u043b\u044c \u043f\u0440\u043e\u0444\u0438\u043b\u044f '" + defaultValue + "' \u0437\u0430\u043f\u0443\u0449\u0435\u043d\u0430.";
        }
        AiRotationTrainer.invoke8("RUN replay profile=" + defaultValue + " frames=" + intValue7, false);
        AiRotationTrainer.invoke16("AI ready: " + intValue7 + " frames");
        return "\u0412\u043e\u0441\u043f\u0440\u043e\u0438\u0437\u0432\u0435\u0434\u0435\u043d\u0438\u0435 \u043f\u0440\u043e\u0444\u0438\u043b\u044f '" + defaultValue + "' \u0437\u0430\u043f\u0443\u0449\u0435\u043d\u043e: " + intValue7 + " \u0442\u0438\u043a\u043e\u0432 (\u043c\u043e\u0434\u0435\u043b\u044c \u043d\u0435 \u043e\u0431\u0443\u0447\u0435\u043d\u0430, .ai learn).";
    }

    public static synchronized String resolve4() {
        if (flag) {
            return "\u0421\u043d\u0430\u0447\u0430\u043b\u0430 \u0437\u0430\u0432\u0435\u0440\u0448\u0438\u0442\u0435 \u0437\u0430\u043f\u0438\u0441\u044c \u043a\u043e\u043c\u0430\u043d\u0434\u043e\u0439 .ai stop.";
        }
        if (flag6) {
            return "\u041e\u0431\u0443\u0447\u0435\u043d\u0438\u0435 \u0443\u0436\u0435 \u0438\u0434\u0451\u0442. \u0414\u043e\u0436\u0434\u0438\u0442\u0435\u0441\u044c \u0437\u0430\u0432\u0435\u0440\u0448\u0435\u043d\u0438\u044f.";
        }
        AiRotationTrainerState aiRotationTrainerState2 = AiRotationTrainer.resolve29();
        if (aiRotationTrainerState2 != null && aiRotationTrainerState2.items != null && aiRotationTrainerState2.items.size() >= 16) {
            AiRotationTrainer.invoke15(aiRotationTrainerState2);
            List<AiRotationTrainerState2> items = aiRotationTrainerState2.items;
            int intValue = items.size();
            float[] floatValues = new float[intValue];
            float[] floatValues2 = new float[intValue];
            for (int intValue2 = 0; intValue2 < intValue; ++intValue2) {
                AiRotationTrainerState2 aiRotationTrainerState22 = items.get(intValue2);
                floatValues[intValue2] = aiRotationTrainerState22 == null ? 0.0f : aiRotationTrainerState22.floatValue7;
                floatValues2[intValue2] = aiRotationTrainerState22 == null ? 0.0f : aiRotationTrainerState22.floatValue8;
            }
            float[] floatValues3 = AiRotationTrainer.resolve6(floatValues, 2);
            float[] floatValues4 = AiRotationTrainer.resolve6(floatValues2, 2);
            float[] floatValues5 = new float[intValue];
            int intValue3 = 0;
            for (int intValue4 = 0; intValue4 < intValue; ++intValue4) {
                AiRotationTrainerState2 aiRotationTrainerState23 = items.get(intValue4);
                if (aiRotationTrainerState23 == null) continue;
                floatValues5[intValue3++] = (float)aiRotationTrainerState23.doubleValue9;
            }
            float[] floatValues6 = Arrays.copyOf(floatValues5, intValue3);
            Arrays.sort(floatValues6);
            float floatValue = AiRotationTrainer.measure2(floatValues6, 0.34f);
            float floatValue2 = AiRotationTrainer.measure2(floatValues6, 0.67f);
            float floatValue3 = floatValue;
            float floatValue4 = floatValue2 <= floatValue ? floatValue + 0.5f : floatValue2;
            int intValue5 = 0;
            int intValue6 = 0;
            int intValue7 = 0;
            float floatValue5 = 0.0f;
            for (AiRotationTrainerState2 aiRotationTrainerState24 : items) {
                if (aiRotationTrainerState24 == null || !aiRotationTrainerState24.flag9) continue;
                ++intValue5;
                if (aiRotationTrainerState24.flag10) {
                    ++intValue6;
                    continue;
                }
                ++intValue7;
                floatValue5 += Math.abs(aiRotationTrainerState24.floatValue5) + Math.abs(aiRotationTrainerState24.floatValue6);
            }
            float floatValue6 = intValue5 > 0 ? (float)(intValue5 - intValue6) / (float)intValue5 : 0.0f;
            float floatValue7 = intValue7 > 0 ? floatValue5 / (float)intValue7 : 0.0f;
            float floatValue8 = aiRotationTrainerState2.floatValue;
            ArrayList<List<Float>> arrayList = new ArrayList<List<Float>>();
            ArrayList<List<Float>> arrayList2 = new ArrayList<List<Float>>();
            for (int intValue8 = 0; intValue8 < 3; ++intValue8) {
                arrayList.add(new ArrayList());
                arrayList2.add(new ArrayList());
            }
            for (int intValue9 = 0; intValue9 < intValue; ++intValue9) {
                AiRotationTrainerState2 aiRotationTrainerState25 = items.get(intValue9);
                if (aiRotationTrainerState25 == null) continue;
                int intValue10 = AiRotationTrainer.compute(aiRotationTrainerState25.doubleValue9, floatValue3, floatValue4);
                ((List)arrayList.get(intValue10)).add(Float.valueOf(floatValues[intValue9] - floatValues3[intValue9]));
                ((List)arrayList2.get(intValue10)).add(Float.valueOf(floatValues2[intValue9] - floatValues4[intValue9]));
            }
            ArrayList<float[]> arrayList3 = new ArrayList<float[]>();
            ArrayList<float[]> arrayList4 = new ArrayList<float[]>();
            for (int intValue11 = 0; intValue11 < intValue - 1; ++intValue11) {
                AiRotationTrainerState2 aiRotationTrainerState28;
                AiRotationTrainerState2 aiRotationTrainerState26 = items.get(intValue11);
                AiRotationTrainerState2 aiRotationTrainerState27 = items.get(intValue11 + 1);
                if (aiRotationTrainerState26 == null || aiRotationTrainerState27 == null) continue;
                float floatValue9 = MathHelper.wrapDegrees((float)(aiRotationTrainerState26.floatValue3 - aiRotationTrainerState26.floatValue));
                float floatValue10 = aiRotationTrainerState26.floatValue4 - aiRotationTrainerState26.floatValue2;
                float floatValue11 = 0.0f;
                float floatValue12 = 0.0f;
                if (intValue11 >= 1 && (aiRotationTrainerState28 = items.get(intValue11 - 1)) != null) {
                    floatValue11 = aiRotationTrainerState28.floatValue7;
                    floatValue12 = aiRotationTrainerState28.floatValue8;
                }
                float[] floatValues7 = new float[16];
                AiRotationTrainer.invoke9(floatValues7, floatValue9, floatValue10, aiRotationTrainerState26.floatValue7, aiRotationTrainerState26.floatValue8, floatValue11, floatValue12, aiRotationTrainerState26.doubleValue9, aiRotationTrainerState26.doubleValue10, aiRotationTrainerState26.doubleValue7, aiRotationTrainerState26.doubleValue14, aiRotationTrainerState26.doubleValue11, aiRotationTrainerState26.doubleValue13, aiRotationTrainerState26.flag8, aiRotationTrainerState26.flag7, aiRotationTrainerState26.floatValue13, aiRotationTrainerState26.intValue3);
                float[] floatValues8 = new float[]{MathHelper.clamp((float)(floatValues[intValue11 + 1] / 30.0f), (float)-1.0f, (float)1.0f), MathHelper.clamp((float)(floatValues2[intValue11 + 1] / 30.0f), (float)-1.0f, (float)1.0f)};
                arrayList3.add(floatValues7);
                arrayList4.add(floatValues8);
            }
            if (arrayList3.size() < 8) {
                return "\u0421\u043b\u0438\u0448\u043a\u043e\u043c \u043c\u0430\u043b\u043e \u043f\u0430\u0440 \u0434\u043b\u044f \u043e\u0431\u0443\u0447\u0435\u043d\u0438\u044f.";
            }
            float[][] floatValuesValues = (float[][])arrayList3.toArray((T[])new float[0][]);
            float[][] floatValuesValues2 = (float[][])arrayList4.toArray((T[])new float[0][]);
            float[][] floatValuesValues3 = AiRotationTrainer.resolve8(arrayList);
            float[][] floatValuesValues4 = AiRotationTrainer.resolve8(arrayList2);
            floats = AiRotationTrainer.resolve9(floatValues, 160);
            floats2 = AiRotationTrainer.resolve9(floatValues2, 160);
            intValue10 = floatValuesValues.length;
            floatValue17 = -1.0f;
            int intValue12 = MathHelper.clamp((int)(500000 / floatValuesValues.length), (int)300, (int)1500);
            String text = defaultValue;
            Path path2 = AiRotationTrainer.resolve22();
            AiRotationTrainer.invoke8(String.format(Locale.ROOT, "LEARN pairs=%d frames=%d buckets=[%d,%d,%d] thr=[%.2f,%.2f] miss=%.0f%% sens=%.3f epochs=%d", floatValuesValues.length, intValue, floatValuesValues3[0].length, floatValuesValues3[1].length, floatValuesValues3[2].length, Float.valueOf(floatValue3), Float.valueOf(floatValue4), Float.valueOf(floatValue6 * 100.0f), Float.valueOf(floatValue8), intValue12), true);
            flag6 = true;
            AiRotationTrainer.invoke16("AI training: " + floatValuesValues.length + " pairs");
            thread = new Thread(() -> {
                AiRotationNeuralNetwork var12x = new AiRotationNeuralNetwork(16, 48, 32, 2);
                try {
                    float var13x;
                    var12x.invoke2(floatValuesValues, floatValuesValues2, intValue12, 0.002f);
                    floatValue17 = var13x = var12x.measure(floatValuesValues, floatValuesValues2);
                    AiRotationTrainer.invoke8("LEARN done loss=" + String.format(Locale.ROOT, "%.5f", Float.valueOf(var13x)), false);
                    AiRotationDataset var14x = new AiRotationDataset(16, 2, 3, var12x, floatValuesValues3, floatValuesValues4);
                    var14x.floatValue = floatValue3;
                    var14x.floatValue2 = floatValue4;
                    var14x.floatValue3 = floatValue8;
                    var14x.floatValue4 = floatValue6;
                    var14x.floatValue5 = floatValue7;
                    boolean var15x = var14x.check2(path2);
                    Class<AiRotationTrainer> clazz = AiRotationTrainer.class;
                    synchronized (AiRotationTrainer.class) {
                        if (var15x && text.equals(defaultValue)) {
                            aiRotationDataset = var14x;
                            flag5 = true;
                        }
                        // ** MonitorExit[var16_17] (shouldn't be in output)
                        AiRotationTrainer.invoke16((String)(var15x ? "AI brain ready (loss " + String.format(Locale.ROOT, "%.4f", Float.valueOf(var13x)) + ")" : "AI train save failed"));
                    }
                }
                catch (Throwable var23x) {
                    AiRotationTrainer.invoke16("AI train failed");
                }
                finally {
                    flag6 = false;
                }
                {
                    return;
                }
            }, "Wild-AI-Train");
            thread.setDaemon(true);
            thread.start();
            return "\u041e\u0431\u0443\u0447\u0435\u043d\u0438\u0435 \u043f\u0440\u043e\u0444\u0438\u043b\u044f '" + text + "' \u0437\u0430\u043f\u0443\u0449\u0435\u043d\u043e \u0432 \u0444\u043e\u043d\u0435: " + floatValuesValues.length + " \u043f\u0430\u0440, \u044d\u043f\u043e\u0445: " + intValue12 + ".";
        }
        return "\u041d\u0435\u0434\u043e\u0441\u0442\u0430\u0442\u043e\u0447\u043d\u043e \u0434\u0430\u043d\u043d\u044b\u0445 (\u043d\u0443\u0436\u043d\u043e >= 16 \u0442\u0438\u043a\u043e\u0432). \u0421\u043d\u0430\u0447\u0430\u043b\u0430 .ai train.";
    }

    public static synchronized void invoke(Entity target) {
        LivingEntity livingEntity2;
        if (target instanceof LivingEntity && (livingEntity2 = (LivingEntity)target) != AiRotationTrainer.mc().player) {
            if (flag) {
                if (livingEntity == null || livingEntity.getId() != livingEntity2.getId()) {
                    livingEntity = livingEntity2;
                    floatValue = AiRotationTrainer.mc().player.getYaw();
                    floatValue2 = AiRotationTrainer.mc().player.getPitch();
                    floatValue3 = 0.0f;
                    floatValue4 = 0.0f;
                    doubleValue = AiRotationTrainer.mc().player.getVelocity().y;
                }
                long longValue = System.currentTimeMillis();
                flag3 = true;
                intValue3 = intValue2 < 0 ? -1 : Math.max(0, intValue - intValue2);
                timestamp2 = timestamp == 0L ? -1L : Math.max(0L, longValue - timestamp);
                intValue2 = intValue;
                timestamp = longValue;
                ++intValue6;
                AiRotationTrainer.invoke16("AI recording: " + AiRotationTrainer.aiRotationTrainerState.items.size() + " frames");
            }
            if (flag2) {
                flag4 = false;
                timestamp3 = System.currentTimeMillis();
                timestamp4 = 0L;
                AiRotationTrainer.invoke8(String.format(Locale.ROOT, "ATTACK target=%d dist=%.2f", livingEntity2.getId(), Float.valueOf(AiRotationTrainer.mc().player.distanceTo((Entity)livingEntity2))), false);
            }
        }
    }

    public static synchronized void invoke2() {
        Vec3d vec3d2;
        Rotation rotation;
        if (flag && AiRotationTrainer.mc().player != null && AiRotationTrainer.mc().world != null && livingEntity != null && !livingEntity.isRemoved() && (rotation = AiRotationTrainer.resolve16(vec3d2 = AiRotationTrainer.resolve14(livingEntity, AiRotationTrainer.mc().player.getYaw(), AiRotationTrainer.mc().player.getPitch()))) != null) {
            float floatValue13 = AiRotationTrainer.mc().player.getYaw();
            float floatValue14 = AiRotationTrainer.mc().player.getPitch();
            Vec3d vec3d3 = AiRotationTrainer.mc().player.getVelocity();
            PlayerInput playerInput = AiRotationTrainer.resolvePlayerInput();
            AiRotationTrainerState2 aiRotationTrainerState29 = new AiRotationTrainerState2();
            aiRotationTrainerState29.intValue = intValue;
            aiRotationTrainerState29.floatValue = floatValue13;
            aiRotationTrainerState29.floatValue2 = floatValue14;
            aiRotationTrainerState29.floatValue3 = rotation.floatValue;
            aiRotationTrainerState29.floatValue4 = rotation.floatValue2;
            aiRotationTrainerState29.floatValue5 = MathHelper.wrapDegrees((float)(floatValue13 - rotation.floatValue));
            aiRotationTrainerState29.floatValue6 = floatValue14 - rotation.floatValue2;
            Box box2 = livingEntity.getBoundingBox();
            aiRotationTrainerState29.doubleValue = AiRotationTrainer.measure6(vec3d2.x, box2.minX, box2.maxX, 0.14);
            aiRotationTrainerState29.doubleValue2 = AiRotationTrainer.measure6(vec3d2.y, box2.minY, box2.maxY, 0.08);
            aiRotationTrainerState29.doubleValue3 = AiRotationTrainer.measure6(vec3d2.z, box2.minZ, box2.maxZ, 0.14);
            aiRotationTrainerState29.flag = true;
            aiRotationTrainerState29.floatValue7 = MathHelper.wrapDegrees((float)(floatValue13 - floatValue));
            aiRotationTrainerState29.floatValue8 = floatValue14 - floatValue2;
            aiRotationTrainerState29.floatValue9 = aiRotationTrainerState29.floatValue7 - floatValue3;
            aiRotationTrainerState29.floatValue10 = aiRotationTrainerState29.floatValue8 - floatValue4;
            aiRotationTrainerState29.flag2 = AiRotationTrainer.check4(floatValue3, aiRotationTrainerState29.floatValue7);
            aiRotationTrainerState29.flag3 = AiRotationTrainer.check4(floatValue4, aiRotationTrainerState29.floatValue8);
            aiRotationTrainerState29.flag4 = Math.abs(aiRotationTrainerState29.floatValue7) < 0.035f && Math.abs(aiRotationTrainerState29.floatValue8) < 0.035f;
            aiRotationTrainerState29.floatValue11 = (playerInput.comp_3159() ? 1.0f : 0.0f) - (playerInput.comp_3160() ? 1.0f : 0.0f);
            aiRotationTrainerState29.floatValue12 = (playerInput.comp_3161() ? 1.0f : 0.0f) - (playerInput.comp_3162() ? 1.0f : 0.0f);
            aiRotationTrainerState29.flag5 = playerInput.comp_3163();
            aiRotationTrainerState29.flag6 = playerInput.comp_3164();
            aiRotationTrainerState29.flag7 = playerInput.comp_3165() || AiRotationTrainer.mc().player.isSprinting();
            aiRotationTrainerState29.flag8 = AiRotationTrainer.mc().player.isOnGround();
            aiRotationTrainerState29.doubleValue4 = vec3d3.x;
            aiRotationTrainerState29.doubleValue5 = vec3d3.y;
            aiRotationTrainerState29.doubleValue6 = vec3d3.z;
            aiRotationTrainerState29.doubleValue7 = Math.hypot(vec3d3.x, vec3d3.z);
            aiRotationTrainerState29.doubleValue8 = vec3d3.y - doubleValue;
            aiRotationTrainerState29.doubleValue9 = AiRotationTrainer.mc().player.distanceTo((Entity)livingEntity);
            aiRotationTrainerState29.doubleValue10 = livingEntity.getY() - AiRotationTrainer.mc().player.getY();
            Vec3d vec3d4 = AiRotationTrainer.resolve18(livingEntity);
            aiRotationTrainerState29.doubleValue11 = vec3d4.x;
            aiRotationTrainerState29.doubleValue12 = vec3d4.y;
            aiRotationTrainerState29.doubleValue13 = vec3d4.z;
            aiRotationTrainerState29.doubleValue14 = Math.hypot(vec3d4.x, vec3d4.z);
            aiRotationTrainerState29.flag9 = flag3;
            aiRotationTrainerState29.flag10 = flag3 && EntityRaycastUtils.check4(floatValue13, floatValue14, (double)AiRotationTrainer.mc().player.distanceTo((Entity)livingEntity) + 1.0, (Entity)livingEntity, true);
            aiRotationTrainerState29.intValue2 = flag3 ? intValue3 : -1;
            aiRotationTrainerState29.timestamp = flag3 ? timestamp2 : -1L;
            aiRotationTrainerState29.floatValue13 = AiRotationTrainer.mc().player.getAttackCooldownProgress(0.5f);
            aiRotationTrainerState29.flag11 = AiRotationTrainer.mc().player.handSwinging;
            aiRotationTrainerState29.floatValue14 = AiRotationTrainer.mc().player.handSwingProgress;
            aiRotationTrainerState29.intValue3 = AiRotationTrainer.livingEntity.hurtTime;
            AiRotationTrainer.aiRotationTrainerState.items.add(aiRotationTrainerState29);
            AiRotationTrainer.invoke7(aiRotationTrainerState29.floatValue7, aiRotationTrainerState29.floatValue8, false);
            if (aiRotationTrainerState29.flag9) {
                AiRotationTrainer.invoke8(String.format(Locale.ROOT, "%s point=(%.2f,%.2f,%.2f) dist=%.2f yawOff=%.2f pitchOff=%.2f int=%dt/%dms", aiRotationTrainerState29.flag10 ? "HIT" : "MISS", aiRotationTrainerState29.doubleValue, aiRotationTrainerState29.doubleValue2, aiRotationTrainerState29.doubleValue3, aiRotationTrainerState29.doubleValue9, Float.valueOf(aiRotationTrainerState29.floatValue5), Float.valueOf(aiRotationTrainerState29.floatValue6), aiRotationTrainerState29.intValue2, aiRotationTrainerState29.timestamp), true);
            } else if ((aiRotationTrainerState29.intValue & 7) == 0) {
                AiRotationTrainer.invoke8(String.format(Locale.ROOT, "REC t=%d aim=(%.2f,%.2f) yawD=%.2f pitchD=%.2f spd=%.3f dist=%.2f ground=%b sprint=%b", aiRotationTrainerState29.intValue, aiRotationTrainerState29.doubleValue, aiRotationTrainerState29.doubleValue2, Float.valueOf(aiRotationTrainerState29.floatValue7), Float.valueOf(aiRotationTrainerState29.floatValue8), aiRotationTrainerState29.doubleValue7, aiRotationTrainerState29.doubleValue9, aiRotationTrainerState29.flag8, aiRotationTrainerState29.flag7), true);
            }
            flag3 = false;
            intValue3 = -1;
            timestamp2 = -1L;
            floatValue = floatValue13;
            floatValue2 = floatValue14;
            floatValue3 = aiRotationTrainerState29.floatValue7;
            floatValue4 = aiRotationTrainerState29.floatValue8;
            doubleValue = vec3d3.y;
            if ((++intValue & 0xF) == 0) {
                AiRotationTrainer.invoke16("AI recording: " + AiRotationTrainer.aiRotationTrainerState.items.size() + " frames");
            }
        }
    }

    public static synchronized void invoke3(LivingEntity livingEntity) {
        if (flag2 && !flag && AiRotationTrainer.mc().player != null && AiRotationTrainer.mc().world != null && livingEntity != null) {
            if (flag5 && aiRotationDataset != null) {
                AiRotationTrainer.invoke6(livingEntity);
            } else if (AiRotationTrainer.aiRotationTrainerState.items != null && !AiRotationTrainer.aiRotationTrainerState.items.isEmpty()) {
                Vec3d vec3d5;
                Rotation rotation2;
                AiRotationTrainerState2 aiRotationTrainerState210;
                if (intValue5 != livingEntity.getId()) {
                    intValue5 = livingEntity.getId();
                    intValue4 = ThreadLocalRandom.current().nextInt(AiRotationTrainer.aiRotationTrainerState.items.size());
                    flag4 = false;
                    timestamp3 = 0L;
                    timestamp4 = 0L;
                    AiRotationTrainer.invoke5();
                }
                aiRotationTrainerState2 = aiRotationTrainerState210 = AiRotationTrainer.aiRotationTrainerState.items.get(intValue4);
                if (aiRotationTrainerState210.flag9 && !flag4) {
                    flag4 = true;
                    long longValue2 = AiRotationTrainer.compute4(aiRotationTrainerState210);
                    long l = timestamp4 = timestamp3 == 0L ? System.currentTimeMillis() : timestamp3 + longValue2;
                }
                if ((rotation2 = AiRotationTrainer.resolve16(vec3d5 = AiRotationTrainer.resolve15(livingEntity, aiRotationTrainerState210))) == null) {
                    AiRotationTrainer.invoke4();
                } else {
                    float floatValue27;
                    float floatValue26;
                    float[] aimBase = AiRotationTrainer.silentBase();
                    float floatValue15 = aimBase[0];
                    float floatValue16 = aimBase[1];
                    boolean flag3 = EntityRaycastUtils.check4(AiRotationTrainer.mc().player.getYaw(), AiRotationTrainer.mc().player.getPitch(), Math.max(8.0, (double)AiRotationTrainer.mc().player.distanceTo((Entity)livingEntity) + 1.0), (Entity)livingEntity, true);
                    float floatValue17 = flag3 ? 0.85f : 0.3f;
                    float floatValue18 = Math.abs(aiRotationTrainerState210.floatValue7) + Math.abs(aiRotationTrainerState210.floatValue8);
                    float floatValue19 = 0.09f + floatValue18 * 0.05f;
                    float floatValue20 = AiRotationTrainer.measure(floatValue19, true);
                    float floatValue21 = AiRotationTrainer.measure(floatValue19, false);
                    float floatValue22 = MathHelper.clamp((float)(aiRotationTrainerState210.floatValue5 * floatValue17 + floatValue20), (float)-12.0f, (float)12.0f);
                    float floatValue23 = MathHelper.clamp((float)(aiRotationTrainerState210.floatValue6 * floatValue17 + floatValue21), (float)-8.0f, (float)8.0f);
                    floatValue7 += (floatValue22 - floatValue7) * 0.3f;
                    floatValue8 += (floatValue23 - floatValue8) * 0.3f;
                    float floatValue24 = rotation2.floatValue + floatValue7;
                    float floatValue25 = MathHelper.clamp((float)(rotation2.floatValue2 + floatValue8), (float)-90.0f, (float)90.0f);
                    Rotation rotation3 = new Rotation(floatValue24, floatValue25);
                    if (flag3) {
                        floatValue26 = Math.max(0.45f, AiRotationTrainer.measure8(aiRotationTrainerState210.floatValue7, aiRotationTrainerState210.flag4));
                        floatValue27 = Math.max(0.45f, AiRotationTrainer.measure8(aiRotationTrainerState210.floatValue8, aiRotationTrainerState210.flag4));
                    } else {
                        float floatValue28 = Math.abs(MathHelper.wrapDegrees((float)(floatValue24 - floatValue15)));
                        float floatValue29 = Math.abs(floatValue25 - floatValue16);
                        floatValue26 = Math.min(floatValue28, 38.0f);
                        floatValue27 = Math.min(floatValue29, 24.0f);
                    }
                    AiRotationTrainer.pushSilent(rotation3, floatValue26, floatValue27);
                    AiRotationTrainer.invoke4();
                    if ((intValue4 & 0xF) == 0) {
                        AiRotationTrainer.invoke16("AI replay: " + intValue4 + "/" + AiRotationTrainer.aiRotationTrainerState.items.size());
                    }
                }
            }
        }
    }

    private static void invoke4() {
        if (++intValue4 >= AiRotationTrainer.aiRotationTrainerState.items.size()) {
            intValue4 = 0;
            AiRotationTrainer.invoke5();
        }
    }

    private static void invoke5() {
        floatValue5 = 0.0f;
        floatValue6 = 0.0f;
        floatValue7 = 0.0f;
        floatValue8 = 0.0f;
    }

    private static float measure(float f, boolean bl) {
        float floatValue30 = (ThreadLocalRandom.current().nextFloat() * 2.0f - 1.0f) * f;
        if (bl) {
            floatValue5 += (floatValue30 - floatValue5) * 0.35f;
            return MathHelper.clamp((float)floatValue5, (float)-1.5f, (float)1.5f);
        }
        floatValue6 += (floatValue30 - floatValue6) * 0.35f;
        return MathHelper.clamp((float)floatValue6, (float)-1.5f, (float)1.5f);
    }

    public static synchronized void invoke6(LivingEntity livingEntity) {
        Vec3d vec3d6;
        Rotation rotation4;
        if (intValue5 != livingEntity.getId()) {
            intValue5 = livingEntity.getId();
            AiRotationTrainer.invoke11();
        }
        if ((rotation4 = AiRotationTrainer.resolve16(vec3d6 = AiRotationTrainer.resolve5(livingEntity))) != null) {
            AuraModule auraModule;
            float[] aimBase = AiRotationTrainer.silentBase();
            float floatValue31 = aimBase[0];
            float floatValue32 = aimBase[1];
            float floatValue33 = MathHelper.wrapDegrees((float)(rotation4.floatValue - floatValue31));
            float floatValue34 = rotation4.floatValue2 - floatValue32;
            Vec3d vec3d7 = AiRotationTrainer.mc().player.getVelocity();
            double doubleValue = Math.hypot(vec3d7.x, vec3d7.z);
            Vec3d vec3d8 = AiRotationTrainer.resolve18(livingEntity);
            double doubleValue2 = Math.hypot(vec3d8.x, vec3d8.z);
            double doubleValue3 = AiRotationTrainer.mc().player.distanceTo((Entity)livingEntity);
            AiRotationTrainer.invoke9(FLOATS, floatValue33, floatValue34, floatValue9, floatValue10, floatValue11, floatValue12, doubleValue3, livingEntity.getY() - AiRotationTrainer.mc().player.getY(), doubleValue, doubleValue2, vec3d8.x, vec3d8.z, AiRotationTrainer.mc().player.isOnGround(), AiRotationTrainer.mc().player.isSprinting(), AiRotationTrainer.mc().player.getAttackCooldownProgress(0.5f), livingEntity.hurtTime);
            float[] floatValues9 = AiRotationTrainer.aiRotationDataset.aiRotationNeuralNetwork.resolve(FLOATS);
            float floatValue35 = floatValues9[0] * 30.0f;
            float floatValue36 = floatValues9[1] * 30.0f;
            float floatValue37 = AiRotationTrainer.aiRotationDataset.floatValue > 0.0f ? AiRotationTrainer.aiRotationDataset.floatValue : 1.6f;
            float floatValue38 = AiRotationTrainer.aiRotationDataset.floatValue2 > floatValue37 ? AiRotationTrainer.aiRotationDataset.floatValue2 : floatValue37 + 0.8f;
            int intValue13 = AiRotationTrainer.compute(doubleValue3, floatValue37, floatValue38);
            float floatValue39 = aiRotationDataset.measure(intValue13, INTS[intValue13]);
            float floatValue40 = aiRotationDataset.measure2(intValue13, INTS[intValue13]);
            if (aiRotationDataset.compute(intValue13) > 0) {
                int n = intValue13;
                INTS[n] = INTS[n] + 1;
            }
            float floatValue41 = (auraModule = AuraModule.getInstance()) == null ? 0.0f : MathHelper.clamp((float)auraModule.getAiJitter().getFloat(), (float)0.0f, (float)2.0f);
            floatValue13 += (floatValue39 * floatValue41 - floatValue13) * 0.55f;
            floatValue14 += (floatValue40 * floatValue41 - floatValue14) * 0.55f;
            float floatValue42 = MathHelper.clamp((float)(floatValue35 + floatValue13), (float)-35.0f, (float)35.0f);
            float floatValue43 = MathHelper.clamp((float)(floatValue36 + floatValue14), (float)-35.0f, (float)35.0f);
            floatValue42 = AiRotationTrainer.measure4(floatValue42, floatValue33);
            floatValue43 = AiRotationTrainer.measure4(floatValue43, floatValue34);
            if (auraModule != null && ((Boolean)auraModule.getAiHumanMisses().getValue()).booleanValue() && AiRotationTrainer.aiRotationDataset.floatValue4 > 0.001f) {
                if (intValue8 > 0) {
                    floatValue42 = MathHelper.clamp((float)(floatValue42 + floatValue15), (float)-35.0f, (float)35.0f);
                    floatValue43 = MathHelper.clamp((float)(floatValue43 + floatValue16), (float)-35.0f, (float)35.0f);
                    --intValue8;
                } else if (ThreadLocalRandom.current().nextFloat() < AiRotationTrainer.aiRotationDataset.floatValue4 * 0.015f) {
                    float floatValue44 = Math.max(2.0f, AiRotationTrainer.aiRotationDataset.floatValue5);
                    floatValue15 = (ThreadLocalRandom.current().nextBoolean() ? 1.0f : -1.0f) * floatValue44 * 0.5f;
                    floatValue16 = (ThreadLocalRandom.current().nextBoolean() ? 1.0f : -1.0f) * floatValue44 * 0.3f;
                    intValue8 = ThreadLocalRandom.current().nextInt(2, 5);
                }
            }
            floatValue11 = floatValue9;
            floatValue12 = floatValue10;
            floatValue9 = floatValue42;
            floatValue10 = floatValue43;
            AiRotationTrainer.invoke7(floatValue42, floatValue43, true);
            floatValue18 = floatValue33;
            floatValue19 = floatValue34;
            floatValue20 = Math.abs(floatValue13) + Math.abs(floatValue14);
            if ((++intValue11 & 7) == 0) {
                AiRotationTrainer.invoke8(String.format(Locale.ROOT, "NN err=(%.2f,%.2f) mean=(%.2f,%.2f) jit=(%.2f,%.2f) delta=(%.2f,%.2f) dist=%.2f bucket=%d", Float.valueOf(floatValue33), Float.valueOf(floatValue34), Float.valueOf(floatValue35), Float.valueOf(floatValue36), Float.valueOf(floatValue13), Float.valueOf(floatValue14), Float.valueOf(floatValue42), Float.valueOf(floatValue43), doubleValue3, intValue13), true);
            }
            float floatValue45 = floatValue31 + floatValue42;
            float floatValue46 = MathHelper.clamp((float)(floatValue32 + floatValue43), (float)-90.0f, (float)90.0f);
            float floatValue47 = Math.max(0.25f, Math.abs(floatValue42));
            float floatValue48 = Math.max(0.2f, Math.abs(floatValue43));
            AiRotationTrainer.pushSilent(new Rotation(floatValue45, floatValue46), floatValue47, floatValue48);
        }
    }

    public static synchronized Angle getSilentAngle() {
        return silentReady ? new Angle(silentYaw, silentPitch) : null;
    }

    public static synchronized void clearSilent() {
        silentReady = false;
    }

    private static float[] silentBase() {
        if (!silentReady) {
            Angle cur = AngleConnection.INSTANCE.getCurrentAngle();
            if (cur != null) {
                silentYaw = cur.getYaw();
                silentPitch = cur.getPitch();
            } else if (AiRotationTrainer.mc().player != null) {
                silentYaw = AiRotationTrainer.mc().player.getYaw();
                silentPitch = AiRotationTrainer.mc().player.getPitch();
            }
            silentReady = true;
        }
        return new float[]{silentYaw, silentPitch};
    }

    private static void pushSilent(Rotation target, float maxYaw, float maxPitch) {
        if (target == null) {
            return;
        }
        AiRotationTrainer.silentBase();
        float dy = MathHelper.wrapDegrees((float)(target.floatValue - silentYaw));
        float dp = target.floatValue2 - silentPitch;
        float my = Math.max(0.05f, maxYaw);
        float mp = Math.max(0.05f, maxPitch);
        silentYaw += MathHelper.clamp((float)dy, (float)(-my), (float)my);
        silentPitch = MathHelper.clamp((float)(silentPitch + MathHelper.clamp((float)dp, (float)(-mp), (float)mp)), (float)-90.0f, (float)90.0f);
    }

    private static Vec3d resolve5(LivingEntity livingEntity) {
        Vec3d vec3d9 = PlayerPoseUtils.resolve4(livingEntity.getBoundingBox(), false);
        return vec3d9 != null ? vec3d9 : AiRotationTrainer.resolve17(livingEntity.getBoundingBox(), livingEntity.getBoundingBox().getCenter());
    }

    private static float[] resolve6(float[] fs, int i) {
        int intValue14 = fs.length;
        float[] floatValues10 = new float[intValue14];
        for (int intValue15 = 0; intValue15 < intValue14; ++intValue15) {
            int intValue16 = Math.max(0, intValue15 - i);
            int intValue17 = Math.min(intValue14 - 1, intValue15 + i);
            float floatValue49 = 0.0f;
            for (int intValue18 = intValue16; intValue18 <= intValue17; ++intValue18) {
                floatValue49 += fs[intValue18];
            }
            floatValues10[intValue15] = floatValue49 / (float)(intValue17 - intValue16 + 1);
        }
        return floatValues10;
    }

    private static int compute(double d, float f, float g) {
        if (d < (double)f) {
            return 0;
        }
        return d < (double)g ? 1 : 2;
    }

    private static float measure2(float[] fs, float f) {
        if (fs.length == 0) {
            return 0.0f;
        }
        int intValue19 = MathHelper.clamp((int)((int)(f * (float)fs.length)), (int)0, (int)(fs.length - 1));
        return fs[intValue19];
    }

    private static float measure3() {
        try {
            return ((Double)AiRotationTrainer.mc().options.getMouseSensitivity().getValue()).floatValue();
        }
        catch (Throwable exception) {
            return -1.0f;
        }
    }

    private static int compute2(float f, float g, int i) {
        float floatValue50 = (f + g) / (2.0f * g);
        return MathHelper.clamp((int)((int)(floatValue50 * (float)i)), (int)0, (int)(i - 1));
    }

    public static synchronized AiRotationTelemetry resolve7() {
        AiRotationTelemetry aiRotationTelemetry = new AiRotationTelemetry();
        aiRotationTelemetry.text = defaultValue;
        AiRotationTrainerState aiRotationTrainerState3 = AiRotationTrainer.resolve29();
        if (aiRotationTrainerState3 != null && aiRotationTrainerState3.items != null && aiRotationTrainerState3.items.size() >= 4) {
            int byteValue;
            int intValue20;
            AiRotationTrainer.invoke15(aiRotationTrainerState3);
            List<AiRotationTrainerState2> items2 = aiRotationTrainerState3.items;
            aiRotationTelemetry.intValue = intValue20 = items2.size();
            aiRotationTelemetry.intValue2 = AiRotationTrainer.compute5(items2);
            aiRotationTelemetry.floatValue2 = aiRotationTrainerState3.floatValue;
            int intValue21 = 0;
            for (AiRotationTrainerState2 aiRotationTrainerState211 : items2) {
                if (aiRotationTrainerState211 == null || !aiRotationTrainerState211.flag9 || !aiRotationTrainerState211.flag10) continue;
                ++intValue21;
            }
            aiRotationTelemetry.intValue3 = intValue21;
            aiRotationTelemetry.intValue4 = Math.max(0, aiRotationTelemetry.intValue2 - intValue21);
            aiRotationTelemetry.floatValue = aiRotationTelemetry.intValue2 > 0 ? (float)aiRotationTelemetry.intValue4 / (float)aiRotationTelemetry.intValue2 : 0.0f;
            float[] floatValues11 = new float[intValue20];
            int intValue22 = 0;
            float floatValue51 = Float.MAX_VALUE;
            float floatValue52 = 0.0f;
            for (AiRotationTrainerState2 aiRotationTrainerState212 : items2) {
                if (aiRotationTrainerState212 == null) continue;
                float floatValue53 = (float)aiRotationTrainerState212.doubleValue9;
                floatValues11[intValue22++] = floatValue53;
                if (floatValue53 < floatValue51) {
                    floatValue51 = floatValue53;
                }
                if (!(floatValue53 > floatValue52)) continue;
                floatValue52 = floatValue53;
            }
            float[] floatValues12 = Arrays.copyOf(floatValues11, intValue22);
            Arrays.sort(floatValues12);
            aiRotationTelemetry.floatValue5 = AiRotationTrainer.measure2(floatValues12, 0.34f);
            aiRotationTelemetry.floatValue6 = AiRotationTrainer.measure2(floatValues12, 0.67f);
            if (aiRotationTelemetry.floatValue6 <= aiRotationTelemetry.floatValue5) {
                aiRotationTelemetry.floatValue6 = aiRotationTelemetry.floatValue5 + 0.5f;
            }
            aiRotationTelemetry.floatValue3 = floatValue51 == Float.MAX_VALUE ? 0.0f : floatValue51;
            aiRotationTelemetry.floatValue4 = floatValue52;
            aiRotationTelemetry.intValue5 = byteValue = 20;
            float[] floatValues13 = new float[byteValue];
            int[] intValues = new int[byteValue];
            int byteValue2 = 21;
            aiRotationTelemetry.ints2 = new int[byteValue2];
            aiRotationTelemetry.ints3 = new int[byteValue2];
            aiRotationTelemetry.floatValue8 = 25.0f;
            float floatValue54 = aiRotationTelemetry.floatValue4 - aiRotationTelemetry.floatValue3;
            if (floatValue54 < 0.001f) {
                floatValue54 = 1.0f;
            }
            for (AiRotationTrainerState2 aiRotationTrainerState213 : items2) {
                int intValue24;
                int intValue23;
                if (aiRotationTrainerState213 == null) continue;
                int n = intValue23 = AiRotationTrainer.compute(aiRotationTrainerState213.doubleValue9, aiRotationTelemetry.floatValue5, aiRotationTelemetry.floatValue6);
                aiRotationTelemetry.ints[n] = aiRotationTelemetry.ints[n] + 1;
                float floatValue55 = Math.abs(aiRotationTrainerState213.floatValue7) + Math.abs(aiRotationTrainerState213.floatValue8);
                int n2 = intValue24 = MathHelper.clamp((int)((int)(((float)aiRotationTrainerState213.doubleValue9 - aiRotationTelemetry.floatValue3) / floatValue54 * (float)byteValue)), (int)0, (int)(byteValue - 1));
                floatValues13[n2] = floatValues13[n2] + floatValue55;
                int n3 = intValue24;
                intValues[n3] = intValues[n3] + 1;
                int n4 = AiRotationTrainer.compute2(aiRotationTrainerState213.floatValue7, aiRotationTelemetry.floatValue8, byteValue2);
                aiRotationTelemetry.ints2[n4] = aiRotationTelemetry.ints2[n4] + 1;
                int n5 = AiRotationTrainer.compute2(aiRotationTrainerState213.floatValue8, aiRotationTelemetry.floatValue8, byteValue2);
                aiRotationTelemetry.ints3[n5] = aiRotationTelemetry.ints3[n5] + 1;
                if (Math.abs(aiRotationTrainerState213.floatValue7) > 8.0f) {
                    ++aiRotationTelemetry.intValue8;
                    continue;
                }
                ++aiRotationTelemetry.intValue9;
            }
            aiRotationTelemetry.floats = new float[byteValue];
            float floatValue56 = 0.0f;
            for (int intValue25 = 0; intValue25 < byteValue; ++intValue25) {
                float f = aiRotationTelemetry.floats[intValue25] = intValues[intValue25] > 0 ? floatValues13[intValue25] / (float)intValues[intValue25] : 0.0f;
                if (!(aiRotationTelemetry.floats[intValue25] > floatValue56)) continue;
                floatValue56 = aiRotationTelemetry.floats[intValue25];
            }
            aiRotationTelemetry.floatValue7 = floatValue56;
            int intValue26 = 1;
            int intValue27 = 1;
            for (int intValue28 = 0; intValue28 < byteValue2; ++intValue28) {
                if (aiRotationTelemetry.ints2[intValue28] > intValue26) {
                    intValue26 = aiRotationTelemetry.ints2[intValue28];
                }
                if (aiRotationTelemetry.ints3[intValue28] <= intValue27) continue;
                intValue27 = aiRotationTelemetry.ints3[intValue28];
            }
            aiRotationTelemetry.intValue6 = intValue26;
            aiRotationTelemetry.intValue7 = intValue27;
            float[] floatValues14 = new float[intValue20];
            float[] floatValues15 = new float[intValue20];
            for (int intValue29 = 0; intValue29 < intValue20; ++intValue29) {
                AiRotationTrainerState2 aiRotationTrainerState214 = items2.get(intValue29);
                floatValues14[intValue29] = aiRotationTrainerState214 == null ? 0.0f : aiRotationTrainerState214.floatValue7;
                floatValues15[intValue29] = aiRotationTrainerState214 == null ? 0.0f : aiRotationTrainerState214.floatValue8;
            }
            aiRotationTelemetry.floats2 = AiRotationTrainer.resolve9(floatValues14, 160);
            aiRotationTelemetry.floats3 = AiRotationTrainer.resolve9(floatValues15, 160);
            AiRotationDataset aiRotationDataset2 = AiRotationDataset.resolve(AiRotationTrainer.resolve22());
            if (aiRotationDataset2 != null && aiRotationDataset2.check(16, 2)) {
                aiRotationTelemetry.flag2 = true;
                aiRotationTelemetry.floatValue9 = floatValue17;
                float[] floatValues16 = new float[intValue20];
                float[] floatValues17 = new float[intValue20];
                float[] floatValues18 = new float[16];
                for (int intValue30 = 0; intValue30 < intValue20 - 1; ++intValue30) {
                    AiRotationTrainerState2 aiRotationTrainerState216;
                    AiRotationTrainerState2 aiRotationTrainerState215 = items2.get(intValue30);
                    if (aiRotationTrainerState215 == null) continue;
                    float floatValue57 = MathHelper.wrapDegrees((float)(aiRotationTrainerState215.floatValue3 - aiRotationTrainerState215.floatValue));
                    float floatValue58 = aiRotationTrainerState215.floatValue4 - aiRotationTrainerState215.floatValue2;
                    float floatValue59 = 0.0f;
                    float floatValue60 = 0.0f;
                    if (intValue30 >= 1 && (aiRotationTrainerState216 = items2.get(intValue30 - 1)) != null) {
                        floatValue59 = aiRotationTrainerState216.floatValue7;
                        floatValue60 = aiRotationTrainerState216.floatValue8;
                    }
                    AiRotationTrainer.invoke9(floatValues18, floatValue57, floatValue58, aiRotationTrainerState215.floatValue7, aiRotationTrainerState215.floatValue8, floatValue59, floatValue60, aiRotationTrainerState215.doubleValue9, aiRotationTrainerState215.doubleValue10, aiRotationTrainerState215.doubleValue7, aiRotationTrainerState215.doubleValue14, aiRotationTrainerState215.doubleValue11, aiRotationTrainerState215.doubleValue13, aiRotationTrainerState215.flag8, aiRotationTrainerState215.flag7, aiRotationTrainerState215.floatValue13, aiRotationTrainerState215.intValue3);
                    float[] floatValues19 = aiRotationDataset2.aiRotationNeuralNetwork.resolve(floatValues18);
                    floatValues16[intValue30] = floatValues19[0] * 30.0f;
                    floatValues17[intValue30] = floatValues19[1] * 30.0f;
                }
                aiRotationTelemetry.floats4 = AiRotationTrainer.resolve9(floatValues16, 160);
                aiRotationTelemetry.floats5 = AiRotationTrainer.resolve9(floatValues17, 160);
            }
            aiRotationTelemetry.flag = true;
            return aiRotationTelemetry;
        }
        aiRotationTelemetry.flag = false;
        return aiRotationTelemetry;
    }

    private static float measure4(float f, float g) {
        if (Math.abs(g) < 18.0f) {
            return f;
        }
        boolean flag4 = Math.signum(f) != Math.signum(g);
        boolean flag5 = Math.abs(f) < 1.0f;
        return !flag4 && !flag5 ? f : MathHelper.clamp((float)(g * 0.5f), (float)-35.0f, (float)35.0f);
    }

    private static float[][] resolve8(List<List<Float>> list) {
        float[][] floatValuesValues5 = new float[list.size()][];
        for (int intValue31 = 0; intValue31 < list.size(); ++intValue31) {
            List<Float> items3 = list.get(intValue31);
            float[] floatValues20 = new float[items3.size()];
            for (int intValue32 = 0; intValue32 < floatValues20.length; ++intValue32) {
                floatValues20[intValue32] = items3.get(intValue32).floatValue();
            }
            floatValuesValues5[intValue31] = floatValues20;
        }
        return floatValuesValues5;
    }

    private static float[] resolve9(float[] fs, int i) {
        float[] floatValues21 = new float[i];
        int intValue33 = fs.length;
        if (intValue33 == 0) {
            return floatValues21;
        }
        for (int intValue34 = 0; intValue34 < i; ++intValue34) {
            int intValue35 = (int)((long)intValue34 * (long)intValue33 / (long)i);
            if (intValue35 >= intValue33) {
                intValue35 = intValue33 - 1;
            }
            floatValues21[intValue34] = fs[intValue35];
        }
        return floatValues21;
    }

    private static void invoke7(float f, float g, boolean bl) {
        AiRotationTrainer.FLOATS_2[AiRotationTrainer.intValue9] = f;
        AiRotationTrainer.FLOATS_3[AiRotationTrainer.intValue9] = g;
        intValue9 = (intValue9 + 1) % 160;
        flag7 = bl;
    }

    public static int compute3() {
        return 160;
    }

    public static float[] getFLOATS_2() {
        return FLOATS_2;
    }

    public static float[] getFLOATS_3() {
        return FLOATS_3;
    }

    public static int getIntValue9() {
        return intValue9;
    }

    public static boolean isFlag7() {
        return flag7;
    }

    public static float[] getFloats() {
        return floats;
    }

    public static float[] getFloats2() {
        return floats2;
    }

    public static float getFloatValue17() {
        return floatValue17;
    }

    public static int getIntValue10() {
        return intValue10;
    }

    public static float getFloatValue18() {
        return floatValue18;
    }

    public static float getFloatValue19() {
        return floatValue19;
    }

    public static float getFloatValue20() {
        return floatValue20;
    }

    public static boolean check() {
        return flag5 && aiRotationDataset != null;
    }

    public static boolean check2() {
        return AiRotationTrainer.isDebugLogEnabled();
    }

    private static boolean isDebugLogEnabled() {
        AuraModule auraModule = AuraModule.getInstance();
        return auraModule != null && (Boolean)auraModule.getAiDebugLog().getValue() != false;
    }

    public static Path resolve10() {
        return AiRotationTrainer.resolve13().resolve("logs").resolve(AiRotationTrainer.resolve24(defaultValue) + ".log");
    }

    private static void invoke8(String string, boolean bl) {
        if (AiRotationTrainer.isDebugLogEnabled()) {
            long longValue3 = System.currentTimeMillis();
            String text2 = "[AI] " + string;
            try {
                Path path3 = AiRotationTrainer.resolve10();
                Files.createDirectories(path3.getParent(), new FileAttribute[0]);
                Files.writeString(path3, (CharSequence)(longValue3 + " " + text2 + System.lineSeparator()), StandardCharsets.UTF_8, StandardOpenOption.CREATE, StandardOpenOption.APPEND);
            }
            catch (Throwable throwable) {
                // empty catch block
            }
            if (bl && longValue3 - timestamp5 >= 1500L) {
                timestamp5 = longValue3;
                ChatMessage.brandmessage(text2);
            }
        }
    }

    private static void invoke9(float[] fs, float f, float g, float h, float i, float j, float k, double d, double e, double l, double m, double n, double o, boolean bl, boolean bl2, float p, float q) {
        fs[0] = MathHelper.clamp((float)(f / 180.0f), (float)-1.0f, (float)1.0f);
        fs[1] = MathHelper.clamp((float)(g / 90.0f), (float)-1.0f, (float)1.0f);
        fs[2] = MathHelper.clamp((float)(h / 30.0f), (float)-1.0f, (float)1.0f);
        fs[3] = MathHelper.clamp((float)(i / 30.0f), (float)-1.0f, (float)1.0f);
        fs[4] = MathHelper.clamp((float)(j / 30.0f), (float)-1.0f, (float)1.0f);
        fs[5] = MathHelper.clamp((float)(k / 30.0f), (float)-1.0f, (float)1.0f);
        fs[6] = MathHelper.clamp((float)((float)(d / 6.0)), (float)0.0f, (float)1.5f);
        fs[7] = MathHelper.clamp((float)((float)(e / 3.0)), (float)-1.0f, (float)1.0f);
        fs[8] = MathHelper.clamp((float)((float)(l / (double)0.6f)), (float)0.0f, (float)1.5f);
        fs[9] = MathHelper.clamp((float)((float)(m / (double)0.6f)), (float)0.0f, (float)1.5f);
        fs[10] = MathHelper.clamp((float)((float)(n / (double)0.6f)), (float)-1.5f, (float)1.5f);
        fs[11] = MathHelper.clamp((float)((float)(o / (double)0.6f)), (float)-1.5f, (float)1.5f);
        fs[12] = bl ? 1.0f : 0.0f;
        fs[13] = bl2 ? 1.0f : 0.0f;
        fs[14] = MathHelper.clamp((float)p, (float)0.0f, (float)1.0f);
        fs[15] = MathHelper.clamp((float)(q / 10.0f), (float)0.0f, (float)1.0f);
    }

    public static synchronized boolean check3() {
        if (!flag2 || flag) {
            return false;
        }
        if (flag5 && aiRotationDataset != null) {
            return AiRotationTrainer.mc().player != null && AiRotationTrainer.mc().player.getAttackCooldownProgress(0.0f) >= 0.9f;
        }
        if (aiRotationTrainerState2 == null) {
            return false;
        }
        return intValue6 == 0 ? AiRotationTrainer.mc().player != null && AiRotationTrainer.mc().player.getAttackCooldownProgress(0.0f) >= 0.92f : flag4 && System.currentTimeMillis() >= timestamp4;
    }

    public static synchronized void invoke10() {
        intValue4 = 0;
        intValue5 = Integer.MIN_VALUE;
        flag4 = false;
        timestamp3 = 0L;
        timestamp4 = 0L;
        aiRotationTrainerState2 = null;
        AiRotationTrainer.clearSilent();
        AiRotationTrainer.invoke11();
        AiRotationTrainer.invoke5();
    }

    private static void invoke11() {
        floatValue9 = 0.0f;
        floatValue10 = 0.0f;
        floatValue11 = 0.0f;
        floatValue12 = 0.0f;
        floatValue13 = 0.0f;
        floatValue14 = 0.0f;
        intValue8 = 0;
        floatValue15 = 0.0f;
        floatValue16 = 0.0f;
        for (int intValue36 = 0; intValue36 < INTS.length; ++intValue36) {
            AiRotationTrainer.INTS[intValue36] = 0;
        }
    }

    public static synchronized void invoke12() {
        if (flag && AiRotationTrainer.aiRotationTrainerState.items != null && !AiRotationTrainer.aiRotationTrainerState.items.isEmpty()) {
            AiRotationTrainer.check6();
        }
        flag = false;
        flag2 = false;
    }

    public static boolean isFlag() {
        return flag;
    }

    public static boolean isFlag2() {
        return flag2;
    }

    public static AiRotationStatus resolve11() {
        return ATOMIC_REFERENCE.get();
    }

    public static String resolve12() {
        return ATOMIC_REFERENCE.get().text();
    }

    public static void invoke13(Consumer<AiRotationStatus> consumer) {
        if (consumer != null) {
            COPY_ON_WRITE_ARRAY_LIST.add(consumer);
            consumer.accept(ATOMIC_REFERENCE.get());
        }
    }

    public static void invoke14(Consumer<AiRotationStatus> consumer) {
        COPY_ON_WRITE_ARRAY_LIST.remove(consumer);
    }

    public static Path resolve13() {
        MinecraftClient client = MinecraftClient.getInstance();
        return client.runDirectory.toPath().resolve("polaris").resolve("AI");
    }

    private static Vec3d resolve14(LivingEntity livingEntity, float f, float g) {
        Vec3d vec3d10 = AiRotationTrainer.mc().player.getEyePos();
        Vec3d vec3d11 = EntityRaycastUtils.resolve4(g, f);
        Box box3 = livingEntity.getBoundingBox();
        Optional optional = box3.expand(0.05).raycast(vec3d10, vec3d10.add(vec3d11.multiply(8.0)));
        if (optional.isPresent()) {
            return AiRotationTrainer.resolve17(box3, (Vec3d)optional.get());
        }
        Vec3d vec3d12 = box3.getCenter();
        double doubleValue4 = Math.max(0.1, vec3d12.subtract(vec3d10).dotProduct(vec3d11));
        Vec3d vec3d13 = vec3d10.add(vec3d11.multiply(doubleValue4));
        return AiRotationTrainer.resolve17(box3, vec3d13);
    }

    private static Vec3d resolve15(LivingEntity livingEntity, AiRotationTrainerState2 aiRotationTrainerState217) {
        double doubleValue7;
        double doubleValue6;
        double doubleValue5;
        Box box4 = livingEntity.getBoundingBox();
        if (aiRotationTrainerState217.flag) {
            doubleValue5 = AiRotationTrainer.measure7(aiRotationTrainerState217.doubleValue, 0.14);
            doubleValue6 = AiRotationTrainer.measure7(aiRotationTrainerState217.doubleValue2, 0.08);
            doubleValue7 = AiRotationTrainer.measure7(aiRotationTrainerState217.doubleValue3, 0.14);
        } else {
            doubleValue5 = 0.5;
            doubleValue6 = MathHelper.clamp((double)(0.5 + (double)aiRotationTrainerState217.floatValue6 / 180.0), (double)0.25, (double)0.75);
            doubleValue7 = 0.5;
        }
        Vec3d vec3d14 = AiRotationTrainer.resolve18(livingEntity);
        double doubleValue8 = MathHelper.clamp((double)((double)AiRotationTrainer.mc().player.distanceTo((Entity)livingEntity) / 4.0), (double)0.25, (double)0.85);
        doubleValue5 += vec3d14.x * doubleValue8 / Math.max(0.01, box4.getLengthX());
        doubleValue6 += vec3d14.y * doubleValue8 / Math.max(0.01, box4.getLengthY());
        doubleValue7 += vec3d14.z * doubleValue8 / Math.max(0.01, box4.getLengthZ());
        doubleValue5 = AiRotationTrainer.measure7(doubleValue5, 0.14);
        doubleValue6 = AiRotationTrainer.measure7(doubleValue6, 0.08);
        doubleValue7 = AiRotationTrainer.measure7(doubleValue7, 0.14);
        return new Vec3d(MathHelper.lerp((double)doubleValue5, (double)box4.minX, (double)box4.maxX), MathHelper.lerp((double)doubleValue6, (double)box4.minY, (double)box4.maxY), MathHelper.lerp((double)doubleValue7, (double)box4.minZ, (double)box4.maxZ));
    }

    private static Rotation resolve16(Vec3d Vec3) {
        if (Vec3 != null && AiRotationTrainer.mc().player != null) {
            Vec3d vec3d15 = Vec3.subtract(AiRotationTrainer.mc().player.getEyePos());
            if (vec3d15.lengthSquared() < 1.0E-8) {
                return null;
            }
            float floatValue61 = (float)Math.toDegrees(Math.atan2(-vec3d15.x, vec3d15.z));
            float floatValue62 = (float)MathHelper.clamp((double)(-Math.toDegrees(Math.atan2(vec3d15.y, Math.hypot(vec3d15.x, vec3d15.z)))), (double)-90.0, (double)90.0);
            return new Rotation(floatValue61, floatValue62);
        }
        return null;
    }

    private static Vec3d resolve17(Box AABB, Vec3d Vec3) {
        return new Vec3d(AiRotationTrainer.measure5(Vec3.x, AABB.minX, AABB.maxX, 0.14), AiRotationTrainer.measure5(Vec3.y, AABB.minY, AABB.maxY, 0.08), AiRotationTrainer.measure5(Vec3.z, AABB.minZ, AABB.maxZ, 0.14));
    }

    private static double measure5(double d, double e, double f, double g) {
        double doubleValue9 = f - e;
        if (doubleValue9 <= 1.0E-6) {
            return e;
        }
        double doubleValue10 = doubleValue9 * g;
        return MathHelper.clamp((double)d, (double)(e + doubleValue10), (double)(f - doubleValue10));
    }

    private static double measure6(double d, double e, double f, double g) {
        double doubleValue11 = f - e;
        return doubleValue11 <= 1.0E-6 ? 0.5 : AiRotationTrainer.measure7((d - e) / doubleValue11, g);
    }

    private static double measure7(double d, double e) {
        return MathHelper.clamp((double)d, (double)e, (double)(1.0 - e));
    }

    private static Vec3d resolve18(LivingEntity livingEntity) {
        Vec3d vec3d16 = livingEntity.getVelocity();
        Vec3d vec3d17 = new Vec3d(livingEntity.getX() - livingEntity.lastX, livingEntity.getY() - livingEntity.lastY, livingEntity.getZ() - livingEntity.lastZ);
        return vec3d17.lengthSquared() > vec3d16.lengthSquared() ? vec3d17 : vec3d16;
    }

    private static boolean check4(float f, float g) {
        return Math.abs(f) > 0.02f && Math.abs(g) > 0.02f && Math.signum(f) != Math.signum(g);
    }

    private static float measure8(float f, boolean bl) {
        float floatValue63 = Math.abs(f);
        return bl ? 0.0f : floatValue63;
    }

    private static long compute4(AiRotationTrainerState2 aiRotationTrainerState218) {
        if (aiRotationTrainerState218.timestamp > 0L) {
            return aiRotationTrainerState218.timestamp;
        }
        return aiRotationTrainerState218.intValue2 > 0 ? (long)aiRotationTrainerState218.intValue2 * 50L : 0L;
    }

    private static Path resolve19() {
        return AiRotationTrainer.resolve13().resolve("profiles");
    }

    private static Path resolve20() {
        return AiRotationTrainer.resolve19().resolve(AiRotationTrainer.resolve24(defaultValue) + ".json");
    }

    private static Path resolve21() {
        return AiRotationTrainer.resolve13().resolve("models");
    }

    private static Path resolve22() {
        return AiRotationTrainer.resolve21().resolve(AiRotationTrainer.resolve24(defaultValue) + ".json");
    }

    public static boolean check5() {
        return Files.isRegularFile(AiRotationTrainer.resolve22(), new LinkOption[0]);
    }

    public static boolean isFlag6() {
        return flag6;
    }

    private static Path resolve23() {
        return AiRotationTrainer.resolve13().resolve("rotation_pattern.json");
    }

    static String resolve24(String string) {
        String text3 = string != null && !string.isBlank() ? string.trim() : "default";
        int intValue37 = (text3 = text3.replace('\\', '/')).lastIndexOf(47);
        if (intValue37 >= 0) {
            text3 = text3.substring(intValue37 + 1);
        }
        if (text3.endsWith(".json")) {
            text3 = text3.substring(0, text3.length() - 5);
        }
        if ((text3 = text3.replaceAll("[^a-zA-Z0-9._-]", "_")).isBlank() || text3.equals(".") || text3.equals("..")) {
            text3 = "default";
        }
        return text3;
    }

    private static String resolve25(String string) {
        return string != null && string.endsWith(".json") ? string.substring(0, string.length() - 5) : string;
    }

    public static String getDefaultValue() {
        return defaultValue;
    }

    public static synchronized String resolve26(String string) {
        if (flag) {
            return "\u041d\u0435\u043b\u044c\u0437\u044f \u043c\u0435\u043d\u044f\u0442\u044c \u043f\u0440\u043e\u0444\u0438\u043b\u044c \u0432\u043e \u0432\u0440\u0435\u043c\u044f \u0437\u0430\u043f\u0438\u0441\u0438 (.ai stop \u0441\u043d\u0430\u0447\u0430\u043b\u0430).";
        }
        defaultValue = AiRotationTrainer.resolve24(string);
        AiRotationTrainer.ensureProfileExists(defaultValue);
        AiRotationTrainer.invoke16("AI profile: " + defaultValue);
        return "\u0410\u043a\u0442\u0438\u0432\u043d\u044b\u0439 \u043f\u0440\u043e\u0444\u0438\u043b\u044c: " + defaultValue;
    }

    public static synchronized String createProfile(String name) {
        if (flag) {
            return "\u041d\u0435\u043b\u044c\u0437\u044f \u0441\u043e\u0437\u0434\u0430\u0432\u0430\u0442\u044c \u043f\u0440\u043e\u0444\u0438\u043b\u044c \u0432\u043e \u0432\u0440\u0435\u043c\u044f \u0437\u0430\u043f\u0438\u0441\u0438 (.ai stop \u0441\u043d\u0430\u0447\u0430\u043b\u0430).";
        }
        String id = AiRotationTrainer.resolve24(name);
        if (!AiRotationTrainer.ensureProfileExists(id)) {
            return "\u041d\u0435 \u0443\u0434\u0430\u043b\u043e\u0441\u044c \u0441\u043e\u0437\u0434\u0430\u0442\u044c \u043f\u0440\u043e\u0444\u0438\u043b\u044c '" + id + "'.";
        }
        defaultValue = id;
        AiRotationTrainer.invoke16("AI profile created: " + defaultValue);
        return "\u041f\u0440\u043e\u0444\u0438\u043b\u044c '" + defaultValue + "' \u0441\u043e\u0437\u0434\u0430\u043d \u0438 \u0432\u044b\u0431\u0440\u0430\u043d.";
    }

    public static synchronized String createNextProfile() {
        Object candidate;
        block2: {
            List<String> existing = AiRotationTrainer.resolve27();
            String base = "profile";
            candidate = base;
            int n = 2;
            do {
                String check = candidate;
                boolean taken = false;
                for (String p : existing) {
                    if (p == null || !p.equalsIgnoreCase(check)) continue;
                    taken = true;
                    break;
                }
                if (!taken) break block2;
                candidate = base + n;
            } while (++n <= 999);
            candidate = "profile_" + System.currentTimeMillis() % 100000L;
        }
        return AiRotationTrainer.createProfile((String)candidate);
    }

    public static synchronized String deleteProfile(String name) {
        if (flag) {
            return "\u041d\u0435\u043b\u044c\u0437\u044f \u0443\u0434\u0430\u043b\u044f\u0442\u044c \u043f\u0440\u043e\u0444\u0438\u043b\u044c \u0432\u043e \u0432\u0440\u0435\u043c\u044f \u0437\u0430\u043f\u0438\u0441\u0438.";
        }
        String id = AiRotationTrainer.resolve24(name);
        if ("default".equals(id)) {
            return "\u041f\u0440\u043e\u0444\u0438\u043b\u044c default \u043d\u0435\u043b\u044c\u0437\u044f \u0443\u0434\u0430\u043b\u0438\u0442\u044c.";
        }
        try {
            Path pattern = AiRotationTrainer.resolve19().resolve(id + ".json");
            Path model = AiRotationTrainer.resolve21().resolve(id + ".json");
            Files.deleteIfExists(pattern);
            Files.deleteIfExists(model);
            if (id.equals(defaultValue)) {
                defaultValue = "default";
                AiRotationTrainer.ensureProfileExists("default");
            }
            return "\u041f\u0440\u043e\u0444\u0438\u043b\u044c '" + id + "' \u0443\u0434\u0430\u043b\u0451\u043d.";
        }
        catch (Throwable t) {
            return "\u041d\u0435 \u0443\u0434\u0430\u043b\u043e\u0441\u044c \u0443\u0434\u0430\u043b\u0438\u0442\u044c \u043f\u0440\u043e\u0444\u0438\u043b\u044c '" + id + "'.";
        }
    }

    private static boolean ensureProfileExists(String id) {
        try {
            Path path = AiRotationTrainer.resolve19().resolve(AiRotationTrainer.resolve24(id) + ".json");
            Files.createDirectories(path.getParent(), new FileAttribute[0]);
            if (!Files.isRegularFile(path, new LinkOption[0])) {
                AiRotationTrainerState empty = new AiRotationTrainerState();
                empty.intValue = 3;
                empty.items = new ArrayList<AiRotationTrainerState2>();
                try (BufferedWriter writer = Files.newBufferedWriter(path, StandardCharsets.UTF_8, new OpenOption[0]);){
                    GSON.toJson((Object)empty, (Appendable)writer);
                }
            }
            return true;
        }
        catch (Throwable t) {
            return false;
        }
    }

    public static List<String> resolve27() {
        ArrayList<String> arrayList5;
        block17: {
            arrayList5 = new ArrayList<String>();
            arrayList5.add("default");
            if (defaultValue != null && !arrayList5.contains(defaultValue)) {
                arrayList5.add(defaultValue);
            }
            try {
                Path models;
                Path path4 = AiRotationTrainer.resolve19();
                if (Files.isDirectory(path4, new LinkOption[0])) {
                    try (Stream<Path> stream = Files.list(path4);){
                        stream.filter(path -> Files.isRegularFile(path, new LinkOption[0]) && path.getFileName().toString().endsWith(".json")).forEach(path -> {
                            String name = AiRotationTrainer.resolve25(path.getFileName().toString());
                            if (!arrayList5.contains(name)) {
                                arrayList5.add(name);
                            }
                        });
                    }
                }
                if (!Files.isDirectory(models = AiRotationTrainer.resolve21(), new LinkOption[0])) break block17;
                try (Stream<Path> stream = Files.list(models);){
                    stream.filter(path -> Files.isRegularFile(path, new LinkOption[0]) && path.getFileName().toString().endsWith(".json")).forEach(path -> {
                        String name = AiRotationTrainer.resolve25(path.getFileName().toString());
                        if (!arrayList5.contains(name)) {
                            arrayList5.add(name);
                        }
                    });
                }
            }
            catch (Throwable throwable) {
                // empty catch block
            }
        }
        arrayList5.sort(String::compareToIgnoreCase);
        return arrayList5;
    }

    public static synchronized String resolve28() {
        List<String> items4 = AiRotationTrainer.resolve27();
        return items4.isEmpty() ? "\u041f\u0440\u043e\u0444\u0438\u043b\u0438 \u043d\u0435 \u043d\u0430\u0439\u0434\u0435\u043d\u044b. \u0410\u043a\u0442\u0438\u0432\u043d\u044b\u0439: " + defaultValue : "\u041f\u0440\u043e\u0444\u0438\u043b\u0438 (" + items4.size() + "): " + String.join((CharSequence)", ", items4) + " | \u0430\u043a\u0442\u0438\u0432\u043d\u044b\u0439: " + defaultValue;
    }

    private static boolean check6() {
        try {
            AiRotationTrainer.invoke15(aiRotationTrainerState);
            Path path5 = AiRotationTrainer.resolve20();
            Files.createDirectories(path5.getParent(), new FileAttribute[0]);
            try (BufferedWriter bufferedWriter = Files.newBufferedWriter(path5, StandardCharsets.UTF_8, new OpenOption[0]);){
                GSON.toJson((Object)aiRotationTrainerState, (Appendable)bufferedWriter);
            }
            return true;
        }
        catch (Throwable exception4) {
            return false;
        }
    }

    private static AiRotationTrainerState resolve29() {
        try {
            AiRotationTrainerState aiRotationTrainerState4;
            Path path6 = AiRotationTrainer.resolve20();
            if (!Files.isRegularFile(path6, new LinkOption[0])) {
                Path path7 = AiRotationTrainer.resolve23();
                if (!"default".equals(AiRotationTrainer.resolve24(defaultValue)) || !Files.isRegularFile(path7, new LinkOption[0])) {
                    return null;
                }
                path6 = path7;
            }
            try (BufferedReader bufferedReader = Files.newBufferedReader(path6, StandardCharsets.UTF_8);){
                aiRotationTrainerState4 = (AiRotationTrainerState)GSON.fromJson((Reader)bufferedReader, AiRotationTrainerState.class);
            }
            return aiRotationTrainerState4;
        }
        catch (Throwable exception5) {
            return null;
        }
    }

    private static void invoke15(AiRotationTrainerState aiRotationTrainerState5) {
        int intValue38 = aiRotationTrainerState5.intValue;
        aiRotationTrainerState5.intValue = 3;
        if (aiRotationTrainerState5.items == null) {
            aiRotationTrainerState5.items = new ArrayList<AiRotationTrainerState2>();
        }
        if (intValue38 < 2) {
            for (AiRotationTrainerState2 aiRotationTrainerState219 : aiRotationTrainerState5.items) {
                if (aiRotationTrainerState219 == null) continue;
                aiRotationTrainerState219.flag = false;
            }
        }
        if (intValue38 < 3) {
            float floatValue64 = 0.0f;
            float floatValue65 = 0.0f;
            double doubleValue12 = 0.0;
            for (AiRotationTrainerState2 aiRotationTrainerState220 : aiRotationTrainerState5.items) {
                if (aiRotationTrainerState220 == null) continue;
                aiRotationTrainerState220.floatValue9 = aiRotationTrainerState220.floatValue7 - floatValue64;
                aiRotationTrainerState220.floatValue10 = aiRotationTrainerState220.floatValue8 - floatValue65;
                aiRotationTrainerState220.doubleValue8 = aiRotationTrainerState220.doubleValue5 - doubleValue12;
                aiRotationTrainerState220.flag2 = AiRotationTrainer.check4(floatValue64, aiRotationTrainerState220.floatValue7);
                aiRotationTrainerState220.flag3 = AiRotationTrainer.check4(floatValue65, aiRotationTrainerState220.floatValue8);
                boolean bl = aiRotationTrainerState220.flag4 = Math.abs(aiRotationTrainerState220.floatValue7) < 0.035f && Math.abs(aiRotationTrainerState220.floatValue8) < 0.035f;
                if (aiRotationTrainerState220.timestamp <= 0L && aiRotationTrainerState220.intValue2 > 0) {
                    aiRotationTrainerState220.timestamp = (long)aiRotationTrainerState220.intValue2 * 50L;
                }
                floatValue64 = aiRotationTrainerState220.floatValue7;
                floatValue65 = aiRotationTrainerState220.floatValue8;
                doubleValue12 = aiRotationTrainerState220.doubleValue5;
            }
        }
        aiRotationTrainerState5.intValue2 = aiRotationTrainerState5.items.size();
        aiRotationTrainerState5.intValue3 = AiRotationTrainer.compute5(aiRotationTrainerState5.items);
    }

    private static int compute5(List<AiRotationTrainerState2> list) {
        int intValue39 = 0;
        if (list != null) {
            for (AiRotationTrainerState2 aiRotationTrainerState221 : list) {
                if (aiRotationTrainerState221 == null || !aiRotationTrainerState221.flag9) continue;
                ++intValue39;
            }
        }
        return intValue39;
    }

    private static void invoke16(String string) {
        long longValue4;
        AiRotationTrainerState state = aiRotationTrainerState;
        try {
            longValue4 = state == null || state.items == null ? 0L : (long)state.items.size();
        }
        catch (RuntimeException exception7) {
            longValue4 = 0L;
        }
        AiRotationStatus aiRotationStatus = new AiRotationStatus(string, flag, flag6, longValue4, intValue7, 0L, System.currentTimeMillis());
        ATOMIC_REFERENCE.set(aiRotationStatus);
        AiRotationTrainer.notifyStatusListeners(aiRotationStatus);
    }

    private static void notifyStatusListeners(AiRotationStatus status) {
        MinecraftClient minecraft = MinecraftClient.getInstance();
        if (minecraft != null && !minecraft.isOnThread()) {
            minecraft.execute(() -> AiRotationTrainer.dispatchStatusListeners(status));
            return;
        }
        AiRotationTrainer.dispatchStatusListeners(status);
    }

    private static void dispatchStatusListeners(AiRotationStatus status) {
        for (Consumer<AiRotationStatus> consumer2 : COPY_ON_WRITE_ARRAY_LIST) {
            try {
                consumer2.accept(status);
            }
            catch (Throwable throwable) {}
        }
    }

    static {
        intValue2 = -1;
        intValue3 = -1;
        timestamp2 = -1L;
        intValue5 = Integer.MIN_VALUE;
        defaultValue = "default";
        FLOATS = new float[16];
        INTS = new int[3];
        FLOATS_2 = new float[160];
        FLOATS_3 = new float[160];
        floatValue17 = -1.0f;
    }

    static final class AiRotationTrainerState {
        int intValue = 3;
        long timestamp;
        int intValue2;
        int intValue3;
        float floatValue;
        List<AiRotationTrainerState2> items = new ArrayList<AiRotationTrainerState2>();

        AiRotationTrainerState() {
        }
    }

    static final class AiRotationTrainerState2 {
        int intValue;
        float floatValue;
        float floatValue2;
        float floatValue3;
        float floatValue4;
        float floatValue5;
        float floatValue6;
        double doubleValue;
        double doubleValue2;
        double doubleValue3;
        boolean flag;
        float floatValue7;
        float floatValue8;
        float floatValue9;
        float floatValue10;
        boolean flag2;
        boolean flag3;
        boolean flag4;
        float floatValue11;
        float floatValue12;
        boolean flag5;
        boolean flag6;
        boolean flag7;
        boolean flag8;
        double doubleValue4;
        double doubleValue5;
        double doubleValue6;
        double doubleValue7;
        double doubleValue8;
        double doubleValue9;
        double doubleValue10;
        double doubleValue11;
        double doubleValue12;
        double doubleValue13;
        double doubleValue14;
        boolean flag9;
        boolean flag10;
        int intValue2;
        long timestamp;
        float floatValue13;
        boolean flag11;
        float floatValue14;
        int intValue3;

        AiRotationTrainerState2() {
        }
    }
}

