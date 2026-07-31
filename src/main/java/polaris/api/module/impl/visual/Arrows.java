package polaris.api.module.impl.visual;

import java.awt.Color;
import java.util.ArrayList;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.Map;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.Vec3d;
import net.minecraft.client.MinecraftClient;
import net.minecraft.util.math.MathHelper;
import net.minecraft.client.gui.screen.ingame.GenericContainerScreen;
import net.minecraft.client.gui.screen.ingame.InventoryScreen;
import net.minecraft.client.option.Perspective;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import polaris.api.events.annotation.SubscribeEvent;
import polaris.api.events.impl.DrawEvent;
import polaris.api.events.types.EventPriority;
import polaris.api.module.Module;
import polaris.api.module.ModuleCategory;
import polaris.api.settings.impl.BooleanSetting;
import polaris.api.settings.impl.ColorSetting;
import polaris.api.settings.impl.NumberSetting;
import polaris.utils.render.animation.Easings;
import polaris.utils.render.animation.SmoothAnimation;
import polaris.utils.render.color.ColorUtil;
import polaris.utils.render.ui.Render2D;
import polaris.utils.repository.friend.FriendUtils;

public final class Arrows
extends Module {
    private static final String ARROW_TEXTURE = "cataclysm:textures/features/arrows.png";
    private final NumberSetting radius = this.register(new NumberSetting("Radius", "Distance from screen center.", 50.0, 30.0, 100.0, 1.0));
    private final NumberSetting arrowSize = this.register(new NumberSetting("Size", "Arrow size (px).", 16.0, 8.0, 28.0, 1.0));
    private final NumberSetting smooth = this.register(new NumberSetting("Smooth", "Angle smoothing.", 14.0, 4.0, 30.0, 0.5));
    private final ColorSetting arrowColor = this.register(new ColorSetting("Color", "Arrow color.", new Color(255, 255, 255, 255)));
    private final ColorSetting friendColor = this.register(new ColorSetting("Friend Color", "Friend arrow color.", new Color(70, 255, 120, 255)));
    private final BooleanSetting ignoreNaked = this.register(new BooleanSetting("Ignore Naked", "Hide players without armor.", true));
    private final BooleanSetting hideOnScreen = this.register(new BooleanSetting("Hide On-Screen", "Fade arrows for on-screen players.", true));
    private final Map<PlayerEntity, ArrowState> states = new IdentityHashMap<PlayerEntity, ArrowState>();
    private final SmoothAnimation radiusAnim = new SmoothAnimation();
    private long lastNs = System.nanoTime();

    public Arrows() {
        super("Arrows", "Direction arrows for nearby players.", ModuleCategory.VISUAL);
        this.radiusAnim.set(50.0);
    }

    @Override
    protected void onDisable() {
        this.states.clear();
    }

    @SubscribeEvent(priority=EventPriority.MONITOR)
    private void onDraw(DrawEvent event) {
        if (Arrows.mc.player == null || Arrows.mc.world == null || Arrows.mc.options.getPerspective() != Perspective.FIRST_PERSON) {
            return;
        }
        if (event.getLayer() != DrawEvent.Layer.GAME || Arrows.mc.options.hudHidden) {
            return;
        }
        long now = System.nanoTime();
        float dt = Math.min(0.05f, (float)(now - this.lastNs) / 1.0E9f);
        this.lastNs = now;
        float extra = 0.0f;
        if (Arrows.mc.currentScreen instanceof InventoryScreen) {
            extra = 80.0f;
        } else if (Arrows.mc.currentScreen instanceof GenericContainerScreen) {
            extra = 100.0f;
        } else if (Arrows.mc.player.isSprinting()) {
            extra = 12.0f;
        }
        float targetRadius = this.radius.getFloat() + extra;
        this.radiusAnim.update();
        this.radiusAnim.run((double)targetRadius, 0.15, Easings.CUBIC_OUT);
        float r = this.radiusAnim.get();
        for (ArrowState st : this.states.values()) {
            st.alive = false;
        }
        float partial = event.getPartialTicks();
        float cx = (float)mc.getWindow().getScaledWidth() * 0.5f;
        float cy = (float)mc.getWindow().getScaledHeight() * 0.5f;
        float size = this.arrowSize.getFloat();
        float lerp = Math.min(1.0f, dt * this.smooth.getFloat());
        float playerYaw = Arrows.mc.player.getYaw();
        ArrayList players = new ArrayList(Arrows.mc.world.getPlayers());
        for (AbstractClientPlayerEntity player : players) {
            if (player == Arrows.mc.player || player.isRemoved() || !player.isAlive() || ((Boolean)this.ignoreNaked.getValue()).booleanValue() && Arrows.isNaked((PlayerEntity)player)) continue;
            float worldAngle = Arrows.yawTo((PlayerEntity)player, partial);
            float targetAngle = MathHelper.wrapDegrees((float)(worldAngle - playerYaw));
            ArrowState st = this.states.computeIfAbsent((PlayerEntity)player, p -> new ArrowState(targetAngle));
            st.alive = true;
            st.player = player;
            float delta = MathHelper.wrapDegrees((float)(targetAngle - st.angle));
            st.angle += delta * lerp;
            st.angle = MathHelper.wrapDegrees((float)st.angle);
            float screenAngle = st.angle - 90.0f;
            boolean onScreen = this.isRoughlyInFront((PlayerEntity)player, partial);
            st.targetAlpha = (Boolean)this.hideOnScreen.getValue() != false && onScreen ? 0.0f : 1.0f;
            st.alpha += (st.targetAlpha - st.alpha) * Math.min(1.0f, dt * 12.0f);
            st.screenAngle = screenAngle;
        }
        Iterator<Map.Entry<PlayerEntity, ArrowState>> it = this.states.entrySet().iterator();
        while (it.hasNext()) {
            ArrowState st = it.next().getValue();
            if (st.alive) continue;
            st.alpha += (0.0f - st.alpha) * Math.min(1.0f, dt * 10.0f);
            if (!(st.alpha <= 0.02f)) continue;
            it.remove();
        }
        for (ArrowState st : this.states.values()) {
            if (st.alpha <= 0.02f) continue;
            float drawAngle = st.angle;
            float rad = (float)Math.toRadians(drawAngle);
            float x = cx + MathHelper.sin((double)rad) * r;
            float y = cy - MathHelper.cos((double)rad) * r;
            int base = FriendUtils.isFriend((Entity)st.player) ? this.friendColor.getValue().getRGB() : this.arrowColor.getValue().getRGB();
            int col = ColorUtil.multAlpha(base, st.alpha);
            int glow = ColorUtil.multAlpha(base, st.alpha * 0.35f);
            float glowSize = size * 1.3f;
            float rot = drawAngle;
            Render2D.image(ARROW_TEXTURE, x - glowSize * 0.5f, y - glowSize * 0.5f, glowSize, 0.0f, rot, x, y, glow);
            Render2D.image(ARROW_TEXTURE, x - size * 0.5f, y - size * 0.5f, size, 0.0f, rot, x, y, col);
        }
    }

    private static float yawTo(PlayerEntity entity, float partial) {
        double dx = MathHelper.lerp((double)partial, (double)entity.lastX, (double)entity.getX()) - MathHelper.lerp((double)partial, (double)Arrows.mcPlayerXo(), (double)Arrows.mcPlayerX());
        double dz = MathHelper.lerp((double)partial, (double)entity.lastZ, (double)entity.getZ()) - MathHelper.lerp((double)partial, (double)Arrows.mcPlayerZo(), (double)Arrows.mcPlayerZ());
        return (float)(-(Math.atan2(dx, dz) * 57.29577951308232));
    }

    private static double mcPlayerX() {
        return MinecraftClient.getInstance().player.getX();
    }

    private static double mcPlayerZ() {
        return MinecraftClient.getInstance().player.getZ();
    }

    private static double mcPlayerXo() {
        return MinecraftClient.getInstance().player.lastX;
    }

    private static double mcPlayerZo() {
        return MinecraftClient.getInstance().player.lastZ;
    }

    private boolean isRoughlyInFront(PlayerEntity player, float partial) {
        Vec3d to;
        Vec3d eye = Arrows.mc.player.getCameraPosVec(partial);
        Vec3d look = Arrows.mc.player.getRotationVec(partial);
        return look.dotProduct(to = player.getCameraPosVec(partial).subtract(eye).normalize()) > 0.55;
    }

    private static boolean isNaked(PlayerEntity player) {
        for (EquipmentSlot slot : new EquipmentSlot[]{EquipmentSlot.HEAD, EquipmentSlot.CHEST, EquipmentSlot.LEGS, EquipmentSlot.FEET}) {
            ItemStack stack = player.getEquippedStack(slot);
            if (stack == null || stack.isEmpty()) continue;
            return false;
        }
        return true;
    }

    private static final class ArrowState {
        PlayerEntity player;
        float angle;
        float screenAngle;
        float alpha;
        float targetAlpha = 1.0f;
        boolean alive;

        ArrowState(float angle) {
            this.angle = angle;
            this.alpha = 0.0f;
        }
    }
}

