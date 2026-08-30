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
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.registry.entry.RegistryEntry;

@SRt3sbY
@Ml5nP
@dtp3NYrM8Z
public class JkPaotQpjMX7JIRV {
   public RegistryEntry<StatusEffect> effect;
   public float x;
   public float y;
   public float size;
   public int color;

   public JkPaotQpjMX7JIRV(RegistryEntry<StatusEffect> effect, float x, float y, float size, int color) {
      this.effect = effect;
      this.x = x;
      this.y = y;
      this.size = size;
      this.color = color;
   }
   public JkPaotQpjMX7JIRV() {}

   public RegistryEntry<StatusEffect> effect() { return this.effect; }
   public float x() { return this.x; }
   public float y() { return this.y; }
   public float size() { return this.size; }
   public int color() { return this.color; }

   public static final int DEFAULT_COLOR = ColorUtil.WHITE;

   public JkPaotQpjMX7JIRV(StatusEffectInstance var1, float var2, float var3, float var4, int var5) {
      this(var1 == null ? null : var1.getEffectType(), var2, var3, var4, var5);
   }

   public JkPaotQpjMX7JIRV(StatusEffectInstance var1, float var2, float var3, float var4) {
      this(var1 == null ? null : var1.getEffectType(), var2, var3, var4, DEFAULT_COLOR);
   }

   public JkPaotQpjMX7JIRV(RegistryEntry<StatusEffect> var1, float var2, float var3, float var4) {
      this(var1, var2, var3, var4, DEFAULT_COLOR);
   }

   public static int ksYh8COHkK(int var0) {
      int var1 = var0 >>> 24 & 0xFF;
      return var1 == 0 && (var0 & 16777215) != 0 ? 255 : var1;
   }

   public boolean visible() {
      return this.effect != null && this.effect.hasKeyAndValue() && this.size > 0.0F && ksYh8COHkK(this.color) > 0;
   }
}
