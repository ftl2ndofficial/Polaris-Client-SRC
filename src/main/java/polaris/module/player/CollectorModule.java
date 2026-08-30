package polaris.module.player;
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
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ThreadLocalRandom;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.minecraft.screen.GenericContainerScreenHandler;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.screen.slot.Slot;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.network.packet.s2c.play.OpenScreenS2CPacket;
import net.minecraft.client.gui.screen.ingame.HandledScreen;
import net.minecraft.client.gui.screen.ingame.GenericContainerScreen;
import net.minecraft.network.packet.s2c.play.GameMessageS2CPacket;
import net.minecraft.component.DataComponentTypes;

@esYAbDw
@nGBvL
@dtp3NYrM8Z
public final class CollectorModule extends Module {
   public psINzlTMyj4mh current;
   public jfQtOvJluvGWrR target;
   public final List<jfQtOvJluvGWrR> offers;
   public static final Pattern PAGE = Pattern.compile("(\\d+)/(\\d+)");
   public final HoHb6zipGTKw actionWatch;
   private final HoHb6zipGTKw searchWatch = new HoHb6zipGTKw();
   public int lagTicks;

   public CollectorModule() {
      super(
         "Collector",
         "Buys the cheapest FunTime kit items from auction.",
         Category.PLAYER
      );
      this.actionWatch = new HoHb6zipGTKw();
      this.offers = new ArrayList<>();
   }

   public void xqgY5yV(boolean var1) {
      DuAx9JfEtTy.INSTANCE.ensureLoaded();
      List var2 = cnJNclGgcxmgtD.all();
      int var3 = !var1 && this.current != null ? var2.indexOf(this.current) + 1 : 0;
      this.current = null;
      this.target = null;
      this.offers.clear();

      for (int var4 = var3; var4 < var2.size(); var4++) {
         psINzlTMyj4mh var5 = (psINzlTMyj4mh)var2.get(var4);
         if (var5.isEnabled() && this.LOmOQ3jv(var5) < WaYGhCg7(var5, false)) {
            this.current = var5;
            Bh6VZ2uTGrXY.brandmessage("Переходим к сбору предмета: " + var5.getName());
            return;
         }
      }

      Bh6VZ2uTGrXY.brandmessage("Все предметы собраны, работа завершена");
   }

   public int LOmOQ3jv(psINzlTMyj4mh var1) {
      if (mc.player == null) {
         return 0;
      }

      int var2 = 0;

      for (int var3 = 0; var3 < 40; var3++) {
         ItemStack var4 = mc.player.getInventory().getStack(var3);
         if (!var4.isEmpty() && var1.matches(var4)) {
            var2 += var4.getCount();
         }
      }

      return var2;
   }

   public void DNdIiOV(GenericContainerScreen var1, String var2) {
      Matcher var3 = PAGE.matcher(var2);
      if (var3.find()) {
         int var4 = Integer.parseInt(var3.group(1));
         int var5 = Math.min(4, Integer.parseInt(var3.group(2)));
         if (this.target != null) {
            if (var4 == this.target.page) {
               Slot var9 = this.Xe1G3AT(var1);
               if (var9 != null) {
                  xAMMaal5bV.clickSlot(var9.id, 0, SlotActionType.PICKUP, false);
                  this.searchWatch.reset();
               } else {
                  Bh6VZ2uTGrXY.brandmessage("Оффер пропал, пересканирую");
                  this.target = null;
                  this.offers.clear();
                  jjAbHGlIsy();
               }
            } else {
               zRLgHB(
                  var1,
                  var4 < this.target.page
                     ? "следующая страница"
                     : "предыдущая страница"
               );
            }
         } else {
            boolean var6 = this.offers.stream().anyMatch(var1x -> var1x.page == var4);
            if (!var6) {
               for (Slot var8 : nqkd0F(var1)) {
                  if (this.Q25WuD6rSphC(var8.getStack())) {
                     this.offers.add(new jfQtOvJluvGWrR(var4, var8.id, memoKSvDKwdpJY.getPrice(var8.getStack())));
                  }
               }
            }

            if (var4 < var5) {
               zRLgHB(var1, "следующая страница");
            } else {
               this.target = this.offers.stream().min(Comparator.comparingInt(var0 -> var0.price)).orElse(null);
               if (this.target == null) {
                  jjAbHGlIsy();
               }
            }
         }
      }
   }

