package polaris.api.module.impl.visual.esp;

import java.util.List;
import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.Identifier;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.util.math.MathHelper;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import polaris.api.module.impl.visual.esp.EspGeometry;
import polaris.api.module.impl.visual.esp.EspHealthTracker;
import polaris.api.module.impl.visual.esp.TagPart;
import polaris.utils.render.Render3D;
import polaris.utils.render.color.ColorUtil;
import polaris.utils.render.item.RenderItem;
import polaris.utils.render.item.RenderItemOptions;
import polaris.utils.render.ui.Render2D;
import polaris.utils.render.ui.font.FontType;

public final class EspVisualRenderer {
    private EspVisualRenderer() {
    }

    public static void draw2DBox(EspGeometry.ScreenBox box, int color, float alpha) {
        float x = EspVisualRenderer.roundHalf((float)box.minX());
        float y = EspVisualRenderer.roundHalf((float)box.minY());
        float width = Math.max(2.0f, EspVisualRenderer.roundHalf((float)box.width()));
        float height = Math.max(2.0f, EspVisualRenderer.roundHalf((float)box.height()));
        float length = Math.max(5.0f, Math.min(Math.min(width * 0.34f, height * 0.22f), 18.0f));
        EspVisualRenderer.drawCornerSegments(x, y, width, height, length, 3.1f, ColorUtil.rgba(0, 0, 0, Math.round(155.0f * alpha)));
        EspVisualRenderer.drawCornerSegments(x, y, width, height, length, 1.35f, ColorUtil.multAlpha(color, alpha));
    }

    public static void draw3DCornerBox(Box box, int color, float width) {
        double lenX = Math.max(0.08, Math.min(box.getLengthX() * 0.38, 0.34));
        double lenY = Math.max(0.18, Math.min(box.getLengthY() * 0.22, 0.48));
        double lenZ = Math.max(0.08, Math.min(box.getLengthZ() * 0.38, 0.34));
        int renderColor = ColorUtil.multAlpha(color, 0.92f);
        for (int xi = 0; xi < 2; ++xi) {
            for (int yi = 0; yi < 2; ++yi) {
                for (int zi = 0; zi < 2; ++zi) {
                    double x = xi == 0 ? box.minX : box.maxX;
                    double y = yi == 0 ? box.minY : box.maxY;
                    double z = zi == 0 ? box.minZ : box.maxZ;
                    double dx = xi == 0 ? lenX : -lenX;
                    double dy = yi == 0 ? lenY : -lenY;
                    double dz = zi == 0 ? lenZ : -lenZ;
                    Vec3d corner = new Vec3d(x, y, z);
                    Render3D.drawLineOverlay(corner, new Vec3d(x + dx, y, z), renderColor, width);
                    Render3D.drawLineOverlay(corner, new Vec3d(x, y + dy, z), renderColor, width);
                    Render3D.drawLineOverlay(corner, new Vec3d(x, y, z + dz), renderColor, width);
                }
            }
        }
    }

    public static float resolve3DLineWidth(MinecraftClient mc, Box box) {
        double distance = mc.gameRenderer.getCamera().getCameraPos().distanceTo(box.getCenter());
        return (float)MathHelper.clamp((double)(2.4 - distance * 0.012), (double)1.05, (double)2.4);
    }

