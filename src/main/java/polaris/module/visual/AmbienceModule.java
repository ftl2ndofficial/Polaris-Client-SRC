package polaris.module.visual;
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


import java.awt.Color;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.world.LightType;
import net.minecraft.util.math.BlockPos;
import net.minecraft.network.packet.s2c.play.GameStateChangeS2CPacket;
import net.minecraft.network.packet.s2c.play.WorldTimeUpdateS2CPacket;
import net.minecraft.util.math.MathHelper;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.world.biome.Biome.Precipitation;
import net.minecraft.network.packet.s2c.play.GameStateChangeS2CPacket.Reason;
import net.minecraft.client.world.ClientWorld.Properties;

@dtp3NYrM8Z
@VaQXV
@Ml5nP
public class AmbienceModule extends Module {
   public int dirtyMaxX;
   public int dirtyMaxY;
   public final ListSetting customFogColor;
   public int dirtyMinZ;
   public static volatile double torchZ;
   public static final String NIGHT_VISION = "Night Vision";
   public final StringSetting customTime;
   public static AmbienceModule instance;
   public final KeybindSetting brightMode;
   public static final String GAMMA = "Gamma";
   public final ModeSetting fullBright;
   public int dirtyMinY;
   public boolean cachedServerRaining;
   public static final String ADAPTIVE = "Adaptive";
   public int lastTorchBlockZ;
   public static volatile float torchRadiusValue = 10.0F;
   public static volatile double torchX;
   public boolean torchRangeDirty;
   public int lastTorchBlockX;
   public boolean nightVisionApplied;
   public float cachedServerThunderLevel;
   public final StringSetting brightness;
   public boolean weatherOverrideActive;
   public static volatile boolean torchActive;
   public final KeybindSetting weather;
   public final ModeSetting customFog;
   private final KeybindSetting mode = this.register(
      new KeybindSetting(
         "Mode",
         "World time mode.",
         "Day",
         "Day",
         "Midday",
         "Night",
         "Midnight",
         "Custom"
      )
   );
   public int lastTorchBlockY;
   public ClientWorld weatherSnapshotLevel;
   public final StringSetting torchRadius;
   public final StringSetting brightFloor;
   public int dirtyMaxZ;
   public float cachedServerRainLevel;
   public final StringSetting saturation;
   public static final String TORCH = "Torch";
   public final StringSetting brightCurve;
   public static final String DYNAMIC = "Dynamic";
   public static volatile double torchY;
   public int dirtyMinX;

   public AmbienceModule() {
      super(
         "Ambience",
         "Changes time, weather and world atmosphere.",
         Category.VISUAL
      );
      this.customTime = this.register(
         new StringSetting(
            "Time", "Custom day time.", 1000.0, 0.0, 24000.0, 100.0
         )
      );
      this.weather = this.register(
         new KeybindSetting(
            "Weather",
            "Client weather override.",
            "Sunny",
            "Sunny",
            "Rain",
            "Thunder",
            "Snow"
         )
      );
      this.saturation = this.register(
         new StringSetting(
            "Saturation",
            "World saturation multiplier offset.",
            0.0,
            -1.0,
            1.0,
            0.05
         )
      );
      this.brightness = this.register(
         new StringSetting(
            "Brightness", "World brightness offset.", 0.0, -1.0, 1.0, 0.05
         )
      );
      this.customFog = this.register(
         new ModeSetting(
            "Custom Fog",
            "Recolor the sky (not atmospheric fog).",
            false
         )
      );
      this.customFogColor = this.register(
         new ListSetting(
            "Fog Color", "Custom sky color.", new Color(200, 214, 229, 255)
         )
      );
      this.fullBright = this.register(
         new ModeSetting("Full Bright", "Light the world up.", false)
      );
      this.brightMode = this.register(
         new KeybindSetting(
            "Bright Mode",
            "Full bright technique.",
            "Gamma",
            "Gamma",
            "Night Vision",
            "Dynamic",
            "Adaptive",
            "Torch"
         )
      );
      this.brightFloor = this.register(
         new StringSetting(
            "Bright Floor",
            "Ambient light floor (Adaptive).",
            0.53,
            0.5,
            0.6,
            0.01
         )
      );
      this.brightCurve = this.register(
         new StringSetting(
            "Bright Curve", "Gamma curve (Adaptive).", 1.4, 0.5, 3.0, 0.1
         )
      );
      this.torchRadius = this.register(
         new StringSetting(
            "Torch Radius",
            "Dynamic light radius (Torch).",
            10.0,
            5.0,
            20.0,
            1.0
         )
      );
      this.lastTorchBlockX = Integer.MIN_VALUE;
      this.lastTorchBlockY = Integer.MIN_VALUE;
      this.lastTorchBlockZ = Integer.MIN_VALUE;
      this.customTime.visibleWhen(() -> this.mode.is("Custom"));
      this.customFogColor.visibleWhen(this.customFog::getValue);
      this.brightMode.visibleWhen(this.fullBright::getValue);
      this.brightFloor.visibleWhen(() -> this.fullBright.getValue() && this.brightMode.is("Adaptive"));
      this.brightCurve.visibleWhen(() -> this.fullBright.getValue() && this.brightMode.is("Adaptive"));
      this.torchRadius.visibleWhen(() -> this.fullBright.getValue() && this.brightMode.is("Torch"));
      this.fullBright.addListener((var1, var2, var3) -> this.IpdQSA());
      this.brightMode.addListener((var1, var2, var3) -> this.IpdQSA());
      instance = this;
   }

