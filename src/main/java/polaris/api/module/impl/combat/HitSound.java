package polaris.api.module.impl.combat;

import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.entity.LivingEntity;
import polaris.api.events.annotation.SubscribeEvent;
import polaris.api.events.impl.AttackEvent;
import polaris.api.module.Module;
import polaris.api.module.ModuleCategory;
import polaris.api.settings.impl.ModeSetting;
import polaris.api.settings.impl.NumberSetting;
import polaris.utils.sounds.SoundManager;

public class HitSound
extends Module {
    private final ModeSetting soundType = this.register(new ModeSetting("Sound", "Hit sound type.", "Moans", "Moans", "Metallic", "Crime"));
    private final NumberSetting volume = this.register(new NumberSetting("Volume", "Sound volume.", 1.0, 0.1, 2.0, 0.1));

    public HitSound() {
        super("Hit Sound", "Plays a sound on hit.", ModuleCategory.COMBAT);
    }

    @SubscribeEvent
    private void onAttack(AttackEvent event) {
        if (event.getTarget() instanceof LivingEntity) {
            this.playSelectedSound();
        }
    }

    private void playSelectedSound() {
        float vol = this.volume.getFloat();
        if (this.soundType.is("Metallic")) {
            SoundManager.playSound(SoundManager.METALLIC, vol, 1.0f);
        } else if (this.soundType.is("Crime")) {
            SoundManager.playSound(SoundManager.CRIME, vol, 1.0f);
        } else {
            switch (ThreadLocalRandom.current().nextInt(4)) {
                case 0: {
                    SoundManager.playSound(SoundManager.MOAN1, vol, 1.0f);
                    break;
                }
                case 1: {
                    SoundManager.playSound(SoundManager.MOAN2, vol, 1.0f);
                    break;
                }
                case 2: {
                    SoundManager.playSound(SoundManager.MOAN3, vol, 1.0f);
                    break;
                }
                default: {
                    SoundManager.playSound(SoundManager.MOAN4, vol, 1.0f);
                }
            }
        }
    }
}

