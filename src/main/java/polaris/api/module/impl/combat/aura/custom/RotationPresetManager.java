package polaris.api.module.impl.combat.aura.custom;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.annotations.SerializedName;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.Reader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Base64;
import java.util.List;
import net.minecraft.client.MinecraftClient;

public final class RotationPresetManager {
    public static final String[] MULTIPOINT = new String[]{"Multipoint", "Center", "Eyes", "Closest"};
    public static final String[] CYCLE = new String[]{"Cycle", "Closest", "Random"};
    public static final String[] SMOOTH = new String[]{"Smooth", "Static", "Locked"};
    public static final String[] FUNTIME = new String[]{"FunTime", "Spooky", "Holy", "Matrix", "Smooth", "Snap"};
    public static final String CUSTOM = "Custom";
    public static final int INT_VALUE = 12;
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private static RotationPresetManager instance;
    @SerializedName(value="name")
    public String funtime = "FunTime";
    @SerializedName(value="engine")
    public String funtime2 = "FunTime";
    @SerializedName(value="preset")
    public String funtime3 = "FunTime";
    @SerializedName(value="pointMode")
    public String multipoint = "Multipoint";
    @SerializedName(value="yawSpeedMin")
    public float floatValue = 35.0f;
    @SerializedName(value="yawSpeedMax")
    public float floatValue2 = 55.0f;
    @SerializedName(value="pitchSpeedMin")
    public float floatValue3 = 6.0f;
    @SerializedName(value="pitchSpeedMax")
    public float floatValue4 = 12.0f;
    @SerializedName(value="attackYawSpeed")
    public float floatValue5 = 65.0f;
    @SerializedName(value="attackPitchSpeed")
    public float floatValue6 = 22.0f;
    @SerializedName(value="yawRandom")
    public float floatValue7 = 4.0f;
    @SerializedName(value="pitchRandom")
    public float floatValue8 = 3.0f;
    @SerializedName(value="oscillateX")
    public float floatValue9 = 0.2f;
    @SerializedName(value="oscillateY")
    public float floatValue10 = 0.12f;
    @SerializedName(value="oscillateSpeed")
    public float floatValue11 = 1.0f;
    @SerializedName(value="sidePointOffset")
    public float floatValue12 = 0.0f;
    @SerializedName(value="returnSpeed")
    public float floatValue13 = 30.0f;
    @SerializedName(value="moveHead")
    public boolean flag = false;
    @SerializedName(value="multipointMode")
    public String cycle = "Cycle";
    @SerializedName(value="pointDwell")
    public float floatValue14 = 0.9f;
    @SerializedName(value="pitchFollow")
    public String smooth = "Smooth";
    @SerializedName(value="yawOffset")
    public float floatValue15 = 0.0f;
    @SerializedName(value="pitchOffset")
    public float floatValue16 = 0.0f;
    @SerializedName(value="pitchMin")
    public float floatValue17 = -90.0f;
    @SerializedName(value="pitchMax")
    public float floatValue18 = 90.0f;
    @SerializedName(value="headLead")
    public float floatValue19 = 0.0f;
    @SerializedName(value="overlayLerp")
    public float floatValue20 = 0.35f;
    @SerializedName(value="overlayAimSpeed")
    public float floatValue21 = 1.0f;
    @SerializedName(value="pointSwitchSpeed")
    public float floatValue22 = 1.0f;
    @SerializedName(value="lookAway")
    public boolean flag2 = false;
    @SerializedName(value="lookAwayAngle")
    public float floatValue23 = 80.0f;
    @SerializedName(value="lookAwayInterval")
    public float floatValue24 = 5.0f;
    @SerializedName(value="points")
    public List<RotationPresetManagerState> items = new ArrayList<RotationPresetManagerState>();
    public static final String WILD_ROT = "WILD-ROT:";

    private RotationPresetManager() {
    }

    public static synchronized RotationPresetManager resolve() {
        if (instance == null) {
            instance = RotationPresetManager.resolve5();
        }
        instance.invoke();
        return instance;
    }

