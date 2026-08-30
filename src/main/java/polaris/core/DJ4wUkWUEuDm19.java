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


import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.text.Text;
import net.minecraft.client.MinecraftClient;

@dtp3NYrM8Z
@VaQXV
@Ml5nP
@SRt3sbY
public final class DJ4wUkWUEuDm19 extends KegLeDw92puhRVbx {
   public static final int ADD_BTN_WIDTH = 120;
   public final cINzLXCtacOm7wig grid;
   public String activeName;
   public final rVPhvpaDibGQ dicesButton;
   public static final int CONTROLS_GAP = 8;
   public static final int DROPDOWN_PADDING_RIGHT = 8;
   public static final int ROW_STEP = 73;
   public final JDvVVpsZePIrGRJEJ service;
   public static final int DROPDOWN_X = 795;
   public boolean oldestFirst;
   public static final int DROPDOWN_WIDTH = 85;
   public static final int ADD_BTN_X = 888;
   public final List<KpraPbO2NcUoxBQ> cards = new ArrayList<>();
   private static final String[] NICK_PREFIXES = new String[]{
      "Shadow",
      "Frost",
      "Void",
      "Pixel",
      "Aqua",
      "Night",
      "Storm",
      "Ember",
      "Ghost",
      "Nova",
      "Cyber",
      "Lunar",
      "Rapid",
      "Toxic",
      "Magma",
      "Blaze",
      "Astro",
      "Neon",
      "Grim",
      "Hyper",
      "Iron",
      "Zero",
      "Drako",
      "Mystic",
      "Silent",
      "Wicked",
      "Prime",
      "Retro",
      "Sour",
      "Vex"
   };
   public static final int DROPDOWN_HEIGHT = 36;
   public static final int ADD_BTN_HEIGHT = 36;
   public static final int DROPDOWN_PADDING_LEFT = 16;
   public final BP2gxPFFhOxVq addButton;
   private static final String[] NICK_SUFFIXES = new String[]{
      "Byte",
      "Craft",
      "Rush",
      "Fox",
      "Blade",
      "Wing",
      "Strike",
      "Core",
      "Drift",
      "Zap",
      "Wolf",
      "Hawk",
      "Reign",
      "Spark",
      "Flux",
      "Dash",
      "Rage",
      "Snipe",
      "King",
      "Lord",
      "Punch",
      "Shot",
      "Fang",
      "Peak",
      "Vibe",
      "Loop",
      "Crypt",
      "Gaze",
      "Husk",
      "Riot"
   };
   public String pendingNickname;
   public final FirVMhbWJTnoJh7 createModal;
   public KpraPbO2NcUoxBQ selectedCard;
   public List<String> signature;
   public final QxQthfsCdicsicMd nicknameInput;

   public DJ4wUkWUEuDm19() {
      this.grid = new cINzLXCtacOm7wig(188, 320, 73, 624);
      this.service = new JDvVVpsZePIrGRJEJ();
      this.signature = List.of();
      this.activeName = "";
      this.pendingNickname = "";
      this.nicknameInput = new QxQthfsCdicsicMd(() -> this.pendingNickname, var1 -> this.pendingNickname = var1)
         .placeholder("Type Nickname")
         .filter(var0 -> var0.length() <= 16 && var0.matches("^[a-zA-Z0-9_]*$"));
      this.addButton = new BP2gxPFFhOxVq("+ Add Account", this::KpB7urBgdTrV);
      this.dicesButton = new rVPhvpaDibGQ("icons/menu/new/wand_sparkle.png", 16.0F, () -> this.pendingNickname = this.A6hfkJxY5());
      this.createModal = new FirVMhbWJTnoJh7(
         "icons/menu/new/plus.png",
         "Create Account",
         new String[]{"Enter a new account nickname", "below."},
         this.nicknameInput,
         this::TUP07Qc,
         new jh5dMzCGPLFOlq7b() {
            @Override
            public void render(FirVMhbWJTnoJh7 var1, float var2) {
               DJ4wUkWUEuDm19.this.dicesButton.render(DJ4wUkWUEuDm19.this.mouseX, DJ4wUkWUEuDm19.this.mouseY);
            }

            @Override
            public boolean click(FirVMhbWJTnoJh7 var1, int var2, int var3) {
               return DJ4wUkWUEuDm19.this.dicesButton.handleClick(var2, var3);
            }
         }
      );
      this.oldestFirst = fxR1msAm9BAe7.getBoolean("accountsOldestFirst", false);
   }

