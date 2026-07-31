package polaris.api.module.impl.combat.autoswaputil;

import net.minecraft.client.input.KeyInput;
import net.minecraft.client.gui.Click;
import net.minecraft.item.ItemStack;
import net.minecraft.text.Text;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.util.math.MathHelper;
import net.minecraft.client.gui.screen.Screen;
import polaris.api.module.impl.combat.AutoSwap;
import polaris.utils.render.item.RenderItem;
import polaris.utils.render.item.RenderItemOptions;
import polaris.utils.render.ui.Render2D;

public class AutoSwapWheelScreen
extends Screen {
    private static final float SECTOR_SIZE = 120.0f;
    private static final float SECTOR_GAP = 2.0f;
    private static final float SECTOR_DEGREE = 118.0f;
    private static final float OUTER_RADIUS_FACTOR = 0.23f;
    private static final float INNER_RADIUS_FACTOR = 0.6f;
    private static final float HOVER_PUSH = 8.0f;
    private static final float HOVER_EXPAND = 4.0f;
    private static final float OUTLINE_THICKNESS = 0.9f;
    private static final int ICON_SIZE = 16;
    private static final String CHANGE_ITEM_HINT = "\u041f\u041a\u041c - \u0438\u0437\u043c\u0435\u043d\u0438\u0442\u044c \u043f\u0440\u0435\u0434\u043c\u0435\u0442";
    private final AutoSwap autoSwap;
    private final IconRect[] iconRects = new IconRect[3];
    private final ItemStack[] lastStacks = new ItemStack[3];
    private int hoveredSector = -1;

    public AutoSwapWheelScreen(AutoSwap autoSwap) {
        super((Text)Text.empty());
        this.autoSwap = autoSwap;
    }

    public boolean shouldPause() {
        return false;
    }

    public boolean shouldCloseOnEsc() {
        return true;
    }

    public void renderBackground(DrawContext graphics, int mouseX, int mouseY, float partialTick) {
    }

    protected void applyBlur(DrawContext graphics) {
    }

    public void close() {
        if (this.client != null) {
            this.client.setScreen(null);
        }
    }

    public void render(DrawContext graphics, int mouseX, int mouseY, float partialTick) {
        super.render(graphics, mouseX, mouseY, partialTick);
        Render2D.beginFrame(graphics);
        RenderItem.beginFrame(graphics);
        graphics.fill(0, 0, this.width, this.height, 336070664);
        float centerX = (float)this.width / 2.0f;
        float centerY = (float)this.height / 2.0f;
        float outerRadius = (float)Math.min(this.width, this.height) * 0.23f;
        float innerRadius = outerRadius * 0.6f;
        float iconRadius = (outerRadius + innerRadius) * 0.5f;
        this.hoveredSector = this.computeHoveredSector(mouseX, mouseY, centerX, centerY, innerRadius, outerRadius);
        for (int i = 0; i < 3; ++i) {
            IconRect rect;
            ItemStack stack;
            this.lastStacks[i] = ItemStack.EMPTY;
            this.iconRects[i] = null;
            this.lastStacks[i] = stack = this.autoSwap.getWheelSlotStack(i);
            float centerAngle = this.getSectorCenterAngle(i);
            double radians = Math.toRadians(centerAngle);
            float progress = i == this.hoveredSector ? 1.0f : 0.0f;
            float shift = 8.0f * progress;
            float expand = 4.0f * progress;
            float shiftedCenterX = centerX + (float)Math.cos(radians) * shift;
            float shiftedCenterY = centerY + (float)Math.sin(radians) * shift;
            float currentOuterRadius = outerRadius + expand;
            float currentInnerRadius = innerRadius;
            float currentThickness = currentOuterRadius - currentInnerRadius;
            float fixedX = Render2D.guiToFixed(shiftedCenterX - currentOuterRadius);
            float fixedY = Render2D.guiToFixed(shiftedCenterY - currentOuterRadius);
            float fixedSize = Render2D.guiToFixed(currentOuterRadius * 2.0f);
            float fixedThickness = Render2D.guiToFixed(currentThickness);
            int sectorColor = this.lerpColor(1871613582, -1428563495, progress);
            int outlineColor = this.lerpColor(-1866942280, -722144012, progress);
            Render2D.arc(fixedX, fixedY, fixedSize, fixedThickness, 118.0f, centerAngle, sectorColor);
            Render2D.arcOutline(fixedX, fixedY, fixedSize, fixedThickness, 118.0f, centerAngle, Render2D.guiToFixed(0.9f), 0, outlineColor);
            float iconX = shiftedCenterX + (float)Math.cos(radians) * iconRadius;
            float iconY = shiftedCenterY + (float)Math.sin(radians) * iconRadius;
            this.iconRects[i] = rect = new IconRect(MathHelper.floor((float)(iconX - 8.0f)), MathHelper.floor((float)(iconY - 8.0f)), 16, 16);
            if (!stack.isEmpty()) {
                RenderItem.item(stack, Render2D.guiToFixed(iconX - 8.0f), Render2D.guiToFixed(iconY - 8.0f), Render2D.guiToFixed(16.0f), RenderItemOptions.noDecorations(1.0f));
                continue;
            }
            int plusColor = this.lerpColor(-1076505131, -1, progress);
            graphics.drawCenteredTextWithShadow(this.textRenderer, (Text)Text.literal((String)"+"), rect.x + rect.w / 2, rect.y + 4, plusColor);
        }
        graphics.drawCenteredTextWithShadow(this.textRenderer, (Text)Text.literal((String)CHANGE_ITEM_HINT), this.width / 2, MathHelper.floor((float)(centerY + outerRadius + 20.0f)), -687865857);
        RenderItem.flush();
        Render2D.flush();
    }

    public boolean keyPressed(KeyInput event) {
        if (event.comp_4795() == 256) {
            this.close();
            return true;
        }
        return super.keyPressed(event);
    }

    public boolean mouseClicked(Click event, boolean doubleClick) {
        int selectedIndex = this.findSelectedIndex(event.comp_4798(), event.comp_4799());
        if (selectedIndex == -1) {
            return super.mouseClicked(event, doubleClick);
        }
        if (event.button() == 1) {
            this.close();
            this.autoSwap.startSelectingItem(selectedIndex);
            return true;
        }
        if (event.button() == 0) {
            ItemStack stack = this.lastStacks[selectedIndex] == null ? ItemStack.EMPTY : this.lastStacks[selectedIndex];
            this.close();
            if (!stack.isEmpty()) {
                this.autoSwap.startSwapToItemStack(stack);
            }
            return true;
        }
        return super.mouseClicked(event, doubleClick);
    }

    private int findSelectedIndex(double mouseX, double mouseY) {
        for (int i = 0; i < this.iconRects.length; ++i) {
            IconRect rect = this.iconRects[i];
            if (rect == null || !rect.contains(mouseX, mouseY)) continue;
            return i;
        }
        return this.hoveredSector;
    }

    private int computeHoveredSector(double mouseX, double mouseY, float centerX, float centerY, float innerRadius, float outerRadius) {
        float dx = (float)mouseX - centerX;
        float dy = (float)mouseY - centerY;
        float distanceSq = dx * dx + dy * dy;
        float minRadius = Math.max(0.0f, innerRadius - 8.0f);
        float maxRadius = outerRadius + 8.0f + 4.0f + 8.0f;
        if (distanceSq < minRadius * minRadius || distanceSq > maxRadius * maxRadius) {
            return -1;
        }
        float angle = this.normalizeAngle((float)Math.toDegrees(Math.atan2(dy, dx)));
        for (int i = 0; i < 3; ++i) {
            float end;
            float center = this.normalizeAngle(this.getSectorCenterAngle(i));
            float start = this.normalizeAngle(center - 59.0f);
            if (!this.isAngleInside(angle, start, end = this.normalizeAngle(center + 59.0f))) continue;
            return i;
        }
        return -1;
    }

    private boolean isAngleInside(float angle, float startAngle, float endAngle) {
        if (startAngle <= endAngle) {
            return angle >= startAngle && angle <= endAngle;
        }
        return angle >= startAngle || angle <= endAngle;
    }

    private float getSectorCenterAngle(int index) {
        return -90.0f + (float)index * 120.0f;
    }

    private float normalizeAngle(float angle) {
        float normalized = angle % 360.0f;
        return normalized < 0.0f ? normalized + 360.0f : normalized;
    }

    private int lerpColor(int from, int to, float progress) {
        int a = MathHelper.lerp((float)progress, (int)(from >>> 24 & 0xFF), (int)(to >>> 24 & 0xFF));
        int r = MathHelper.lerp((float)progress, (int)(from >>> 16 & 0xFF), (int)(to >>> 16 & 0xFF));
        int g = MathHelper.lerp((float)progress, (int)(from >>> 8 & 0xFF), (int)(to >>> 8 & 0xFF));
        int b = MathHelper.lerp((float)progress, (int)(from & 0xFF), (int)(to & 0xFF));
        return a << 24 | r << 16 | g << 8 | b;
    }

    private record IconRect(int x, int y, int w, int h) {
        private boolean contains(double mouseX, double mouseY) {
            return mouseX >= (double)this.x && mouseX <= (double)(this.x + this.w) && mouseY >= (double)this.y && mouseY <= (double)(this.y + this.h);
        }
    }
}

