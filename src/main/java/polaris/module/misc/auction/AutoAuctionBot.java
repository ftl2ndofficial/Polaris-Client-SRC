package polaris.module.misc.auction;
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


import com.google.gson.JsonElement;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.util.Formatting;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.screen.GenericContainerScreenHandler;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.screen.slot.Slot;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.text.Text;
import net.minecraft.network.packet.s2c.play.InventoryS2CPacket;
import net.minecraft.scoreboard.Team;
import net.minecraft.network.packet.s2c.play.PlaySoundS2CPacket;
import net.minecraft.util.Identifier;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.sound.SoundEvent;
import net.minecraft.network.packet.s2c.play.OpenScreenS2CPacket;
import net.minecraft.client.gui.screen.ingame.GenericContainerScreen;
import net.minecraft.network.packet.s2c.play.GameMessageS2CPacket;
import net.minecraft.component.type.ContainerComponent;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.item.Item.TooltipContext;
import net.minecraft.item.tooltip.TooltipType.Default;

@SRt3sbY
@Ml5nP
@esYAbDw
public final class AutoAuctionBot extends Module {
   public final ModeSetting autoSell;
   public int idleTicks;
   public static final int SLOT_BORDER = -3750202;
   public boolean reopenAh;
   public final StringSetting sellMarkup;
   public static final long REISSUE_MS = 60000L;
   public static AutoAuctionBot instance;
   public int ownLotsFilled;
   public static final int SLOT_SHADOW = -11184811;
   public static final int SLOT_HIGHLIGHT = -1;
   private final ModeSetting autoRelist = this.register(
      new ModeSetting(
         "Авто-перевыставление вещей",
         ZTQCLHvB4.QpWtz6Vj3Nl5Z(
            "f0Pyr8uIMmakk6ezj7adouzgxR0WPJRax5JmD8f84sdUwre6+5FK7qsU3ljNN5/e61y0Ocx8tdwvVjwXamBvK25kJOSJIiFQ1rO652qdeBdyqjre8fN3ssFl83TaWw4XEl6XzkYMC358KE13"
         ),
         false
      )
   );
   public static final Identifier SLOT_SPRITE = Identifier.ofVanilla("container/slot");
   private final ColorSetting openEditor = this.register(
      new ColorSetting(
         "Открыть редактор",
         "Открыть каталог AutoBuy в ClickGUI.",
         this::Bwvsio0
      )
   );
   public int lastContainerId;
   public ItemStack pendingBuy;
   public final StringSetting parseDiscount;
   public int parseRetries;
   public int sellTicks;
   public int reissueTicks;
   public final List<ItemStack> purchaseHistory;
   public xKDWRHwaC4oJUOQI1 sellPhase;
   public boolean clickedOwnListings;
   public int checkStartContainerId;
   public boolean parseWaitingResult;
   public static final int SLOT_HOVER = -2130706433;
   private final ModeSetting autoParse = this.register(
      new ModeSetting("Auto Parse", "Парсит минимальные цены включённых предметов через /ah search.", false)
   );
   public final hc6KBzkReyufHMJV parseResultTimer;
   public boolean buying;
   public int parseIndex;
   public final List<AuctionItem> parseQueue;
   public long pendingSellPrice;
   public final hc6KBzkReyufHMJV reissueTimer;
   public final hc6KBzkReyufHMJV parseSearchTimer;

   public AutoAuctionBot() {
      super(
         "AutoBuy",
         ZTQCLHvB4.tM0MpRdQ(
            "sOnTgTK3saNfsHwrs61rDbWPDLD/dGZdZZZecvduRc5rcvF99Z+Ny0WN3hBSCuir721b+KENrHPCc3mfO6XG/IGHpTFuKyqKMQHupwz9vVj1Zbf9JMfs8NSDaAwUA0O0YNjoH8BXEmE5nL1A69h/uw=="
         ),
         Category.PLAYER
      );
      this.parseDiscount = this.register(
         new StringSetting(
            "Парс Скидка %",
            ZTQCLHvB4.Ad8xYtvuzagk(
               "qB3UWFgMj+IfseZq384u54fgGvtxeeC5+Jr6ULu41UqhdFgx6N2qycsF2txkTsby+uVSZlcL4m06RgL+5uyenxXajhS/Nt28/bKAsqQPgZMiA17csZVfFhBF2DOC2pi2phh2fjV2ifdnU61SVFJrFG+aTfT9IwlCTfM="
            ),
            20.0,
            1.0,
            100.0,
            1.0
         )
      );
      this.autoSell = this.register(
         new ModeSetting(
            "Автоселл",
            ZTQCLHvB4.tM0MpRdQ(
               "QvPDNOxroMoEZ+lUltvmYHQvF7sbbQKgwjxdECn28uTy3LrgzHzqXJWpQOoTHASMJw2ILLbXWKJFnyA5WtxEVR4kyYHHugmvNj3MkDUrZMOOWqSyK0ht4WLYE/7xRr3IqNnleUd4k/ygdFzpVpmQlaRvBLqYnONJgEjRaRybp0AVTw4Il/HdlMv+GtT1eBAeu5mFmRgASQB1xHOsGw41g57K1Lyfv7ROR8d7rpjEnHIhrG/LeaHa"
            ),
            false
         ) {
            public void setValue(Boolean var1) {
               if (Boolean.TRUE.equals(var1)) {
                  FIjANUPmEI58Tm57.show();
               } else {
                  super.setValue(Boolean.FALSE);
               }
            }

            @Override
            public void fromJson(JsonElement var1) {
               super.setValue(Boolean.FALSE);
            }
         }
      );
      this.sellMarkup = this.register(
         new StringSetting(
            "Наценка %",
            ZTQCLHvB4.QpWtz6Vj3Nl5Z(
               "z1Rx0ab7E9QWQRc+GQyqlwi7U1RrNh+UZePnzHCaKmcm74nzicRFOqqOpXxDyfFDW6uTuV18HbDHvB9DnRfjZihH7DP8fD5t3NmPy+aImBeg8Gmw5w5B8lj8s6GmvYnt"
            ),
            20.0,
            1.0,
            100.0,
            1.0
         )
      );
      this.purchaseHistory = new ArrayList<>();
      this.parseQueue = new ArrayList<>();
      this.reissueTimer = hc6KBzkReyufHMJV.create();
      this.parseSearchTimer = hc6KBzkReyufHMJV.create();
      this.parseResultTimer = hc6KBzkReyufHMJV.create();
      this.pendingBuy = ItemStack.EMPTY;
      this.lastContainerId = -1;
      this.sellPhase = xKDWRHwaC4oJUOQI1.IDLE;
      this.ownLotsFilled = -1;
      this.checkStartContainerId = -1;
      instance = this;
      this.sellMarkup.visibleWhen(this.autoSell::getValue);
   }