   @Override
   public boolean handleKey(int var1) {
      return this.createModal.handleKey(var1);
   }

   public void ylsMQRR() {
      this.pendingNickname = "";
      this.createModal.close();
   }

   @Override
   public void render(float var1, float var2) {
      if (!(this.progress <= 0.001F)) {
         this.pageHeader(
            "Accounts", "Switch between your saved Minecraft accounts."
         );
         this.rect(795.0F, 104.0F, 85.0F, 36.0F, ThemeColors.OUTLINES_MEDIUM, 999.0F, this.progress);
         this.text(
            811.0F,
            this.centeredTextY(122.0F, 14.0F),
            14.0F,
            RYKMgff4LlJgokK.ui(this.oldestFirst ? "Oldest" : "Recent"),
            ThemeColors.TEXT_TITLE,
            this.progress,
            FontFamily.SF_PRO_MEDIUM
         );
         this.texture(860.0F, 116.0F, 12.0F, "icons/menu/new/slider.png", ThemeColors.ICON, this.progress);
         this.addButton.render(var1, var2);
         GuiRenderUtil.pushScissor(null, this.sx(0.0F), this.sy(188.0F), this.px(this.width()), this.px(this.height() - 188.0F));
         if (this.cards.isEmpty()) {
            this.emptyState(
               "No accounts yet", "Add a nickname to start switching accounts."
            );
         } else {
            for (KpraPbO2NcUoxBQ var4 : this.cards) {
               var4.render(var1, var2);
            }
         }

         GuiRenderUtil.popScissor(null);
         this.createModal.render(var1, var2);
      }
   }

   public void KpB7urBgdTrV() {
      this.pendingNickname = "";
      this.createModal.open();
   }

   @Override
   public void onLayout() {
      if (this.state.displayPage() != VQqTBtrwqhLuwJ7nGK.ACCOUNTS && this.createModal.isOpen()) {
         this.ylsMQRR();
      }

      this.activeName = g8cGCe8jjP();
      this.GGfYmGSw8IZl();
      this.grid.update(this.cards.size());
      List var1 = this.P9RxLd();

      for (int var2 = 0; var2 < var1.size(); var2++) {
         KpraPbO2NcUoxBQ var3 = (KpraPbO2NcUoxBQ)var1.get(var2);
         boolean var4 = var3 == this.selectedCard;
         var3.setSelected(var4);
         var3.setShowGamepad(!var4 || !var3.name().equals(this.activeName));
         var3.setActivity(
            var3.name().equals(this.activeName) ? "Playing now" : "Never played"
         );
         var3.place(this, this.grid.x(var2), this.grid.y(var2), this.mouseX, this.mouseY, this.progress);
      }

      this.addButton.place(this, 888.0F, 104.0F, 120.0F, 36.0F, this.mouseX, this.mouseY).alpha(this.progress);
      this.dicesButton
         .place(
            this,
            this.createModal.contentX() + this.createModal.contentWidth() - 26,
            this.createModal.inputY() + (this.createModal.inputHeight() - 24) / 2.0F,
            24.0F,
            this.mouseX,
            this.mouseY
         )
         .alpha(this.progress);
      this.createModal.place(this, this.mouseX, this.mouseY, this.progress);
   }

   public String A6hfkJxY5() {
      ThreadLocalRandom var1 = ThreadLocalRandom.current();

      for (int var2 = 0; var2 < 20; var2++) {
         String var3 = NICK_PREFIXES[var1.nextInt(NICK_PREFIXES.length)];
         String var4 = NICK_SUFFIXES[var1.nextInt(NICK_SUFFIXES.length)];

         String var5 = switch (var1.nextInt(6)) {
            case 0 -> var3 + var4 + var1.nextInt(10, 100);
            case 1 -> var3 + "_" + var4;
            case 2 -> var3.toLowerCase(Locale.ROOT) + var4 + var1.nextInt(100, 1000);
            case 3 -> var3.toLowerCase(Locale.ROOT) + "_" + var4.toLowerCase(Locale.ROOT);
            case 4 -> var3 + var4;
            default -> var4 + var3 + var1.nextInt(10, 100);
         };
         if (var5.length() <= 16 && this.service.list().stream().noneMatch(var1x -> var1x.getName().equals(var5))) {
            return var5;
         }
      }

      return NICK_PREFIXES[var1.nextInt(NICK_PREFIXES.length)] + var1.nextInt(1000, 10000);
   }

