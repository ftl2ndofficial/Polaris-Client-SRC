package polaris.mixin;

import net.minecraft.screen.GenericContainerScreenHandler;
import net.minecraft.screen.slot.Slot;
import net.minecraft.text.Text;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.Element;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.ingame.HandledScreen;
import net.minecraft.client.gui.screen.ingame.GenericContainerScreen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import polaris.api.module.impl.player.AutoBuy;
import polaris.utils.modules.autobuy.AuctionUtils;

@Mixin(value={HandledScreen.class})
public abstract class AuctionContainerMixin
extends Screen {
    @Shadow
    protected int x;
    @Shadow
    protected int y;
    @Shadow
    protected int backgroundWidth;
    @Shadow
    protected int backgroundHeight;
    @Unique
    private ButtonWidget cataclysm$autoBuyBtn;
    @Unique
    private ButtonWidget cataclysm$modeBtn;
    @Unique
    private ButtonWidget cataclysm$autoParseBtn;
    @Unique
    private ButtonWidget cataclysm$parseNowBtn;
    @Unique
    private ButtonWidget cataclysm$discountBtn;
    @Unique
    private ButtonWidget cataclysm$refreshBtn;
    @Unique
    private ButtonWidget cataclysm$anarchyBtn;

    protected AuctionContainerMixin(Text title) {
        super(title);
    }

    @Inject(method={"init()V"}, at={@At(value="TAIL")})
    private void cataclysm$initAuctionButtons(CallbackInfo ci) {
        AuctionContainerMixin auctionContainerMixin = this;
        if (!(auctionContainerMixin instanceof GenericContainerScreen)) {
            return;
        }
        GenericContainerScreen screen = (GenericContainerScreen)auctionContainerMixin;
        if (!this.cataclysm$isAuction(screen)) {
            return;
        }
        AutoBuy ab = AutoBuy.getInstance();
        if (ab == null) {
            return;
        }
        int btnW = 110;
        int btnH = 20;
        int autoBuyX = this.x + this.backgroundWidth / 2 - btnW / 2;
        int autoBuyY = this.y - btnH - 5;
        if (autoBuyY < 4) {
            autoBuyY = this.y + this.backgroundHeight + 4;
        }
        this.cataclysm$autoBuyBtn = ButtonWidget.builder((Text)this.cataclysm$autoBuyLabel(ab), b -> {
            ab.toggle();
            b.setMessage(this.cataclysm$autoBuyLabel(ab));
        }).dimensions(autoBuyX, autoBuyY, btnW, btnH).build();
        this.addDrawableChild((Element)this.cataclysm$autoBuyBtn);
        this.cataclysm$modeBtn = ButtonWidget.builder((Text)this.cataclysm$modeLabel(ab), b -> {
            ab.cycleServerMode();
            b.setMessage(this.cataclysm$modeLabel(ab));
        }).dimensions(autoBuyX, autoBuyY - 24, btnW, btnH).build();
        this.addDrawableChild((Element)this.cataclysm$modeBtn);
        int sideX = this.x - 100;
        if (sideX < 4) {
            sideX = this.x + this.backgroundWidth + 4;
        }
        int sideY = this.y;
        int sideW = 95;
        this.cataclysm$autoParseBtn = ButtonWidget.builder((Text)this.cataclysm$parseLabel(ab), b -> {
            ab.toggleAutoParse();
            b.setMessage(this.cataclysm$parseLabel(ab));
        }).dimensions(sideX, sideY, sideW, btnH).build();
        this.addDrawableChild((Element)this.cataclysm$autoParseBtn);
        this.cataclysm$discountBtn = ButtonWidget.builder((Text)this.cataclysm$discountLabel(ab), b -> {
            int d = ((Double)ab.getParseDiscountSetting().getValue()).intValue() + 5;
            if (d > 100) {
                d = 5;
            }
            ab.getParseDiscountSetting().setValue(Double.valueOf(d));
            b.setMessage(this.cataclysm$discountLabel(ab));
        }).dimensions(sideX, sideY + 24, sideW, btnH).build();
        this.addDrawableChild((Element)this.cataclysm$discountBtn);
        this.cataclysm$refreshBtn = ButtonWidget.builder((Text)this.cataclysm$refreshLabel(ab), b -> {
            int v = ((Double)ab.getUpdateDelaySetting().getValue()).intValue() + 50;
            if (v > 2000) {
                v = 150;
            }
            ab.getUpdateDelaySetting().setValue(Double.valueOf(v));
            b.setMessage(this.cataclysm$refreshLabel(ab));
        }).dimensions(sideX, sideY + 48, sideW, btnH).build();
        this.addDrawableChild((Element)this.cataclysm$refreshBtn);
        this.cataclysm$parseNowBtn = ButtonWidget.builder((Text)Text.literal((String)"\u041f\u0430\u0440\u0441 \u0441\u0435\u0439\u0447\u0430\u0441"), b -> ab.startParseNow()).dimensions(sideX, sideY + 72, sideW, btnH).build();
        this.addDrawableChild((Element)this.cataclysm$parseNowBtn);
        this.cataclysm$anarchyBtn = ButtonWidget.builder((Text)this.cataclysm$anarchyLabel(ab), b -> {
            if (ab.getServerMode().is("FunTime")) {
                int min = ((Double)ab.getAnarchyMinSecSetting().getValue()).intValue() + 5;
                int max = ((Double)ab.getAnarchyMaxSecSetting().getValue()).intValue() + 5;
                if (min > 300) {
                    min = 90;
                    max = 120;
                }
                ab.getAnarchyMinSecSetting().setValue(Double.valueOf(min));
                ab.getAnarchyMaxSecSetting().setValue(Double.valueOf(Math.max(min + 5, max)));
            } else if (ab.getServerMode().is("SpookyTime")) {
                ab.getSpWalkSetting().setValue((Boolean)ab.getSpWalkSetting().getValue() == false);
            } else {
                int v = ((Double)ab.getUpdateDelaySetting().getValue()).intValue() + 50;
                if (v > 450) {
                    v = 100;
                }
                ab.getUpdateDelaySetting().setValue(Double.valueOf(v));
            }
            b.setMessage(this.cataclysm$anarchyLabel(ab));
        }).dimensions(sideX, sideY + 96, sideW, btnH).build();
        this.addDrawableChild((Element)this.cataclysm$anarchyBtn);
    }

    @Inject(method={"render(Lnet/minecraft/DrawContext;IIF)V"}, at={@At(value="TAIL")})
    private void cataclysm$updateAuctionButtons(DrawContext graphics, int mouseX, int mouseY, float partialTick, CallbackInfo ci) {
        AuctionContainerMixin auctionContainerMixin = this;
        if (!(auctionContainerMixin instanceof GenericContainerScreen)) {
            return;
        }
        GenericContainerScreen screen = (GenericContainerScreen)auctionContainerMixin;
        boolean auction = this.cataclysm$isAuction(screen);
        AutoBuy ab = AutoBuy.getInstance();
        boolean show = auction && ab != null;
        this.updateBtn(this.cataclysm$autoBuyBtn, show, show ? this.cataclysm$autoBuyLabel(ab) : null);
        this.updateBtn(this.cataclysm$modeBtn, show, show ? this.cataclysm$modeLabel(ab) : null);
        this.updateBtn(this.cataclysm$autoParseBtn, show, show ? this.cataclysm$parseLabel(ab) : null);
        this.updateBtn(this.cataclysm$discountBtn, show, show ? this.cataclysm$discountLabel(ab) : null);
        this.updateBtn(this.cataclysm$refreshBtn, show, show ? this.cataclysm$refreshLabel(ab) : null);
        this.updateBtn(this.cataclysm$anarchyBtn, show, show ? this.cataclysm$anarchyLabel(ab) : null);
        if (this.cataclysm$parseNowBtn != null) {
            this.cataclysm$parseNowBtn.visible = show;
            boolean bl = this.cataclysm$parseNowBtn.active = show && ab != null && !ab.isParseRunning();
            if (show) {
                this.cataclysm$parseNowBtn.setMessage((Text)Text.literal((String)(ab.isParseRunning() ? "\u041f\u0430\u0440\u0441\u0438\u043d\u0433\u2026" : "\u041f\u0430\u0440\u0441 \u0441\u0435\u0439\u0447\u0430\u0441")));
            }
        }
    }

    @Unique
    private void updateBtn(ButtonWidget btn, boolean show, Text msg) {
        if (btn == null) {
            return;
        }
        btn.visible = show;
        btn.active = show;
        if (show && msg != null) {
            btn.setMessage(msg);
        }
    }

    @Unique
    private boolean cataclysm$isAuction(GenericContainerScreen screen) {
        String title = screen.getTitle().getString();
        if (AuctionUtils.isAuctionTitle(title) || AuctionUtils.isSearchTitle(title)) {
            return true;
        }
        if (title != null && (title.contains("\u041f\u043e\u0438\u0441\u043a") || title.contains("Search") || title.contains("\u0410\u0443\u043a\u0446\u0438\u043e\u043d"))) {
            return true;
        }
        int n = Math.min(54, ((GenericContainerScreenHandler)screen.getScreenHandler()).slots.size());
        for (int i = 0; i < n; ++i) {
            if (AuctionUtils.getPrice(((Slot)((GenericContainerScreenHandler)screen.getScreenHandler()).slots.get(i)).getStack()) <= 0) continue;
            return true;
        }
        return false;
    }

    @Unique
    private Text cataclysm$autoBuyLabel(AutoBuy ab) {
        return Text.literal((String)("AutoBuy: " + (ab.isEnabled() ? "\u00a7aON" : "\u00a7cOFF")));
    }

    @Unique
    private Text cataclysm$modeLabel(AutoBuy ab) {
        return Text.literal((String)("Mode: " + (String)ab.getServerMode().getValue()));
    }

    @Unique
    private Text cataclysm$parseLabel(AutoBuy ab) {
        return Text.literal((String)("AutoParse: " + (ab.isAutoParseEnabled() ? "\u00a7aON" : "\u00a7cOFF")));
    }

    @Unique
    private Text cataclysm$discountLabel(AutoBuy ab) {
        return Text.literal((String)("\u0421\u043a\u0438\u0434\u043a\u0430: " + ((Double)ab.getParseDiscountSetting().getValue()).intValue() + "%"));
    }

    @Unique
    private Text cataclysm$refreshLabel(AutoBuy ab) {
        return Text.literal((String)("\u041e\u0431\u043d\u043e\u0432: " + ((Double)ab.getUpdateDelaySetting().getValue()).intValue() + "ms"));
    }

    @Unique
    private Text cataclysm$anarchyLabel(AutoBuy ab) {
        if (ab.getServerMode().is("FunTime")) {
            return Text.literal((String)("FT /an: " + ((Double)ab.getAnarchyMinSecSetting().getValue()).intValue() + "-" + ((Double)ab.getAnarchyMaxSecSetting().getValue()).intValue() + "s"));
        }
        if (ab.getServerMode().is("SpookyTime")) {
            return Text.literal((String)("SP walk: " + ((Boolean)ab.getSpWalkSetting().getValue() != false ? "\u00a7aON" : "\u00a7cOFF") + " " + ((Double)ab.getSpWalkBlocksSetting().getValue()).intValue() + "b"));
        }
        return Text.literal((String)"HW \u00b7 unit buy");
    }
}