   public boolean fT7FqMqUHVj() {
      this.parseQueue.clear();
      this.parseQueue.addAll(zQsh1fBS3nSRl.get().enabledItems());
      this.parseIndex = 0;
      this.parseRetries = 0;
      this.parseWaitingResult = false;
      this.parseSearchTimer.reset();
      this.parseResultTimer.reset();
      if (this.parseQueue.isEmpty()) {
         this.autoParse.setValue(false);
         vgyNmWZgGeCBq.autobuymessage(
            "§c[AutoParse] Список предметов для парсинга пуст"
         );
         return false;
      } else {
         this.autoParse.setValue(true);
         this.OW9g7LrM();
         vgyNmWZgGeCBq.autobuymessage("§a[AutoParse] Начинаем парсинг " + this.parseQueue.size() + " предметов...");
         return true;
      }
   }

   public static String plainTitle(String var0) {
      return var0 == null ? "" : var0.replaceAll("§.", "").toLowerCase(Locale.ROOT).trim();
   }

   public static boolean mh2X5fI(String var0) {
      return (
            var0.contains("аукцион")
               || var0.contains("категория: настоящие вещи")
         )
         && !raiKSMiRm9H(var0)
         && !O3ETTasDR2(var0)
         && !FAUyBK(var0);
   }

   public static String cj9apFI(int var0) {
      return String.format(Locale.US, "%,d", Math.max(0, var0));
   }

   public void qXotFMXD7() {
      this.ItRw3nzoKg();
      vgyNmWZgGeCBq.autobuymessage(
         "§a[AutoParse] Парсинг завершён, цены обновлены"
      );
      if (this.buying) {
         this.reopenAh = true;
      }
   }

   public int Psc9uVs(ScreenHandler var1) {
      int var2 = 0;
      int var3 = Math.min(5, var1.slots.size());

      for (int var4 = 0; var4 < var3; var4++) {
         if (this.IylgExZzTAg(((Slot)var1.slots.get(var4)).getStack())) {
            var2++;
         }
      }

      return var2;
   }

   public boolean BwvEtbKT(ScreenHandler var1) {
      int var2 = 0;
      int var3 = Math.min(45, var1.slots.size());

      for (int var4 = 5; var4 < var3; var4++) {
         if (this.IylgExZzTAg(((Slot)var1.slots.get(var4)).getStack())) {
            var2++;
         }
      }

      return var2 == 0;
   }

   public static boolean PDA9NHotDjU(String var0) {
      return !var0.contains("хранилищ")
            && !var0.contains("обновить")
            && !var0.contains("следующ")
            && !var0.contains("предыдущ")
            && !var0.contains("поиск")
            && !var0.contains("категор")
         ? var0.contains("мои")
               && (
                  var0.contains("товар")
                     || var0.contains("лот")
                     || var0.contains("предмет")
                     || var0.contains("аукцион")
               )
            || var0.contains("ваши")
               && (
                  var0.contains("товар")
                     || var0.contains("лот")
                     || var0.contains("предмет")
               )
            || var0.contains("выставлен")
            || var0.contains("на продаже")
            || var0.contains("текущ") && var0.contains("продаж")
            || var0.contains("управлен")
         : false;
   }

   public int sellMarkupPercent() {
      return this.sellMarkup.getValue().intValue();
   }

   public StringSetting sellMarkupSetting() {
      return this.sellMarkup;
   }

   public static int funTimeUnitPrice(ItemStack var0) {
      if (var0 != null && !var0.isEmpty()) {
         if (var0.isOf(Items.GRAY_DYE)
            || var0.getName().getString().contains("Товар не актуален")) {
            return -1;
         }

         if (mc.player == null) {
            return -1;
         }

         try {
            List var1 = var0.getTooltip(TooltipContext.create(mc.world), mc.player, Default.BASIC);

            for (int var2 = 1; var2 < var1.size(); var2++) {
               String var3 = ((Text)var1.get(var2)).getString();
               int var4 = f989qYPGXuG(var3);
               if (var4 >= 0) {
                  String var5 = var3.substring(var4).trim().replace(",", "").replace("$", "").replaceAll("\\s+", "");
                  if (!var5.isEmpty()) {
                     int var6 = Integer.parseInt(var5);
                     return var6 / Math.max(var0.getCount(), 1);
                  }
               }
            }
         } catch (Exception var7) {
         }

         int var8 = YeiGaIxs1PrJzJaoQ.getPrice(var0);
         return var8 <= 0 ? -1 : var8 / Math.max(var0.getCount(), 1);
      } else {
         return -1;
      }
   }

   public void OW9g7LrM() {
      if (mc.player != null) {
         mc.player.closeHandledScreen();
      }
   }

