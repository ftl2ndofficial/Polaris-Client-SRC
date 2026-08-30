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


import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.minecraft.util.Hand;
import net.minecraft.entity.Entity;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.screen.slot.Slot;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.scoreboard.ScoreboardObjective;
import net.minecraft.network.packet.s2c.common.DisconnectS2CPacket;
import net.minecraft.scoreboard.Team;
import net.minecraft.scoreboard.Scoreboard;
import net.minecraft.network.packet.c2s.play.UpdateSelectedSlotC2SPacket;
import net.minecraft.client.gui.screen.ingame.GenericContainerScreen;
import net.minecraft.scoreboard.ScoreboardDisplaySlot;
import net.minecraft.scoreboard.ScoreboardEntry;
import org.lwjgl.glfw.GLFW;

@SRt3sbY
public final class JoinerHelperModule extends Module {
   public boolean successNotified;
   public static final Pattern PAGE_PATTERN = Pattern.compile("(\\d+)\\s*/\\s*(\\d+)");
   public final StringSetting clickDelay;
   public String lastScreenSignature;
   public final StringSetting griefSelection;
   private final KeybindSetting serverSelection = this.register(
      new KeybindSetting(
         "Server",
         "Target server.",
         "ReallyWorld",
         "ReallyWorld",
         "SpookyTime Duels"
      )
   );
   public static JoinerHelperModule instance;
   public boolean retryQueued;
   public long lastJoinAttemptTime;
   public long lastScreenChangeTime;
   public long lastActionTime;

   public JoinerHelperModule() {
      super(
         "Joiner Helper",
         "Automatically joins the selected server.",
         Category.MISC
      );
      this.griefSelection = this.register(
         new StringSetting(
            "Grief Number", "ReallyWorld grief number.", 1.0, 1.0, 70.0, 1.0
         )
      );
      this.clickDelay = this.register(
         new StringSetting(
            "Delay", "Delay between actions in seconds.", 0.35, 0.1, 2.0, 0.05
         )
      );
      this.lastScreenSignature = "";
      instance = this;
      this.griefSelection.visibleWhen(() -> this.serverSelection.is("ReallyWorld"));
   }

   @Override
   public void onEnable() {
      this.nMlDfOsEEhMe(true);
   }

   public boolean oUoAb9sDgWz() {
      return this.serverSelection.is("SpookyTime Duels") ? this.euAsP4w() : this.jxdACaB3kfW();
   }

   public void IAtZGiraeFd4(GenericContainerScreen var1) {
      String var2 = UXEzDl(var1.getTitle().getString());
      ScreenHandler var3 = var1.getScreenHandler();
      if (var2.contains("выберите режим")) {
         int var6 = this.lPocSXOhNee(var3, "дуэли 1.16.5");
         if (var6 == -1) {
            var6 = this.litVyTfUq(var3, Items.RESPAWN_ANCHOR);
         }

         if (var6 == -1) {
            var6 = this.JrTi1nh(var3, 14);
         }

         if (var6 == -1) {
            var6 = this.lPocSXOhNee(var3, "дуэли");
         }

         if (var6 != -1 && this.rD1hgqk(this.YJrHEnkwiqx())) {
            this.w5Wi45z(var3.syncId, var6);
         }
      } else {
         int var4 = this.lPocSXOhNee(var3, "1duels");
         if (var4 == -1) {
            var4 = this.lPocSXOhNee(var3, "1 дуэл");
         }

         if (var4 == -1) {
            var4 = this.litVyTfUq(var3, Items.STICKY_PISTON);
         }

         if (var4 != -1 && this.rD1hgqk(this.swCxNEMCmfSj())) {
            this.w5Wi45z(var3.syncId, var4);
            this.lastJoinAttemptTime = System.currentTimeMillis();
         } else {
            int var5 = this.lPocSXOhNee(var3, "дуэли");
            if (var5 != -1 && this.rD1hgqk(this.YJrHEnkwiqx())) {
               this.w5Wi45z(var3.syncId, var5);
            }
         }
      }
   }

   public void SqokrQSe43o() {
      int var1 = this.SJjvPP();
      if (var1 != -1) {
         if (mc.player.getInventory().getSelectedSlot() != var1) {
            mc.getNetworkHandler().sendPacket(new UpdateSelectedSlotC2SPacket(var1));
            mc.player.getInventory().setSelectedSlot(var1);
         }

         KZapcWnjSNNlJ.use(Hand.MAIN_HAND);
         this.lastActionTime = System.currentTimeMillis();
         this.lastScreenChangeTime = this.lastActionTime;
         this.successNotified = false;
      }
   }