   public List<fUENcloUyBCZ> jBSIPA() {
      ArrayList var1;
      if (this.oldestFirst) {
         var1 = new ArrayList<>(this.service.list(uamBAzcFojAu.CREATED_AT));
         Collections.reverse(var1);
      } else {
         var1 = new ArrayList<>(this.service.list(uamBAzcFojAu.LAST_USED));
      }

      return var1;
   }

   public List<KpraPbO2NcUoxBQ> P9RxLd() {
      ArrayList var1 = new ArrayList<>(this.cards);
      var1.sort(Comparator.comparing(KpraPbO2NcUoxBQ::pinned).reversed().thenComparing(var1x -> var1x != this.selectedCard));
      return var1;
   }

   @Override
   public void handleScroll(int var1, int var2, double var3) {
      if (!this.createModal.isOpen()) {
         if (this.contains(var1, var2) && var2 >= this.sy(188.0F)) {
            this.grid.scroll(var3, this.cards.size());
         }
      }
   }

   public static void cSwFLIuU8() {
      MinecraftClient var0 = MinecraftClient.getInstance();
      if (var0.getNetworkHandler() != null) {
         var0.getNetworkHandler().getConnection().disconnect(Text.literal("Switching account"));
      }
   }

   @Override
   public boolean handleCharacter(int var1) {
      return this.createModal.handleCharacter(var1);
   }

   public void TUP07Qc() {
      String var1 = this.pendingNickname.trim();
      if (var1.length() >= 3 && var1.length() <= 16 && var1.matches("^[a-zA-Z0-9_]+$")) {
         this.service.add(var1);
         this.ylsMQRR();
      }
   }

   @Override
   public boolean handleClick(int var1, int var2) {
      if (!this.contentContains(var1, var2)) {
         return false;
      }

      if (this.createModal.isOpen()) {
         return this.createModal.handleClick(var1, var2);
      }

      if (this.hit(var1, var2, 795.0F, 104.0F, 85.0F, 36.0F)) {
         this.oldestFirst = !this.oldestFirst;
         fxR1msAm9BAe7.save(var1x -> var1x.addProperty("accountsOldestFirst", this.oldestFirst));
         return true;
      }

      if (this.addButton.handleClick(var1, var2)) {
         return true;
      }

      if (var2 < this.sy(188.0F)) {
         return true;
      }

      for (KpraPbO2NcUoxBQ var4 : this.cards) {
         if (var4.isPinAt(var1, var2)) {
            this.service.pin(var4.name(), !var4.pinned());
            return true;
         }

         if (var4.isDeleteAt(var1, var2) && this.cards.size() > 1) {
            this.service.delete(var4.name());
            return true;
         }

         if (var4.isGamepadAt(var1, var2)) {
            this.service.select(var4.name());
            iXzWqcL03a.switchTo(var4.name());
            cSwFLIuU8();
            return true;
         }

         if (var4.handleClick(var1, var2)) {
            this.service.select(var4.name());
            iXzWqcL03a.switchTo(var4.name());
            return true;
         }
      }

      return true;
   }

   public static String g8cGCe8jjP() {
      MinecraftClient var0 = MinecraftClient.getInstance();
      return var0.player != null ? var0.player.getName().getString() : var0.getSession().getUsername();
   }

   public void GGfYmGSw8IZl() {
      List var1 = this.jBSIPA();
      ArrayList var2 = new ArrayList(var1.size() + 2);

      for (Object var4Obj : (List<?>)var1) { fUENcloUyBCZ var4 = (fUENcloUyBCZ) var4Obj;
         var2.add(var4.getName() + "\u0000" + var4.isPinned() + "\u0000" + var4.getLastUsed());
      }

      var2.add("sel:" + (this.service.getSelected() == null ? "" : this.service.getSelected().getName()));
      if (!var2.equals(this.signature)) {
         this.signature = var2;
         this.cards.clear();

         for (Object var7Obj : (List<?>)var1) { fUENcloUyBCZ var7 = (fUENcloUyBCZ) var7Obj;
            this.cards.add(new KpraPbO2NcUoxBQ(var7));
         }

         String var6 = this.service.getSelected() == null ? "" : this.service.getSelected().getName();
         this.selectedCard = this.cards
            .stream()
            .filter(var1x -> var1x.name().equals(var6))
            .findFirst()
            .orElse(
               this.cards.stream().filter(var1x -> var1x.name().equals(this.activeName)).findFirst().orElse(this.cards.isEmpty() ? null : this.cards.get(0))
            );
      }
   }
}