   public static String E3LdgAXO(AuctionItem var0) {
      String var1 = var0.getName() == null ? "" : var0.getName();

      if (var1.equals("Опыт 15")) {
         return "Опыт с уровнем 15";
      } else if (var1.equals("Опыт 30")) {
         return "Опыт с уровнем 30";
      } else if (var1.equals("Опыт 45")) {
         return "Опыт с уровнем 45";
      } else if (var1.equals("Опыт 50")) {
         return "Опыт с уровнем 50";
      } else {
         return var1.replaceAll("\\[\\d+x\\d+]", "")
            .replace("⚡", "")
            .replace("xxx", "")
            .replace("[", "")
            .replace("]", "")
            .replace("★", "")
            .trim()
            .replaceAll("\\s+", " ");
      }
   }

   @Override
   public void onDisable() {
      this.buying = false;
      this.reopenAh = false;
      this.pendingBuy = ItemStack.EMPTY;
      this.cOAFE3();
      this.ItRw3nzoKg();
   }

   @Override
   public void onEnable() {
      zQsh1fBS3nSRl.get().ensureLoaded();
      this.idleTicks = 0;
      this.reissueTicks = 0;
      this.reissueTimer.reset();
      this.cOAFE3();
      this.ItRw3nzoKg();
   }

   public void cOAFE3() {
      this.sellPhase = xKDWRHwaC4oJUOQI1.IDLE;
      this.sellTicks = 0;
      this.pendingSellPrice = 0L;
      this.clickedOwnListings = false;
      this.checkStartContainerId = -1;
   }

   public void IFqT48xusFRG() {
      if (this.parseIndex < this.parseQueue.size()) {
         AuctionItem var1 = this.parseQueue.get(this.parseIndex);
         vgyNmWZgGeCBq.autobuymessage("§e[AutoParse] §f" + var1.getName() + " не существует на сервере, скип.");
         this.parseIndex++;
         this.parseRetries = 0;
         this.parseWaitingResult = false;
         this.parseSearchTimer.reset();
         this.OW9g7LrM();
      }
   }

   public String aRDRHya(ItemStack var1) {
      StringBuilder var2 = new StringBuilder(plainTitle(var1.getName().getString()));
      if (mc.player == null) {
         return var2.toString();
      }

      try {
         for (Text var5 : var1.getTooltip(TooltipContext.create(mc.world), mc.player, Default.BASIC)) {
            var2.append(' ').append(plainTitle(var5.getString()));
         }
      } catch (Exception var6) {
      }

      return var2.toString();
   }

   public void ApabG4Wic(ScreenHandler var1) {
      this.ownLotsFilled = this.Psc9uVs(var1);
   }

   public void toggleAutoSell() {
      if (this.autoSell.isEnabled()) {
         this.autoSell.setValue(false);
         this.cOAFE3();
         vgyNmWZgGeCBq.autobuymessage("§c[AutoSell] Выключен");
      } else {
         this.autoSell.setValue(true);
      }
   }

   public boolean egHRWJ() {
      if (mc.player == null || mc.interactionManager == null) {
         return false;
      } else if (mc.currentScreen instanceof GenericContainerScreen) {
         return false;
      } else {
         int var1 = this.lQtGUBnWEe4();
         if (var1 < 0) {
            return false;
         } else if (var1 < 9) {
            KZapcWnjSNNlJ.syncSelectedHotbarSlot(var1);
            return true;
         } else {
            int var2 = mc.player.getInventory().getSelectedSlot();
            KZapcWnjSNNlJ.swapHotbar(var1, var2);
            return true;
         }
      }
   }

   @F2Bz9ynN4nZas
   public void onTick(FKPigiXjLUwOf0 var1) {
      if (mc.player != null && mc.getNetworkHandler() != null && mc.interactionManager != null) {
         if (this.autoParse.isEnabled()) {
            this.EvdAAA5dL2();
         } else if (this.sellPhase != xKDWRHwaC4oJUOQI1.IDLE) {
            this.L0nn8HQI7i();
         } else {
            if (mc.player.age >= 220 && this.reopenAh && !(mc.currentScreen instanceof GenericContainerScreen) && this.buying && mc.player.age % 20 == 0) {
               mc.player.networkHandler.sendChatCommand("ah");
               this.reopenAh = false;
            }

            this.idleTicks++;
            this.reissueTicks++;
            if (mc.currentScreen instanceof GenericContainerScreen var2 && this.buying) {
               ScreenHandler var12 = var2.getScreenHandler();
               String var4 = plainTitle(var2.getTitle().getString());
               boolean var5 = mc.player.age % 2 == 0;
               boolean var6 = this.autoRelist.getValue() && this.reissueTimer.hasTimeElapsed(60000L);
               if (FAUyBK(var4) && var5) {
                  this.feBad9a(var12, 1, SlotActionType.PICKUP);
               } else {
                  if (this.autoRelist.getValue() && var6 && !qivZ0AmtpvWKgoI.hasPlayerMovement()) {
                     if (O3ETTasDR2(var4)) {
                        if (this.reissueTicks % 20 == 10) {
                           this.feBad9a(var12, 52, SlotActionType.QUICK_MOVE);
                        } else if (this.reissueTicks % 20 == 0 && this.reissueTicks > 0) {
                           this.feBad9a(var12, 46, SlotActionType.QUICK_MOVE);
                           this.reissueTimer.reset();
                           this.ownLotsFilled = -1;
                        }

                        this.idleTicks = 0;
                        return;
                     }

                     if (mh2X5fI(var4) && mc.player.age % 10 == 0) {
                        this.feBad9a(var12, 46, SlotActionType.QUICK_MOVE);
                        this.reissueTicks = 0;
                        this.idleTicks = 0;
                        return;
                     }
                  }

                  if (raiKSMiRm9H(var4)) {
                     this.ApabG4Wic(var12);
                     mc.player.closeHandledScreen();
                     this.reopenAh = true;
                  } else if (O3ETTasDR2(var4)) {
                     if (mc.player.age % 10 == 0) {
                        this.feBad9a(var12, 46, SlotActionType.QUICK_MOVE);
                     }
                  } else {
                     if (mh2X5fI(var4)) {
                        boolean var7 = false;
                        int var8 = Math.min(45, var12.slots.size());

                        for (int var9 = 0; var9 < var8; var9++) {
                           Slot var10 = (Slot)var12.slots.get(var9);
                           ItemStack var11 = var10.getStack();
                           if (this.XwdGjO3x(var11) && var5) {
                              var7 = true;
                              this.pendingBuy = var11.copy();
                              this.feBad9a(var12, var10.id, SlotActionType.PICKUP);
                              break;
                           }
                        }

                        if (var7) {
                           return;
                        }

                        if (this.lastContainerId == var12.syncId && this.autoSell.isEnabled() && this.xttHJTE() && this.ownLotsFilled < 5) {
                           if (this.ownLotsFilled < 0) {
                              this.zbmabmO3pmr(var12);
                              return;
                           }

                           this.tSVzLyzeQ();
                           return;
                        }

                        if (this.lastContainerId == var12.syncId) {
                           this.feBad9a(var12, 49, ThreadLocalRandom.current().nextFloat() * 100.0F < 25.0F ? SlotActionType.PICKUP : SlotActionType.QUICK_MOVE);
                           this.lastContainerId = -1;
                        }
                     }
                  }
               }
            }
         }
      }
   }