    public synchronized void invoke() {
        this.invoke6();
        if (this.multipoint == null || !RotationPresetManager.check(MULTIPOINT, this.multipoint)) {
            this.multipoint = "Multipoint";
        }
        if (this.cycle == null || !RotationPresetManager.check(CYCLE, this.cycle)) {
            this.cycle = "Cycle";
        }
        if (this.smooth == null || !RotationPresetManager.check(SMOOTH, this.smooth)) {
            this.smooth = "Smooth";
        }
        if (this.items == null) {
            this.items = new ArrayList<RotationPresetManagerState>();
        }
        while (this.items.size() > 12) {
            this.items.remove(this.items.size() - 1);
        }
        for (RotationPresetManagerState rotationPresetManagerState : this.items) {
            rotationPresetManagerState.floatValue = RotationPresetManager.measure(rotationPresetManagerState.floatValue, -0.5f, 0.5f);
            rotationPresetManagerState.floatValue2 = RotationPresetManager.measure(rotationPresetManagerState.floatValue2, 0.0f, 1.0f);
        }
        this.floatValue = RotationPresetManager.measure(this.floatValue, 0.0f, 200.0f);
        this.floatValue2 = RotationPresetManager.measure(this.floatValue2, 0.0f, 200.0f);
        if (this.floatValue2 < this.floatValue) {
            this.floatValue2 = this.floatValue;
        }
        this.floatValue3 = RotationPresetManager.measure(this.floatValue3, 0.0f, 200.0f);
        this.floatValue4 = RotationPresetManager.measure(this.floatValue4, 0.0f, 200.0f);
        if (this.floatValue4 < this.floatValue3) {
            this.floatValue4 = this.floatValue3;
        }
        this.floatValue5 = RotationPresetManager.measure(this.floatValue5, 0.0f, 240.0f);
        this.floatValue6 = RotationPresetManager.measure(this.floatValue6, 0.0f, 240.0f);
        this.floatValue7 = RotationPresetManager.measure(this.floatValue7, 0.0f, 20.0f);
        this.floatValue8 = RotationPresetManager.measure(this.floatValue8, 0.0f, 20.0f);
        this.floatValue9 = RotationPresetManager.measure(this.floatValue9, 0.0f, 1.0f);
        this.floatValue10 = RotationPresetManager.measure(this.floatValue10, 0.0f, 1.0f);
        this.floatValue11 = RotationPresetManager.measure(this.floatValue11, 0.2f, 3.0f);
        this.floatValue12 = RotationPresetManager.measure(this.floatValue12, 0.0f, 0.6f);
        this.floatValue13 = RotationPresetManager.measure(this.floatValue13, 5.0f, 120.0f);
        this.floatValue14 = RotationPresetManager.measure(this.floatValue14, 0.1f, 3.0f);
        this.floatValue15 = RotationPresetManager.measure(this.floatValue15, -30.0f, 30.0f);
        this.floatValue16 = RotationPresetManager.measure(this.floatValue16, -30.0f, 30.0f);
        this.floatValue17 = RotationPresetManager.measure(this.floatValue17, -90.0f, 0.0f);
        this.floatValue18 = RotationPresetManager.measure(this.floatValue18, 0.0f, 90.0f);
        this.floatValue19 = RotationPresetManager.measure(this.floatValue19, 0.0f, 0.6f);
        this.floatValue20 = RotationPresetManager.measure(this.floatValue20, 0.05f, 1.0f);
        this.floatValue21 = RotationPresetManager.measure(this.floatValue21, 0.2f, 3.0f);
        this.floatValue22 = RotationPresetManager.measure(this.floatValue22, 0.1f, 3.0f);
        this.floatValue23 = RotationPresetManager.measure(this.floatValue23, 0.0f, 90.0f);
        this.floatValue24 = RotationPresetManager.measure(this.floatValue24, 1.5f, 15.0f);
    }

    public synchronized void invoke2(float f, float g) {
        if (this.items.size() < 12) {
            this.items.add(new RotationPresetManagerState(RotationPresetManager.measure(f, -0.5f, 0.5f), RotationPresetManager.measure(g, 0.0f, 1.0f)));
            RotationPresetManager.invoke10();
        }
    }

    public synchronized void invoke3() {
        this.items.clear();
        RotationPresetManager.invoke10();
    }

    public synchronized void invoke4(RotationPresetManagerState rotationPresetManagerState2) {
        this.items.remove(rotationPresetManagerState2);
        RotationPresetManager.invoke10();
    }

    private static boolean check(String[] strings, String string) {
        for (String text : strings) {
            if (!text.equals(string)) continue;
            return true;
        }
        return false;
    }