   public long getInternalTime() {
      if (this.mode.is("Day")) {
         return 1000L;
      } else if (this.mode.is("Midday")) {
         return 6000L;
      } else if (this.mode.is("Night")) {
         return 13000L;
      } else {
         return this.mode.is("Midnight") ? 18000L : (long)this.customTime.getValue().doubleValue();
      }
   }

   public static float wwn9OMn4PILV(float var0, float var1, float var2) {
      return Math.max(var1, Math.min(var2, var0));
   }

   public static boolean SyqgGsMhYk(Reason var0) {
      return var0 == GameStateChangeS2CPacket.RAIN_STARTED || var0 == GameStateChangeS2CPacket.RAIN_STOPPED || var0 == GameStateChangeS2CPacket.RAIN_GRADIENT_CHANGED || var0 == GameStateChangeS2CPacket.THUNDER_GRADIENT_CHANGED;
   }

   public int getCustomSkyColor() {
      return this.customFogColor.getValue().getRGB();
   }

   @F2Bz9ynN4nZas
   public void waMCUUiNGU(x5k0diISQJim5igAr var1) {
      this.Wl97b6();
   }

   public static int torchLightAt(double var0, double var2, double var4) {
      if (!torchActive) {
         return 0;
      }

      float var6 = torchRadiusValue;
      if (var6 <= 0.0F) {
         return 0;
      }

      double var7 = var0 - torchX;
      double var9 = var2 - torchY;
      double var11 = var4 - torchZ;
      double var13 = Math.sqrt(var7 * var7 + var9 * var9 + var11 * var11);
      if (var13 >= var6) {
         return 0;
      }

      int var15 = Math.round(15.0F * (float)(1.0 - var13 / var6));
      return var15 < 1 ? 0 : Math.min(var15, 15);
   }

   public float getBrightnessValue() {
      return this.brightness.getFloat();
   }

   @F2Bz9ynN4nZas
   public void CPD9QhWFHH(YTg1JxEMt7 var1) {
      if (var1.isReceive()) {
         if (var1.getPacket() instanceof WorldTimeUpdateS2CPacket && this.isEnabled()) {
            var1.cancel();
         } else if (var1.getPacket() instanceof GameStateChangeS2CPacket var2) {
            Reason var4 = var2.getReason();
            if (SyqgGsMhYk(var4)) {
               this.OofTyYKD43(var2);
               if (this.isEnabled()) {
                  var1.cancel();
               }
            }
         }
      }
   }

   public float getAmbientLightFloor() {
      return this.Jwpqfb7GMS("Adaptive") ? wwn9OMn4PILV(this.brightFloor.getFloat(), 0.0F, 1.0F) : -1.0F;
   }

   @Override
   public void onEnable() {
      if (this.fullBright.getValue() && mc.worldRenderer != null) {
         mc.worldRenderer.reload();
      }
   }

   public boolean Jwpqfb7GMS(String var1) {
      return this.isEnabled() && this.fullBright.getValue() && this.brightMode.is(var1);
   }

   public static int torchLightAt(int var0, int var1, int var2) {
      return torchLightAt(var0 + 0.5, var1 + 0.5, var2 + 0.5);
   }

   public static boolean isTorchLightActive() {
      return torchActive;
   }