   public void L0nn8HQI7i() {
      if (mc.player == null || mc.player.networkHandler == null) {
         this.cOAFE3();
      } else if (this.autoSell.isEnabled() && this.buying) {
         this.sellTicks++;
         switch (this.sellPhase) {
            case CLOSE:
               this.iWNmClOJx3Ot();
               break;
            case IDLE:
               if (mc.currentScreen instanceof GenericContainerScreen) {
                  mc.player.closeHandledScreen();
                  if (this.sellTicks < 30) {
                     return;
                  }
               }

               this.sellPhase = xKDWRHwaC4oJUOQI1.HAND;
               this.sellTicks = 0;
               break;
            case HAND:
               if (mc.currentScreen instanceof GenericContainerScreen) {
                  mc.player.closeHandledScreen();
                  if (this.sellTicks < 20) {
                     return;
                  }
               }

               if (!this.egHRWJ()) {
                  vgyNmWZgGeCBq.autobuymessage(
                     ZTQCLHvB4.TWaEBy1S88C(
                        "HRthbuAfsjtR87v1kQr4uqiAPSOQZoINfEqPekt6NUFWSbPHgEPHjLwaI7Xl6DJyCwfBw+Na2dVheRZQX9iKTaucFQ6X9fAbZUFPYMuyUD4agfsZbXvUJw=="
                     )
                  );
                  this.JBMWNmId(true);
                  return;
               }

               this.sellPhase = xKDWRHwaC4oJUOQI1.COMMAND;
               this.sellTicks = 0;
               break;
            case CHECK:
               if (this.sellTicks < 5) {
                  return;
               }

               ItemStack var1 = mc.player.getMainHandStack();
               long var2 = this.TcmxfUrFAFK(var1);
               if (var2 <= 0L) {
                  vgyNmWZgGeCBq.autobuymessage(
                     "§c[AutoSell] Нет цены парса — сначала AutoParse"
                  );
                  this.JBMWNmId(true);
                  return;
               }

               this.pendingSellPrice = var2;
               mc.player.networkHandler.sendChatCommand("ah sell " + var2);
               vgyNmWZgGeCBq.autobuymessage(
                  "§a[AutoSell] Выставляем §f"
                     + var1.getName().getString()
                     + (var1.getCount() > 1 ? " ×" + var1.getCount() : "")
                     + " §7за §e"
                     + cj9apFI((int)Math.min(2147483647L, var2))
                     + "$ §8(+"
                     + this.sellMarkupPercent()
                     + "%)"
               );
               this.sellPhase = xKDWRHwaC4oJUOQI1.WAIT_CHAT;
               this.sellTicks = 0;
               break;
            case COMMAND:
               if (this.sellTicks > 70) {
                  vgyNmWZgGeCBq.autobuymessage(
                     ZTQCLHvB4.Ad8xYtvuzagk(
                        "jujsV7pqnJgEBakClnvG+tJPlh4asTCiUQQbsWQdlMxgJ5KD/VslpXnV4Z6w10yBc695MZ975oS4m6dYIxznIxoULdRb+KwqBQ9RiVFIMFsfzwPiTf5SAg=="
                     )
                  );
                  this.JBMWNmId(true);
               }
               break;
            default:
               this.cOAFE3();
         }
      } else {
         this.JBMWNmId(false);
      }
   }

   public long TcmxfUrFAFK(ItemStack var1) {
      if (var1 != null && !var1.isEmpty()) {
         AuctionItem var2 = this.gzwLvOpON(var1);
         if (var2 != null && var2.getParsedPrice() > 0) {
            long var3 = var2.getParsedPrice();
            int var5 = Math.max(1, var1.getCount());
            int var6 = this.sellMarkupPercent();
            return Math.max(1L, Math.round(var3 * var5 * (100.0 + var6) / 100.0));
         } else {
            return -1L;
         }
      } else {
         return -1L;
      }
   }

   public void ItRw3nzoKg() {
      this.autoParse.setValue(false);
      this.parseWaitingResult = false;
      this.parseQueue.clear();
      this.parseIndex = 0;
      this.parseRetries = 0;
   }

   public boolean p2ZYwXyfIIVj(GenericContainerScreen var1, AuctionItem var2) {
      String var3 = plainTitle(var1.getTitle().getString());
      if (FAUyBK(var3) || ((GenericContainerScreenHandler)var1.getScreenHandler()).slots.size() < 45) {
         return false;
      } else if (!var3.contains("аукцион")
         && !var3.contains("категория: настоящие вещи")) {
         String var4 = E3LdgAXO(var2).toLowerCase(Locale.ROOT);
         return !var4.isEmpty() && var3.contains(var4);
      } else {
         return true;
      }
   }

