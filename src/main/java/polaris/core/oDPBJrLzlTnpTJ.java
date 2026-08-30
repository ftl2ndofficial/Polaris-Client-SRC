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


import net.minecraft.client.gui.DrawContext;

@Ml5nP
public final class oDPBJrLzlTnpTJ extends r7DHQIEpDxNakpKZ {
   public int mouseX;
   public bFutm7QPJaeThOWev state;
   public final bdelNyD3LXW cosmetics;
   public final ZkErdyyKHhJzb autobuy;
   public final nzaFs8jCpstQRcMFtw themes;
   public final auzDzmkHf0 swords;
   public final DJ4wUkWUEuDm19 accounts;
   public final JBJKJsuoGcmt modules;
   public int screenHeight;
   public final KgZ7scWdrnS settings;
   public int mouseY;
   public VQqTBtrwqhLuwJ7nGK displayPage;
   public final A4eyb92VIotNiph8SK friends;
   public static DrawContext currentGuiGraphics;
   public final dVz3lItdDAh2GVDLm collector;
   public final q62cnMoAWLGly header = new q62cnMoAWLGly();
   public final VDoY4klURWTACd configs;

   public oDPBJrLzlTnpTJ() {
      this.modules = new JBJKJsuoGcmt();
      this.settings = new KgZ7scWdrnS();
      this.friends = new A4eyb92VIotNiph8SK();
      this.accounts = new DJ4wUkWUEuDm19();
      this.configs = new VDoY4klURWTACd();
      this.themes = new nzaFs8jCpstQRcMFtw();
      this.cosmetics = new bdelNyD3LXW();
      this.swords = new auzDzmkHf0();
      this.autobuy = new ZkErdyyKHhJzb();
      this.collector = new dVz3lItdDAh2GVDLm();
      this.displayPage = VQqTBtrwqhLuwJ7nGK.MODULES;
   }

   public void handleScroll(int var1, int var2, double var3) {
      if (!this.header.handleScroll(var1, var2, var3)) {
         switch (this.displayPage) {
            case SETTINGS:
               this.settings.handleScroll(var1, var2, var3);
               break;
            case FRIENDS:
               this.friends.handleScroll(var1, var2, var3);
               break;
            case ACCOUNTS:
               this.accounts.handleScroll(var1, var2, var3);
               break;
            case CONFIGS:
               this.configs.handleScroll(var1, var2, var3);
               break;
            case THEMES:
               this.themes.handleScroll(var1, var2, var3);
               break;
            case COSMETICS:
               this.cosmetics.handleScroll(var1, var2, var3);
               break;
            case SWORDS:
               this.swords.handleScroll(var1, var2, var3);
               break;
            case AUTOBUY:
               this.autobuy.handleScroll(var1, var2, var3);
               break;
            case COLLECTOR:
               this.collector.handleScroll(var1, var2, var3);
               break;
            default:
               this.modules.handleScroll(var1, var2, var3);
         }
      }
   }

   public boolean isCloseButton(float var1, float var2) {
      float var3 = this.px(12.0F);
      float var4 = this.sy(12.0F) + (this.px(32.0F) - var3) / 2.0F;
      float var5 = this.sx(16.0F);
      return var1 >= var5 && var1 <= var5 + var3 && var2 >= var4 && var2 <= var4 + var3;
   }

   public static int XoEBBFsTX1V8() {
      float[] var0 = ColorUtil.hsv(AccentManager.getAccent());
      float var1 = (var0[0] + 0.42F) % 1.0F;
      return ColorUtil.fromHsv(var1, Math.max(0.55F, var0[1]), Math.max(0.75F, var0[2]), 255);
   }

   public void EI0lQoy() {
      float var1 = odZeQeeuYS5s.backgroundDim();
      if (!(var1 <= 0.001F)) {
         GuiRenderUtil.rect(
            0.0F, 0.0F, GuiRenderUtil.getFixedScaledWidth(), GuiRenderUtil.getFixedScaledHeight(), 0.0F, ColorUtil.rgba(0, 0, 0, Math.round(255.0F * var1))
         );
      }
   }

   public void releasePointer() {
      this.modules.releasePointer();
      this.settings.releasePointer();
      this.cosmetics.releasePointer();
   }

