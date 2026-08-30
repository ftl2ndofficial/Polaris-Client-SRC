package polaris.module.misc;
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


import com.mojang.authlib.GameProfile;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.client.network.PlayerListEntry;
import net.minecraft.network.packet.s2c.play.GameMessageS2CPacket;

@nGBvL
public final class AutoDuelModule extends Module {
   public final List<String> sent;
   public final HoHb6zipGTKw choiceCounter;
   public final HoHb6zipGTKw confirmCounter;
   public double lastPosY;
   public final HoHb6zipGTKw counter;
   public double lastPosX;
   public final ModeSetting moneyMode;
   public final GroupSetting money;
   public final HoHb6zipGTKw clearCounter;
   public final StringSetting slowTime;
   public static final Pattern NICK_PATTERN = Pattern.compile("^\\w{3,16}$");
   public double lastPosZ;
   private final KeybindSetting mode = this.register(
      new KeybindSetting(
         "Mode",
         "Duel kit mode.",
         "Spheres",
         "Spheres",
         "Shield",
         "Spikes 3",
         "Netherite",
         "Cheater Paradise",
         "Bow",
         "Classic",
         "Totems",
         "NoDebuff"
      )
   );

   public AutoDuelModule() {
      super("Auto Duel", "Automates duel requests.", Category.MISC);
      this.slowTime = this.register(
         new StringSetting(
            "Send Speed", "Delay between duel requests.", 500.0, 300.0, 1000.0, 10.0
         )
      );
      this.moneyMode = this.register(
         new ModeSetting(
            "Play For Money", "Adds money amount to duel request.", false
         )
      );
      this.money = this.register(
         new GroupSetting(
            "Money",
            "Money amount for duel request.",
            "10000",
            16
         )
      );
      this.sent = new ArrayList<>();
      this.counter = new HoHb6zipGTKw();
      this.clearCounter = new HoHb6zipGTKw();
      this.choiceCounter = new HoHb6zipGTKw();
      this.confirmCounter = new HoHb6zipGTKw();
      this.money.visibleWhen(this.moneyMode::getValue);
   }

   public int vZxrrWBmGzyD() {
      return switch ((String)this.mode.getValue()) {
         case "Shield" -> 0;
         case "Spikes 3" -> 1;
         case "Bow" -> 2;
         case "Totems" -> 3;
         case "NoDebuff" -> 4;
         case "Spheres" -> 5;
         case "Classic" -> 6;
         case "Cheater Paradise" -> 7;
         case "Netherite" -> 8;
         default -> -1;
      };
   }

   @F2Bz9ynN4nZas
   public void GOhluWpbccAu(TickEvent var1) {
      if (mc.player != null && mc.world != null && mc.player.networkHandler != null && mc.interactionManager != null) {
         this.ljx9dVMq();
         this.vjIggpGx();
      }
   }

   public List<String> PEoZPzgcHo() {
      ArrayList var1 = new ArrayList();
      if (mc.player != null && mc.player.networkHandler != null) {
         for (PlayerListEntry var3 : mc.player.networkHandler.getPlayerList()) {
            GameProfile var4 = var3.getProfile();
            String var5 = var4.name();
            if (NICK_PATTERN.matcher(var5).matches()) {
               var1.add(var5);
            }
         }

         return var1;
      } else {
         return var1;
      }
   }

   public void vjIggpGx() {
      if (mc.currentScreen != null && mc.player.currentScreenHandler instanceof ScreenHandler var1) {
         String var4 = mc.currentScreen.getTitle().getString().toLowerCase(Locale.ROOT);
         if (var4.contains("выбор набора") && this.choiceCounter.finished(150.0)) {
            int var3 = this.vZxrrWBmGzyD();
            if (var3 >= 0) {
               mc.interactionManager.clickSlot(mc.player.currentScreenHandler.syncId, var3, 0, SlotActionType.QUICK_MOVE, mc.player);
            }

            this.choiceCounter.reset();
         } else {
            if (var4.contains("настройка поединка") && this.confirmCounter.finished(150.0)) {
               mc.interactionManager.clickSlot(var1.syncId, 0, 0, SlotActionType.QUICK_MOVE, mc.player);
               this.confirmCounter.reset();
            }
         }
      }
   }

   @Override
   public void onEnable() {
      this.counter.reset();
      this.clearCounter.reset();
      this.choiceCounter.reset();
      this.confirmCounter.reset();
      this.sent.clear();
      if (mc.player != null) {
         this.lastPosX = mc.player.getX();
         this.lastPosY = mc.player.getY();
         this.lastPosZ = mc.player.getZ();
      }
   }

   public void XoVNl9(String var1) {
      if (this.moneyMode.getValue()) {
         mc.player.networkHandler.sendChatCommand("duel " + var1 + " " + this.money.getValue());
      } else {
         mc.player.networkHandler.sendChatCommand("duel " + var1);
      }
   }

   public void ljx9dVMq() {
      List var1 = this.PEoZPzgcHo();
      double var2 = Math.sqrt(
         Math.pow(this.lastPosX - mc.player.getX(), 2.0)
            + Math.pow(this.lastPosY - mc.player.getY(), 2.0)
            + Math.pow(this.lastPosZ - mc.player.getZ(), 2.0)
      );
      if (var2 > 500.0) {
         this.setEnabled(false);
      } else {
         this.lastPosX = mc.player.getX();
         this.lastPosY = mc.player.getY();
         this.lastPosZ = mc.player.getZ();
         if (this.clearCounter.finished(800L * Math.max(1, var1.size()))) {
            this.sent.clear();
            this.clearCounter.reset();
         }

         String var4 = mc.player.getGameProfile().name();

         for (String var6 : (java.util.List<String>)(java.util.List<?>)var1) {
            if (!this.sent.contains(var6) && !var6.equals(var4) && this.counter.finished(this.slowTime.getValue())) {
               this.XoVNl9(var6);
               this.sent.add(var6);
               this.counter.reset();
            }
         }
      }
   }

   @F2Bz9ynN4nZas
   public void QDlNVWVme(YTg1JxEMt7 var1) {
      if (var1.isReceive() && var1.getPacket() instanceof GameMessageS2CPacket var2) {
         String var4 = var2.content().getString().toLowerCase(Locale.ROOT);
         if (var4.contains("начало")
               && var4.contains("через")
               && var4.contains("секунд")
            || var4.contains("дуэли")
               && var4.contains("запрещено")
               && var4.contains("команд")) {
            this.setEnabled(false);
         }
      }
   }
}