    public static void drawTagFrame(PlayerEntity player, List<TagPart> parts, ItemStack iconStack, boolean roundIcon, EspGeometry.ScreenBox box, EspGeometry.ScreenAnchor anchor, float alpha, DrawContext graphics) {
        boolean playerTag = player != null;
        float textSize = 6.0f;
        float textWidth = 0.0f;
        for (TagPart part : parts) {
            textWidth += Render2D.textWidth(part.font(), part.text(), textSize);
        }
        boolean hasIcon = !iconStack.isEmpty();
        boolean hasHead = playerTag;
        float headSize = hasHead ? 8.0f : 0.0f;
        float headGap = hasHead && !parts.isEmpty() ? 3.2f : 0.0f;
        float iconSize = hasIcon ? 9.0f : 0.0f;
        float iconBgSize = hasIcon ? iconSize + 3.0f : 0.0f;
        float iconGap = hasIcon && !parts.isEmpty() ? 2.8f : 0.0f;
        float paddingX = 3.2f;
        float paddingY = 1.8f;
        float height = Math.max(textSize + paddingY * 2.0f + 1.0f, Math.max(hasIcon ? iconBgSize + 2.0f : 0.0f, hasHead ? headSize + 2.0f : 0.0f));
        float totalWidth = textWidth + headSize + headGap + iconBgSize + iconGap;
        double anchorX = anchor != null ? anchor.x() : box.centerX();
        double anchorY = anchor != null ? anchor.y() : box.minY();
        float x = (float)(anchorX - (double)(totalWidth * 0.5f));
        float y = (float)anchorY - height - 1.0f + 0.0f;
        float backgroundX = x - (hasIcon && parts.isEmpty() ? 0.0f : paddingX);
        float backgroundWidth = totalWidth + (hasIcon && parts.isEmpty() ? 0.0f : paddingX * 2.0f);
        Render2D.rect(backgroundX, y - 1.0f, backgroundWidth, height + 2.0f, 3.0f, ColorUtil.rgba(0, 0, 0, Math.round(185.0f * alpha)));
        float drawX = x;
        if (hasHead) {
            EspVisualRenderer.drawPlayerHead(graphics, player, drawX, y + (height - headSize) * 0.5f + 0.0f, headSize, alpha);
            drawX += headSize + headGap;
        }
        if (hasIcon) {
            float iconBgX = drawX;
            float iconBgY = y + (height - iconBgSize) * 0.5f + 0.0f;
            if (roundIcon) {
                Render2D.rect(iconBgX, iconBgY, iconBgSize, iconBgSize, iconBgSize * 0.5f, ColorUtil.rgba(22, 22, 22, Math.round(170.0f * alpha)));
            }
            RenderItem.item(iconStack, iconBgX + 1.5f, iconBgY + 1.5f, iconSize, RenderItemOptions.noDecorations(alpha));
            drawX += iconBgSize + iconGap;
        }
        float textY = y + (height - textSize) * 0.5f - 0.75f;
        for (TagPart part : parts) {
            Render2D.text(part.font(), part.text(), drawX, textY + 0.0f + part.yOffset(), textSize, ColorUtil.multAlpha(part.color(), alpha));
            drawX += Render2D.textWidth(part.font(), part.text(), textSize);
        }
    }

    public static void drawCompactItemTag(List<ItemTagRow> rows, double anchorX, double anchorY, float alpha, DrawContext graphics) {
        if (rows == null || rows.isEmpty()) {
            return;
        }
        float textSize = 6.2f;
        float rowHeight = 11.0f;
        float iconSize = 8.5f;
        float iconGap = 3.0f;
        float paddingX = 4.2f;
        float paddingY = 3.0f;
        float countGap = 4.0f;
        float nameWidth = 0.0f;
        float countWidth = 0.0f;
        for (ItemTagRow row : rows) {
            nameWidth = Math.max(nameWidth, Render2D.textWidth(FontType.SEMIBOLD, row.name(), textSize));
            countWidth = Math.max(countWidth, Render2D.textWidth(FontType.SEMIBOLD, EspVisualRenderer.compactCount(row.count()), textSize));
        }
        float width = paddingX * 2.0f + iconSize + iconGap + nameWidth + countGap + countWidth;
        float height = paddingY * 2.0f + (float)rows.size() * rowHeight;
        float x = (float)anchorX - width * 0.5f;
        float y = (float)anchorY - height - 2.0f + 0.0f;
        Render2D.rect(x, y, width, height, 3.0f, ColorUtil.rgba(0, 0, 0, Math.round(185.0f * alpha)));
        RenderItemOptions itemOptions = RenderItemOptions.noDecorations(alpha);
        float rowY = y + paddingY;
        for (ItemTagRow row : rows) {
            float iconY = rowY + (rowHeight - iconSize) * 0.5f;
            RenderItem.item(row.stack(), x + paddingX, iconY, iconSize, itemOptions);
            float textY = rowY + (rowHeight - textSize) * 0.5f - 0.65f;
            float textX = x + paddingX + iconSize + iconGap;
            Render2D.text(FontType.SEMIBOLD, row.name(), textX, textY, textSize, ColorUtil.rgba(245, 245, 245, Math.round(255.0f * alpha)));
            String count = EspVisualRenderer.compactCount(row.count());
            float rowCountWidth = Render2D.textWidth(FontType.SEMIBOLD, count, textSize);
            Render2D.text(FontType.SEMIBOLD, count, x + width - paddingX - rowCountWidth, textY, textSize, ColorUtil.rgba(165, 165, 165, Math.round(245.0f * alpha)));
            rowY += rowHeight;
        }
    }

