package polaris.module.combat;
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


import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.entity.LivingEntity;

@esYAbDw
public class HitSoundModule extends Module {
   private final KeybindSetting soundType = this.register(
      new KeybindSetting(
         "Sound",
         "Hit sound type.",
         "Moans",
         "Moans",
         "Metallic",
         "Crime"
      )
   );
   private final StringSetting volume = this.register(
      new StringSetting("Volume", "Sound volume.", 1.0, 0.1, 2.0, 0.1)
   );

   public HitSoundModule() {
      super("Hit Sound", "Plays a sound on hit.", Category.COMBAT);
   }

   public void PqeYOOuYSoz() {
      float var1 = this.volume.getFloat();
      if (this.soundType.is("Metallic")) {
         vqvJiHgFexTE4hcl.playSound(vqvJiHgFexTE4hcl.METALLIC, var1, 1.0F);
      } else if (this.soundType.is("Crime")) {
         vqvJiHgFexTE4hcl.playSound(vqvJiHgFexTE4hcl.CRIME, var1, 1.0F);
      } else {
         switch (ThreadLocalRandom.current().nextInt(4)) {
            case 0:
               vqvJiHgFexTE4hcl.playSound(vqvJiHgFexTE4hcl.MOAN1, var1, 1.0F);
               break;
            case 1:
               vqvJiHgFexTE4hcl.playSound(vqvJiHgFexTE4hcl.MOAN2, var1, 1.0F);
               break;
            case 2:
               vqvJiHgFexTE4hcl.playSound(vqvJiHgFexTE4hcl.MOAN3, var1, 1.0F);
               break;
            default:
               vqvJiHgFexTE4hcl.playSound(vqvJiHgFexTE4hcl.MOAN4, var1, 1.0F);
         }
      }
   }

   @F2Bz9ynN4nZas
   public void Pbn53CU(yWEoGzoRQFHKL5 var1) {
      if (var1.getTarget() instanceof LivingEntity) {
         this.PqeYOOuYSoz();
      }
   }
}