   @Override
   public void onDisable() {
      if (mc.world instanceof ClientWorld var1) {
         this.UynRJTIf85C(var1, var1.getLevelProperties());
      } else {
         this.au1vfMm6phcR();
      }

      boolean var3 = this.fullBright.getValue();
      this.ixMUVtBred();
      this.ZuUZNYiBz();
      if (var3 && mc.worldRenderer != null) {
         mc.worldRenderer.reload();
      }
   }

   public boolean hasCustomSkyColor() {
      return this.isEnabled() && this.customFog.getValue();
   }

   public float getSaturationFactor() {
      return Math.clamp(1.0F + this.saturation.getFloat(), 0.0F, 2.0F);
   }

   public static AmbienceModule getInstance() {
      return instance;
   }

   public void OofTyYKD43(GameStateChangeS2CPacket var1) {
      Reason var2 = var1.getReason();
      if (var2 == GameStateChangeS2CPacket.RAIN_STARTED) {
         this.cachedServerRaining = true;
         this.cachedServerRainLevel = Math.max(this.cachedServerRainLevel, 1.0F);
      } else if (var2 == GameStateChangeS2CPacket.RAIN_STOPPED) {
         this.cachedServerRaining = false;
         this.cachedServerRainLevel = 0.0F;
         this.cachedServerThunderLevel = 0.0F;
      } else if (var2 == GameStateChangeS2CPacket.RAIN_GRADIENT_CHANGED) {
         this.cachedServerRainLevel = Math.clamp(var1.getValue(), 0.0F, 1.0F);
         this.cachedServerRaining = this.cachedServerRainLevel > 1.0E-4F;
      } else {
         if (var2 == GameStateChangeS2CPacket.THUNDER_GRADIENT_CHANGED) {
            this.cachedServerThunderLevel = Math.clamp(var1.getValue(), 0.0F, 1.0F);
         }
      }
   }

   public float J7LrSjhYRH() {
      if (mc.player != null && mc.world != null) {
         BlockPos var1 = mc.player.getBlockPos();
         float var2 = mc.world.getLightLevel(net.minecraft.world.LightType.BLOCK, var1) / 15.0F;
         float var3 = mc.world.getLightLevel(LightType.SKY, var1) / 15.0F;
         float var4 = CQ0Rla(mc.world.getTimeOfDay() % 24000L);
         float var5 = Math.max(var2, var3 * (1.0F - var4 * 0.7F));
         float var6 = wwn9OMn4PILV(Math.max(1.0F - var5, var4 * 0.65F), 0.0F, 1.0F);
         float var7 = (float)Math.sin(System.currentTimeMillis() * 0.0018) * 0.035F;
         return 2.0F + wwn9OMn4PILV(var6 + var7, 0.0F, 1.0F) * 198.0F;
      } else {
         return 80.0F;
      }
   }

   public void ZuUZNYiBz() {
      if (this.nightVisionApplied && mc.player != null) {
         mc.player.removeStatusEffect(StatusEffects.NIGHT_VISION);
      }

      this.nightVisionApplied = false;
   }

   public void Wl97b6() {
      if (mc.player != null) {
         if (this.fullBright.getValue() && this.brightMode.is("Night Vision")) {
            mc.player.addStatusEffect(new StatusEffectInstance(StatusEffects.NIGHT_VISION, 300, 0, false, false));
            this.nightVisionApplied = true;
         } else {
            this.ZuUZNYiBz();
         }

         this.zVamPdNyFmDM();
      }
   }

   public void syncWeather(ClientWorld var1, Properties var2) {
      if (var1 != null && var2 != null) {
         if (this.weatherSnapshotLevel != var1) {
            this.au1vfMm6phcR();
         }

         if (!this.weatherOverrideActive) {
            this.cachedServerRaining = var2.isRaining();
            this.cachedServerRainLevel = var1.getRainGradient(1.0F);
            this.cachedServerThunderLevel = var1.getThunderGradient(1.0F);
            this.weatherOverrideActive = true;
            this.weatherSnapshotLevel = var1;
         }

         boolean var3 = this.J7ck2z();
         var2.setRaining(var3);
         var1.setRainGradient(var3 ? 1.0F : 0.0F);
         var1.setThunderGradient(this.weather.is("Thunder") ? 1.0F : 0.0F);
      } else {
         this.au1vfMm6phcR();
      }
   }

   public void UynRJTIf85C(ClientWorld var1, Properties var2) {
      if (this.weatherOverrideActive) {
         var2.setRaining(this.cachedServerRaining);
         var1.setRainGradient(this.cachedServerRainLevel);
         var1.setThunderGradient(this.cachedServerThunderLevel);
         this.au1vfMm6phcR();
      }
   }