    public synchronized void invoke5(String string) {
        switch (string) {
            case "FunTime": {
                this.multipoint = "Multipoint";
                this.floatValue = 35.0f;
                this.floatValue2 = 55.0f;
                this.floatValue3 = 5.0f;
                this.floatValue4 = 10.0f;
                this.floatValue5 = 65.0f;
                this.floatValue6 = 22.0f;
                this.floatValue7 = 4.3f;
                this.floatValue8 = 3.6f;
                this.floatValue9 = 0.2f;
                this.floatValue10 = 0.13f;
                this.floatValue11 = 1.0f;
                this.floatValue12 = 0.0f;
                this.floatValue13 = 30.0f;
                break;
            }
            case "Spooky": {
                this.multipoint = "Multipoint";
                this.floatValue = 40.0f;
                this.floatValue2 = 60.0f;
                this.floatValue3 = 10.0f;
                this.floatValue4 = 21.0f;
                this.floatValue5 = 60.0f;
                this.floatValue6 = 25.0f;
                this.floatValue7 = 3.0f;
                this.floatValue8 = 6.0f;
                this.floatValue9 = 0.12f;
                this.floatValue10 = 0.05f;
                this.floatValue11 = 1.2f;
                this.floatValue12 = 0.0f;
                this.floatValue13 = 30.0f;
                break;
            }
            case "Holy": {
                this.multipoint = "Center";
                this.floatValue = 50.0f;
                this.floatValue2 = 70.0f;
                this.floatValue3 = 10.0f;
                this.floatValue4 = 20.0f;
                this.floatValue5 = 70.0f;
                this.floatValue6 = 24.0f;
                this.floatValue7 = 2.0f;
                this.floatValue8 = 2.0f;
                this.floatValue9 = 0.2f;
                this.floatValue10 = 0.3f;
                this.floatValue11 = 0.7f;
                this.floatValue12 = 0.0f;
                this.floatValue13 = 30.0f;
                break;
            }
            case "Matrix": {
                this.multipoint = "Eyes";
                this.floatValue = 38.0f;
                this.floatValue2 = 43.0f;
                this.floatValue3 = 3.0f;
                this.floatValue4 = 5.0f;
                this.floatValue5 = 43.0f;
                this.floatValue6 = 6.0f;
                this.floatValue7 = 3.0f;
                this.floatValue8 = 4.0f;
                this.floatValue9 = 0.4f;
                this.floatValue10 = 0.02f;
                this.floatValue11 = 1.4f;
                this.floatValue12 = 0.0f;
                this.floatValue13 = 30.0f;
                break;
            }
            case "Smooth": {
                this.multipoint = "Center";
                this.floatValue = 18.0f;
                this.floatValue2 = 26.0f;
                this.floatValue3 = 4.0f;
                this.floatValue4 = 8.0f;
                this.floatValue5 = 30.0f;
                this.floatValue6 = 12.0f;
                this.floatValue7 = 0.5f;
                this.floatValue8 = 0.5f;
                this.floatValue9 = 0.0f;
                this.floatValue10 = 0.0f;
                this.floatValue11 = 1.0f;
                this.floatValue12 = 0.0f;
                this.floatValue13 = 20.0f;
                break;
            }
            case "Snap": {
                this.multipoint = "Closest";
                this.floatValue = 120.0f;
                this.floatValue2 = 180.0f;
                this.floatValue3 = 80.0f;
                this.floatValue4 = 120.0f;
                this.floatValue5 = 200.0f;
                this.floatValue6 = 160.0f;
                this.floatValue7 = 1.0f;
                this.floatValue8 = 1.0f;
                this.floatValue9 = 0.0f;
                this.floatValue10 = 0.0f;
                this.floatValue11 = 1.0f;
                this.floatValue12 = 0.0f;
                this.floatValue13 = 40.0f;
            }
        }
        this.funtime = string;
        if (CUSTOM.equals(string)) {
            this.funtime2 = CUSTOM;
            this.funtime3 = CUSTOM;
        } else if (RotationPresetManager.check(FUNTIME, string)) {
            this.funtime2 = string;
            this.funtime3 = string;
        } else {
            this.funtime2 = CUSTOM;
            this.funtime3 = CUSTOM;
        }
        this.invoke();
        RotationPresetManager.invoke10();
    }

