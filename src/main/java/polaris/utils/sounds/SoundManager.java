package polaris.utils.sounds;

import net.minecraft.client.sound.PositionedSoundInstance;
import net.minecraft.client.sound.SoundInstance;
import net.minecraft.entity.Entity;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;
import net.minecraft.client.MinecraftClient;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundCategory;
import net.minecraft.registry.Registries;

public final class SoundManager {
    public static final SoundEvent MOAN1 = SoundManager.sound("moan1");
    public static final SoundEvent MOAN2 = SoundManager.sound("moan2");
    public static final SoundEvent MOAN3 = SoundManager.sound("moan3");
    public static final SoundEvent MOAN4 = SoundManager.sound("moan4");
    public static final SoundEvent CRIME = SoundManager.sound("crime");
    public static final SoundEvent METALLIC = SoundManager.sound("metallic");
    public static final SoundEvent MODULE_ENABLE = SoundManager.sound("module_enable");
    public static final SoundEvent MODULE_DISABLE = SoundManager.sound("module_disable");
    public static final SoundEvent ON = SoundManager.sound("on");
    public static final SoundEvent OFF = SoundManager.sound("off");
    public static final SoundEvent MODULE_ENABLE_TYPE2 = SoundManager.sound("module_enable_type2");
    public static final SoundEvent MODULE_DISABLE_TYPE2 = SoundManager.sound("module_disable_type2");
    public static final SoundEvent SEARCH_TYPING = SoundManager.sound("searchtyping");
    public static final SoundEvent SLIDER = SoundManager.sound("slider");
    public static final SoundEvent SWITCH_CATEGORY = SoundManager.sound("switchcategory");
    public static final SoundEvent NO_SETTINGS = SoundManager.sound("no-settings");
    public static final SoundEvent BUTTON_CLICK = SoundManager.sound("buttonclick");
    public static final SoundEvent UNKNOWN_COMMAND = SoundManager.sound("unknowncommand");
    public static final SoundEvent NOTIFICATION = SoundManager.sound("welcome");
    public static final SoundEvent FRAG_EFFECT_ECHO_MAIN = SoundManager.sound("frag_effect_echo_main");
    public static final SoundEvent FRAG_EFFECT_KNOCK_MAIN = SoundManager.sound("frag_effect_knock_main");
    public static final SoundEvent FRAG_EFFECT_PULSE = SoundManager.sound("frag_effect_pulse");
    public static final SoundEvent FRAG_EFFECT_SPARKS_COLLISION = SoundManager.sound("frag_effect_sparks_collision");
    public static final SoundEvent ACCOUNTSWITCH = SoundManager.sound("accountswitch");
    public static final SoundEvent LOW = SoundManager.sound("low");
    public static final SoundEvent PLAYERPING = SoundManager.sound("playerping");
    private static boolean initialized;

    private SoundManager() {
    }

    public static void init() {
        if (initialized) {
            return;
        }
        initialized = true;
        SoundManager.register(MOAN1);
        SoundManager.register(MOAN2);
        SoundManager.register(MOAN3);
        SoundManager.register(MOAN4);
        SoundManager.register(CRIME);
        SoundManager.register(METALLIC);
        SoundManager.register(MODULE_ENABLE);
        SoundManager.register(MODULE_DISABLE);
        SoundManager.register(ON);
        SoundManager.register(OFF);
        SoundManager.register(MODULE_ENABLE_TYPE2);
        SoundManager.register(MODULE_DISABLE_TYPE2);
        SoundManager.register(SEARCH_TYPING);
        SoundManager.register(SLIDER);
        SoundManager.register(SWITCH_CATEGORY);
        SoundManager.register(NO_SETTINGS);
        SoundManager.register(BUTTON_CLICK);
        SoundManager.register(UNKNOWN_COMMAND);
        SoundManager.register(NOTIFICATION);
        SoundManager.register(FRAG_EFFECT_ECHO_MAIN);
        SoundManager.register(FRAG_EFFECT_KNOCK_MAIN);
        SoundManager.register(FRAG_EFFECT_PULSE);
        SoundManager.register(FRAG_EFFECT_SPARKS_COLLISION);
        SoundManager.register(ACCOUNTSWITCH);
        SoundManager.register(LOW);
        SoundManager.register(PLAYERPING);
    }

    public static void playSound(SoundEvent sound, float volume, float pitch) {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.player == null || mc.world == null) {
            return;
        }
        mc.world.playSound((Entity)mc.player, mc.player.getBlockPos(), sound, SoundCategory.BLOCKS, volume, pitch);
    }

    public static void playSoundDirect(SoundEvent sound, float volume, float pitch) {
        if (sound == null) {
            return;
        }
        MinecraftClient mc = MinecraftClient.getInstance();
        Runnable play = () -> {
            try {
                if (mc.getSoundManager() != null) {
                    mc.getSoundManager().play((SoundInstance)PositionedSoundInstance.master((SoundEvent)sound, (float)pitch, (float)volume));
                }
            }
            catch (Throwable throwable) {
                // empty catch block
            }
        };
        if (mc.isOnThread()) {
            play.run();
        } else {
            mc.execute(play);
        }
    }

    private static SoundEvent sound(String path) {
        return SoundEvent.of((Identifier)Identifier.of((String)"cataclysm", (String)path));
    }

    private static void register(SoundEvent sound) {
        Registry.register((Registry)Registries.SOUND_EVENT, (Identifier)sound.comp_3319(), (Object)sound);
    }
}

