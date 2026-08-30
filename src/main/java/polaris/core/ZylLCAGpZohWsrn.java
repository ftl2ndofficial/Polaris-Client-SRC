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

@VaQXV
public class ZylLCAGpZohWsrn {
   public RegistryEntry<StatusEffect> effect;
   public int minAmplifier;

   public ZylLCAGpZohWsrn(RegistryEntry<StatusEffect> effect, int minAmplifier) {
      this.effect = effect;
      this.minAmplifier = minAmplifier;
   }
   public ZylLCAGpZohWsrn() {}

   public RegistryEntry<StatusEffect> effect() { return this.effect; }
   public int minAmplifier() { return this.minAmplifier; }

}
