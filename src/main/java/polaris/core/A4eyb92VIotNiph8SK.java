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
import java.util.List;

@Ml5nP
@SRt3sbY
@nGBvL
public final class A4eyb92VIotNiph8SK extends KegLeDw92puhRVbx {
   public static final int ROW_STEP = 73;
   public static final int PLUS_X = 984;
   public final QxQthfsCdicsicMd nameInput;
   public final rVPhvpaDibGQ addButton;
   public List<String> signature;
   public static final int COUNT_X = 876;
   public final cINzLXCtacOm7wig grid;
   public static final int PLUS_BOX = 24;
   public String pendingName;
   public final FirVMhbWJTnoJh7 addModal;
   public final xyFubpIQYuzxWsD service;
   public String modalError;
   public long lastSeenSyncAt;
   public final List<IIspQ8goE1ldMBSP> cards = new ArrayList<>();
   public static final float PLUS_Y = 110.0F;
   public static final long SEEN_SYNC_INTERVAL_MS = 30000L;
   public static final int COUNT_HEIGHT = 36;
   public static final int COUNT_WIDTH = 100;

   public A4eyb92VIotNiph8SK() {
      this.grid = new cINzLXCtacOm7wig(188, 320, 73, 624);
      this.nameInput = new QxQthfsCdicsicMd(() -> this.pendingName, var1 -> this.pendingName = var1)
         .placeholder("Player name")
         .filter(var0 -> var0.length() <= 16 && var0.matches("^[A-Za-z0-9_]*$"));
      this.addModal = new FirVMhbWJTnoJh7(
         "icons/menu/new/plus.png",
         "Add Friend",
         new String[]{"Enter a Minecraft player name."},
         this.nameInput,
         this::iGAVvXDzReZ,
         new jh5dMzCGPLFOlq7b() {
            @Override
            public void render(FirVMhbWJTnoJh7 var1, float var2) {
               if (!A4eyb92VIotNiph8SK.this.modalError.isEmpty()) {
                  A4eyb92VIotNiph8SK.this.text(
                     var1.contentX(),
                     var1.headerY() + 35,
                     9.0F,
                     RYKMgff4LlJgokK.ui(A4eyb92VIotNiph8SK.this.modalError),
                     ThemeColors.SYSTEM_RED,
                     var2,
                     FontFamily.SF_PRO_REGULAR
                  );
               }
            }
         }
      );
      this.addButton = new rVPhvpaDibGQ("icons/menu/new/plus.png", 16.0F, this::qhNjkFphiH);
      this.service = new xyFubpIQYuzxWsD();
      this.signature = List.of();
      this.pendingName = "";
      this.modalError = "";
   }

   @Override
   public void onLayout() {
      if (this.state.displayPage() != VQqTBtrwqhLuwJ7nGK.FRIENDS && this.addModal.isOpen()) {
         this.ijeXZdher();
      }

      this.oKVdEU();
      this.rjXEhnfxyr();
      this.grid.update(this.cards.size());

      for (int var1 = 0; var1 < this.cards.size(); var1++) {
         this.cards.get(var1).place(this, this.grid.x(var1), this.grid.y(var1), this.mouseX, this.mouseY, this.progress);
      }

      this.addButton.place(this, 984.0F, 110.0F, 24.0F, this.mouseX, this.mouseY).alpha(this.progress);
      this.addModal.place(this, this.mouseX, this.mouseY, this.progress);
   }

   public static List<String> F0VPe8r5t(List<IHEZsqBHCVKWeDb> var0) {
      ArrayList var1 = new ArrayList(var0.size());

      for (IHEZsqBHCVKWeDb var3 : var0) {
         var1.add(var3.getName() + "\u0000" + var3.isPinned() + "\u0000" + var3.getLastSeen());
      }

      return var1;
   }

   public void ObHOnazEkht9() {
      float var1 = 406.0F;
      this.texture(500.0F, var1 - 58.0F, 24.0F, "icons/menu/new/staff.png", ThemeColors.ICON_MUTED, this.progress);
      float var2 = 16.0F;
      this.textCentered(
         512.0F,
         var1 - 20.0F,
         16.0F,
         RYKMgff4LlJgokK.ui("No friends yet"),
         ThemeColors.PRIMARY,
         this.progress,
         FontFamily.SF_PRO_MEDIUM
      );
      this.textCentered(
         512.0F,
         var1 - 20.0F + var2 + 8.0F,
         12.0F,
         RYKMgff4LlJgokK.ui("Add a player here or use .friend add <name>"),
         ThemeColors.SECONDARY,
         this.progress,
         FontFamily.SF_PRO_REGULAR
      );
   }

