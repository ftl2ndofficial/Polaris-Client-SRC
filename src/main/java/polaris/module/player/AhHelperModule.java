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


import java.awt.Color;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.minecraft.client.resource.language.I18n;
import net.minecraft.screen.GenericContainerScreenHandler;
import net.minecraft.screen.slot.Slot;
import net.minecraft.item.ItemStack;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.util.StringHelper;
import net.minecraft.client.gui.screen.ingame.GenericContainerScreen;
import net.minecraft.network.packet.s2c.play.GameMessageS2CPacket;
import net.minecraft.component.type.LoreComponent;
import net.minecraft.component.DataComponentTypes;
import org.lwjgl.glfw.GLFW;

@nGBvL
@esYAbDw
@SRt3sbY
@VaQXV
@Ml5nP
public final class AhHelperModule extends Module {
   public final BindSetting sellBind;
   public static final Pattern CYRILLIC = Pattern.compile("[А-Яа-яЁё]+");
   private final ListSetting cheapColor = this.register(
      new ListSetting(
         "Cheap Color",
         "Cheapest lot highlight.",
         new Color(64, 255, 64, 140)
      )
   );
   public gtyNlvkzJtCl state;
   public final KeybindSetting serverMode;
   private final ListSetting goodColor = this.register(
      new ListSetting("Good Color", "Second-best / good lot highlight.", new Color(255, 255, 64, 140))
   );
   public int priceIndex;
   public boolean lastSellPressed;
   public final KeybindSetting priceFind;
   public String searchQuery;
   public long sellPrice;
   public long lastActionMs;
   public long phaseStartMs;
   public final ModeSetting autoConfirm;
   public final StringSetting discount;
   public ItemStack heldCopy;

   public AhHelperModule() {
      super(
         "AH Helper",
         "Highlights cheap auction lots and helps sell.",
         Category.PLAYER
      );
      this.serverMode = this.register(
         new KeybindSetting(
            "Server",
            "Auction server mode.",
            "Auto",
            "Auto",
            "HolyWorld",
            "FunTime"
         )
      );
      this.autoConfirm = this.register(
         new ModeSetting("Auto Confirm", "Auto /ah sell auto confirm (FunTime).", true)
      );
      this.priceFind = this.register(
         new KeybindSetting(
            "Price Find",
            "How to resolve sell price.",
            "Auto Sell",
            "Auto Sell",
            "Search"
         )
      );
      this.discount = this.register(
         new StringSetting(
            "Discount",
            "Sell price multiplier from found lot.",
            0.95,
            0.1,
            1.0,
            0.01
         )
      );
      this.sellBind = this.register(
         new BindSetting(
            "Sell Bind",
            "Find price and list held item.",
            BGQxgKlDWAZ9mTia.NONE
         )
      );
      this.state = gtyNlvkzJtCl.IDLE;
      this.heldCopy = ItemStack.EMPTY;
      this.searchQuery = "";
      this.sellPrice = -1L;
      this.priceIndex = 1;
      this.autoConfirm.visibleWhen(this::CaeUEtLTb);
      this.priceFind.visibleWhen(this::CaeUEtLTb);
      this.sellBind.visibleWhen(() -> true);
   }

   public static String SyEyY7TqJbXX(String var0) {
      if (var0 != null && !var0.isEmpty()) {
         Matcher var1 = CYRILLIC.matcher(var0);

         StringBuilder var2;
         for (var2 = new StringBuilder(); var1.find(); var2.append(var1.group())) {
            if (var2.length() > 0) {
               var2.append(' ');
            }
         }

         return fxKPofHXqkts(var2.toString());
      } else {
         return "";
      }
   }

   public String JtBNxO3t(ItemStack var1) {
      if (var1 != null && !var1.isEmpty()) {
         String var2 = StringHelper.stripTextFormat(var1.getName().getString());
         String var3 = SyEyY7TqJbXX(var2);
         if (!var3.isEmpty()) {
            return var3;
         }

         String var4 = var1.getItem().getTranslationKey();
         String var5 = I18n.translate(var4, new Object[0]);
         return fxKPofHXqkts(var5);
      } else {
         return "";
      }
   }

   public boolean Os7iycmWWipK() {
      if (this.serverMode.is("HolyWorld")) {
         return true;
      } else {
         return this.serverMode.is("FunTime") ? false : buxJI5KPIcLGo.isHolyWorld();
      }
   }

   public void aEOYOL(DrawContext var1, Slot var2, int var3) {
      int var4 = var2.x;
      int var5 = var2.y;
      var1.fill(var4, var5, var4 + 16, var5 + 16, var3);
   }

   public static boolean gFhPjOMMGdk(String var0, String var1) {
      return var0.contains("1A0")
         || var1.contains("аукцион")
         || var1.contains("auction")
         || var1.contains("поиск")
         || var1.contains("ah");
   }