   public boolean handleCharacter(int var1) {
      if (this.displayPage == VQqTBtrwqhLuwJ7nGK.FRIENDS) {
         return this.friends.handleCharacter(var1);
      } else if (this.displayPage == VQqTBtrwqhLuwJ7nGK.ACCOUNTS) {
         return this.accounts.handleCharacter(var1);
      } else if (this.displayPage == VQqTBtrwqhLuwJ7nGK.CONFIGS) {
         return this.configs.handleCharacter(var1);
      } else if (this.displayPage == VQqTBtrwqhLuwJ7nGK.THEMES) {
         return this.themes.handleCharacter(var1);
      } else if (this.displayPage == VQqTBtrwqhLuwJ7nGK.COSMETICS) {
         return this.cosmetics.handleCharacter(var1);
      } else if (this.displayPage == VQqTBtrwqhLuwJ7nGK.SWORDS) {
         return this.swords.handleCharacter(var1);
      } else if (this.displayPage == VQqTBtrwqhLuwJ7nGK.AUTOBUY) {
         return this.autobuy.handleCharacter(var1);
      } else {
         return this.displayPage == VQqTBtrwqhLuwJ7nGK.COLLECTOR
            ? this.collector.handleCharacter(var1)
            : this.displayPage == VQqTBtrwqhLuwJ7nGK.MODULES && this.modules.handleCharacter(var1);
      }
   }

   public boolean isDragHandle(float var1, float var2) {
      return this.contains(var1, var2)
         && var2 <= this.sy(56.0F)
         && this.header.pageAt(var1, var2) == VQqTBtrwqhLuwJ7nGK.MODULES
         && !this.header.isSearchAt(var1, var2)
         && !this.header.isChevronLeftAt(var1, var2)
         && !this.header.isChevronRightAt(var1, var2)
         && !this.header.isProfileAt(var1, var2)
         && !this.header.isProfilePopupAt(var1, var2);
   }

   public void render(DrawContext var1) {
      currentGuiGraphics = var1;
      hZGBvzNjAA4.beginFrame(var1);
      GuiRenderUtil.beginFrame(var1);
      this.EI0lQoy();
      this.PaV5Lba();
      switch (this.displayPage) {
         case SETTINGS:
            this.settings.render(this.mouseX, this.mouseY);
            break;
         case FRIENDS:
            this.friends.render(this.mouseX, this.mouseY);
            break;
         case ACCOUNTS:
            this.accounts.render(this.mouseX, this.mouseY);
            break;
         case CONFIGS:
            this.configs.render(this.mouseX, this.mouseY);
            break;
         case THEMES:
            this.themes.render(this.mouseX, this.mouseY);
            break;
         case COSMETICS:
            this.cosmetics.render(this.mouseX, this.mouseY);
            break;
         case SWORDS:
            this.swords.render(this.mouseX, this.mouseY);
            break;
         case AUTOBUY:
            this.autobuy.render(this.mouseX, this.mouseY);
            break;
         case COLLECTOR:
            this.collector.render(this.mouseX, this.mouseY);
            break;
         default:
            this.modules.render(this.mouseX, this.mouseY);
      }

      this.header.render(this.mouseX, this.mouseY);
      FIjANUPmEI58Tm57.render(this, this.state.openProgress());
      GuiRenderUtil.flush();
      hZGBvzNjAA4.flush();
   }

   public boolean isSearchFocused() {
      return this.modules.isSearchFocused();
   }

