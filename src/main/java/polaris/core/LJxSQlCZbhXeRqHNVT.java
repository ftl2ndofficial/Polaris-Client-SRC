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


import java.awt.Color;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.client.gl.Framebuffer;
import net.minecraft.client.MinecraftClient;

@SRt3sbY
@nGBvL
@dtp3NYrM8Z
@esYAbDw
@VaQXV
public final class LJxSQlCZbhXeRqHNVT extends Module {
   public final ModeSetting others;
   public final ListSetting otherColor;
   public final StringSetting outlineWidth;
   public final StringSetting glowRadius;
   public final StringSetting speed;
   public final ModeSetting players;
   public static LJxSQlCZbhXeRqHNVT instance;
   private static final String[] MODES = new String[]{
      "Glow",
      "Outline",
      "Neon",
      "Rainbow",
      "Ghost",
      "Pulse",
      "Glass",
      "Fill",
      "Gradient",
      "Fresnel"
   };
   public final KeybindSetting mode = this.register(
      new KeybindSetting(
         "Mode", "Chams shader style.", "Fill", MODES
      )
   );
   public static final int MASK_MOB = -16711936;
   public static final int MASK_PLAYER = -65536;
   public static final int MASK_OTHER = -16776961;
   public final StringSetting fillOpacity;
   public final StringSetting glowStrength;
   public final ModeSetting mobs;
   public final ListSetting mobColor;
   public final ListSetting playerColor;
   public final ModeSetting self;

   public LJxSQlCZbhXeRqHNVT() {
      super(
         "ShaderChams",
         "Shader chams through walls: Glow / Outline / Neon / Rainbow / Ghost / Pulse / Glass / Fill / Gradient / Fresnel.",
         Category.VISUAL
      );
      this.players = this.register(
         new ModeSetting("Players", "Apply chams to other players.", true)
      );
      this.mobs = this.register(
         new ModeSetting("Mobs", "Apply chams to mobs and animals.", true)
      );
      this.others = this.register(
         new ModeSetting(
            "Other Entities",
            "Apply chams to items, arrows, crystals, etc.",
            false
         )
      );
      this.self = this.register(
         new ModeSetting("Self", "Apply chams to yourself in third person.", false)
      );
      this.playerColor = this.register(
         new ListSetting(
            "Player Color",
            "Chams color for players.",
            new Color(120, 60, 255, 255)
         )
      );
      this.mobColor = this.register(
         new ListSetting(
            "Mob Color", "Chams color for mobs.", new Color(60, 255, 170, 255)
         )
      );
      this.otherColor = this.register(
         new ListSetting(
            "Other Color",
            "Chams color for other entities.",
            new Color(255, 200, 60, 255)
         )
      );
      this.outlineWidth = this.register(
         new StringSetting(
            "Outline Width", "Outline thickness in pixels.", 2.0, 1.0, 6.0, 0.5
         )
      );
      this.glowRadius = this.register(
         new StringSetting(
            "Glow Radius", "Halo radius in pixels.", 16.0, 4.0, 48.0, 1.0
         )
      );
      this.glowStrength = this.register(
         new StringSetting(
            "Glow Strength", "Halo brightness %.", 100.0, 10.0, 200.0, 5.0
         )
      );
      this.fillOpacity = this.register(
         new StringSetting(
            "Fill Opacity", "Silhouette fill opacity %.", 100.0, 0.0, 100.0, 5.0
         )
      );
      this.speed = this.register(
         new StringSetting("Speed", "Animation speed.", 1.0, 0.0, 5.0, 0.1)
      );
      instance = this;
      this.playerColor.visibleWhen(() -> !this.mode.is("Rainbow") && this.players.getValue());
      this.mobColor.visibleWhen(() -> !this.mode.is("Rainbow") && this.mobs.getValue());
      this.otherColor.visibleWhen(() -> !this.mode.is("Rainbow") && this.others.getValue());
      this.outlineWidth
         .visibleWhen(
            () -> !this.mode.is("Glow")
               && !this.mode.is("Pulse")
               && !this.mode.is("Fill")
         );
      this.glowRadius.visibleWhen(() -> !this.mode.is("Outline") && !this.mode.is("Fill"));
      this.glowStrength.visibleWhen(() -> !this.mode.is("Outline") && !this.mode.is("Fill"));
      this.fillOpacity.visibleWhen(() -> !this.mode.is("Fill"));
      this.speed.visibleWhen(this::KRPZcrH1);
   }

   public static int maskColor(Entity var0) {
      if (!shouldForceGlow(var0)) {
         return 0;
      } else if (var0 instanceof PlayerEntity) {
         return -65536;
      } else {
         return var0 instanceof LivingEntity ? -16711936 : -16776961;
      }
   }

   public static boolean isActive() {
      LJxSQlCZbhXeRqHNVT var0 = instance;
      return var0 != null && var0.isEnabled() && !PBqRESEKDdx.isDisabledAfterError();
   }

   public void onComposite(Framebuffer var1, Framebuffer var2) {
      if (var1 != null && var2 != null && mc.player != null && mc.world != null) {
         int var3 = 0;

         for (int var4 = 0; var4 < MODES.length; var4++) {
            if (this.mode.is(MODES[var4])) {
               var3 = var4;
               break;
            }
         }

         PBqRESEKDdx.apply(
            var1,
            var2,
            var3,
            this.KRPZcrH1() ? this.speed.getFloat() : 1.0F,
            this.playerColor.getValue().getRGB(),
            this.mobColor.getValue().getRGB(),
            this.otherColor.getValue().getRGB(),
            this.outlineWidth.getFloat(),
            this.glowRadius.getFloat(),
            this.glowStrength.getFloat() / 100.0F,
            this.fillOpacity.getFloat() / 100.0F,
            0.35F
         );
      }
   }

   public static boolean shouldForceGlow(Entity var0) {
      LJxSQlCZbhXeRqHNVT var1 = instance;
      if (var1 != null && var1.isEnabled() && var0 != null) {
         MinecraftClient var2 = MinecraftClient.getInstance();
         if (var2 == null || var2.player == null || var2.world == null) {
            return false;
         } else if (var0 == var2.player) {
            return var1.self.getValue() && !var2.options.getPerspective().isFirstPerson();
         } else if (var0 instanceof PlayerEntity) {
            return var1.players.getValue();
         } else {
            return var0 instanceof LivingEntity ? var1.mobs.getValue() : var1.others.getValue();
         }
      } else {
         return false;
      }
   }

   @Override
   public void onDisable() {
      PBqRESEKDdx.clear();
   }

   public boolean KRPZcrH1() {
      return this.mode.is("Rainbow")
         || this.mode.is("Ghost")
         || this.mode.is("Pulse");
   }

   public static LJxSQlCZbhXeRqHNVT getInstance() {
      return instance;
   }
}
