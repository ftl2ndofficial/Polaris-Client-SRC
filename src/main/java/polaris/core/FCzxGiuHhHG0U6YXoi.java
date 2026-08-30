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


import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import net.minecraft.sound.SoundEvent;

@nGBvL
@VaQXV
public final class FCzxGiuHhHG0U6YXoi {
   public final List<on6chqSyq1XCOshAt1> scheduledSounds = new ArrayList<>();

   public void tick() {
      if (!this.scheduledSounds.isEmpty()) {
         long var1 = System.currentTimeMillis();
         Iterator var3 = this.scheduledSounds.iterator();

         while (var3.hasNext()) {
            on6chqSyq1XCOshAt1 var4 = (on6chqSyq1XCOshAt1)var3.next();
            if (var4.playAtMillis <= var1) {
               vqvJiHgFexTE4hcl.playSoundDirect(var4.sound, var4.volume, 1.0F);
               var3.remove();
            }
         }
      }
   }

   public void schedule(SoundEvent var1, long var2, float var4) {
      if (var1 != null) {
         if (var2 <= 0L) {
            vqvJiHgFexTE4hcl.playSoundDirect(var1, var4, 1.0F);
         } else {
            this.scheduledSounds.add(new on6chqSyq1XCOshAt1(var1, System.currentTimeMillis() + var2, var4));
         }
      }
   }

   public void clear() {
      this.scheduledSounds.clear();
   }
}