   public void rjXEhnfxyr() {
      long var1 = System.currentTimeMillis();
      if (var1 - this.lastSeenSyncAt >= 30000L) {
         this.lastSeenSyncAt = var1;

         for (IIspQ8goE1ldMBSP var4 : this.cards) {
            if (SjOzVaHEAlxlVuf.isOnline(var4.name())) {
               this.service.markSeen(var4.name());
            }
         }
      }
   }

   @Override
   public void handleScroll(int var1, int var2, double var3) {
      if (!this.addModal.isOpen() && this.contains(var1, var2) && !(var2 < this.sy(188.0F))) {
         this.grid.scroll(var3, this.cards.size());
      }
   }

   @Override
   public boolean handleClick(int var1, int var2) {
      if (!this.contentContains(var1, var2)) {
         return false;
      }

      if (this.addModal.isOpen()) {
         return this.addModal.handleClick(var1, var2);
      }

      if (this.addButton.handleClick(var1, var2)) {
         return true;
      }

      for (IIspQ8goE1ldMBSP var4 : List.copyOf(this.cards)) {
         if (var4.isPinAt(var1, var2)) {
            this.service.pin(var4.name(), !var4.isPinned());
            this.oKVdEU();
            return true;
         }

         if (var4.isDeleteAt(var1, var2)) {
            this.service.delete(var4.name());
            this.oKVdEU();
            return true;
         }
      }

      return true;
   }

   public void oKVdEU() {
      List var1 = this.service.list();
      if (!F0VPe8r5t(var1).equals(this.signature)) {
         this.signature = F0VPe8r5t(var1);
         this.cards.clear();

         for (IHEZsqBHCVKWeDb var3 : (List<IHEZsqBHCVKWeDb>) (Object) var1) {
            this.cards.add(new IIspQ8goE1ldMBSP(var3));
         }
      }
   }

   public void iGAVvXDzReZ() {
      String var1 = this.pendingName.trim();
      if (!var1.matches("^[A-Za-z0-9_]{3,16}$")) {
         this.modalError = "Enter a valid player name";
      } else if (!this.service.add(var1)) {
         this.modalError = "This player is already a friend";
      } else {
         this.oKVdEU();
         this.ijeXZdher();
      }
   }

   @Override
   public void render(float var1, float var2) {
      if (!(this.progress <= 0.001F)) {
         this.pageHeader(
            "Friends", "Manage trusted players ignored by combat features."
         );
         this.rect(876.0F, 104.0F, 100.0F, 36.0F, ThemeColors.OUTLINES_MEDIUM, 999.0F, this.progress);
         this.text(
            892.0F,
            this.centeredTextY(122.0F, 14.0F),
            14.0F,
            RYKMgff4LlJgokK.friendCount(this.cards.size()),
            ThemeColors.TEXT_TITLE,
            this.progress,
            FontFamily.SF_PRO_MEDIUM
         );
         this.addButton.render(var1, var2);
         GuiRenderUtil.pushScissor(null, this.sx(0.0F), this.sy(188.0F), this.px(this.width()), this.px(this.height() - 188.0F));
         if (this.cards.isEmpty()) {
            this.ObHOnazEkht9();
         } else {
            for (IIspQ8goE1ldMBSP var4 : this.cards) {
               var4.render(var1, var2, SjOzVaHEAlxlVuf.isOnline(var4.name()));
            }
         }

         GuiRenderUtil.popScissor(null);
         this.addModal.render(var1, var2);
      }
   }

   public void ijeXZdher() {
      this.pendingName = "";
      this.modalError = "";
      this.addModal.close();
   }

   public void qhNjkFphiH() {
      this.pendingName = "";
      this.modalError = "";
      this.addModal.open();
   }

   @Override
   public boolean handleCharacter(int var1) {
      return this.addModal.handleCharacter(var1);
   }

   @Override
   public boolean handleKey(int var1) {
      return this.addModal.handleKey(var1);
   }
}