   public static long bLKYslfYp9T() {
      if (mc.world == null) {
         return -1L;
      }

      try {
         for (Team var1 : mc.world.getScoreboard().getTeams()) {
            String var2 = var1.getPrefix().getString().toLowerCase(Locale.ROOT);
            if (var2.contains("монет")) {
               int var3 = var2.lastIndexOf(32);
               String var4 = (var3 >= 0 ? var2.substring(var3 + 1) : var2).replaceAll("[^0-9]", "");
               if (!var4.isEmpty()) {
                  return Long.parseLong(var4);
               }
            }
         }
      } catch (Exception var5) {
      }

      return -1L;
   }

   public void pIIEZvWn(String var1) {
      String var2 = var1.replaceAll("§.", "").toLowerCase(Locale.ROOT);
      if (!var2.contains("ah sell auto confirm") && !var2.contains("введите /ah sell auto confirm")) {
         if (!var2.contains("не можете выставить")
            && !var2.contains("лимит лотов")
            && !var2.contains("максимальное количество")
            && !var2.contains("уже выставлено")) {
            if (this.sellPhase != xKDWRHwaC4oJUOQI1.WAIT_CHAT
               || !var2.contains("выставили")
                  && !var2.contains("выставлен на аукцион")) {
               if (var2.contains("купили ваш")
                  || var2.contains("ваш предмет купили")
                  || var2.contains("истёк срок")
                  || var2.contains("снят с аукциона")) {
                  if (this.ownLotsFilled > 0) {
                     this.ownLotsFilled--;
                  } else {
                     this.ownLotsFilled = -1;
                  }
               }
            } else {
               if (this.ownLotsFilled >= 0) {
                  this.ownLotsFilled = Math.min(5, this.ownLotsFilled + 1);
               }

               vgyNmWZgGeCBq.autobuymessage(
                  "§a[AutoSell] Лот выставлен"
                     + (this.pendingSellPrice > 0L ? " за §e" + cj9apFI((int)Math.min(2147483647L, this.pendingSellPrice)) + "$" : "")
               );
               this.JBMWNmId(true);
            }
         } else {
            this.ownLotsFilled = 5;
            if (this.sellPhase != xKDWRHwaC4oJUOQI1.IDLE) {
               vgyNmWZgGeCBq.autobuymessage(
                  "§c[AutoSell] Лимит лотов, продажа остановлена"
               );
               this.JBMWNmId(true);
            }
         }
      } else {
         if (this.sellPhase == xKDWRHwaC4oJUOQI1.WAIT_CHAT && mc.player != null && mc.player.networkHandler != null) {
            mc.player.networkHandler.sendChatCommand("ah sell auto confirm");
         }
      }
   }

   public boolean isBuying() {
      return this.buying;
   }

   public boolean isAutoSellEnabled() {
      return this.autoSell.isEnabled();
   }

   public static boolean FAUyBK(String var0) {
      return var0.contains("подтверждение покупки")
         || var0.contains("подозрительная цена!")
         || var0.contains("подозрительная цена: ");
   }

   public int YievpGHptgac(ScreenHandler var1) {
      int var2 = Math.min(45, var1.slots.size());
      int var3 = Math.min(54, var1.slots.size());

      for (int var4 = var2; var4 < var3; var4++) {
         if (var4 != 46 && var4 != 49) {
            ItemStack var5 = ((Slot)var1.slots.get(var4)).getStack();
            if (!var5.isEmpty()) {
               String var6 = this.aRDRHya(var5);
               if (PDA9NHotDjU(var6)) {
                  return var4;
               }
            }
         }
      }

      return -1;
   }

   public int parseDiscountPercent() {
      return this.parseDiscount.getValue().intValue();
   }

   public static boolean O3ETTasDR2(String var0) {
      return var0.contains("хранилищ")
         || var0.matches(".*х.*р.*а.*н.*и.*л.*и.*щ.*е.*");
   }

   public static Text autoSellStatusLabel(boolean var0) {
      return Text.literal("AutoSell: ")
         .append(
            Text.literal(var0 ? "ON" : "OFF").formatted(var0 ? Formatting.GREEN : Formatting.RED)
         );
   }

   public static boolean raiKSMiRm9H(String var0) {
      return var0.contains("мои товар")
         || var0.contains("ваши товар")
         || var0.contains("мои предмет")
         || var0.contains("ваши предмет")
         || var0.contains("выставлен")
         || var0.contains("мои лот")
         || var0.contains("ваши лот")
         || var0.contains("текущие продаж")
         || var0.contains("управление аукцион");
   }

   public boolean XwdGjO3x(ItemStack var1) {
      if (var1 != null && !var1.isEmpty()) {
         int var2 = funTimeUnitPrice(var1);
         if (var2 <= 0) {
            return false;
         }

         long var3 = bLKYslfYp9T();
         long var5 = (long)var2 * Math.max(var1.getCount(), 1);
         if (var3 > 0L && var5 > var3) {
            return false;
         }

         AuctionItem var7 = this.gzwLvOpON(var1);
         if (var7 != null && var2 <= var7.getBuyPrice() && var1.getCount() >= var7.getMinQty()) {
            return true;
         }

         ContainerComponent var8 = (ContainerComponent)var1.get(DataComponentTypes.CONTAINER);
         if (var8 == null) {
            return false;
         }

         for (ItemStack var10 : var8.iterateNonEmpty()) {
            AuctionItem var11 = this.gzwLvOpON(var10);
            if (var11 != null && var2 <= var11.getBuyPrice()) {
               return true;
            }
         }

         return false;
      } else {
         return false;
      }
   }

   public void tSVzLyzeQ() {
      this.sellPhase = xKDWRHwaC4oJUOQI1.CLOSE;
      this.sellTicks = 0;
      this.pendingSellPrice = 0L;
      if (mc.player != null) {
         mc.player.closeHandledScreen();
      }
   }