    public static void drawHealthBar(EspGeometry.ScreenBox box, LivingEntity entity, float alpha, EspHealthTracker healthTracker) {
        float health = healthTracker.resolveDisplayHealth(entity);
        float maxHealth = Math.max(1.0f, entity.getMaxHealth() + entity.getAbsorptionAmount());
        maxHealth = Math.max(maxHealth, health);
        float progress = Math.clamp(health / maxHealth, 0.0f, 1.0f);
        float x = (float)box.minX() - 4.6f;
        float y = (float)box.minY();
        float height = (float)box.height();
        float fillHeight = Math.max(1.0f, height * progress);
        int healthColor = ColorUtil.lerpColor(ColorUtil.rgba(255, 70, 70, 240), ColorUtil.rgba(80, 255, 120, 240), progress);
        Render2D.rect(x, y, 2.1f, height, 1.0f, ColorUtil.rgba(0, 0, 0, Math.round(135.0f * alpha)));
        Render2D.rect(x, y + height - fillHeight, 2.1f, fillHeight, 1.0f, ColorUtil.multAlpha(healthColor, alpha));
    }

    public static int healthTextColor(LivingEntity entity, EspHealthTracker healthTracker) {
        float health = healthTracker.resolveDisplayHealth(entity);
        float maxHealth = Math.max(1.0f, entity.getMaxHealth() + entity.getAbsorptionAmount());
        maxHealth = Math.max(maxHealth, health);
        return ColorUtil.lerpColor(ColorUtil.rgba(255, 70, 70, 255), ColorUtil.rgba(70, 255, 115, 255), Math.clamp(health / maxHealth, 0.0f, 1.0f));
    }

    public static void drawEquipment(PlayerEntity player, EspGeometry.ScreenBox box, EspGeometry.ScreenAnchor anchor, float alpha) {
        ItemStack mainHand;
        ItemStack boots;
        ItemStack leggings;
        ItemStack chestplate;
        ItemStack helmet;
        ItemStack offhand = player.getOffHandStack();
        int itemCount = EspVisualRenderer.equipmentCount(offhand, helmet = player.getEquippedStack(EquipmentSlot.HEAD), chestplate = player.getEquippedStack(EquipmentSlot.CHEST), leggings = player.getEquippedStack(EquipmentSlot.LEGS), boots = player.getEquippedStack(EquipmentSlot.FEET), mainHand = player.getMainHandStack());
        if (itemCount == 0) {
            return;
        }
        float totalWidth = (float)itemCount * 10.0f + (float)(itemCount - 1) * 1.4f;
        double anchorX = anchor != null ? anchor.x() : box.centerX();
        double anchorY = anchor != null ? anchor.y() : box.minY();
        float x = (float)(anchorX - (double)(totalWidth * 0.5f));
        float y = (float)anchorY - 27.0f;
        RenderItemOptions options = RenderItemOptions.decorated(alpha);
        x = EspVisualRenderer.drawEquipmentItem(offhand, x, y, options);
        x = EspVisualRenderer.drawEquipmentItem(helmet, x, y, options);
        x = EspVisualRenderer.drawEquipmentItem(chestplate, x, y, options);
        x = EspVisualRenderer.drawEquipmentItem(leggings, x, y, options);
        x = EspVisualRenderer.drawEquipmentItem(boots, x, y, options);
        EspVisualRenderer.drawEquipmentItem(mainHand, x, y, options);
    }

