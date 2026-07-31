package polaris.api.drag.impl;

import java.awt.Color;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.item.ItemConvertible;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import polaris.api.drag.impl.HudPanel;
import polaris.api.module.impl.combat.AuraModule;
import polaris.utils.render.ScissorUtil;
import polaris.utils.render.color.ColorUtil;
import polaris.utils.render.item.RenderItem;
import polaris.utils.render.item.RenderItemOptions;
import polaris.utils.render.ui.Render2D;
import polaris.utils.render.ui.Render2DCoordinateSpace;

public final class TargetHud
extends HudPanel {
    private LivingEntity lastTarget;
    private long lastUpdateTime;
    private float displayedHealth;
    private float displayedAbsorption;
    private float healthBarProgress;
    private float absorptionBarProgress;
    private float animatedHeight = 36.0f;
    private final List<Particle> particles = new ArrayList<Particle>();
    private LivingEntity particleTarget;
    private int prevHurtTime;
    private float prevParticleHealth;
    private static final float WIDTH = 118.0f;
    private static final float HEIGHT = 36.0f;
    private static final float COMPACT_HEIGHT = 26.0f;

    public TargetHud() {
        super("targethud", "TargetHud", 140.0f, 130.0f, 118.0f, 36.0f);
    }

    @Override
    public void render() {
        if (this.mc.player == null || this.mc.world == null) {
            this.contentVisible(false);
            return;
        }
        LivingEntity target = this.target();
        boolean preview = target == null && this.editPreview() && this.mc.player != null;
        boolean hasTarget = target != null || preview;
        float alpha = this.contentAlpha(hasTarget);
        if (alpha <= 0.01f) {
            return;
        }
        if (preview) {
            target = this.mc.player;
        } else if (target != null) {
            this.lastTarget = target;
        } else if (this.lastTarget != null && this.lastTarget.isAlive()) {
            target = this.lastTarget;
        } else if (this.mc.player != null) {
            target = this.mc.player;
        } else {
            return;
        }
        long now = System.currentTimeMillis();
        float delta = Math.min(0.1f, (float)(now - this.lastUpdateTime) / 1000.0f);
        this.lastUpdateTime = now;
        float x = this.drag.x();
        float y = this.drag.y();
        boolean fullLayout = this.hasItems(target) || target.getAbsorptionAmount() > 0.1f;
        float targetHeight = fullLayout ? 36.0f : 26.0f;
        this.animatedHeight += (targetHeight - this.animatedHeight) * delta * 10.0f;
        if (Math.abs(this.animatedHeight - targetHeight) < 0.1f) {
            this.animatedHeight = targetHeight;
        }
        this.size(118.0f, this.animatedHeight);
        int bgAlpha = (int)(230.0f * alpha);
        TargetHud.drawPanel(x, y, 118.0f, this.animatedHeight, bgAlpha, 6.0f);
        this.drawFace(x, y, alpha, fullLayout, target);
        this.updateParticles(target, x, y, fullLayout, delta, preview);
        this.drawParticles(alpha);
        this.drawContent(x, y, alpha, delta, fullLayout, target);
        if (fullLayout && target instanceof PlayerEntity) {
            this.drawArmor(x, y, alpha, target);
        }
    }

    private void drawFace(float x, float y, float alpha, boolean fullLayout, LivingEntity target) {
        float faceSize = fullLayout ? 26.0f : 18.0f;
        float faceX = x + 5.0f;
        float faceY = y + (this.animatedHeight - faceSize) / 2.0f;
        if (target instanceof AbstractClientPlayerEntity) {
            AbstractClientPlayerEntity player = (AbstractClientPlayerEntity)target;
            String texture = player.getSkin().comp_1626().comp_3627().toString();
            int imageAlpha = Math.round(255.0f * alpha);
            float hurtPct = Math.min(1.0f, (float)target.hurtTime / 10.0f);
            int r = 255;
            int g = (int)(255.0f * (1.0f - hurtPct));
            int b = (int)(255.0f * (1.0f - hurtPct));
            int color = new Color(r, g, b, imageAlpha).getRGB();
            Render2D.imageUvNearest(texture, faceX, faceY, faceSize, faceSize, 4.0f, 1.0f, 0.125f, 0.125f, 0.25f, 0.25f, color);
            Render2D.imageUvNearest(texture, faceX, faceY, faceSize, faceSize, 4.0f, 1.0f, 0.625f, 0.125f, 0.75f, 0.25f, color);
        } else {
            String name = target.getName().getString();
            String letter = target instanceof PlayerEntity && !name.isEmpty() ? name.substring(0, 1).toUpperCase() : "?";
            float tw = Render2D.textWidth(TITLE_FONT, letter, 10.0f);
            Render2D.rect(faceX, faceY, faceSize, faceSize, 4.0f, TargetHud.withAlpha(ColorUtil.rgba(128, 128, 128, 24), (int)(255.0f * alpha)));
            Render2D.text(TITLE_FONT, letter, faceX + (faceSize - tw) * 0.5f + 0.5f, faceY + 4.5f, 10.0f, TargetHud.withAlpha(TEXT_COLOR, (int)(255.0f * alpha)));
        }
    }

    private void drawArmor(float x, float y, float alpha, LivingEntity target) {
        ItemStack offHand;
        EquipmentSlot[] armorSlots;
        if (!(target instanceof PlayerEntity)) {
            return;
        }
        PlayerEntity player = (PlayerEntity)target;
        float armorX = x + 36.0f;
        float armorY = y + 6.0f;
        float iconSize = 7.0f;
        float spacing = 2.0f;
        for (EquipmentSlot slot : armorSlots = new EquipmentSlot[]{EquipmentSlot.HEAD, EquipmentSlot.CHEST, EquipmentSlot.LEGS, EquipmentSlot.FEET}) {
            ItemStack stack = player.getEquippedStack(slot);
            if (stack.isEmpty()) continue;
            RenderItem.item(stack, armorX, armorY, iconSize, RenderItemOptions.noDecorations(alpha));
            armorX += iconSize + spacing;
        }
        ItemStack mainHand = player.getEquippedStack(EquipmentSlot.MAINHAND);
        if (!mainHand.isEmpty()) {
            RenderItem.item(mainHand, armorX, armorY, iconSize, RenderItemOptions.noDecorations(alpha));
            armorX += iconSize + spacing;
        }
        if (!(offHand = player.getEquippedStack(EquipmentSlot.OFFHAND)).isEmpty()) {
            RenderItem.item(offHand, armorX, armorY, iconSize, RenderItemOptions.noDecorations(alpha));
        }
    }

    private void drawContent(float x, float y, float alpha, float delta, boolean fullLayout, LivingEntity target) {
        float contentX = x + (float)(fullLayout ? 36 : 28);
        float nameY = y + (float)(fullLayout ? 17 : 8);
        float hp = Math.max(0.0f, target.getHealth());
        float maxHp = Math.max(1.0f, target.getMaxHealth());
        if (maxHp < hp) {
            maxHp = hp;
        }
        float absorp = Math.max(0.0f, target.getAbsorptionAmount());
        this.displayedHealth += (hp - this.displayedHealth) * delta * 5.0f;
        this.displayedAbsorption = absorp;
        String rawName = target.getName().getString();
        if (rawName == null || rawName.trim().isEmpty()) {
            rawName = target.getDisplayName().getString();
        }
        if (rawName == null || rawName.trim().isEmpty()) {
            rawName = "Target";
        }
        String name = rawName.replaceAll("(?i)\u0412\u00a7[0-9A-FK-OR]", "");
        int accentColor = TargetHud.withAlpha(TargetHud.accentColor(), (int)(255.0f * alpha));
        int whiteColor = TargetHud.withAlpha(TEXT_COLOR, (int)(255.0f * alpha));
        int absColor = TargetHud.withAlpha(ColorUtil.rgba(255, 200, 50, 255), (int)(255.0f * alpha));
        float hpXBase = x + 118.0f - 6.0f;
        if (absorp > 0.1f || this.displayedAbsorption > 0.1f) {
            hpStr = String.format("%.1f", Float.valueOf(this.displayedHealth));
            hpW = Render2D.textWidth(TEXT_FONT, hpStr, 6.0f);
            hpXv = hpXBase - hpW;
            hpYv = y + 6.0f;
            Render2D.text(TEXT_FONT, hpStr, hpXv, hpYv + 0.5f, 6.0f, accentColor);
            String absStr = String.format("%.1f", Float.valueOf(this.displayedAbsorption));
            float absW = Render2D.textWidth(TEXT_FONT, absStr, 6.0f);
            float absXv = hpXBase - absW;
            float absYv = nameY + (fullLayout ? 0.5f : 0.0f);
            ItemStack goldenApple = new ItemStack((ItemConvertible)Items.GOLDEN_APPLE);
            float appleIconSize = 7.0f;
            RenderItem.item(goldenApple, absXv - 8.5f, absYv, appleIconSize, RenderItemOptions.noDecorations(alpha));
            Render2D.text(TEXT_FONT, absStr, absXv, absYv + 0.5f, 6.0f, absColor);
        } else {
            hpStr = String.format("%.1f", Float.valueOf(this.displayedHealth));
            hpW = Render2D.textWidth(TEXT_FONT, hpStr, 6.0f);
            hpXv = hpXBase - hpW;
            hpYv = nameY + (fullLayout ? 0.5f : 0.0f);
            Render2D.text(TEXT_FONT, hpStr, hpXv, hpYv + 0.5f, 6.0f, accentColor);
        }
        float sampleW = Render2D.textWidth(TEXT_FONT, "20.0", 6.0f);
        float nameMaxW = hpXBase - sampleW - contentX - 10.0f;
        float nameW = Render2D.textWidth(TEXT_FONT, name, 7.0f);
        if (nameW > nameMaxW) {
            ScissorUtil.push(Render2DCoordinateSpace.toGuiInt(contentX), Render2DCoordinateSpace.toGuiInt(nameY - 2.0f), Render2DCoordinateSpace.toGuiInt(contentX + nameMaxW), Render2DCoordinateSpace.toGuiInt(nameY + 12.0f));
            Render2D.text(TEXT_FONT, name, contentX, nameY, 7.0f, whiteColor);
            ScissorUtil.pop();
        } else {
            Render2D.text(TEXT_FONT, name, contentX, nameY, 7.0f, whiteColor);
        }
        float barX = contentX;
        float barY = y + (float)(fullLayout ? 29 : 18);
        float barWidth = 118.0f - (float)(fullLayout ? 36 : 28) - 6.0f;
        float barHeight = 1.5f;
        Render2D.rect(barX, barY, barWidth, barHeight, 1.0f, TargetHud.withAlpha(BAR_BG, (int)(180.0f * alpha)));
        float hpFrac = Math.min(1.0f, hp / maxHp);
        float absFrac = Math.min(1.0f, absorp / maxHp);
        this.healthBarProgress += (hpFrac - this.healthBarProgress) * delta * 4.0f;
        this.absorptionBarProgress += (absFrac - this.absorptionBarProgress) * delta * 4.0f;
        if (this.healthBarProgress > 0.01f) {
            Render2D.rect(barX, barY, barWidth * Math.min(1.0f, this.healthBarProgress), barHeight, 1.0f, accentColor);
        }
        if (this.absorptionBarProgress > 0.01f) {
            Render2D.rect(barX, barY, barWidth * Math.min(1.0f, this.absorptionBarProgress), barHeight, 1.0f, absColor);
        }
    }

    private void updateParticles(LivingEntity target, float x, float y, boolean fullLayout, float delta, boolean preview) {
        float faceSize = fullLayout ? 26.0f : 18.0f;
        float faceX = x + 5.0f;
        float faceY = y + (this.animatedHeight - faceSize) / 2.0f;
        float cx = faceX + faceSize / 2.0f;
        float cy = faceY + faceSize / 2.0f;
        if (target != this.particleTarget) {
            this.particleTarget = target;
            this.prevHurtTime = target.hurtTime;
            this.prevParticleHealth = TargetHud.particleHealth(target);
        } else {
            float currentHealth = TargetHud.particleHealth(target);
            float damage = Math.max(0.0f, this.prevParticleHealth - currentHealth);
            if (!preview && target.hurtTime > this.prevHurtTime && damage > 0.01f) {
                this.spawnParticles(cx, cy, damage);
            }
            this.prevHurtTime = target.hurtTime;
            this.prevParticleHealth = currentHealth;
        }
        for (int i = this.particles.size() - 1; i >= 0; --i) {
            Particle p = this.particles.get(i);
            p.life -= delta;
            if (p.life <= 0.0f) {
                this.particles.remove(i);
                continue;
            }
            p.x += p.vx * delta;
            p.y += p.vy * delta;
            p.vy += 70.0f * delta;
            p.vx *= 0.92f;
        }
    }

    private static float particleHealth(LivingEntity target) {
        return Math.max(0.0f, target.getHealth()) + Math.max(0.0f, target.getAbsorptionAmount());
    }

    private void spawnParticles(float cx, float cy, float damage) {
        ThreadLocalRandom rng = ThreadLocalRandom.current();
        int count = Math.max(1, Math.min(24, Math.round(damage)));
        int accent = TargetHud.accentColor();
        float baseAngle = rng.nextFloat() * ((float)Math.PI * 2);
        for (int i = 0; i < count; ++i) {
            Particle p = new Particle();
            double angle = (double)baseAngle + (double)i * (Math.PI * 2 / (double)count) + rng.nextDouble(-0.25, 0.25);
            double speed = 24.0 + Math.min(22.0, (double)(damage * 1.5f)) + rng.nextDouble(34.0);
            p.x = cx;
            p.y = cy;
            p.vx = (float)(Math.cos(angle) * speed);
            p.vy = (float)(Math.sin(angle) * speed) - 10.0f;
            p.life = p.maxLife = 0.45f + rng.nextFloat() * 0.4f;
            p.size = (1.0f + rng.nextFloat() * 1.6f + Math.min(0.7f, damage * 0.06f)) * 5.0f;
            p.rgb = rng.nextInt(3) == 0 ? 0xFFFFFF : accent & 0xFFFFFF;
            this.particles.add(p);
        }
        while (this.particles.size() > 80) {
            this.particles.remove(0);
        }
    }

    private void drawParticles(float alpha) {
        if (this.particles.isEmpty()) {
            return;
        }
        for (Particle p : this.particles) {
            float lifeFrac = Math.max(0.0f, p.life / p.maxLife);
            int pAlpha = (int)(255.0f * lifeFrac * alpha);
            if (pAlpha <= 2) continue;
            float s = p.size * (0.5f + 0.5f * lifeFrac);
            int halo = TargetHud.withAlpha(p.rgb, (int)((float)pAlpha * 0.2f));
            int mid = TargetHud.withAlpha(p.rgb, (int)((float)pAlpha * 0.45f));
            int core = TargetHud.withAlpha(0xFFFFFF, (int)((float)pAlpha * 0.95f));
            int coreTint = TargetHud.withAlpha(p.rgb, pAlpha);
            TargetHud.drawGlowCircle(p.x, p.y, s, halo);
            TargetHud.drawGlowCircle(p.x, p.y, s * 0.62f, mid);
            TargetHud.drawGlowCircle(p.x, p.y, s * 0.34f, coreTint);
            TargetHud.drawGlowCircle(p.x, p.y, s * 0.16f, core);
        }
    }

    private static void drawGlowCircle(float cx, float cy, float size, int color) {
        Render2D.rect(cx - size / 2.0f, cy - size / 2.0f, size, size, size / 2.0f, color);
    }

    private LivingEntity target() {
        LivingEntity living;
        if (AuraModule.target != null && AuraModule.target.isAlive()) {
            return AuraModule.target;
        }
        Entity entity2 = this.mc.targetedEntity;
        if (entity2 instanceof LivingEntity && (living = (LivingEntity)entity2).isAlive()) {
            return living;
        }
        return null;
    }

    private boolean hasItems(LivingEntity entity) {
        if (!(entity instanceof PlayerEntity)) {
            return false;
        }
        PlayerEntity player = (PlayerEntity)entity;
        for (EquipmentSlot slot : EquipmentSlot.values()) {
            if (slot.getType() != EquipmentSlot.Type.HUMANOID_ARMOR && slot != EquipmentSlot.MAINHAND && slot != EquipmentSlot.OFFHAND || player.getEquippedStack(slot).isEmpty()) continue;
            return true;
        }
        return false;
    }

    private static final class Particle {
        float x;
        float y;
        float vx;
        float vy;
        float life;
        float maxLife;
        float size;
        int rgb;

        private Particle() {
        }
    }
}

