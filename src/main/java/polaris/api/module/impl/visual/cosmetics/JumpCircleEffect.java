package polaris.api.module.impl.visual.cosmetics;

import java.awt.Color;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.MathHelper;
import net.minecraft.client.render.Camera;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.util.math.RotationAxis;
import org.joml.Quaternionfc;
import polaris.IMinecraft;
import polaris.api.events.impl.TickEvent;
import polaris.api.events.impl.WorldRenderEvent;
import polaris.api.settings.Setting;
import polaris.api.settings.impl.BooleanSetting;
import polaris.api.settings.impl.ColorSetting;
import polaris.api.settings.impl.ModeSetting;
import polaris.api.settings.impl.NumberSetting;
import polaris.utils.render.WorldVertex;
import polaris.utils.render.color.ColorUtil;
import polaris.utils.render.pipeline.ClientPipelines;

public final class JumpCircleEffect
implements IMinecraft {
    private static final Identifier[][] TEXTURES = new Identifier[][]{{JumpCircleEffect.id("textures/features/jumpcircle/shtorm1.png"), JumpCircleEffect.id("textures/features/jumpcircle/shtorm2.png"), JumpCircleEffect.id("textures/features/jumpcircle/glow.png")}, {JumpCircleEffect.id("textures/features/jumpcircle/glow.png"), JumpCircleEffect.id("textures/features/jumpcircle/omut2.png"), JumpCircleEffect.id("textures/features/jumpcircle/omut3.png")}, {JumpCircleEffect.id("textures/features/jumpcircle/colso1.png"), JumpCircleEffect.id("textures/features/jumpcircle/omut2.png"), JumpCircleEffect.id("textures/features/jumpcircle/colso3.png")}, {JumpCircleEffect.id("textures/features/jumpcircle/boom1.png"), JumpCircleEffect.id("textures/features/jumpcircle/boom2.png"), JumpCircleEffect.id("textures/features/jumpcircle/glow.png")}};
    private final BooleanSetting enabled = new BooleanSetting("Jump Circle", "Expanding textured ring when you jump.", false);
    private final ModeSetting texture = new ModeSetting("Circle Texture", "Jump circle style.", "Storm", "Storm", "Pool", "Rings", "Explosion");
    private final NumberSetting size = new NumberSetting("Circle Size", "Max circle size.", 1.4, 0.5, 3.0, 0.1);
    private final NumberSetting speed = new NumberSetting("Circle Speed", "Rotation speed.", 4.8, 0.0, 8.0, 0.1);
    private final NumberSetting lifetime = new NumberSetting("Circle Lifetime", "Circle lifetime (ms).", 650.0, 250.0, 1500.0, 50.0);
    private final ModeSetting colorMode = new ModeSetting("Circle Color", "Color mode.", "Rainbow", "Rainbow", "Custom");
    private final ColorSetting customColor = new ColorSetting("Circle Custom Color", "Circle color.", new Color(120, 200, 255, 255));
    private final List<Circle> circles = new ArrayList<Circle>();
    private boolean wasOnGround;
    private Vec3d lastGroundPos;

    public JumpCircleEffect() {
        this.customColor.visibleWhen(() -> (Boolean)this.enabled.getValue() != false && this.colorMode.is("Custom"));
        this.texture.visibleWhen(this.enabled::getValue);
        this.size.visibleWhen(this.enabled::getValue);
        this.speed.visibleWhen(this.enabled::getValue);
        this.lifetime.visibleWhen(this.enabled::getValue);
        this.colorMode.visibleWhen(this.enabled::getValue);
    }

    public List<Setting<?>> settings() {
        return List.of(this.enabled, this.texture, this.size, this.speed, this.lifetime, this.colorMode, this.customColor);
    }

    public boolean isOn() {
        return (Boolean)this.enabled.getValue();
    }

    private static Identifier id(String path) {
        return Identifier.of((String)"cataclysm", (String)path);
    }

    public void onEnable() {
        this.circles.clear();
        this.wasOnGround = JumpCircleEffect.mc.player != null && JumpCircleEffect.mc.player.isOnGround();
        this.lastGroundPos = JumpCircleEffect.mc.player == null ? null : JumpCircleEffect.mc.player.getEntityPos();
    }

    public void onDisable() {
        this.circles.clear();
        this.lastGroundPos = null;
    }

    public void onTick(TickEvent.Post e) {
        if (JumpCircleEffect.mc.player == null || JumpCircleEffect.mc.world == null) {
            return;
        }
        boolean onGround = JumpCircleEffect.mc.player.isOnGround();
        if (onGround) {
            this.lastGroundPos = JumpCircleEffect.mc.player.getEntityPos();
        }
        if (this.wasOnGround && !onGround && JumpCircleEffect.mc.player.getVelocity().y > 0.05) {
            Vec3d spawn = this.lastGroundPos == null ? JumpCircleEffect.mc.player.getEntityPos() : this.lastGroundPos;
            this.circles.add(new Circle(spawn, System.currentTimeMillis()));
        }
        this.wasOnGround = onGround;
    }

    public void onWorldRender(WorldRenderEvent e) {
        if (!((Boolean)this.enabled.getValue()).booleanValue() || this.circles.isEmpty() || JumpCircleEffect.mc.player == null) {
            return;
        }
        long now = System.currentTimeMillis();
        float life = this.lifetime.getFloat();
        Iterator<Circle> it = this.circles.iterator();
        while (it.hasNext()) {
            if (!((float)(now - it.next().born) > life)) continue;
            it.remove();
        }
        if (this.circles.isEmpty()) {
            return;
        }
        Camera camera = JumpCircleEffect.mc.gameRenderer.getCamera();
        Vec3d cam = camera.getCameraPos();
        Identifier[] layers = TEXTURES[this.textureIndex()];
        VertexConsumerProvider.Immediate buf = mc.getBufferBuilders().getEntityVertexConsumers();
        MatrixStack stack = e.getStack();
        for (Identifier tex : layers) {
            RenderLayer type = ClientPipelines.WORLD_PARTICLES_GLOW.apply(tex);
            VertexConsumer vc = buf.getBuffer(type);
            for (Circle c : this.circles) {
                this.drawOne(stack, vc, cam, c, now, life);
            }
            buf.draw(type);
        }
    }

    private void drawOne(MatrixStack stack, VertexConsumer vc, Vec3d cam, Circle c, long now, float life) {
        float t = MathHelper.clamp((float)((float)(now - c.born) / life), (float)0.0f, (float)1.0f);
        float fade = 1.0f - t;
        float radius = MathHelper.lerp((float)t, (float)0.15f, (float)this.size.getFloat());
        float angleDeg = (float)(now - c.born) / 1000.0f * 360.0f * this.speed.getFloat();
        int base = this.baseColor((int)((now - c.born) / 4L));
        int outer = ColorUtil.multAlpha(base, fade * fade * 0.45f);
        int inner = ColorUtil.multAlpha(JumpCircleEffect.shiftHue(base, 0.5f), fade * fade);
        double x = c.pos.x - cam.x;
        double y = c.pos.y + 0.04 - cam.y;
        double z = c.pos.z - cam.z;
        stack.push();
        stack.translate(x, y, z);
        stack.multiply((Quaternionfc)RotationAxis.POSITIVE_X.rotationDegrees(90.0f));
        stack.multiply((Quaternionfc)RotationAxis.POSITIVE_Z.rotationDegrees(angleDeg));
        float h = radius * 1.22f;
        MatrixStack.Entry pose = stack.peek();
        WorldVertex.textured(vc, pose, -h, -h, 0.0f, 0.0f, 0.0f, outer);
        WorldVertex.textured(vc, pose, h, -h, 0.0f, 1.0f, 0.0f, outer);
        WorldVertex.textured(vc, pose, h, h, 0.0f, 1.0f, 1.0f, outer);
        WorldVertex.textured(vc, pose, -h, h, 0.0f, 0.0f, 1.0f, outer);
        float h2 = radius;
        stack.translate(0.0f, 0.0f, -0.002f);
        pose = stack.peek();
        WorldVertex.textured(vc, pose, -h2, -h2, 0.0f, 0.0f, 0.0f, inner);
        WorldVertex.textured(vc, pose, h2, -h2, 0.0f, 1.0f, 0.0f, inner);
        WorldVertex.textured(vc, pose, h2, h2, 0.0f, 1.0f, 1.0f, inner);
        WorldVertex.textured(vc, pose, -h2, h2, 0.0f, 0.0f, 1.0f, inner);
        stack.pop();
    }

    private int textureIndex() {
        return switch ((String)this.texture.getValue()) {
            case "Pool" -> 1;
            case "Rings" -> 2;
            case "Explosion" -> 3;
            default -> 0;
        };
    }

    private int baseColor(int offset) {
        if (this.colorMode.is("Custom")) {
            return this.customColor.getValue().getRGB();
        }
        float hue = (float)((System.currentTimeMillis() + (long)offset) % 3000L) / 3000.0f;
        return Color.HSBtoRGB(hue, 0.7f, 1.0f) | 0xFF000000;
    }

    private static int shiftHue(int color, float amount) {
        float[] hsb = Color.RGBtoHSB(color >> 16 & 0xFF, color >> 8 & 0xFF, color & 0xFF, null);
        hsb[0] = (hsb[0] + amount) % 1.0f;
        return Color.HSBtoRGB(hsb[0], hsb[1], hsb[2]) | 0xFF000000;
    }

    private static final class Circle {
        final Vec3d pos;
        final long born;

        Circle(Vec3d pos, long born) {
            this.pos = pos;
            this.born = born;
        }
    }
}