   public static boolean WfQwAKpes(ItemStack var0) {
      LoreComponent var1 = (LoreComponent)var0.get(DataComponentTypes.LORE);
      if (var1 == null) {
         return false;
      }

      String var2 = var1.lines().stream().map(var0x -> var0x.getString()).reduce("", String::concat);
      return var2.contains("только полностью.");
   }

   public void Y1IgFs() {
      this.state = gtyNlvkzJtCl.IDLE;
      this.heldCopy = ItemStack.EMPTY;
      this.searchQuery = "";
      this.sellPrice = -1L;
      this.priceIndex = 1;
      this.phaseStartMs = 0L;
      this.lastActionMs = 0L;
      this.lastSellPressed = false;
   }

   @F2Bz9ynN4nZas
   public void N2dr4lWqkg(YTg1JxEMt7 var1) {
      if (var1.isReceive() && var1.getPacket() instanceof GameMessageS2CPacket var2) {
         if (this.autoConfirm.getValue() || this.state == gtyNlvkzJtCl.WAIT_CONFIRM) {
            if (this.CaeUEtLTb()) {
               String var4 = var2.content().getString();
               if (var4 != null && var4.startsWith("▶ Введите /ah sell auto confirm,")) {
                  if (mc.getNetworkHandler() != null) {
                     mc.getNetworkHandler().sendChatCommand("ah sell auto confirm");
                  }

                  this.state = gtyNlvkzJtCl.IDLE;
               }
            }
         }
      }
   }

   public boolean CaeUEtLTb() {
      if (this.serverMode.is("FunTime")) {
         return true;
      } else {
         return this.serverMode.is("HolyWorld")
            ? false
            : buxJI5KPIcLGo.isFunTime() || "CopyTime".equals(buxJI5KPIcLGo.getServer());
      }
   }

   @Override
   public void onEnable() {
      this.Y1IgFs();
   }

   public boolean gFkMnEsoS7C(BGQxgKlDWAZ9mTia var1) {
      if (var1 != null && var1.isBound() && mc.getWindow() != null) {
         long var2 = mc.getWindow().getHandle();

         return switch (var1.getType()) {
            case KEYBOARD -> GLFW.glfwGetKey(var2, var1.getCode()) == 1;
            case MOUSE -> GLFW.glfwGetMouseButton(var2, var1.getCode()) == 1;
            case NONE -> false;
         };
      } else {
         return false;
      }
   }

   public void rCwnBT() {
      if (this.sellPrice > 0L && mc.getNetworkHandler() != null) {
         if (mc.currentScreen == null || System.currentTimeMillis() - this.phaseStartMs >= 1500L) {
            if (System.currentTimeMillis() - this.lastActionMs >= 250L) {
               this.lastActionMs = System.currentTimeMillis();
               mc.getNetworkHandler().sendChatCommand("ah sell " + this.sellPrice);
               this.Y1IgFs();
            }
         }
      } else {
         this.Y1IgFs();
      }
   }

   public Integer DytzSIhPiuK() {
      if (mc.currentScreen != null && mc.player != null && mc.player.currentScreenHandler != null) {
         ArrayList var1 = new ArrayList();
         int var2 = Math.min(45, mc.player.currentScreenHandler.slots.size());

         for (int var3 = 0; var3 < var2; var3++) {
            Slot var4 = mc.player.currentScreenHandler.getSlot(var3);
            ItemStack var5 = var4.getStack();
            if (!var5.isEmpty()) {
               int var6 = memoKSvDKwdpJY.getPrice(var5);
               if (var6 > 0 && !WfQwAKpes(var5)) {
                  var1.add(var6 / Math.max(1, var5.getCount()));
               }
            }
         }

         if (var1.isEmpty()) {
            return null;
         }

         var1.sort(Comparator.naturalOrder());
         int var7 = Math.min(Math.max(0, this.priceIndex - 1), var1.size() - 1);
         return (Integer)var1.get(var7) * Math.max(1, this.heldCopy.getCount());
      } else {
         return null;
      }
   }

