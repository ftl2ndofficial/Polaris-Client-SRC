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


import net.minecraft.client.sound.PositionedSoundInstance;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;
import net.minecraft.client.MinecraftClient;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundCategory;
import net.minecraft.registry.Registries;

@VaQXV
@esYAbDw
public final class vqvJiHgFexTE4hcl {
   public static final SoundEvent NOTIFICATION = qqsqpjrysMKi("welcome");
   public static final SoundEvent ON = qqsqpjrysMKi("on");
   public static final SoundEvent ACCOUNTSWITCH = qqsqpjrysMKi("accountswitch");
   public static final SoundEvent LOW = qqsqpjrysMKi("low");
   public static final SoundEvent SWITCH_CATEGORY = qqsqpjrysMKi("switchcategory");
   public static final SoundEvent CRIME = qqsqpjrysMKi("crime");
   public static final SoundEvent MODULE_ENABLE = qqsqpjrysMKi("module_enable");
   public static final SoundEvent BUTTON_CLICK = qqsqpjrysMKi("buttonclick");
   public static final SoundEvent SEARCH_TYPING = qqsqpjrysMKi("searchtyping");
   public static final SoundEvent OFF = qqsqpjrysMKi("off");
   public static final SoundEvent SETTINGS_CLOSE = qqsqpjrysMKi("settings-close");
   public static final SoundEvent SWITCH_RIGHT = qqsqpjrysMKi("switch-right");
   public static final SoundEvent MODULE_DISABLE_TYPE2 = qqsqpjrysMKi("module_disable_type2");
   public static final SoundEvent SWITCH_LEFT = qqsqpjrysMKi("switch-left");
   public static final SoundEvent MODULE_DISABLE = qqsqpjrysMKi("module_disable");
   public static final SoundEvent MOAN4 = qqsqpjrysMKi("moan4");
   public static final SoundEvent MOAN1 = qqsqpjrysMKi("moan1");
   public static final SoundEvent FRAG_EFFECT_ECHO_MAIN = qqsqpjrysMKi("frag_effect_echo_main");
   public static final SoundEvent PLAYERPING = qqsqpjrysMKi("playerping");
   public static final SoundEvent FRAG_EFFECT_PULSE = qqsqpjrysMKi("frag_effect_pulse");
   public static final SoundEvent FRAG_EFFECT_SPARKS_COLLISION = qqsqpjrysMKi("frag_effect_sparks_collision");
   public static final SoundEvent SETTINGS_OPEN = qqsqpjrysMKi("settings-open");
   public static final SoundEvent MOAN2 = qqsqpjrysMKi("moan2");
   public static final SoundEvent FRAG_EFFECT_KNOCK_MAIN = qqsqpjrysMKi("frag_effect_knock_main");
   public static final SoundEvent MOAN3 = qqsqpjrysMKi("moan3");
   public static final SoundEvent UNKNOWN_COMMAND = qqsqpjrysMKi("unknowncommand");
   public static boolean initialized;
   public static final SoundEvent GUI_CATEGORY_SELECT = qqsqpjrysMKi("guicategory_select");
   public static final SoundEvent METALLIC = qqsqpjrysMKi("metallic");
   public static final SoundEvent MODULE_ENABLE_TYPE2 = qqsqpjrysMKi("module_enable_type2");
   public static final SoundEvent NO_SETTINGS = qqsqpjrysMKi("no-settings");
   public static final SoundEvent SLIDER = qqsqpjrysMKi("slider");

   public vqvJiHgFexTE4hcl() {
   }

   public static void init() {
      if (!initialized) {
         initialized = true;
         X2E9mU(MOAN1);
         X2E9mU(MOAN2);
         X2E9mU(MOAN3);
         X2E9mU(MOAN4);
         X2E9mU(CRIME);
         X2E9mU(METALLIC);
         X2E9mU(MODULE_ENABLE);
         X2E9mU(MODULE_DISABLE);
         X2E9mU(ON);
         X2E9mU(OFF);
         X2E9mU(MODULE_ENABLE_TYPE2);
         X2E9mU(MODULE_DISABLE_TYPE2);
         X2E9mU(SEARCH_TYPING);
         X2E9mU(SLIDER);
         X2E9mU(SWITCH_CATEGORY);
         X2E9mU(NO_SETTINGS);
         X2E9mU(BUTTON_CLICK);
         X2E9mU(SETTINGS_OPEN);
         X2E9mU(SETTINGS_CLOSE);
         X2E9mU(SWITCH_LEFT);
         X2E9mU(SWITCH_RIGHT);
         X2E9mU(GUI_CATEGORY_SELECT);
         X2E9mU(UNKNOWN_COMMAND);
         X2E9mU(NOTIFICATION);
         X2E9mU(FRAG_EFFECT_ECHO_MAIN);
         X2E9mU(FRAG_EFFECT_KNOCK_MAIN);
         X2E9mU(FRAG_EFFECT_PULSE);
         X2E9mU(FRAG_EFFECT_SPARKS_COLLISION);
         X2E9mU(ACCOUNTSWITCH);
         X2E9mU(LOW);
         X2E9mU(PLAYERPING);
      }
   }

   public static SoundEvent qqsqpjrysMKi(String var0) {
      return SoundEvent.of(Identifier.of("cataclysm", var0));
   }

   public static void playSoundDirect(SoundEvent var0, float var1, float var2) {
      if (var0 != null) {
         MinecraftClient var3 = MinecraftClient.getInstance();
         Runnable var4 = () -> {
            try {
               if (var3.getSoundManager() != null) {
                  var3.getSoundManager().play(PositionedSoundInstance.master(var0, var2, var1));
               }
            } catch (Throwable var5) {
            }
         };
         if (var3.isOnThread()) {
            var4.run();
         } else {
            var3.execute(var4);
         }
      }
   }

   public static void X2E9mU(SoundEvent var0) {
      Registry.register(Registries.SOUND_EVENT, var0.id(), var0);
   }

   public static void playSound(SoundEvent var0, float var1, float var2) {
      MinecraftClient var3 = MinecraftClient.getInstance();
      if (var3.player != null && var3.world != null) {
         var3.world.playSound(var3.player, var3.player.getBlockPos(), var0, SoundCategory.BLOCKS, var1, var2);
      }
   }
}
