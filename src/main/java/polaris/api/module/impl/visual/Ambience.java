package polaris.api.module.impl.visual;

import java.awt.Color;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.world.LightType;
import net.minecraft.world.biome.Biome;
import net.minecraft.util.math.BlockPos;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.s2c.play.GameStateChangeS2CPacket;
import net.minecraft.network.packet.s2c.play.WorldTimeUpdateS2CPacket;
import net.minecraft.util.math.MathHelper;
import net.minecraft.client.world.ClientWorld;
import polaris.api.events.annotation.SubscribeEvent;
import polaris.api.events.impl.PacketEvent;
import polaris.api.events.impl.TickEvent;
import polaris.api.module.Module;
import polaris.api.module.ModuleCategory;
import polaris.api.settings.impl.BooleanSetting;
import polaris.api.settings.impl.ColorSetting;
import polaris.api.settings.impl.ModeSetting;
import polaris.api.settings.impl.NumberSetting;

public class Ambience
extends Module {
    private static Ambience instance;
    private static final String GAMMA = "Gamma";
    private static final String NIGHT_VISION = "Night Vision";
    private static final String DYNAMIC = "Dynamic";
    private static final String ADAPTIVE = "Adaptive";
    private static final String TORCH = "Torch";
    private final ModeSetting mode = this.register(new ModeSetting("Mode", "World time mode.", "Day", "Day", "Midday", "Night", "Midnight", "Custom"));
    private final NumberSetting customTime = this.register(new NumberSetting("Time", "Custom day time.", 1000.0, 0.0, 24000.0, 100.0));
    private final ModeSetting weather = this.register(new ModeSetting("Weather", "Client weather override.", "Sunny", "Sunny", "Rain", "Thunder", "Snow"));
    private final NumberSetting saturation = this.register(new NumberSetting("Saturation", "World saturation multiplier offset.", 0.0, -1.0, 1.0, 0.05));
    private final NumberSetting brightness = this.register(new NumberSetting("Brightness", "World brightness offset.", 0.0, -1.0, 1.0, 0.05));
    private final BooleanSetting customFog = this.register(new BooleanSetting("Custom Fog", "Recolor the sky (not atmospheric fog).", false));
    private final ColorSetting customFogColor = this.register(new ColorSetting("Fog Color", "Custom sky color.", new Color(200, 214, 229, 255)));
    private final BooleanSetting fullBright = this.register(new BooleanSetting("Full Bright", "Light the world up.", false));
    private final ModeSetting brightMode = this.register(new ModeSetting("Bright Mode", "Full bright technique.", "Gamma", "Gamma", "Night Vision", "Dynamic", "Adaptive", "Torch"));
    private final NumberSetting brightFloor = this.register(new NumberSetting("Bright Floor", "Ambient light floor (Adaptive).", 0.53, 0.5, 0.6, 0.01));
    private final NumberSetting brightCurve = this.register(new NumberSetting("Bright Curve", "Gamma curve (Adaptive).", 1.4, 0.5, 3.0, 0.1));
    private final NumberSetting torchRadius = this.register(new NumberSetting("Torch Radius", "Dynamic light radius (Torch).", 10.0, 5.0, 20.0, 1.0));
    private static volatile boolean torchActive;
    private static volatile float torchRadiusValue;
    private static volatile double torchX;
    private static volatile double torchY;
    private static volatile double torchZ;
    private int lastTorchBlockX = Integer.MIN_VALUE;
    private int lastTorchBlockY = Integer.MIN_VALUE;
    private int lastTorchBlockZ = Integer.MIN_VALUE;
    private boolean torchRangeDirty;
    private int dirtyMinX;
    private int dirtyMinY;
    private int dirtyMinZ;
    private int dirtyMaxX;
    private int dirtyMaxY;
    private int dirtyMaxZ;
    private boolean nightVisionApplied;
    private boolean weatherOverrideActive;
    private boolean cachedServerRaining;
    private float cachedServerRainLevel;
    private float cachedServerThunderLevel;
    private ClientWorld weatherSnapshotLevel;

    public Ambience() {
        super("Ambience", "Changes time, weather and world atmosphere.", ModuleCategory.VISUAL);
        this.customTime.visibleWhen(() -> this.mode.is("Custom"));
        this.customFogColor.visibleWhen(this.customFog::getValue);
        this.brightMode.visibleWhen(this.fullBright::getValue);
        this.brightFloor.visibleWhen(() -> (Boolean)this.fullBright.getValue() != false && this.brightMode.is(ADAPTIVE));
        this.brightCurve.visibleWhen(() -> (Boolean)this.fullBright.getValue() != false && this.brightMode.is(ADAPTIVE));
        this.torchRadius.visibleWhen(() -> (Boolean)this.fullBright.getValue() != false && this.brightMode.is(TORCH));
        this.fullBright.addListener((setting, oldValue, newValue) -> this.onBrightSettingChanged());
        this.brightMode.addListener((setting, oldValue, newValue) -> this.onBrightSettingChanged());
        instance = this;
    }

    public static Ambience getInstance() {
        return instance;
    }

    public float getBrightnessValue() {
        return this.brightness.getFloat();
    }

    private boolean brightActive(String which) {
        return this.isEnabled() && (Boolean)this.fullBright.getValue() != false && this.brightMode.is(which);
    }

    public float getGammaOverride() {
        if (!this.isEnabled() || !((Boolean)this.fullBright.getValue()).booleanValue()) {
            return -1.0f;
        }
        if (this.brightMode.is(GAMMA)) {
            return 200.0f;
        }
        if (this.brightMode.is(DYNAMIC)) {
            return this.dynamicGamma();
        }
        if (this.brightMode.is(ADAPTIVE)) {
            return Ambience.clamp(this.brightCurve.getFloat(), 0.5f, 3.0f);
        }
        return -1.0f;
    }

    public float getAmbientLightFloor() {
        return this.brightActive(ADAPTIVE) ? Ambience.clamp(this.brightFloor.getFloat(), 0.0f, 1.0f) : -1.0f;
    }

    public static boolean isTorchLightActive() {
        return torchActive;
    }

    public static int torchLightAt(int x, int y, int z) {
        return Ambience.torchLightAt((double)x + 0.5, (double)y + 0.5, (double)z + 0.5);
    }

    public static int torchLightAt(double x, double y, double z) {
        if (!torchActive) {
            return 0;
        }
        float radius = torchRadiusValue;
        if (radius <= 0.0f) {
            return 0;
        }
        double dx = x - torchX;
        double dy = y - torchY;
        double dz = z - torchZ;
        double distance = Math.sqrt(dx * dx + dy * dy + dz * dz);
        if (distance >= (double)radius) {
            return 0;
        }
        int light = Math.round(15.0f * (float)(1.0 - distance / (double)radius));
        return light < 1 ? 0 : Math.min(light, 15);
    }

    private float dynamicGamma() {
        if (Ambience.mc.player == null || Ambience.mc.world == null) {
            return 80.0f;
        }
        BlockPos pos = Ambience.mc.player.getBlockPos();
        float blockLight = (float)Ambience.mc.world.getLightLevel(LightType.BLOCK, pos) / 15.0f;
        float skyLight = (float)Ambience.mc.world.getLightLevel(LightType.SKY, pos) / 15.0f;
        float night = Ambience.nightFactor(Ambience.mc.world.getTimeOfDay() % 24000L);
        float ambient = Math.max(blockLight, skyLight * (1.0f - night * 0.7f));
        float darkness = Ambience.clamp(Math.max(1.0f - ambient, night * 0.65f), 0.0f, 1.0f);
        float breathe = (float)Math.sin((double)System.currentTimeMillis() * 0.0018) * 0.035f;
        return 2.0f + Ambience.clamp(darkness + breathe, 0.0f, 1.0f) * 198.0f;
    }

    private static float nightFactor(long dayTime) {
        if (dayTime < 12000L) {
            return 0.0f;
        }
        if (dayTime < 14000L) {
            return (float)(dayTime - 12000L) / 2000.0f;
        }
        if (dayTime < 22000L) {
            return 1.0f;
        }
        return 1.0f - (float)(dayTime - 22000L) / 2000.0f;
    }

    private static float clamp(float value, float min, float max) {
        return Math.max(min, Math.min(max, value));
    }

    private void onBrightSettingChanged() {
        this.clearTorchLight();
        this.clearNightVision();
        if (this.isEnabled() && Ambience.mc.worldRenderer != null) {
            Ambience.mc.worldRenderer.reload();
        }
    }

    private void tickFullBright() {
        if (Ambience.mc.player == null) {
            return;
        }
        if (((Boolean)this.fullBright.getValue()).booleanValue() && this.brightMode.is(NIGHT_VISION)) {
            Ambience.mc.player.addStatusEffect(new StatusEffectInstance(StatusEffects.NIGHT_VISION, 300, 0, false, false));
            this.nightVisionApplied = true;
        } else {
            this.clearNightVision();
        }
        this.tickTorchLight();
    }

    private void tickTorchLight() {
        if (!this.brightActive(TORCH) || Ambience.mc.world == null || Ambience.mc.worldRenderer == null) {
            this.clearTorchLight();
            return;
        }
        torchRadiusValue = this.torchRadius.getFloat();
        torchX = Ambience.mc.player.getX();
        torchY = Ambience.mc.player.getEyeY();
        torchZ = Ambience.mc.player.getZ();
        torchActive = true;
        int blockX = MathHelper.floor((double)torchX);
        int blockY = MathHelper.floor((double)Ambience.mc.player.getY());
        int blockZ = MathHelper.floor((double)torchZ);
        if (blockX == this.lastTorchBlockX && blockY == this.lastTorchBlockY && blockZ == this.lastTorchBlockZ) {
            return;
        }
        if (this.torchRangeDirty) {
            Ambience.mc.worldRenderer.scheduleChunkRenders(this.dirtyMinX, this.dirtyMinY, this.dirtyMinZ, this.dirtyMaxX, this.dirtyMaxY, this.dirtyMaxZ);
        }
        int reach = MathHelper.ceil((float)torchRadiusValue) + 1;
        this.dirtyMinX = blockX - reach;
        this.dirtyMinY = blockY - reach;
        this.dirtyMinZ = blockZ - reach;
        this.dirtyMaxX = blockX + reach;
        this.dirtyMaxY = blockY + reach;
        this.dirtyMaxZ = blockZ + reach;
        this.torchRangeDirty = true;
        Ambience.mc.worldRenderer.scheduleChunkRenders(this.dirtyMinX, this.dirtyMinY, this.dirtyMinZ, this.dirtyMaxX, this.dirtyMaxY, this.dirtyMaxZ);
        this.lastTorchBlockX = blockX;
        this.lastTorchBlockY = blockY;
        this.lastTorchBlockZ = blockZ;
    }

    private void clearTorchLight() {
        if (!torchActive && !this.torchRangeDirty) {
            return;
        }
        torchActive = false;
        if (this.torchRangeDirty && Ambience.mc.worldRenderer != null) {
            Ambience.mc.worldRenderer.scheduleChunkRenders(this.dirtyMinX, this.dirtyMinY, this.dirtyMinZ, this.dirtyMaxX, this.dirtyMaxY, this.dirtyMaxZ);
        }
        this.torchRangeDirty = false;
        this.lastTorchBlockX = Integer.MIN_VALUE;
        this.lastTorchBlockY = Integer.MIN_VALUE;
        this.lastTorchBlockZ = Integer.MIN_VALUE;
    }

    private void clearNightVision() {
        if (this.nightVisionApplied && Ambience.mc.player != null) {
            Ambience.mc.player.removeStatusEffect(StatusEffects.NIGHT_VISION);
        }
        this.nightVisionApplied = false;
    }

    public float getSaturationFactor() {
        return Math.clamp(1.0f + this.saturation.getFloat(), 0.0f, 2.0f);
    }

    public boolean hasCustomSkyColor() {
        return this.isEnabled() && (Boolean)this.customFog.getValue() != false;
    }

    public boolean hasCustomFog() {
        return this.hasCustomSkyColor();
    }

    public int getCustomFogColor() {
        return this.customFogColor.getValue().getRGB();
    }

    public int getCustomSkyColor() {
        return this.customFogColor.getValue().getRGB();
    }

    public long getInternalTime() {
        if (this.mode.is("Day")) {
            return 1000L;
        }
        if (this.mode.is("Midday")) {
            return 6000L;
        }
        if (this.mode.is("Night")) {
            return 13000L;
        }
        if (this.mode.is("Midnight")) {
            return 18000L;
        }
        return (long)((Double)this.customTime.getValue()).doubleValue();
    }

    public void syncWeather(ClientWorld level, ClientWorld.Properties levelData) {
        if (level == null || levelData == null) {
            this.clearWeatherSnapshot();
            return;
        }
        if (this.weatherSnapshotLevel != level) {
            this.clearWeatherSnapshot();
        }
        if (!this.weatherOverrideActive) {
            this.cachedServerRaining = levelData.isRaining();
            this.cachedServerRainLevel = level.getRainGradient(1.0f);
            this.cachedServerThunderLevel = level.getThunderGradient(1.0f);
            this.weatherOverrideActive = true;
            this.weatherSnapshotLevel = level;
        }
        boolean raining = this.shouldForcePrecipitation();
        levelData.setRaining(raining);
        level.setRainGradient(raining ? 1.0f : 0.0f);
        level.setThunderGradient(this.weather.is("Thunder") ? 1.0f : 0.0f);
    }

    public Biome.Precipitation getForcedPrecipitation() {
        if (!this.isEnabled()) {
            return null;
        }
        if (this.weather.is("Snow")) {
            return Biome.Precipitation.SNOW;
        }
        if (this.weather.is("Rain") || this.weather.is("Thunder")) {
            return Biome.Precipitation.RAIN;
        }
        return Biome.Precipitation.NONE;
    }

    public boolean shouldForceSnow() {
        return this.getForcedPrecipitation() == Biome.Precipitation.SNOW;
    }

    @Override
    protected void onEnable() {
        if (((Boolean)this.fullBright.getValue()).booleanValue() && Ambience.mc.worldRenderer != null) {
            Ambience.mc.worldRenderer.reload();
        }
    }

    @Override
    protected void onDisable() {
        ClientWorld NarrationMessageBuilder = Ambience.mc.world;
        if (NarrationMessageBuilder instanceof ClientWorld) {
            ClientWorld level = NarrationMessageBuilder;
            this.restoreWeather(level, level.getLevelProperties());
        } else {
            this.clearWeatherSnapshot();
        }
        boolean rebake = (Boolean)this.fullBright.getValue();
        this.clearTorchLight();
        this.clearNightVision();
        if (rebake && Ambience.mc.worldRenderer != null) {
            Ambience.mc.worldRenderer.reload();
        }
    }

    @SubscribeEvent
    private void onTick(TickEvent.Post event) {
        this.tickFullBright();
    }

    @SubscribeEvent
    private void onPacket(PacketEvent event) {
        if (!event.isReceive()) {
            return;
        }
        if (event.getPacket() instanceof WorldTimeUpdateS2CPacket && this.isEnabled()) {
            event.cancel();
            return;
        }
        Packet<?> packet2 = event.getPacket();
        if (!(packet2 instanceof GameStateChangeS2CPacket)) {
            return;
        }
        GameStateChangeS2CPacket packet = (GameStateChangeS2CPacket)packet2;
        GameStateChangeS2CPacket.Reason type = packet.getReason();
        if (!Ambience.isWeatherPacket(type)) {
            return;
        }
        this.updateCachedWeather(packet);
        if (this.isEnabled()) {
            event.cancel();
        }
    }

    private boolean shouldForcePrecipitation() {
        return this.weather.is("Rain") || this.weather.is("Thunder") || this.weather.is("Snow");
    }

    private void restoreWeather(ClientWorld level, ClientWorld.Properties levelData) {
        if (!this.weatherOverrideActive) {
            return;
        }
        levelData.setRaining(this.cachedServerRaining);
        level.setRainGradient(this.cachedServerRainLevel);
        level.setThunderGradient(this.cachedServerThunderLevel);
        this.clearWeatherSnapshot();
    }

    private void clearWeatherSnapshot() {
        this.weatherOverrideActive = false;
        this.weatherSnapshotLevel = null;
    }

    private void updateCachedWeather(GameStateChangeS2CPacket packet) {
        GameStateChangeS2CPacket.Reason type = packet.getReason();
        if (type == GameStateChangeS2CPacket.RAIN_STARTED) {
            this.cachedServerRaining = true;
            this.cachedServerRainLevel = Math.max(this.cachedServerRainLevel, 1.0f);
            return;
        }
        if (type == GameStateChangeS2CPacket.RAIN_STOPPED) {
            this.cachedServerRaining = false;
            this.cachedServerRainLevel = 0.0f;
            this.cachedServerThunderLevel = 0.0f;
            return;
        }
        if (type == GameStateChangeS2CPacket.RAIN_GRADIENT_CHANGED) {
            this.cachedServerRainLevel = Math.clamp(packet.getValue(), 0.0f, 1.0f);
            this.cachedServerRaining = this.cachedServerRainLevel > 1.0E-4f;
            return;
        }
        if (type == GameStateChangeS2CPacket.THUNDER_GRADIENT_CHANGED) {
            this.cachedServerThunderLevel = Math.clamp(packet.getValue(), 0.0f, 1.0f);
        }
    }

    private static boolean isWeatherPacket(GameStateChangeS2CPacket.Reason type) {
        return type == GameStateChangeS2CPacket.RAIN_STARTED || type == GameStateChangeS2CPacket.RAIN_STOPPED || type == GameStateChangeS2CPacket.RAIN_GRADIENT_CHANGED || type == GameStateChangeS2CPacket.THUNDER_GRADIENT_CHANGED;
    }

    static {
        torchRadiusValue = 10.0f;
    }
}