   public void JBMWNmId(boolean var1) {
      this.cOAFE3();
      if (var1 && this.buying) {
         this.reopenAh = true;
      }

      if (mc.player != null && mc.currentScreen instanceof GenericContainerScreen) {
         mc.player.closeHandledScreen();
      }
   }

   public List<ItemStack> getPurchaseHistory() {
      return this.purchaseHistory;
   }

   public static Text statusLabel(boolean var0) {
      return Text.literal("AutoBuy: ")
         .append(
            Text.literal(var0 ? "ON" : "OFF").formatted(var0 ? Formatting.GREEN : Formatting.RED)
         );
   }

   public int lQtGUBnWEe4() {
      if (mc.player == null) {
         return -1;
      }

      ItemStack var1 = this.purchaseHistory.isEmpty() ? ItemStack.EMPTY : this.purchaseHistory.getFirst();
      int var2 = -1;

      for (int var3 = 0; var3 < 36; var3++) {
         ItemStack var4 = mc.player.getInventory().getStack(var3);
         AuctionItem var5 = this.gzwLvOpON(var4);
         if (var5 != null && var5.getParsedPrice() > 0) {
            if (!var1.isEmpty() && var5.matchesStack(var1)) {
               return var3;
            }

            if (var2 < 0) {
               var2 = var3;
            }
         }
      }

      return var2;
   }

   public static AutoAuctionBot getInstance() {
      return instance;
   }

   @F2Bz9ynN4nZas
   public void onPacket(YTg1JxEMt7 var1) {
      if (var1.isReceive()) {
         if (this.autoParse.isEnabled() && this.parseWaitingResult && var1.getPacket() instanceof GameMessageS2CPacket var2) {
            String var10 = var2.content().getString();
            if (var10 != null
               && var10.toLowerCase(Locale.ROOT)
                  .contains("такого предмета не существует")) {
               this.IFqT48xusFRG();
            }
         }

         if (this.buying
            && !this.autoParse.isEnabled()
            && this.sellPhase == xKDWRHwaC4oJUOQI1.IDLE
            && var1.getPacket() instanceof InventoryS2CPacket var6
            && var6.contents().size() == 90
            && this.idleTicks >= 7) {
            int var12 = ThreadLocalRandom.current().nextInt(100) <= 50
               ? ThreadLocalRandom.current().nextInt(205, 232)
               : ThreadLocalRandom.current().nextInt(305, 326);
            if (mc.player != null && mc.player.networkHandler != null) {
               mc.player.networkHandler.sendChatCommand("an" + var12);
            }

            vgyNmWZgGeCBq.autobuymessage("Обнаружили замедление аукциона, переходим на " + var12 + " анархию");
            this.idleTicks = 0;
            this.reopenAh = true;
         }

         if (this.buying && var1.getPacket() instanceof GameMessageS2CPacket var7) {
            String var14 = var7.content().getString();
            if (var14 != null) {
               this.pIIEZvWn(var14);
               if (!this.pendingBuy.isEmpty() && var14.contains("Вы успешно купили")) {
                  if (this.purchaseHistory.isEmpty() || !ItemStack.areEqual(this.purchaseHistory.getFirst(), this.pendingBuy)) {
                     int var4 = funTimeUnitPrice(this.pendingBuy);
                     String var5 = this.pendingBuy.getName().getString() + (this.pendingBuy.getCount() > 1 ? " ×" + this.pendingBuy.getCount() : "");
                     vgyNmWZgGeCBq.autobuymessage("Успешно куплен предмет §c" + var5 + " §7за §c" + cj9apFI(var4));
                     this.purchaseHistory.addFirst(this.pendingBuy.copy());
                  }

                  this.pendingBuy = ItemStack.EMPTY;
               }
            }
         }

         if (var1.getPacket() instanceof OpenScreenS2CPacket var8) {
            if (!(mc.currentScreen instanceof GenericContainerScreen)) {
               this.idleTicks = 0;
            }

            this.lastContainerId = var8.getSyncId();
         }

         if (var1.getPacket() instanceof PlaySoundS2CPacket var9) {
            SoundEvent var17 = (SoundEvent)var9.getSound().value();
            if (var17 != null && "block.note_block.basedrum".equals(var17.id().getPath())) {
               if (mc.player != null) {
                  this.lastContainerId = mc.player.currentScreenHandler.syncId;
               }

               var1.setCancelled(true);
            }
         }
      }
   }

   public AuctionItem gzwLvOpON(ItemStack var1) {
      AuctionItem var2 = null;
      int var3 = 0;

      for (AuctionItem var5 : zQsh1fBS3nSRl.get().enabledItems()) {
         if (var5.matchesStack(var1)) {
            int var6 = Math.max(1, var5.matchScore(var1.getName().getString()));
            if (var6 > var3) {
               var3 = var6;
               var2 = var5;
            }
         }
      }

      return var2;
   }

   public boolean IylgExZzTAg(ItemStack var1) {
      if (var1 == null || var1.isEmpty()) {
         return false;
      } else if (!var1.isOf(Items.GRAY_DYE)
         && !var1.isOf(Items.GRAY_STAINED_GLASS_PANE)
         && !var1.isOf(Items.LIGHT_GRAY_STAINED_GLASS_PANE)
         && !var1.isOf(Items.BLACK_STAINED_GLASS_PANE)
         && !var1.isOf(Items.WHITE_STAINED_GLASS_PANE)) {
         String var2 = plainTitle(var1.getName().getString());
         return !var2.contains("не актуален")
            && !var2.contains("пусто")
            && !var2.contains("свободн");
      } else {
         return false;
      }
   }