   public void bBxwjj7B(float var1) {
      WWaMqo3gsU6pBaXFr var2 = odZeQeeuYS5s.background();
      if (var2.isAnimated() && !odZeQeeuYS5s.lowPerformance()) {
         float var3 = this.px(56.0F);
         GuiRenderUtil.pushScissor(null, this.sx(0.0F), this.sy(56.0F), this.px(this.width()), this.px(this.height()) - var3);
         short var4 = 216;
         int var5 = AccentManager.getAccent() & 16777215 | var4 << 24;
         int var6 = XoEBBFsTX1V8() & 16777215 | var4 << 24;
         float var7 = kOOngjLXvGD();
         switch (var2) {
            case NEBULA:
               float var13 = this.width() * 0.5F + (float)Math.sin(var7 * 0.35F) * 170.0F;
               float var16 = this.height() * 0.55F + (float)Math.cos(var7 * 0.27F) * 130.0F;
               GuiRenderUtil.blur(
                  this.sx(var13 - 170.0F), this.sy(var16 - 130.0F), this.px(340.0F), this.px(260.0F), this.px(160.0F), this.px(110.0F), 1.0F, var5
               );
               GuiRenderUtil.blur(
                  this.sx(var13 + 40.0F), this.sy(var16 + 10.0F), this.px(300.0F), this.px(230.0F), this.px(150.0F), this.px(100.0F), 1.0F, var6
               );
               break;
            case PLASMA:
               for (int var12 = 0; var12 < 4; var12++) {
                  float var15 = var7 * 0.45F + var12 * (float) (Math.PI / 2);
                  float var17 = this.width() * 0.5F + (float)Math.cos(var15) * 250.0F;
                  float var11 = this.height() * 0.58F + (float)Math.sin(var15) * 150.0F;
                  GuiRenderUtil.blur(
                     this.sx(var17 - 120.0F),
                     this.sy(var11 - 100.0F),
                     this.px(240.0F),
                     this.px(200.0F),
                     this.px(120.0F),
                     this.px(85.0F),
                     1.0F,
                     var12 % 2 == 0 ? var5 : var6
                  );
               }
               break;
            default:
               float var8 = this.px(260.0F);
               float var9 = var7 * this.px(60.0F) % var8;

               for (float var10 = -var8; var10 < this.px(this.width()) + var8; var10 += var8) {
                  GuiRenderUtil.blur(
                     this.sx(var10 + var9 - var8 * 0.25F), this.sy(0.0F), var8 * 0.5F, this.px(this.height()), var8 * 0.25F, var8 * 0.25F, 1.0F, var5
                  );
                  GuiRenderUtil.blur(
                     this.sx(var10 + var9 + var8 * 0.25F), this.sy(0.0F), var8 * 0.5F, this.px(this.height()), var8 * 0.25F, var8 * 0.25F, 1.0F, var6
                  );
               }
         }

         GuiRenderUtil.popScissor(null);
         float var14 = odZeQeeuYS5s.backgroundDim();
         if (var14 > 0.001F) {
            GuiRenderUtil.rect(
               this.sx(0.0F),
               this.sy(56.0F),
               this.px(this.width()),
               this.px(this.height()) - var3,
               0.0F,
               0.0F,
               var1,
               var1,
               ColorUtil.rgba(0, 0, 0, Math.round(255.0F * var14))
            );
         }

         GuiRenderUtil.rect(this.sx(0.0F), this.sy(0.0F), this.px(this.width()), var3, var1, var1, 0.0F, 0.0F, ThemeColors.PANEL);
      }
   }

   public boolean isSearchOpen() {
      return this.modules.isSearchOpen();
   }

   public boolean handleKey(int var1) {
      if (this.displayPage == VQqTBtrwqhLuwJ7nGK.FRIENDS) {
         return this.friends.handleKey(var1);
      } else if (this.displayPage == VQqTBtrwqhLuwJ7nGK.ACCOUNTS) {
         return this.accounts.handleKey(var1);
      } else if (this.displayPage == VQqTBtrwqhLuwJ7nGK.CONFIGS) {
         return this.configs.handleKey(var1);
      } else if (this.displayPage == VQqTBtrwqhLuwJ7nGK.THEMES) {
         return this.themes.handleKey(var1);
      } else if (this.displayPage == VQqTBtrwqhLuwJ7nGK.COSMETICS) {
         return this.cosmetics.handleKey(var1);
      } else if (this.displayPage == VQqTBtrwqhLuwJ7nGK.SWORDS) {
         return this.swords.handleKey(var1);
      } else if (this.displayPage == VQqTBtrwqhLuwJ7nGK.AUTOBUY) {
         return this.autobuy.handleKey(var1);
      } else {
         return this.displayPage == VQqTBtrwqhLuwJ7nGK.COLLECTOR
            ? this.collector.handleKey(var1)
            : (this.displayPage == VQqTBtrwqhLuwJ7nGK.MODULES || this.displayPage == VQqTBtrwqhLuwJ7nGK.SEARCH) && this.modules.handleKey(var1);
      }
   }