   public boolean WnJghSj() {
      if (this.serverSelection.is("ReallyWorld")) {
         return buxJI5KPIcLGo.isReallyWorld();
      }

      if (!this.serverSelection.is("SpookyTime Duels")) {
         return false;
      }

      if (buxJI5KPIcLGo.isSpookyTime()) {
         return true;
      }

      String var1 = mc.getNetworkHandler().getServerInfo() != null && mc.getNetworkHandler().getServerInfo().address != null
         ? UXEzDl(mc.getNetworkHandler().getServerInfo().address)
         : "";
      return var1.contains("spooky") || UXEzDl(mc.getNetworkHandler().getBrand()).contains("spooky");
   }

   public int i9Jh4zNffGiy(int... var1) {
      for (int var5 : var1) {
         if (var5 >= 0 && var5 <= 8) {
            ItemStack var6 = mc.player.getInventory().getStack(var5);
            if (!var6.isEmpty()) {
               if (var6.getItem() == Items.COMPASS) {
                  return var5;
               }

               String var7 = UXEzDl(var6.getName().getString());
               if (var7.contains("компас") || var7.contains("меню")) {
                  return var5;
               }
            }
         }
      }

      return -1;
   }

   public int litVyTfUq(ScreenHandler var1, Item var2) {
      for (Slot var4 : var1.slots) {
         if (var4 != null && !var4.getStack().isEmpty() && var4.getStack().getItem() == var2) {
            return var4.id;
         }
      }

      return -1;
   }

   public long swCxNEMCmfSj() {
      return this.DJnHQDliMFK() + 90L;
   }

   public boolean jxdACaB3kfW() {
      if (mc.world == null) {
         return false;
      }

      String var1 = "гриф #" + this.aFs3AQVbFcGg();
      Scoreboard var2 = mc.world.getScoreboard();
      ScoreboardObjective var3 = var2.getObjectiveForSlot(ScoreboardDisplaySlot.SIDEBAR);
      if (var3 == null) {
         return false;
      }

      if (UXEzDl(var3.getDisplayName().getString()).contains(var1)) {
         return true;
      }

      for (ScoreboardEntry var5 : var2.getScoreboardEntries(var3)) {
         String var6 = UXEzDl(Team.decorateName(var2.getScoreHolderTeam(var5.owner()), var5.name()).getString());
         if (var6.contains(var1)) {
            return true;
         }
      }

      return false;
   }

   public void w5Wi45z(int var1, int var2) {
      mc.interactionManager.clickSlot(var1, var2, 0, SlotActionType.PICKUP, mc.player);
      this.lastActionTime = System.currentTimeMillis();
   }

   public void C8TXWOTcDLH() {
      String var1;
      if (mc.currentScreen instanceof GenericContainerScreen var2) {
         var1 = var2.getClass().getName() + "|" + UXEzDl(var2.getTitle().getString());
      } else if (mc.currentScreen != null) {
         var1 = mc.currentScreen.getClass().getName();
      } else {
         var1 = "";
      }

      if (!var1.equals(this.lastScreenSignature)) {
         this.lastScreenSignature = var1;
         this.lastScreenChangeTime = System.currentTimeMillis();
      }
   }

   public static JoinerHelperModule getInstance() {
      return instance;
   }

   @Override
   public void onDisable() {
      this.nMlDfOsEEhMe(false);
   }

   public int zop5duWnayqb(int var1) {
      return (Math.max(1, var1) - 1) / 32 + 1;
   }

   @F2Bz9ynN4nZas
   public void DcwAeb2(YTg1JxEMt7 var1) {
      if (var1.isReceive() && var1.getPacket() instanceof DisconnectS2CPacket var2) {
         String var4 = UXEzDl(var2.reason() == null ? "" : var2.reason().getString());
         if (fzLYHLibT2A(
            var4,
            "к сожалению сервер переполнен",
            "сервер переполнен",
            "сервер заполнен",
            "подождите 20 секунд",
            Ft3UY90Zn.ZharP89nNgV(
               "u/F1U5YYhxSaQUEdtNaWZEa7BZGjl2H9zbKzKLkR+ZQkhCBsGahIcFPcypRbq8oV/+EJu968oI4wTpeWnQ+HUONDpLxvYWqN5v8WlP3di6DzPSjlDyoqe4bT8MdhcJ7kYVLFLP+d7RzmKy9FKg=="
            ),
            "вы уже подключены на этот сервер",
            "вы были кикнуты",
            "большой поток игроков"
         )) {
            this.retryQueued = true;
            this.successNotified = false;
            this.lastJoinAttemptTime = 0L;
            this.lastActionTime = 0L;
            this.lastScreenChangeTime = System.currentTimeMillis();
         }
      }
   }