   public void renderHistory(DrawContext var1, int var2, int var3, int var4, int var5, int var6) {
      int var7 = var4 / 18;
      int var8 = var2 - 22;
      int var9 = var3 + 3;
      int var10 = var9 + var7 * 18;
      int[][] var11 = new int[][]{
         {var8 - 2, var9, var8 + 20, var10, -3750202},
         {var8, var9 - 2, var8 + 18, var10 + 2, -3750202},
         {var8 - 1, var9 - 1, var8 + 19, var9, -3750202},
         {var8 - 1, var10, var8 + 19, var10 + 1, -3750202},
         {var8, var9 - 2, var8 + 18, var9 - 1, -1},
         {var8 - 1, var9 - 1, var8, var9, -1},
         {var8 - 2, var9, var8 - 1, var10, -1},
         {var8, var10 + 1, var8 + 18, var10 + 2, -11184811},
         {var8 + 18, var10, var8 + 19, var10 + 1, -11184811},
         {var8 + 19, var9, var8 + 20, var10, -11184811}
      };

      for (int[] var15 : var11) {
         var1.fill(var15[0], var15[1], var15[2], var15[3], var15[4]);
      }

      TextRenderer var16 = mc.textRenderer;

      for (int var17 = 0; var17 < var7; var17++) {
         int var18 = var9 + var17 * 18;
         var1.drawGuiTexture(RenderPipelines.GUI_TEXTURED, SLOT_SPRITE, var8, var18, 18, 18);
         if (var17 < this.purchaseHistory.size()) {
            ItemStack var19 = this.purchaseHistory.get(var17);
            var1.drawItem(var19, var8 + 1, var18 + 1);
            var1.drawStackOverlay(var16, var19, var8 + 1, var18 + 1);
            if (var5 >= var8 + 1 && var5 < var8 + 17 && var6 >= var18 + 1 && var6 < var18 + 17) {
               var1.fillGradient(var8 + 1, var18 + 1, var8 + 17, var18 + 17, -2130706433, -2130706433);
               var1.drawItemTooltip(var16, var19, var5, var6);
            }
         }
      }
   }

   public void feBad9a(ScreenHandler var1, int var2, SlotActionType var3) {
      if (mc.interactionManager != null && mc.player != null) {
         mc.interactionManager.clickSlot(var1.syncId, var2, 0, var3, mc.player);
         this.idleTicks = 0;
      }
   }

   public void iWNmClOJx3Ot() {
      if (!(mc.currentScreen instanceof GenericContainerScreen var1)) {
         if (this.sellTicks > 45) {
            vgyNmWZgGeCBq.autobuymessage(
               ZTQCLHvB4.Ad8xYtvuzagk(
                  "FVSYWJh6JoczkcuVTLpXvhV48Hn+AWBDFhIE449pTAwqxR6DC+jKhWoEWqBnbqkpCw8WEH3WQku9IPOnqDct87q09IHk/nwGwOvwaUwf8wpr7pPGJq7kKUP8tOhP9zy7"
               )
            );
            this.tSVzLyzeQ();
         }
      } else {
         ScreenHandler var5 = var1.getScreenHandler();
         String var3 = plainTitle(var1.getTitle().getString());
         if (raiKSMiRm9H(var3) || this.clickedOwnListings && this.sellTicks > 12 && var5.syncId != this.checkStartContainerId && this.BwvEtbKT(var5)) {
            this.ApabG4Wic(var5);
            if (this.ownLotsFilled >= 5) {
               vgyNmWZgGeCBq.autobuymessage("§c[AutoSell] Первый ряд заполнен (5/5), продажа пропущена");
               this.JBMWNmId(true);
            } else {
               vgyNmWZgGeCBq.autobuymessage("§a[AutoSell] Свободный слот (" + Math.max(0, this.ownLotsFilled) + "/5), продаём");
               this.tSVzLyzeQ();
            }
         } else if (O3ETTasDR2(var3)) {
            if (this.sellTicks % 10 == 0) {
               this.feBad9a(var5, 46, SlotActionType.QUICK_MOVE);
            }
         } else {
            if (mh2X5fI(var3) && this.sellTicks % 10 == 0) {
               int var4 = this.YievpGHptgac(var5);
               if (var4 >= 0) {
                  this.clickedOwnListings = true;
                  this.feBad9a(var5, var4, SlotActionType.PICKUP);
               }
            }

            if (this.sellTicks > 50) {
               vgyNmWZgGeCBq.autobuymessage(
                  ZTQCLHvB4.tM0MpRdQ(
                     "wY36J1XwJJC0WngQNW1GasNGdyDXgvMXIYvxmNVoinXrKBo+mu8yn2dIX1Y1E1vTKHB2VfbF+txMLS7J55wygp69Jjp/2RfVnEB4lInlxgDgYxKdBAePq7/T+mOgiGcVgMhDyIUIrFLj"
                  )
               );
               this.tSVzLyzeQ();
            }
         }
      }
   }

   public boolean isParsing() {
      return this.autoParse.isEnabled();
   }

   public static boolean isAuctionGuiTitle(String var0) {
      String var1 = plainTitle(var0);
      return var1.contains("аукцион")
         || var1.contains("категория: настоящие вещи");
   }

   public xg5OaFXsJGqpwtPBQz A8puaG(ScreenHandler var1, AuctionItem var2) {
      long var3 = Long.MAX_VALUE;
      long var5 = Long.MAX_VALUE;
      int var7 = 1;
      boolean var8 = false;
      int var9 = Math.min(45, var1.slots.size());

      for (int var10 = 0; var10 < var9; var10++) {
         ItemStack var11 = ((Slot)var1.slots.get(var10)).getStack();
         if (!var11.isEmpty() && var2.matchesStack(var11)) {
            int var12 = funTimeUnitPrice(var11);
            if (var12 > 0) {
               int var13 = Math.max(1, var11.getCount());
               long var14 = (long)var12 * var13;
               if (var12 < var3 || var12 == var3 && var14 < var5) {
                  var3 = var12;
                  var5 = var14;
                  var7 = var13;
                  var8 = true;
               }
            }
         }
      }

      return var8 ? new xg5OaFXsJGqpwtPBQz(var3, var5, var7) : null;
   }