    public static void drawPotions(LivingEntity entity, EspGeometry.ScreenBox box, float alpha) {
        if (entity.getStatusEffects().isEmpty()) {
            return;
        }
        float x = (float)box.maxX() + 4.0f;
        float y = (float)box.minY() + 1.0f;
        int shown = 0;
        for (StatusEffectInstance effect : entity.getStatusEffects()) {
            if (shown >= 5) break;
            Render2D.effectIcon(effect, x, y - 0.4f, 7.0f, ColorUtil.rgba(255, 255, 255, Math.round(235.0f * alpha)));
            Render2D.text(FontType.SEMIBOLD, EspVisualRenderer.effectText(effect), x + 8.2f, y + 0.1f, 5.8f, ColorUtil.rgba(235, 235, 235, Math.round(230.0f * alpha)));
            y += 8.5f;
            ++shown;
        }
    }

    private static void drawPlayerHead(DrawContext graphics, PlayerEntity player, float x, float y, float size, float alpha) {
        AbstractClientPlayerEntity clientPlayer;
        block3: {
            block2: {
                if (graphics == null || !(player instanceof AbstractClientPlayerEntity)) break block2;
                clientPlayer = (AbstractClientPlayerEntity)player;
                if (!(size <= 0.0f) && !(alpha <= 0.0f)) break block3;
            }
            return;
        }
        Identifier skinTexture = clientPlayer.getSkin().comp_1626().comp_3627();
        String texture = skinTexture.toString();
        int color = ColorUtil.rgba(255, 255, 255, Math.round(255.0f * Math.clamp(alpha, 0.0f, 1.0f)));
        Render2D.imageUvNearest(texture, x, y, size, size, 2.0f, 1.0f, 0.125f, 0.125f, 0.25f, 0.25f, color);
        Render2D.imageUvNearest(texture, x, y, size, size, 2.0f, 1.0f, 0.625f, 0.125f, 0.75f, 0.25f, color);
    }

    private static String compactCount(int count) {
        return count > 1 ? "x" + count : "x1";
    }

    private static String effectText(StatusEffectInstance effect) {
        String name = ((StatusEffect)effect.getEffectType().comp_349()).getName().getString();
        int level = effect.getAmplifier() + 1;
        return name + (String)(level > 1 ? " " + level : "") + " " + EspVisualRenderer.formatDuration(effect.getDuration());
    }

    private static String formatDuration(int ticks) {
        if (ticks < 0 || ticks >= 72000) {
            return "**:**";
        }
        int seconds = Math.max(0, ticks / 20);
        return seconds / 60 + ":" + (seconds % 60 < 10 ? "0" : "") + seconds % 60;
    }

    private static int equipmentCount(ItemStack offhand, ItemStack helmet, ItemStack chestplate, ItemStack leggings, ItemStack boots, ItemStack mainHand) {
        int count = 0;
        if (!offhand.isEmpty()) {
            ++count;
        }
        if (!helmet.isEmpty()) {
            ++count;
        }
        if (!chestplate.isEmpty()) {
            ++count;
        }
        if (!leggings.isEmpty()) {
            ++count;
        }
        if (!boots.isEmpty()) {
            ++count;
        }
        if (!mainHand.isEmpty()) {
            ++count;
        }
        return count;
    }

    private static float drawEquipmentItem(ItemStack stack, float x, float y, RenderItemOptions options) {
        if (!stack.isEmpty()) {
            RenderItem.item(stack, x, y, 8.0f, options);
            return x + 11.4f;
        }
        return x;
    }

    private static void drawCornerSegments(float x, float y, float width, float height, float length, float thickness, int color) {
        float right = x + width;
        float bottom = y + height;
        float half = thickness * 0.5f;
        Render2D.rect(x - half, y - half, length, thickness, 0.0f, color);
        Render2D.rect(x - half, y - half, thickness, length, 0.0f, color);
        Render2D.rect(right - length + half, y - half, length, thickness, 0.0f, color);
        Render2D.rect(right - half, y - half, thickness, length, 0.0f, color);
        Render2D.rect(x - half, bottom - half, length, thickness, 0.0f, color);
        Render2D.rect(x - half, bottom - length + half, thickness, length, 0.0f, color);
        Render2D.rect(right - length + half, bottom - half, length, thickness, 0.0f, color);
        Render2D.rect(right - half, bottom - length + half, thickness, length, 0.0f, color);
    }

    private static float roundHalf(float value) {
        return (float)Math.round(value * 2.0f) / 2.0f;
    }

    public record ItemTagRow(ItemStack stack, String name, int count) {
    }
}

