package polaris.api.drag.impl;

import net.minecraft.entity.EquipmentSlot;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.util.math.MathHelper;
import net.minecraft.client.gui.screen.ChatScreen;
import polaris.api.drag.impl.HudPanel;
import polaris.api.settings.impl.BooleanSetting;
import polaris.utils.render.animation.Easings;
import polaris.utils.render.animation.SmoothAnimation;
import polaris.utils.render.color.ColorUtil;
import polaris.utils.render.item.RenderItem;
import polaris.utils.render.item.RenderItemOptions;
import polaris.utils.render.ui.Render2D;
import polaris.utils.render.ui.font.FontType;
import polaris.utils.timer.StopWatch;

public final class Armor
extends HudPanel {
    private static final float ITEM = 16.0f;
    private static final float STEP = 20.0f;
    private static final float PERCENT_SIZE = 7.0f;
    private static final float EDGE_THRESHOLD = 25.0f;
    private static final float RIGHT_EDGE_PAD = 80.0f;
    private static final EquipmentSlot[] SLOTS = new EquipmentSlot[]{EquipmentSlot.HEAD, EquipmentSlot.CHEST, EquipmentSlot.LEGS, EquipmentSlot.FEET};
    private static final Item[][] DEMO_PIECES = new Item[][]{{Items.LEATHER_HELMET, Items.IRON_HELMET, Items.GOLDEN_HELMET, Items.DIAMOND_HELMET, Items.NETHERITE_HELMET}, {Items.LEATHER_CHESTPLATE, Items.IRON_CHESTPLATE, Items.GOLDEN_CHESTPLATE, Items.DIAMOND_CHESTPLATE, Items.NETHERITE_CHESTPLATE}, {Items.LEATHER_LEGGINGS, Items.IRON_LEGGINGS, Items.GOLDEN_LEGGINGS, Items.DIAMOND_LEGGINGS, Items.NETHERITE_LEGGINGS}, {Items.LEATHER_BOOTS, Items.IRON_BOOTS, Items.GOLDEN_BOOTS, Items.DIAMOND_BOOTS, Items.NETHERITE_BOOTS}};
    private final BooleanSetting percents;
    private final SmoothAnimation showAnim = new SmoothAnimation();
    private final SmoothAnimation percentAnim = new SmoothAnimation();
    private final StopWatch demoTimer = new StopWatch();
    private final ItemStack[] demoArmor = new ItemStack[4];

    public Armor() {
        super("armor", "Armor", 60.0f, 40.0f, 80.0f, 20.0f);
        this.percents = new BooleanSetting("\u041f\u0440\u043e\u0447\u043d\u043e\u0441\u0442\u044c \u0432 \u043f\u0440\u043e\u0446\u0435\u043d\u0442\u0430\u0445", "Show armor durability as percent above each piece.", true);
        this.showAnim.set(0.0);
        this.percentAnim.set(0.0);
        this.refreshDemoArmor();
    }

    @Override
    public void render() {
        if (!this.selected() || this.mc.player == null || this.mc.getWindow() == null) {
            this.contentVisible(false);
            return;
        }
        boolean hasArmor = false;
        for (EquipmentSlot slot : SLOTS) {
            if (this.mc.player.getEquippedStack(slot).isEmpty()) continue;
            hasArmor = true;
            break;
        }
        boolean showDemo = !hasArmor && (this.mc.currentScreen instanceof ChatScreen || this.editPreview());
        boolean show = hasArmor || showDemo;
        this.showAnim.update();
        this.showAnim.run(show ? 1.0 : 0.0, 0.28f, show ? Easings.EXPO_OUT : Easings.EXPO_IN, true);
        float alpha = this.showAnim.get();
        this.contentVisible(show || alpha > 0.01f);
        if (alpha <= 0.01f) {
            return;
        }
        if (showDemo && this.demoTimer.finished(2000.0)) {
            this.refreshDemoArmor();
            this.demoTimer.reset();
        }
        float screenW = Render2D.getFixedScaledWidth();
        float screenH = Render2D.getFixedScaledHeight();
        float dragX = this.drag.x();
        float dragY = this.drag.y();
        boolean vertical = dragX <= 25.0f || dragX >= screenW - 80.0f;
        this.percentAnim.update();
        this.percentAnim.run((Boolean)this.percents.getValue() != false ? 1.0 : 0.0, 0.25, Easings.SINE_OUT, true);
        float percentA = this.percentAnim.get();
        float[] edge = Armor.nearestEdge(dragX, dragY, screenW, screenH, vertical);
        float x = Armor.lerp(edge[0], dragX, alpha);
        float y = Armor.lerp(edge[1], dragY, alpha);
        float cursorX = x;
        float cursorY = y;
        float maxTextW = 0.0f;
        int itemCount = 0;
        for (int i = 0; i < SLOTS.length; ++i) {
            ItemStack stack;
            ItemStack itemStack2 = stack = showDemo ? this.demoArmor[i] : this.mc.player.getEquippedStack(SLOTS[i]);
            if (stack == null || stack.isEmpty()) {
                if (!showDemo) continue;
                if (vertical) {
                    cursorY += 20.0f;
                    continue;
                }
                cursorX += 20.0f;
                continue;
            }
            RenderItem.item(stack, cursorX, cursorY, 16.0f, RenderItemOptions.decorated(alpha));
            if (percentA > 0.02f && stack.isDamageable() && stack.getMaxDamage() > 0) {
                int left = stack.getMaxDamage() - stack.getDamage();
                float pct = (float)left / (float)stack.getMaxDamage() * 100.0f;
                if (Float.isNaN(pct)) {
                    pct = 100.0f;
                }
                String text = String.format("%.0f%%", Float.valueOf(pct));
                float tw = Render2D.textWidth(FontType.SEMIBOLD, text, 7.0f);
                maxTextW = Math.max(maxTextW, tw);
                float tx = cursorX + 8.0f - tw * 0.5f + 0.5f;
                float ty = vertical ? cursorY - 6.5f : cursorY - 8.5f;
                int color = ColorUtil.rgba(255, 255, 255, Math.round(255.0f * alpha * percentA));
                Render2D.text(FontType.SEMIBOLD, text, tx, ty, 7.0f, color);
            }
            if (vertical) {
                cursorY += 20.0f;
            } else {
                cursorX += 20.0f;
            }
            ++itemCount;
        }
        if (itemCount <= 0 && !showDemo) {
            this.size(20.0f, 20.0f);
            return;
        }
        if (vertical) {
            float w = Math.max(16.0f, maxTextW + 4.0f);
            float h = Math.max(20.0f, (float)itemCount * 20.0f);
            this.size(Math.max(18.0f, w), h);
        } else {
            float w = Math.max(20.0f, (float)itemCount * 20.0f);
            float h = 20.0f + (percentA > 0.5f ? 8.0f : 0.0f);
            this.size(w, Math.max(18.0f, h));
        }
    }

    private void refreshDemoArmor() {
        for (int i = 0; i < 4; ++i) {
            Item[] pieces = DEMO_PIECES[i];
            int idx = (int)(Math.random() * (double)pieces.length);
            ItemStack stack = pieces[idx].getDefaultStack();
            if (Math.random() < 0.7 && stack.isDamageable()) {
                int max = stack.getMaxDamage();
                int dmg = (int)(Math.random() * (double)max * 0.8);
                stack.setDamage(dmg);
            }
            this.demoArmor[i] = stack;
        }
    }

    private static float[] nearestEdge(float x, float y, float sw, float sh, boolean vertical) {
        float[][] fArrayArray;
        if (vertical) {
            float[][] fArrayArray2 = new float[4][];
            fArrayArray2[0] = new float[]{-12.0f, y};
            fArrayArray2[1] = new float[]{sw + 12.0f, y};
            fArrayArray2[2] = new float[]{x, -12.0f};
            fArrayArray = fArrayArray2;
            fArrayArray2[3] = new float[]{x, sh + 12.0f};
        } else {
            float[][] fArrayArray3 = new float[4][];
            fArrayArray3[0] = new float[]{x, -12.0f};
            fArrayArray3[1] = new float[]{x, sh + 12.0f};
            fArrayArray3[2] = new float[]{-12.0f, y};
            fArrayArray = fArrayArray3;
            fArrayArray3[3] = new float[]{sw + 12.0f, y};
        }
        float[][] candidates = fArrayArray;
        float best = Float.MAX_VALUE;
        float bx = x;
        float by = y;
        for (float[] c : candidates) {
            float dx = c[0] - x;
            float dy = c[1] - y;
            float d = dx * dx + dy * dy;
            if (!(d < best)) continue;
            best = d;
            bx = c[0];
            by = c[1];
        }
        return new float[]{bx, by};
    }

    private static float lerp(float a, float b, float t) {
        t = MathHelper.clamp((float)t, (float)0.0f, (float)1.0f);
        return a + (b - a) * t;
    }
}

