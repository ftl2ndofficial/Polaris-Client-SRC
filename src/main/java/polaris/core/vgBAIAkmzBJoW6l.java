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


import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@dtp3NYrM8Z
@SRt3sbY
@VaQXV
@Ml5nP
public final class vgBAIAkmzBJoW6l {
   public static final float MAX_DT = 0.25F;
   public static final Map<Class<?>, w5Yh7XVRPZ> SPOOKY_ANIMATORS = new ConcurrentHashMap<>();
   public static final Map<Class<?>, IAOjBQhhBsKI> BACK_ANIMATORS = new ConcurrentHashMap<>();
   public static final float MIN_DT = 0.02F;

   public vgBAIAkmzBJoW6l() {
   }

   public static IAOjBQhhBsKI back(float var0, Class<?> var1) {
      return BACK_ANIMATORS.computeIfAbsent(var1, var0x -> new IAOjBQhhBsKI()).jrKSKaatdW(var0);
   }

   public static w5Yh7XVRPZ spooky(float var0, Class<?> var1) {
      return SPOOKY_ANIMATORS.computeIfAbsent(var1, var0x -> new w5Yh7XVRPZ()).pjIkzMBSvh(var0);
   }
}