   public void stopCollecting() {
      this.current = null;
      this.target = null;
      this.offers.clear();
      jjAbHGlIsy();
      Bh6VZ2uTGrXY.brandmessage("Работа коллектора остановлена");
   }

   public static List<Slot> nqkd0F(GenericContainerScreen var0) {
      int var1 = Math.min(45, ((GenericContainerScreenHandler)var0.getScreenHandler()).slots.size());
      ArrayList var2 = new ArrayList();

      for (int var3 = 0; var3 < var1; var3++) {
         var2.add(((GenericContainerScreenHandler)var0.getScreenHandler()).getSlot(var3));
      }

      return var2;
   }

   @Override
   public void onEnable() {
      DuAx9JfEtTy.INSTANCE.ensureLoaded();
      Bh6VZ2uTGrXY.brandmessage(
         BtnmU3az.KtUoloeIbhLw(
            "hjNYnyT4KCMYNowHGj/bTgVqEY3b48ed71xTuanPKRUaxFnuKw2WuyNfqtWssM6Bgfzc5JwjDbNi7Af7x5qGttAOUcUgvCKZDCNVSV/5aRbUdr1AevG/K/tohh9S7Y63T9G0gVBpWhp927/HSM5DaN9e011O5KirdN+WkjtesaAtJU+YHNs="
         )
      );
   }

   public static int WaYGhCg7(psINzlTMyj4mh var0, boolean var1) {
      return Math.max(1, var1 ? var0.getCount() + Math.round(var0.getCount() * 0.2F) : var0.getCount());
   }

   public void qlGQpHTb(GenericContainerScreen var1, String var2) {
      ArrayList var3 = new ArrayList();

      for (Slot var5 : nqkd0F(var1)) {
         if (this.Q25WuD6rSphC(var5.getStack())) {
            var3.add(var5);
         }
      }

      int var11 = var3.stream().mapToInt(var0 -> memoKSvDKwdpJY.getPrice(((net.minecraft.screen.slot.Slot)var0).getStack())).min().orElse(0);
      int var12 = WaYGhCg7(this.current, true) - this.LOmOQ3jv(this.current);
      List var6 = var3.stream()
         .filter(var1x -> memoKSvDKwdpJY.getPrice(((net.minecraft.screen.slot.Slot)var1x).getStack()) <= Math.round(var11 * 2.0F))
         .filter(var1x -> ((net.minecraft.screen.slot.Slot)var1x).getStack().getCount() <= var12)
         .toList();
      Slot var7 = (Slot)(var6.isEmpty() ? null : var6.get(0));
      if (var7 != null) {
         xAMMaal5bV.clickSlot(var7.id, 0, SlotActionType.PICKUP, false);
         this.searchWatch.reset();
      } else {
         Matcher var8 = PAGE.matcher(var2);
         if (var8.find()) {
            int var9 = Integer.parseInt(var8.group(1));
            int var10 = Integer.parseInt(var8.group(2));
            if (var10 == 1) {
               Bh6VZ2uTGrXY.brandmessage("Пропускаем предмет " + this.current.getName() + ", ибо нету подходящего");
               this.xqgY5yV(false);
               jjAbHGlIsy();
               return;
            }

            zRLgHB(
               var1,
               var9 == 1
                  ? "следующая страница"
                  : "предыдущая страница"
            );
         }
      }
   }

   public void startCollecting() {
      DuAx9JfEtTy.INSTANCE.ensureLoaded();
      if (!this.isEnabled()) {
         this.setEnabled(true);
      }

      this.xqgY5yV(true);
   }

   public ItemStack Su5EYb(psINzlTMyj4mh var1) {
      if (mc.player == null) {
         return ItemStack.EMPTY;
      }

      for (int var2 = 0; var2 < 40; var2++) {
         ItemStack var3 = mc.player.getInventory().getStack(var2);
         if (!var3.isEmpty() && var1.matches(var3)) {
            return var3;
         }
      }

      return ItemStack.EMPTY;
   }