   public void zqHVpqDUt(GenericContainerScreen var1) {
      String var2 = UXEzDl(var1.getTitle().getString());
      ScreenHandler var3 = var1.getScreenHandler();
      int var4 = this.aFs3AQVbFcGg();
      if (var2.contains("выбор мира грифа")) {
         int var8 = this.Z9urJvYxbG(var2);
         int var6 = this.zop5duWnayqb(var4);
         if (var8 != -1 && var8 != var6) {
            if (var8 < var6) {
               int var9 = this.lPocSXOhNee(var3, "следующая страница");
               if (var9 != -1 && this.rD1hgqk(this.xTs3T1exb())) {
                  this.w5Wi45z(var3.syncId, var9);
               }
            } else {
               int var10 = this.lPocSXOhNee(var3, "предыдущая страница");
               if (var10 != -1 && this.rD1hgqk(this.xTs3T1exb())) {
                  this.w5Wi45z(var3.syncId, var10);
               }
            }
         } else {
            int var7 = this.lPocSXOhNee(var3, "гриф #" + var4);
            if (var7 != -1 && this.rD1hgqk(this.swCxNEMCmfSj())) {
               this.w5Wi45z(var3.syncId, var7);
               this.lastJoinAttemptTime = System.currentTimeMillis();
            }
         }
      } else {
         int var5 = this.lPocSXOhNee(var3, "гриферское выживание");
         if (var5 != -1 && this.rD1hgqk(this.YJrHEnkwiqx())) {
            this.w5Wi45z(var3.syncId, var5);
         }
      }
   }

   public int SJjvPP() {
      int var1 = this.i9Jh4zNffGiy(0, 4);
      if (var1 != -1) {
         return var1;
      }

      int var2 = KZapcWnjSNNlJ.findItemInHotbar(Items.COMPASS);
      if (var2 != -1) {
         return var2;
      }

      for (int var3 = 0; var3 < 9; var3++) {
         ItemStack var4 = mc.player.getInventory().getStack(var3);
         String var5 = UXEzDl(var4.getName().getString());
         if (var5.contains("компас") || var5.contains("меню")) {
            return var3;
         }
      }

      return -1;
   }

   public int aFs3AQVbFcGg() {
      return this.griefSelection.getValue().intValue();
   }

   public static boolean fzLYHLibT2A(String var0, String... var1) {
      for (String var5 : var1) {
         if (var0.contains(var5)) {
            return true;
         }
      }

      return false;
   }

   public int JrTi1nh(ScreenHandler var1, int var2) {
      for (Slot var4 : var1.slots) {
         if (var4 != null && var4.id == var2 && !var4.getStack().isEmpty()) {
            return var4.id;
         }
      }

      return -1;
   }

   @F2Bz9ynN4nZas
   public void nmsKXolVi(TickEvent var1) {
      if (mc.player != null && mc.interactionManager != null && mc.getNetworkHandler() != null) {
         if (GLFW.glfwGetKey(mc.getWindow().getHandle(), 260) == 1) {
            this.setEnabled(false);
         } else if (this.WnJghSj()) {
            this.C8TXWOTcDLH();
            if (this.oUoAb9sDgWz()) {
               this.retryQueued = false;
               this.lastJoinAttemptTime = 0L;
               if (!this.successNotified) {
                  this.successNotified = true;
                  if (this.serverSelection.is("ReallyWorld")) {
                     Bh6VZ2uTGrXY.brandmessage("Joined Grief #" + this.aFs3AQVbFcGg());
                  } else {
                     Bh6VZ2uTGrXY.brandmessage("Joined SpookyTime Duels");
                  }
               }

               if (this.serverSelection.is("SpookyTime Duels")) {
                  this.setEnabled(false);
               }
            } else if (mc.currentScreen != null) {
               if (mc.currentScreen instanceof GenericContainerScreen var2 && this.SexZuffzQ()) {
                  if (this.serverSelection.is("ReallyWorld")) {
                     this.zqHVpqDUt(var2);
                  } else if (this.serverSelection.is("SpookyTime Duels")) {
                     this.IAtZGiraeFd4(var2);
                  }
               }
            } else if (this.retryQueued) {
               if (this.lastJoinAttemptTime <= 0L || System.currentTimeMillis() - this.lastJoinAttemptTime >= 5000L) {
                  if (this.rD1hgqk(this.DJnHQDliMFK() + 120L)) {
                     this.SqokrQSe43o();
                  }
               }
            }
         }
      }
   }

   public long YJrHEnkwiqx() {
      return this.DJnHQDliMFK() + 60L;
   }