   public boolean handleMouseButton(int var1, int var2, int var3) {
      if (this.header.handleMouseButton(var1, var2, var3)) {
         return true;
      }

      if (var3 == 0) {
         if (this.header.isChevronLeftAt(var1, var2)) {
            this.state.goBack();
            this.displayPage = this.state.displayPage();
            return true;
         }

         if (this.header.isChevronRightAt(var1, var2)) {
            this.state.goForward();
            this.displayPage = this.state.displayPage();
            return true;
         }

         if (this.header.isSearchAt(var1, var2)) {
            this.state.openPage(this.state.page() == VQqTBtrwqhLuwJ7nGK.SEARCH ? VQqTBtrwqhLuwJ7nGK.MODULES : VQqTBtrwqhLuwJ7nGK.SEARCH);
            this.displayPage = this.state.displayPage();
            return true;
         }
      }

      VQqTBtrwqhLuwJ7nGK var4 = var3 == 0 ? this.header.pageAt(var1, var2) : VQqTBtrwqhLuwJ7nGK.MODULES;
      if (var4 != VQqTBtrwqhLuwJ7nGK.MODULES) {
         this.state.openPage(var4);
         this.displayPage = this.state.displayPage();
         return true;
      }

      return switch (this.displayPage) {
         case SETTINGS -> this.settings.handleClick(var1, var2);
         case FRIENDS -> this.friends.handleClick(var1, var2);
         case ACCOUNTS -> this.accounts.handleClick(var1, var2);
         case CONFIGS -> this.configs.handleClick(var1, var2);
         case THEMES -> this.themes.handleClick(var1, var2);
         case COSMETICS -> this.cosmetics.handleClick(var1, var2);
         case SWORDS -> this.swords.handleMouseButton(var1, var2, var3);
         case AUTOBUY -> this.autobuy.handleMouseButton(var1, var2, var3);
         case COLLECTOR -> this.collector.handleMouseButton(var1, var2, var3);
         default -> this.modules.handleMouseButton(var1, var2, var3);
      };
   }

   public void PaV5Lba() {
      float var1 = this.px(this.state.panelRadius());
      float var2 = this.px(this.width());
      float var3 = this.px(this.height());
      if (!odZeQeeuYS5s.reduceShadows() && !odZeQeeuYS5s.lowPerformance()) {
         GuiRenderUtil.blur(this.sx(0.0F), this.sy(25.0F), var2, var3, var1, this.px(30.0F), 1.0F, ThemeColors.PANEL_SHADOW_STRONG);
         GuiRenderUtil.blur(this.sx(0.0F), this.sy(0.0F), var2, var3, var1, this.px(20.0F), 1.0F, ThemeColors.PANEL_SHADOW);
      }

      GuiRenderUtil.rect(this.sx(0.0F), this.sy(0.0F), var2, var3, var1, ThemeColors.PANEL);
      this.bBxwjj7B(var1);
      GuiRenderUtil.outline(this.sx(0.0F), this.sy(0.0F), var2, var3, var1, Math.max(0.5F, this.px(0.5F)), ThemeColors.PANEL_BORDER);
   }

   public void drag(int var1, int var2) {
      switch (this.displayPage) {
         case SETTINGS:
            this.settings.drag(var1, var2);
            break;
         case COSMETICS:
            this.cosmetics.drag(var1, var2);
            break;
         case MODULES:
         case SEARCH:
            this.modules.drag(var1);
      }
   }

   public void appendSearchCodePoint(int var1) {
      this.modules.appendCodePoint(var1);
   }

   public void backspaceSearch() {
      this.modules.backspace();
   }

   public static float kOOngjLXvGD() {
      return (float)(System.currentTimeMillis() % 3600000L) / 1000.0F;
   }

   public boolean isCapturingBind() {
      return this.displayPage == VQqTBtrwqhLuwJ7nGK.MODULES && this.modules.isCapturingBind();
   }

   public void layout(bFutm7QPJaeThOWev var1, QWPhFct6TE var2, int var3, int var4) {
      this.state = var1;
      this.mouseX = var3;
      this.mouseY = var4;
      this.displayPage = var1.displayPage();
      this.screenHeight = GuiRenderUtil.getFixedScaledHeight();
      float var5 = (1.0F - var1.openProgress()) * Math.max(0.0F, this.screenHeight - var2.y);
      this.configureFrame(var2.x, var2.y + var5, var2.scale());
      this.x = 0.0F;
      this.y = 0.0F;
      this.width = 1024.0F;
      this.height = 640.0F;
      this.header.place(this, var1, var3, var4, this.screenHeight);
      this.modules.layout(this, var1, var3, var4);
      this.settings.layout(this, var1, var3, var4);
      this.friends.layout(this, var1, var3, var4);
      this.accounts.layout(this, var1, var3, var4);
      this.configs.layout(this, var1, var3, var4);
      this.themes.layout(this, var1, var3, var4);
      this.cosmetics.layout(this, var1, var3, var4);
      this.swords.layout(this, var1, var3, var4);
      this.autobuy.layout(this, var1, var3, var4);
      this.collector.layout(this, var1, var3, var4);
   }
}