   public void EvdAAA5dL2() {
      if (mc.player != null && mc.player.networkHandler != null) {
         if (this.parseQueue.isEmpty()) {
            this.fT7FqMqUHVj();
         } else if (this.parseIndex >= this.parseQueue.size()) {
            this.qXotFMXD7();
         } else {
            AuctionItem var1 = this.parseQueue.get(this.parseIndex);
            if (!this.parseWaitingResult) {
               if (this.parseSearchTimer.hasTimeElapsed(1000L)) {
                  String var7 = E3LdgAXO(var1);
                  if (var7.isEmpty()) {
                     this.parseIndex++;
                     this.parseRetries = 0;
                     this.parseSearchTimer.reset();
                  } else {
                     mc.player.networkHandler.sendChatCommand("ah search " + var7);
                     this.parseWaitingResult = true;
                     this.parseResultTimer.reset();
                  }
               }
            } else if (this.parseResultTimer.hasTimeElapsed(600L)) {
               if (mc.currentScreen instanceof GenericContainerScreen var2 && this.p2ZYwXyfIIVj(var2, var1)) {
                  xg5OaFXsJGqpwtPBQz var8 = this.A8puaG(var2.getScreenHandler(), var1);
                  if (var8 != null) {
                     int var4 = this.parseDiscountPercent();
                     int var5 = (int)Math.max(1L, var8.unitPrice);
                     int var6 = (int)Math.max(1L, Math.round(var8.unitPrice * (100.0 - var4) / 100.0));
                     zQsh1fBS3nSRl.get().setParseResult(var1, var5, var6);
                     vgyNmWZgGeCBq.autobuymessage(
                        "§d[AutoParse] §f"
                           + var1.getName()
                           + ": мин. за 1 шт. §e"
                           + cj9apFI((int)var8.unitPrice)
                           + "$ §7(лот "
                           + cj9apFI((int)var8.lotPrice)
                           + "$ x"
                           + var8.count
                           + ") §f(-"
                           + var4
                           + "%) -> ставим §a"
                           + cj9apFI(var6)
                           + "$"
                     );
                     this.parseIndex++;
                     this.parseRetries = 0;
                  } else {
                     this.DIJxQtsR(var1, "не найден на странице");
                  }

                  this.parseWaitingResult = false;
                  this.parseSearchTimer.reset();
                  this.OW9g7LrM();
               } else {
                  if (this.parseResultTimer.hasTimeElapsed(2500L)) {
                     this.DIJxQtsR(var1, "не открылся результат поиска");
                     this.OW9g7LrM();
                  }
               }
            }
         }
      }
   }

   public void Bwvsio0() {
      pjJoSwekBRSlk var1 = new pjJoSwekBRSlk(mc.currentScreen);
      var1.openPage(VQqTBtrwqhLuwJ7nGK.AUTOBUY);
      mc.setScreen(var1);
   }

   public static int f989qYPGXuG(String var0) {
      if (var0 != null && !var0.isEmpty()) {
         int var1 = var0.indexOf("$ Ценa: ");
         if (var1 >= 0) {
            return var1 + "$ Ценa: ".length();
         }

         int var2 = var0.indexOf("$ Цена: ");
         return var2 >= 0 ? var2 + "$ Цена: ".length() : -1;
      } else {
         return -1;
      }
   }

   public void zbmabmO3pmr(ScreenHandler var1) {
      this.sellPhase = xKDWRHwaC4oJUOQI1.CHECK;
      this.sellTicks = 0;
      this.clickedOwnListings = false;
      this.checkStartContainerId = var1.syncId;
      int var2 = this.YievpGHptgac(var1);
      if (var2 >= 0) {
         this.clickedOwnListings = true;
         this.feBad9a(var1, var2, SlotActionType.PICKUP);
      }
   }

   public static boolean isHistoryTitle(String var0) {
      return plainTitle(var0).contains("аукцион");
   }

   public static Text parseStatusLabel(boolean var0) {
      return Text.literal("AutoParse: ")
         .append(
            Text.literal(var0 ? "ON" : "OFF").formatted(var0 ? Formatting.GREEN : Formatting.RED)
         );
   }

   public void toggleParse() {
      if (this.autoParse.isEnabled()) {
         this.ItRw3nzoKg();
         vgyNmWZgGeCBq.autobuymessage("§c[AutoParse] Остановлен");
      } else {
         if (!this.isEnabled()) {
            this.setEnabled(true);
         }

         this.fT7FqMqUHVj();
      }
   }

   public boolean xttHJTE() {
      return this.lQtGUBnWEe4() >= 0;
   }

   public void DIJxQtsR(AuctionItem var1, String var2) {
      this.parseWaitingResult = false;
      this.parseSearchTimer.reset();
      if (this.parseRetries >= 3) {
         vgyNmWZgGeCBq.autobuymessage("§c[AutoParse] §f" + var1.getName() + " пропущен: " + var2 + " после 3 повторных поисков.");
         this.parseIndex++;
         this.parseRetries = 0;
      } else {
         this.parseRetries++;
         vgyNmWZgGeCBq.autobuymessage("§e[AutoParse] §f" + var1.getName() + ": " + var2 + ", повторный поиск " + this.parseRetries + "/3.");
      }
   }

   public StringSetting parseDiscountSetting() {
      return this.parseDiscount;
   }

   public void setBuying(boolean var1) {
      this.buying = var1;
   }

   public void dumpHistory() {
      if (this.purchaseHistory.isEmpty()) {
         vgyNmWZgGeCBq.autobuymessage("История покупок пуста");
      } else {
         vgyNmWZgGeCBq.autobuymessage("Куплено лотов: " + this.purchaseHistory.size());
         int var1 = Math.min(this.purchaseHistory.size(), 12);

         for (int var2 = 0; var2 < var1; var2++) {
            ItemStack var3 = this.purchaseHistory.get(var2);
            String var4 = var3.getCount() > 1 ? " x" + var3.getCount() : "";
            vgyNmWZgGeCBq.autobuymessage(var3.getName().getString() + var4);
         }
      }
   }
}
