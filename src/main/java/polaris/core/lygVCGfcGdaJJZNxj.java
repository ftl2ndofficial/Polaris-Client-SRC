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


import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.registry.entry.RegistryEntry;

@esYAbDw
@VaQXV
@Ml5nP
public class lygVCGfcGdaJJZNxj {
   public String key;
   public String name;
   public String time;
   public RegistryEntry<StatusEffect> effect;
   public float progress;
   public float offset;
   public float slide;
   public float alpha;

   public lygVCGfcGdaJJZNxj(String key, String name, String time, RegistryEntry<StatusEffect> effect, float progress, float offset, float slide, float alpha) {
      this.key = key;
      this.name = name;
      this.time = time;
      this.effect = effect;
      this.progress = progress;
      this.offset = offset;
      this.slide = slide;
      this.alpha = alpha;
   }
   public lygVCGfcGdaJJZNxj() {}

   public String key() { return this.key; }
   public String name() { return this.name; }
   public String time() { return this.time; }
   public RegistryEntry<StatusEffect> effect() { return this.effect; }
   public float progress() { return this.progress; }
   public float offset() { return this.offset; }
   public float slide() { return this.slide; }
   public float alpha() { return this.alpha; }

}