   @F2Bz9ynN4nZas
   public void xaHnHjHYYTfi(YTg1JxEMt7 var1) {
      if (this.current != null && var1.isReceive()) {
         if (var1.getPacket() instanceof GameMessageS2CPacket var2) {
            String var5 = var2.content().getString();
            if (var5.toLowerCase(Locale.ROOT).contains("этот товар уже купили")) {
               this.target = null;
               this.offers.clear();
            } else if (var5.contains("У Вас не хватает Монет")) {
               Bh6VZ2uTGrXY.brandmessage(
                  BtnmU3az.EOAemVIkOkuF(
                     "q+xwHXkuCun/Z+ZtIf+XGWogpctuoCgoZINnZQtDbccl99UGhauRIjl7pmTP+GmQH7+bPNvVxGBwjo4Tx0dVPSbBefnTeBuJHM/NPh8K8PJYq/+IZBZTkU87EffXJnE="
                  )
               );
               this.setEnabled(false);
            } else if (var5.contains("Данная команда недоступна в режиме AFK")
               )
             {
               Bh6VZ2uTGrXY.brandmessage(
                  BtnmU3az.thZyOpIbncOoit(
                     "DGB8lXFlTh3typFw6kRbqC07Ckdzvtorx4ZKtDntwtsnVlKHc3H6g6GFdKXbk0xYGTTxkxwtynCZO7lmicRmtezANsUPI0G4DQFqJvGdRqsgSXwVKx89vl0="
                  )
               );
               this.searchWatch.reset();
            }
         }

         if (var1.getPacket() instanceof OpenScreenS2CPacket && !(mc.currentScreen instanceof GenericContainerScreen)) {
            if (this.lagTicks >= 8) {
               int var4 = ThreadLocalRandom.current().nextInt(100) <= 50
                  ? ThreadLocalRandom.current().nextInt(205, 232)
                  : ThreadLocalRandom.current().nextInt(305, 326);
               if (mc.player != null) {
                  mc.player.networkHandler.sendChatCommand("an" + var4);
               }

               Bh6VZ2uTGrXY.brandmessage("Обнаружили замедление аукциона, переходим на " + var4 + " анархию");
            }

            this.actionWatch.reset();
         }
      }
   }

   public static boolean zRLgHB(GenericContainerScreen var0, String var1) {
      String var2 = var1.toLowerCase(Locale.ROOT);

      for (Slot var4 : ((GenericContainerScreenHandler)var0.getScreenHandler()).slots) {
         if (KNDuxNT6uwv(var4.getStack().getName().getString()).toLowerCase(Locale.ROOT).contains(var2)) {
            xAMMaal5bV.clickSlot(var4.id, 0, SlotActionType.PICKUP, false);
            return true;
         }
      }

      return false;
   }

   public Slot Xe1G3AT(GenericContainerScreen var1) {
      Slot var2 = null;
      Slot var3 = null;
      int var4 = Integer.MAX_VALUE;

      for (Slot var6 : nqkd0F(var1)) {
         if (this.Q25WuD6rSphC(var6.getStack())) {
            int var7 = memoKSvDKwdpJY.getPrice(var6.getStack());
            if (this.target != null && var7 == this.target.price) {
               var2 = var6;
            }

            if (var7 > 0 && var7 < var4) {
               var4 = var7;
               var3 = var6;
            }
         }
      }

      return var2 != null ? var2 : var3;
   }

   public boolean isRunning() {
      return this.isEnabled() && this.current != null;
   }

   public psINzlTMyj4mh currentItem() {
      return this.current;
   }

   @Override
   public void onDisable() {
      this.current = null;
      this.target = null;
      this.offers.clear();
   }

   @F2Bz9ynN4nZas
   public void MlYJxqiTpAQ(DgEtuYpTZlq var1) {
      if (this.current != null && mc.currentScreen instanceof HandledScreen) {
         var1.inputNone();
      }
   }

   public boolean Q25WuD6rSphC(ItemStack var1) {
      if (var1.isEmpty() || this.current == null || !this.current.matches(var1)) {
         return false;
      }

      if (memoKSvDKwdpJY.getPrice(var1) <= 0) {
         return false;
      }

      String var2 = C4YkizSOVcNaxbKCDC.blob(var1);
      if (var2.contains("нажмите, чтобы забрать")) {
         return false;
      }

      ItemStack var3 = this.Su5EYb(this.current);
      if (var3 != null && !var3.isEmpty()) {
         String var4 = KNDuxNT6uwv(var1.getName().getString());
         String var5 = KNDuxNT6uwv(var3.getName().getString());
         if (!var4.isEmpty()
            && !var5.isEmpty()
            && !var4.equalsIgnoreCase(var5)
            && (
               var1.isOf(Items.POTION)
                  || var1.isOf(Items.SPLASH_POTION)
                  || var1.isOf(Items.LINGERING_POTION)
                  || var1.isOf(Items.TIPPED_ARROW)
            )) {
            return false;
         }
      }

      if (var1.isOf(Items.TOTEM_OF_UNDYING) && var1.hasEnchantments()) {
         return false;
      }

      if (var1.isOf(Items.ELYTRA)) {
         Integer var7 = (Integer)var1.get(DataComponentTypes.DAMAGE);
         if (var7 != null) {
            return (432 - var7) / 432.0F >= 0.5F;
         }
      }

      if (YeiGaIxs1PrJzJaoQ.isArmorItem(var1) && var1.getMaxDamage() > 0) {
         Integer var8 = (Integer)var1.get(DataComponentTypes.DAMAGE);
         int var9 = var8 == null ? 0 : var8;
         float var6 = (float)(var1.getMaxDamage() - var9) / var1.getMaxDamage();
         if (var6 < 0.7F) {
            return false;
         }
      }

      return true;
   }