   public static String UXEzDl(String var0) {
      if (var0 != null && !var0.isEmpty()) {
         StringBuilder var1 = new StringBuilder(var0.length());
         boolean var2 = false;

         for (int var3 = 0; var3 < var0.length(); var3++) {
            char var4 = var0.charAt(var3);
            if (var2) {
               var2 = false;
            } else if (var4 == 167) {
               var2 = true;
            } else if (var4 != 194) {
               var1.append(var4 == 160 ? ' ' : var4);
            }
         }

         return var1.toString().toLowerCase(Locale.ROOT).trim();
      } else {
         return "";
      }
   }

   public boolean Q9yDMxz8JR() {
      if (mc.player != null && mc.world != null) {
         for (Entity var2 : mc.world.getEntities()) {
            if (var2.hasCustomName() && !(mc.player.squaredDistanceTo(var2) > 4096.0)) {
               String var3 = UXEzDl(var2.getDisplayName().getString());
               if (var3.contains("донат сервера")
                  || var3.contains("донат") && var3.contains("сервер")
                  || var3.contains("donate server")) {
                  return true;
               }
            }
         }

         return false;
      } else {
         return false;
      }
   }

   public boolean euAsP4w() {
      if (mc.world == null) {
         return false;
      } else if (this.wEpi30k()) {
         return true;
      } else {
         return this.lastJoinAttemptTime <= 0L ? false : this.hsVHrYJwumA() || this.Q9yDMxz8JR();
      }
   }

   public boolean wEpi30k() {
      Scoreboard var1 = mc.world.getScoreboard();
      ScoreboardObjective var2 = var1.getObjectiveForSlot(ScoreboardDisplaySlot.SIDEBAR);
      if (var2 == null) {
         return false;
      }

      String var3 = UXEzDl(var2.getDisplayName().getString());
      if (!var3.contains("spookytime.net")) {
         return false;
      }

      for (ScoreboardEntry var5 : var1.getScoreboardEntries(var2)) {
         String var6 = UXEzDl(Team.decorateName(var1.getScoreHolderTeam(var5.owner()), var5.name()).getString());
         if (var6.contains("дуэл") || var6.contains("duels") || var6.contains("1duels")) {
            return true;
         }
      }

      return false;
   }

   public boolean rD1hgqk(long var1) {
      return System.currentTimeMillis() - this.lastActionTime >= var1;
   }

   public long DJnHQDliMFK() {
      return (long)Math.max(100.0, this.clickDelay.getValue() * 1000.0);
   }

   public long xTs3T1exb() {
      return this.DJnHQDliMFK() + 110L;
   }

   public int Z9urJvYxbG(String var1) {
      Matcher var2 = PAGE_PATTERN.matcher(var1);
      if (!var2.find()) {
         return -1;
      }

      try {
         return Integer.parseInt(var2.group(1));
      } catch (NumberFormatException var4) {
         return -1;
      }
   }

   public boolean hsVHrYJwumA() {
      Scoreboard var1 = mc.world.getScoreboard();
      ScoreboardObjective var2 = var1.getObjectiveForSlot(ScoreboardDisplaySlot.SIDEBAR);
      if (var2 == null) {
         return false;
      }

      String var3 = UXEzDl(var2.getDisplayName().getString());
      int var4 = 0;
      if (!var3.isEmpty()) {
         var4++;
         if (var3.contains("spooky")) {
            return true;
         }
      }

      for (ScoreboardEntry var6 : var1.getScoreboardEntries(var2)) {
         String var7 = UXEzDl(Team.decorateName(var1.getScoreHolderTeam(var6.owner()), var6.name()).getString());
         if (!var7.isEmpty()) {
            var4++;
            if (var7.contains("spooky")
               || var7.contains("донат")
               || var7.contains("donate")
               || var7.contains("онлайн")
               || var7.contains("online")) {
               return true;
            }
         }
      }

      return var4 >= 3;
   }

   public boolean SexZuffzQ() {
      return System.currentTimeMillis() - this.lastScreenChangeTime >= 180L;
   }

   public void nMlDfOsEEhMe(boolean var1) {
      this.lastActionTime = 0L;
      this.lastScreenChangeTime = 0L;
      this.lastJoinAttemptTime = 0L;
      this.retryQueued = var1;
      this.successNotified = false;
      this.lastScreenSignature = "";
   }

   public int lPocSXOhNee(ScreenHandler var1, String var2) {
      String var3 = UXEzDl(var2);

      for (Slot var5 : var1.slots) {
         if (var5 != null && !var5.getStack().isEmpty()) {
            String var6 = UXEzDl(var5.getStack().getName().getString());
            if (var6.contains(var3)) {
               return var5.id;
            }
         }
      }

      return -1;
   }
}