   public float getGammaOverride() {
      if (this.isEnabled() && this.fullBright.getValue()) {
         if (this.brightMode.is("Gamma")) {
            return 200.0F;
         } else if (this.brightMode.is("Dynamic")) {
            return this.J7LrSjhYRH();
         } else {
            return this.brightMode.is("Adaptive") ? wwn9OMn4PILV(this.brightCurve.getFloat(), 0.5F, 3.0F) : -1.0F;
         }
      } else {
         return -1.0F;
      }
   }

   public boolean hasCustomFog() {
      return this.hasCustomSkyColor();
   }

   public boolean shouldForceSnow() {
      return this.getForcedPrecipitation() == Precipitation.SNOW;
   }

   public Precipitation getForcedPrecipitation() {
      if (!this.isEnabled()) {
         return null;
      } else if (this.weather.is("Snow")) {
         return Precipitation.SNOW;
      } else {
         return !this.weather.is("Rain") && !this.weather.is("Thunder")
            ? Precipitation.NONE
            : Precipitation.RAIN;
      }
   }

   public static float CQ0Rla(long var0) {
      if (var0 < 12000L) {
         return 0.0F;
      } else if (var0 < 14000L) {
         return (float)(var0 - 12000L) / 2000.0F;
      } else {
         return var0 < 22000L ? 1.0F : 1.0F - (float)(var0 - 22000L) / 2000.0F;
      }
   }

   public void au1vfMm6phcR() {
      this.weatherOverrideActive = false;
      this.weatherSnapshotLevel = null;
   }

   public void ixMUVtBred() {
      if (torchActive || this.torchRangeDirty) {
         torchActive = false;
         if (this.torchRangeDirty && mc.worldRenderer != null) {
            mc.worldRenderer.scheduleChunkRenders(this.dirtyMinX, this.dirtyMinY, this.dirtyMinZ, this.dirtyMaxX, this.dirtyMaxY, this.dirtyMaxZ);
         }

         this.torchRangeDirty = false;
         this.lastTorchBlockX = Integer.MIN_VALUE;
         this.lastTorchBlockY = Integer.MIN_VALUE;
         this.lastTorchBlockZ = Integer.MIN_VALUE;
      }
   }

   public void zVamPdNyFmDM() {
      if (this.Jwpqfb7GMS("Torch") && mc.world != null && mc.worldRenderer != null) {
         torchRadiusValue = this.torchRadius.getFloat();
         torchX = mc.player.getX();
         torchY = mc.player.getEyeY();
         torchZ = mc.player.getZ();
         torchActive = true;
         int var1 = MathHelper.floor(torchX);
         int var2 = MathHelper.floor(mc.player.getY());
         int var3 = MathHelper.floor(torchZ);
         if (var1 != this.lastTorchBlockX || var2 != this.lastTorchBlockY || var3 != this.lastTorchBlockZ) {
            if (this.torchRangeDirty) {
               mc.worldRenderer.scheduleChunkRenders(this.dirtyMinX, this.dirtyMinY, this.dirtyMinZ, this.dirtyMaxX, this.dirtyMaxY, this.dirtyMaxZ);
            }

            int var4 = MathHelper.ceil(torchRadiusValue) + 1;
            this.dirtyMinX = var1 - var4;
            this.dirtyMinY = var2 - var4;
            this.dirtyMinZ = var3 - var4;
            this.dirtyMaxX = var1 + var4;
            this.dirtyMaxY = var2 + var4;
            this.dirtyMaxZ = var3 + var4;
            this.torchRangeDirty = true;
            mc.worldRenderer.scheduleChunkRenders(this.dirtyMinX, this.dirtyMinY, this.dirtyMinZ, this.dirtyMaxX, this.dirtyMaxY, this.dirtyMaxZ);
            this.lastTorchBlockX = var1;
            this.lastTorchBlockY = var2;
            this.lastTorchBlockZ = var3;
         }
      } else {
         this.ixMUVtBred();
      }
   }

   public void IpdQSA() {
      this.ixMUVtBred();
      this.ZuUZNYiBz();
      if (this.isEnabled() && mc.worldRenderer != null) {
         mc.worldRenderer.reload();
      }
   }

   public int getCustomFogColor() {
      return this.customFogColor.getValue().getRGB();
   }

   public boolean J7ck2z() {
      return this.weather.is("Rain")
         || this.weather.is("Thunder")
         || this.weather.is("Snow");
   }
}
