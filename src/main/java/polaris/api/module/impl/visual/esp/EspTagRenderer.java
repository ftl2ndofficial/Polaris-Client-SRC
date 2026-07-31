package polaris.api.module.impl.visual.esp;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.ItemEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import polaris.api.module.impl.visual.esp.EspColors;
import polaris.api.module.impl.visual.esp.EspGeometry;
import polaris.api.module.impl.visual.esp.EspHealthTracker;
import polaris.api.module.impl.visual.esp.EspVisualRenderer;
import polaris.api.module.impl.visual.esp.PlayerTagResolver;
import polaris.api.module.impl.visual.esp.TagPart;
import polaris.api.module.impl.visual.esp.TagParts;
import polaris.api.settings.impl.MultiModeSetting;
import polaris.utils.render.color.ColorUtil;
import polaris.utils.render.ui.font.FontType;
import polaris.utils.repository.friend.FriendUtils;

public final class EspTagRenderer {
    private final PlayerTagResolver playerTags;
    private final EspHealthTracker healthTracker;
    private final List<TagPart> parts = new ArrayList<TagPart>(12);

    public EspTagRenderer(PlayerTagResolver playerTags, EspHealthTracker healthTracker) {
        this.playerTags = playerTags;
        this.healthTracker = healthTracker;
    }

    /*
     * Unable to fully structure code
     */
    public void drawTag(Entity entity, EspGeometry.ScreenBox box, EspGeometry.ScreenAnchor anchor, boolean includeHealth, float alpha, MultiModeSetting tagElements, MinecraftClient mc, DrawContext graphics) {
        this.parts.clear();
        iconStack = ItemStack.EMPTY;
        roundIcon = false;
        if (entity instanceof ItemEntity) {
            item = (ItemEntity)entity;
            iconStack = stack = item.getStack();
            TagParts.addTagPart(this.parts, FontType.SEMIBOLD, TagParts.clean(stack.getName().getString()), EspColors.TAG_TEXT, 0.0f);
            if (stack.getCount() > 1) {
                TagParts.addTagPart(this.parts, FontType.SEMIBOLD, " x" + stack.getCount(), EspColors.TAG_MUTED, 0.0f);
            }
        } else if (entity instanceof PlayerEntity) {
            player = (PlayerEntity)entity;
            tag = this.playerTags.resolve(player, mc);
            if (tagElements.isSelected("Friend Prefix") && FriendUtils.isFriend((Entity)player)) {
                TagParts.addTagPart(this.parts, FontType.SEMIBOLD, "(F)", ColorUtil.rgba(42, 255, 118, 255), -0.25f);
            }
            TagParts.addTagParts(this.parts, TagParts.withYOffset(tag.voice(), 0.0f));
            if (tagElements.isSelected("Donation")) {
                TagParts.addTagParts(this.parts, TagParts.withYOffset(TagParts.compactToSingleTextPart(tag.donation(), FontType.BOLD, EspColors.TAG_MUTED), -0.5f));
            }
            if (tagElements.isSelected("Prefix")) {
                TagParts.addTagParts(this.parts, TagParts.withYOffset(TagParts.compactToSingleTextPart(tag.prefix(), FontType.SEMIBOLD, EspColors.TAG_MUTED), 0.0f));
            }
            TagParts.addTagParts(this.parts, TagParts.withYOffset(tag.name(), 0.0f));
            if (tagElements.isSelected("Suffix")) {
                TagParts.addTagParts(this.parts, TagParts.withYOffset(tag.suffix(), 0.0f));
            }
            if (includeHealth && tagElements.isSelected("Health")) {
                TagParts.addTagPart(this.parts, FontType.BOLD, this.healthTracker.formatHealth(this.healthTracker.resolveDisplayHealth((LivingEntity)player)), EspVisualRenderer.healthTextColor((LivingEntity)player, this.healthTracker), 0.0f);
            }
        } else {
            TagParts.addTagPart(this.parts, FontType.SEMIBOLD, this.labelFor(entity, false), EspColors.TAG_TEXT, 0.0f);
        }
        if (includeHealth && entity instanceof LivingEntity) {
            living = (LivingEntity)entity;
            if (!(entity instanceof PlayerEntity)) {
                TagParts.addTagPart(this.parts, FontType.SEMIBOLD, " [" + this.healthTracker.formatHealth(this.healthTracker.resolveDisplayHealth(living)) + "HP]", EspColors.TAG_HEALTH, 0.0f);
            }
        }
        if (this.parts.isEmpty() && iconStack.isEmpty()) {
            return;
        }
        if (!(entity instanceof PlayerEntity)) ** GOTO lbl-1000
        player = (PlayerEntity)entity;
        if (tagElements.isSelected("Head")) {
            v0 = player;
        } else lbl-1000:
        // 2 sources

        {
            v0 = null;
        }
        headPlayer = v0;
        EspVisualRenderer.drawTagFrame(headPlayer, this.parts, iconStack, roundIcon, box, anchor, alpha, graphics);
    }

    public void drawHealthBar(EspGeometry.ScreenBox box, LivingEntity entity, float alpha) {
        EspVisualRenderer.drawHealthBar(box, entity, alpha, this.healthTracker);
    }

    public void drawEquipment(PlayerEntity player, EspGeometry.ScreenBox box, EspGeometry.ScreenAnchor anchor, float alpha) {
        EspVisualRenderer.drawEquipment(player, box, anchor, alpha);
    }

    public void drawPotions(LivingEntity entity, EspGeometry.ScreenBox box, float alpha) {
        EspVisualRenderer.drawPotions(entity, box, alpha);
    }

    private String labelFor(Entity entity, boolean includeHealth) {
        PlayerEntity player;
        if (entity instanceof ItemEntity) {
            ItemEntity item = (ItemEntity)entity;
            ItemStack stack = item.getStack();
            String name = TagParts.clean(stack.getName().getString());
            return stack.getCount() > 1 ? name + " x" + stack.getCount() : name;
        }
        Object name = TagParts.clean(entity.getName().getString());
        if (entity instanceof PlayerEntity && FriendUtils.isFriend((Entity)(player = (PlayerEntity)entity))) {
            name = "Friend " + (String)name;
        }
        if (includeHealth && entity instanceof LivingEntity) {
            LivingEntity living = (LivingEntity)entity;
            name = (String)name + " [" + this.healthTracker.formatHealth(this.healthTracker.resolveDisplayHealth(living)) + "HP]";
        }
        return name;
    }
}