   public void p2tIBsS7HIHa() {
      if (mc.player != null && mc.getNetworkHandler() != null) {
         ItemStack var1 = mc.player.getMainHandStack();
         if (var1.isEmpty()) {
            Bh6VZ2uTGrXY.brandmessage("Возьми предмет в руку");
         } else {
            this.heldCopy = var1.copy();
            this.searchQuery = "";
            this.sellPrice = -1L;
            this.priceIndex = this.Os7iycmWWipK() ? 2 : 1;
            this.phaseStartMs = System.currentTimeMillis();
            this.lastActionMs = 0L;
            if (this.CaeUEtLTb()) {
               if (this.priceFind.is("Auto Sell")) {
                  mc.getNetworkHandler().sendChatCommand("ah sell auto");
                  this.state = gtyNlvkzJtCl.WAIT_CONFIRM;
               } else {
                  mc.getNetworkHandler().sendChatCommand("ah search");
                  this.state = gtyNlvkzJtCl.WAIT_SEARCH;
               }
            } else if (this.Os7iycmWWipK()) {
               this.searchQuery = this.JtBNxO3t(this.heldCopy);
               if (this.searchQuery.isEmpty()) {
                  Bh6VZ2uTGrXY.brandmessage(
                     "Не удалось получить имя предмета для поиска"
                  );
                  this.Y1IgFs();
                  return;
               }

               mc.getNetworkHandler().sendChatCommand("ah search " + this.searchQuery);
               this.state = gtyNlvkzJtCl.WAIT_SEARCH;
            } else {
               this.searchQuery = this.JtBNxO3t(this.heldCopy);
               if (this.searchQuery.isEmpty()) {
                  Bh6VZ2uTGrXY.brandmessage(
                     "Не удалось получить имя предмета"
                  );
                  this.Y1IgFs();
                  return;
               }

               mc.getNetworkHandler().sendChatCommand("ah search " + this.searchQuery);
               this.state = gtyNlvkzJtCl.WAIT_SEARCH;
            }
         }
      }
   }

   @F2Bz9ynN4nZas
   public void tgukrvElSI(FKPigiXjLUwOf0 var1) {
      if (mc.player != null && mc.getNetworkHandler() != null) {
         boolean var2 = this.gFkMnEsoS7C(this.sellBind.getValue());
         if (var2 && !this.lastSellPressed && this.state == gtyNlvkzJtCl.IDLE) {
            this.p2tIBsS7HIHa();
         }

         this.lastSellPressed = var2;
         switch (this.state) {
            case WAIT_CONFIRM:
               this.ieBIpBvF();
               break;
            case IDLE:
               this.rCwnBT();
         }
      }
   }

   @F2Bz9ynN4nZas
   public void TJchZEX(AAaBk6iFwK6UeF var1) {
      if (var1.isSlotsBackground() && var1.getGraphics() != null) {
         if (mc.currentScreen instanceof GenericContainerScreen var2 && mc.player != null) {
            String var10 = var2.getTitle().getString();
            String var4 = var10.toLowerCase(Locale.ROOT);
            if (gFhPjOMMGdk(var10, var4)) {
               ArrayList var5 = new ArrayList();
               int var6 = Math.min(45, ((GenericContainerScreenHandler)var2.getScreenHandler()).slots.size());

               for (int var7 = 0; var7 < var6; var7++) {
                  Slot var8 = ((GenericContainerScreenHandler)var2.getScreenHandler()).getSlot(var7);
                  if (var8.hasStack()) {
                     int var9 = memoKSvDKwdpJY.getPrice(var8.getStack());
                     if (var9 > 0 && !WfQwAKpes(var8.getStack())) {
                        var5.add(new uvZTkqKaiFHki(var8, var9, var9 / Math.max(1, var8.getStack().getCount())));
                     }
                  }
               }

               if (!var5.isEmpty()) {
                  var5.sort(Comparator.comparingInt(uvZTkqKaiFHki::unitPrice));
                  uvZTkqKaiFHki var11 = (uvZTkqKaiFHki)var5.get(0);
                  uvZTkqKaiFHki var12 = var5.size() > 1 ? (uvZTkqKaiFHki)var5.get(1) : null;
                  DrawContext var13 = var1.getGraphics();
                  this.aEOYOL(var13, var11.slot, this.cheapColor.getValue().getRGB());
                  if (var12 != null && var12.slot != var11.slot) {
                     this.aEOYOL(var13, var12.slot, this.goodColor.getValue().getRGB());
                  }
               }
            }
         }
      }
   }

   public void ieBIpBvF() {
      if (System.currentTimeMillis() - this.lastActionMs >= 250L) {
         this.lastActionMs = System.currentTimeMillis();
         Integer var1 = this.DytzSIhPiuK();
         if (var1 == null) {
            if (System.currentTimeMillis() - this.phaseStartMs > 5000L) {
               Bh6VZ2uTGrXY.brandmessage(
                  "Не удалось найти цену на аукционе"
               );
               this.Y1IgFs();
            }
         } else {
            this.sellPrice = Math.max(1L, Math.round(var1.intValue() * this.discount.getFloat()));
            if (mc.player != null && mc.currentScreen != null) {
               mc.player.closeHandledScreen();
            }

            Bh6VZ2uTGrXY.brandmessage("Найдена цена: " + this.sellPrice);
            this.state = gtyNlvkzJtCl.WAIT_SELL;
            this.phaseStartMs = System.currentTimeMillis();
            this.lastActionMs = 0L;
         }
      }
   }

   @Override
   public void onDisable() {
      this.Y1IgFs();
   }

   public static String fxKPofHXqkts(String var0) {
      return var0 == null ? "" : var0.trim().replaceAll("\\s+", " ");
   }
}
