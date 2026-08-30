package polaris.module.movement;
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


import net.minecraft.client.util.InputUtil.Type;

@nGBvL
@esYAbDw
@VaQXV
@dtp3NYrM8Z
@SRt3sbY
public final class ElytratargetModule extends Module {
   public static ElytratargetModule instance;
   public final StringSetting elytraForward;
   public static boolean shouldElytraTarget;
   private final StringSetting elytraFindRange = this.register(
      new StringSetting(
         "Дистанция наводки",
         "Дальность поиска цели во время полета на элитре.",
         32.0,
         6.0,
         64.0,
         1.0
      )
   );
   public final BindSetting forward;

   public ElytratargetModule() {
      super("ElytraTarget", "Elytra Target", Category.MOVEMENT);
      this.elytraForward = this.register(
         new StringSetting(
            "Значение перегона",
            "Упреждение цели во время элитра таргета.",
            3.0,
            0.0,
            6.0,
            0.1
         )
      );
      this.forward = this.register(new BindSetting("Кнопка вкл/выкл перегона", "", BGQxgKlDWAZ9mTia.NONE));
      instance = this;
   }

   @F2Bz9ynN4nZas
   public void ZXEpf8(KeyEvent var1) {
      if (var1.action() == 1 && this.LoQXYXpDf(var1)) {
         shouldElytraTarget = !shouldElytraTarget;
         vqvJiHgFexTE4hcl.playSound(shouldElytraTarget ? vqvJiHgFexTE4hcl.MODULE_ENABLE : vqvJiHgFexTE4hcl.MODULE_DISABLE, 1.0F, 1.0F);
      }
   }

   public float getRange() {
      return this.elytraFindRange.getFloat();
   }

   public static ElytratargetModule getInstance() {
      return instance;
   }

   @Override
   public void onDisable() {
      shouldElytraTarget = false;
   }

   public boolean LoQXYXpDf(KeyEvent var1) {
      BGQxgKlDWAZ9mTia var2 = this.forward.getValue();
      if (!var2.isBound() || var1.key() != var2.getCode()) {
         return false;
      } else if (var2.getType() == n8tdNl90Tm5sp.KEYBOARD) {
         return var1.type() == Type.KEYSYM;
      } else {
         return var2.getType() == n8tdNl90Tm5sp.MOUSE ? var1.type() == Type.MOUSE : false;
      }
   }

   public float getForward() {
      return this.elytraForward.getFloat();
   }

   public static boolean isTargetingActive() {
      return instance != null && instance.isEnabled() && shouldElytraTarget;
   }
}