    private synchronized void invoke6() {
        String text2 = RotationPresetManager.resolve3(this.funtime3);
        if (text2 == null) {
            text2 = RotationPresetManager.resolve3(this.funtime);
        }
        if (text2 == null) {
            text2 = RotationPresetManager.resolve3(this.funtime2);
        }
        if (text2 != null) {
            this.funtime3 = text2;
            this.funtime = text2;
            this.funtime2 = text2;
        } else if (this.check2()) {
            this.funtime = CUSTOM;
            this.funtime2 = CUSTOM;
            this.funtime3 = CUSTOM;
        } else {
            if (this.funtime2 == null || this.funtime2.isBlank()) {
                this.funtime2 = CUSTOM;
            }
            if (!CUSTOM.equals(this.funtime2) && !RotationPresetManager.check(FUNTIME, this.funtime2)) {
                this.funtime2 = CUSTOM;
            }
            if (this.funtime == null || this.funtime.isBlank()) {
                this.funtime = this.funtime2;
            }
            if (this.funtime3 == null || this.funtime3.isBlank()) {
                this.funtime3 = CUSTOM.equals(this.funtime2) ? CUSTOM : this.funtime2;
            }
        }
    }

    private boolean check2() {
        return CUSTOM.equalsIgnoreCase(RotationPresetManager.resolve2(this.funtime3)) || CUSTOM.equalsIgnoreCase(RotationPresetManager.resolve2(this.funtime)) || "custom".equalsIgnoreCase(RotationPresetManager.resolve2(this.funtime));
    }

    private static String resolve2(String string) {
        return string == null ? "" : string.trim();
    }

    private static String resolve3(String string) {
        if (string != null && !string.isBlank()) {
            String text3 = string.trim();
            if (!CUSTOM.equalsIgnoreCase(text3) && !"custom".equalsIgnoreCase(text3)) {
                for (String text4 : FUNTIME) {
                    if (!text4.equalsIgnoreCase(text3)) continue;
                    return text4;
                }
                return null;
            }
            return null;
        }
        return null;
    }

    public synchronized void invoke7() {
        this.invoke5("FunTime");
        this.items.clear();
        this.cycle = "Cycle";
        this.floatValue14 = 0.9f;
        this.floatValue22 = 1.0f;
        this.flag = false;
        this.invoke8();
        this.invoke();
        RotationPresetManager.invoke10();
    }

    private synchronized void invoke8() {
        this.smooth = "Smooth";
        this.floatValue15 = 0.0f;
        this.floatValue16 = 0.0f;
        this.floatValue17 = -90.0f;
        this.floatValue18 = 90.0f;
        this.floatValue19 = 0.0f;
        this.floatValue20 = 0.35f;
        this.floatValue21 = 1.0f;
        this.flag2 = false;
        this.floatValue23 = 80.0f;
        this.floatValue24 = 5.0f;
    }

    public synchronized String resolve4() {
        this.invoke();
        String text5 = GSON.toJson((Object)this);
        String text6 = Base64.getUrlEncoder().withoutPadding().encodeToString(text5.getBytes(StandardCharsets.UTF_8));
        return "POLARIS-ROT:" + text6;
    }

    public static synchronized boolean check3(String string) {
        if (string == null) {
            return false;
        }
        String text7 = string.trim();
        if (text7.startsWith("POLARIS-ROT:")) {
            text7 = text7.substring("POLARIS-ROT:".length());
        } else if (text7.startsWith(WILD_ROT)) {
            text7 = text7.substring(WILD_ROT.length());
        }
        text7 = text7.trim();
        if (text7.isEmpty()) {
            return false;
        }
        try {
            byte[] byteValues = Base64.getUrlDecoder().decode(text7);
            String text8 = new String(byteValues, StandardCharsets.UTF_8);
            RotationPresetManager rotationPresetManager = (RotationPresetManager)GSON.fromJson(text8, RotationPresetManager.class);
            if (rotationPresetManager == null) {
                return false;
            }
            RotationPresetManager rotationPresetManager2 = RotationPresetManager.resolve();
            rotationPresetManager2.invoke9(rotationPresetManager);
            rotationPresetManager2.invoke();
            RotationPresetManager.invoke10();
            return true;
        }
        catch (Throwable exception) {
            return false;
        }
    }