   public static String KNDuxNT6uwv(String var0) {
      return var0 == null ? "" : var0.replaceAll("\\u00a7.", "").replaceAll("\\u00a7.", "");
   }

   public static void jjAbHGlIsy() {
      if (mc.player != null && mc.currentScreen instanceof GenericContainerScreen) {
         mc.player.closeHandledScreen();
      }
   }

   public static boolean XUVC8uE(String var0) {
      return var0.contains("подтверждение покупки")
         || var0.contains("подозрительная цена!")
         || var0.contains("подозрительная цена:");
   }

   public static boolean StpoCHPoV6jC() {
      if (mc.player == null) {
         return false;
      }

      for (int var0 = 0; var0 < 36; var0++) {
         if (mc.player.getInventory().getStack(var0).isEmpty()) {
            return true;
         }
      }

      return false;
   }

   public void qaG30ig8KLCX(GenericContainerScreen var1) {
      String var2 = KNDuxNT6uwv(var1.getTitle().getString()).toLowerCase(Locale.ROOT).trim();
      if (var2.contains(this.current.getName().toLowerCase(Locale.ROOT))) {
         if (this.LOmOQ3jv(this.current) >= WaYGhCg7(this.current, false) && this.searchWatch.finished(300.0)) {
            Bh6VZ2uTGrXY.brandmessage("Предмет " + this.current.getName() + " приобретен, перехожу к следующему");
            this.xqgY5yV(false);
            jjAbHGlIsy();
         } else if (this.actionWatch.finished(1000.0) && this.searchWatch.finished(this.current.isScanPages() ? 400.0 : 550.0)) {
            if (this.current.isScanPages()) {
               this.DNdIiOV(var1, var2);
            } else {
               this.qlGQpHTb(var1, var2);
            }

            this.searchWatch.reset();
         }
      } else if (XUVC8uE(var2) && this.searchWatch.finished(200.0)) {
         if (!zRLgHB(var1, "[Кyпить]") && !zRLgHB(var1, "купить")) {
            zRLgHB(var1, "подтверд");
         }

         this.searchWatch.reset();
      } else {
         jjAbHGlIsy();
      }
   }

   @F2Bz9ynN4nZas
   public void LXFzTJEvHMaQ(KeyEvent var1) {
      if (this.current != null && var1.key() == 256 && var1.action() == 1) {
         this.current = null;
         Bh6VZ2uTGrXY.brandmessage(
            "Работа модуля была принудительно завершена"
         );
      }
   }

   @F2Bz9ynN4nZas
   public void Yb18rH(x5k0diISQJim5igAr var1) {
      if (this.current != null && mc.player != null && mc.getNetworkHandler() != null) {
         if (!StpoCHPoV6jC()) {
            Bh6VZ2uTGrXY.brandmessage(
               BtnmU3az.thZyOpIbncOoit(
                  "BPaKGPKW3rN/dufAWh8xfXbkAgTCy7J6QxX24sUw6jkmcoghTq5KOfap2nlKKdQptYzTkbuiOZCMQzqLbiAkdAPxRf4SYV7yqf5r3iTeTU7Gu/+9opI7HXtfSdR4"
               )
            );
            this.stopCollecting();
            this.setEnabled(false);
         } else {
            this.lagTicks++;
            if (!(mc.currentScreen instanceof GenericContainerScreen) && mc.player.age >= 200 && this.searchWatch.finished(1000.0)) {
               mc.getNetworkHandler().sendChatCommand("ah search " + this.current.getName());
               this.searchWatch.reset();
               this.lagTicks = 0;
            }

            if (mc.currentScreen instanceof GenericContainerScreen var2) {
               this.qaG30ig8KLCX(var2);
            }
         }
      }
   }
}