    private synchronized void invoke9(RotationPresetManager rotationPresetManager3) {
        this.funtime = rotationPresetManager3.funtime;
        this.funtime2 = rotationPresetManager3.funtime2;
        this.funtime3 = rotationPresetManager3.funtime3;
        this.multipoint = rotationPresetManager3.multipoint;
        this.floatValue = rotationPresetManager3.floatValue;
        this.floatValue2 = rotationPresetManager3.floatValue2;
        this.floatValue3 = rotationPresetManager3.floatValue3;
        this.floatValue4 = rotationPresetManager3.floatValue4;
        this.floatValue5 = rotationPresetManager3.floatValue5;
        this.floatValue6 = rotationPresetManager3.floatValue6;
        this.floatValue7 = rotationPresetManager3.floatValue7;
        this.floatValue8 = rotationPresetManager3.floatValue8;
        this.floatValue9 = rotationPresetManager3.floatValue9;
        this.floatValue10 = rotationPresetManager3.floatValue10;
        this.floatValue11 = rotationPresetManager3.floatValue11;
        this.floatValue12 = rotationPresetManager3.floatValue12;
        this.floatValue13 = rotationPresetManager3.floatValue13;
        this.flag = rotationPresetManager3.flag;
        this.cycle = rotationPresetManager3.cycle;
        this.floatValue14 = rotationPresetManager3.floatValue14;
        this.smooth = rotationPresetManager3.smooth;
        this.floatValue15 = rotationPresetManager3.floatValue15;
        this.floatValue16 = rotationPresetManager3.floatValue16;
        this.floatValue17 = rotationPresetManager3.floatValue17;
        this.floatValue18 = rotationPresetManager3.floatValue18;
        this.floatValue19 = rotationPresetManager3.floatValue19;
        this.floatValue20 = rotationPresetManager3.floatValue20;
        this.floatValue21 = rotationPresetManager3.floatValue21;
        this.floatValue22 = rotationPresetManager3.floatValue22;
        this.flag2 = rotationPresetManager3.flag2;
        this.floatValue23 = rotationPresetManager3.floatValue23;
        this.floatValue24 = rotationPresetManager3.floatValue24;
        this.items = new ArrayList<RotationPresetManagerState>();
        if (rotationPresetManager3.items != null) {
            for (RotationPresetManagerState rotationPresetManagerState3 : rotationPresetManager3.items) {
                if (rotationPresetManagerState3 == null) continue;
                this.items.add(new RotationPresetManagerState(rotationPresetManagerState3.floatValue, rotationPresetManagerState3.floatValue2));
            }
        }
    }

    public static synchronized void invoke10() {
        File file;
        if (instance != null && (file = RotationPresetManager.resolve6()) != null) {
            try {
                File file2 = file.getParentFile();
                if (file2 != null && !file2.exists()) {
                    file2.mkdirs();
                }
                try (FileWriter fileWriter = new FileWriter(file);){
                    GSON.toJson((Object)instance, (Appendable)fileWriter);
                }
            }
            catch (Throwable throwable) {
                // empty catch block
            }
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static RotationPresetManager resolve5() {
        File file3 = RotationPresetManager.resolve6();
        if (file3 != null && file3.exists()) {
            try (FileReader fileReader = new FileReader(file3);){
                RotationPresetManager rotationPresetManager5 = (RotationPresetManager)GSON.fromJson((Reader)fileReader, RotationPresetManager.class);
                if (rotationPresetManager5 == null) {
                    RotationPresetManager rotationPresetManager = new RotationPresetManager();
                    return rotationPresetManager;
                }
                RotationPresetManager rotationPresetManager4 = rotationPresetManager5;
                return rotationPresetManager4;
            }
            catch (Throwable exception3) {
                return new RotationPresetManager();
            }
        }
        RotationPresetManager rotationPresetManager6 = new RotationPresetManager();
        rotationPresetManager6.invoke();
        return rotationPresetManager6;
    }

    private static File resolve6() {
        File dir = null;
        try {
            MinecraftClient mc = MinecraftClient.getInstance();
            if (mc != null && mc.runDirectory != null) {
                dir = new File(mc.runDirectory, "polaris/AI");
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        if (dir == null) {
            return null;
        }
        if (!dir.exists()) {
            dir.mkdirs();
        }
        return new File(dir, "custom-rotation.json");
    }

    private static float measure(float f, float g, float h) {
        return !Float.isFinite(f) ? g : Math.max(g, Math.min(h, f));
    }

    public static final class RotationPresetManagerState {
        @SerializedName(value="x")
        public float floatValue;
        @SerializedName(value="y")
        public float floatValue2;

        public RotationPresetManagerState() {
        }

        public RotationPresetManagerState(float f, float g) {
            this.floatValue = f;
            this.floatValue2 = g;
        }
    }
}

