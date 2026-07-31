package polaris.api.drag.impl;

import java.awt.Color;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.world.GameMode;
import net.minecraft.text.Text;
import net.minecraft.scoreboard.Team;
import net.minecraft.client.network.PlayerListEntry;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import polaris.api.drag.impl.HudPanel;
import polaris.utils.render.animation.Easings;
import polaris.utils.render.animation.SmoothAnimation;
import polaris.utils.render.color.ColorUtil;
import polaris.utils.render.ui.Render2D;
import polaris.utils.repository.staff.StaffUtils;

public final class Staff
extends HudPanel {
    private static final float FACE_SIZE = 10.0f;
    private static final float ROW_HEIGHT = 16.0f;
    private static final float HEADER_HEIGHT = 20.0f;
    private static final float PANEL_ANIM = 0.3f;
    private final Map<String, StaffInfo> staffMap = new LinkedHashMap<String, StaffInfo>();
    private final Map<String, Float> staffAnimations = new LinkedHashMap<String, Float>();
    private final Set<String> activeStaffIds = new HashSet<String>();
    private long lastUpdateTime = System.currentTimeMillis();
    private float animatedWidth = 120.0f;
    private float animatedHeight = 20.0f;
    private final SmoothAnimation panelAnimation = new SmoothAnimation();

    public Staff() {
        super("staff", "Staff", 300.0f, 150.0f, 140.0f, 20.0f);
    }

    @Override
    public void render() {
        if (!this.selected()) {
            this.contentVisible(false);
            return;
        }
        StaffState state = this.logics();
        if (state == null) {
            return;
        }
        this.renderStaff(state);
    }

    private StaffState logics() {
        if (this.mc.player == null || this.mc.world == null) {
            this.staffMap.clear();
            this.activeStaffIds.clear();
            this.contentVisible(false);
            return null;
        }
        this.activeStaffIds.clear();
        if (this.mc.getNetworkHandler() != null) {
            for (PlayerListEntry entry : this.mc.getNetworkHandler().getPlayerList()) {
                StaffInfo info;
                Object displayStr;
                Text displayName;
                String name = entry.getProfile().name();
                String prefix = "";
                Team team = entry.getScoreboardTeam();
                if (team != null) {
                    prefix = team.getDisplayName().getString().toLowerCase();
                }
                if ((displayName = entry.getDisplayName()) != null && this.isStaffPrefix((String)(displayStr = displayName.getString().toLowerCase()))) {
                    this.activeStaffIds.add(name);
                    String role = this.detectRole((String)displayStr);
                    Color color = this.detectRoleColor((String)displayStr);
                    String status = "\u0418\u0413\u0420\u0410\u0415\u0422";
                    Color statusColor = new Color(50, 200, 50);
                    GameMode gameMode = entry.getGameMode();
                    if (gameMode != null && gameMode == GameMode.SPECTATOR) {
                        status = "\u0421\u041f\u0415\u041a";
                        statusColor = new Color(255, 75, 75);
                    }
                    String skin = this.skin(null, entry, name);
                    if (!this.staffMap.containsKey(name)) {
                        this.staffMap.put(name, new StaffInfo(name, role, color, skin, status, statusColor));
                    } else {
                        info = this.staffMap.get(name);
                        info.skin = skin;
                        info.status = status;
                        info.statusColor = statusColor;
                        info.role = role;
                        info.roleColor = color;
                    }
                    this.staffAnimations.putIfAbsent(name, Float.valueOf(0.0f));
                }
                displayStr = StaffUtils.getStaffNames().iterator();
                while (displayStr.hasNext()) {
                    Iterator staff = (String)displayStr.next();
                    String string = StaffUtils.normalizeName((String)((Object)staff)).toLowerCase();
                    if (!StaffUtils.normalizeName(name).toLowerCase().equals(string)) continue;
                    this.activeStaffIds.add(name);
                    String skin = this.skin(null, entry, name);
                    String status = "Active";
                    Color statusColor = new Color(50, 200, 50);
                    GameMode gameMode = entry.getGameMode();
                    if (gameMode != null && gameMode == GameMode.SPECTATOR) {
                        status = "\u0421\u041f\u0415\u041a";
                        statusColor = new Color(255, 75, 75);
                    }
                    if (!this.staffMap.containsKey(name)) {
                        this.staffMap.put(name, new StaffInfo(name, "Staff", new Color(150, 150, 150), skin, status, statusColor));
                    } else {
                        info = this.staffMap.get(name);
                        info.skin = skin;
                        info.status = status;
                        info.statusColor = statusColor;
                    }
                    this.staffAnimations.putIfAbsent(name, Float.valueOf(0.0f));
                }
            }
        }
        boolean hasActiveStaff = !this.activeStaffIds.isEmpty() || !this.staffAnimations.isEmpty();
        boolean preview = !hasActiveStaff && this.editPreview();
        this.panelAnimation.update();
        this.panelAnimation.run(hasActiveStaff || preview ? 1.0 : 0.0, 0.3f, hasActiveStaff || preview ? Easings.EXPO_OUT : Easings.EXPO_IN, true);
        float alpha = this.panelAnimation.get();
        this.contentVisible(hasActiveStaff || preview || alpha > 0.01f);
        if (alpha <= 0.0f && !this.panelAnimation.isAlive() && !hasActiveStaff && !preview) {
            return null;
        }
        long currentTime = System.currentTimeMillis();
        float deltaTime = (float)(currentTime - this.lastUpdateTime) / 1000.0f;
        this.lastUpdateTime = currentTime;
        deltaTime = Math.min(deltaTime, 0.1f);
        ArrayList<String> toRemove = new ArrayList<String>();
        for (Map.Entry entry : this.staffAnimations.entrySet()) {
            float speed;
            float targetAnim;
            String id = (String)entry.getKey();
            float currentAnim = ((Float)entry.getValue()).floatValue();
            float newAnim = Staff.smooth(currentAnim, targetAnim = this.activeStaffIds.contains(id) ? 1.0f : 0.0f, deltaTime, speed = targetAnim > currentAnim ? 11.0f : 8.5f);
            if (Math.abs(newAnim - targetAnim) < 0.01f) {
                newAnim = targetAnim;
            }
            if (newAnim <= 0.01f && targetAnim == 0.0f) {
                toRemove.add(id);
                continue;
            }
            this.staffAnimations.put(id, Float.valueOf(newAnim));
        }
        for (String string : toRemove) {
            this.staffAnimations.remove(string);
            this.staffMap.remove(string);
        }
        float x = this.drag.x();
        float f = this.drag.y();
        float targetWidth = 120.0f;
        float contentRows = 0.0f;
        if (preview) {
            contentRows = 1.0f;
            float roleW = Math.max(26.0f, Render2D.textWidth(TEXT_FONT, "\u0425\u0435\u043b\u043f\u0435\u0440", 5.5f) + 8.0f);
            float nameWidth = Render2D.textWidth(TEXT_FONT, "Toffixxx ", 7.0f);
            float statusWidth = Render2D.textWidth(TEXT_FONT, "\u0418\u0413\u0420\u0410\u0415\u0422", 5.5f) + 14.0f;
            targetWidth = Math.max(8.0f + roleW + 6.0f + 10.0f + 5.0f + nameWidth + 8.0f + statusWidth + 8.0f, targetWidth);
        } else {
            for (Map.Entry<String, Float> entry : this.staffAnimations.entrySet()) {
                StaffInfo info;
                float anim = entry.getValue().floatValue();
                if (anim <= 0.0f || (info = this.staffMap.get(entry.getKey())) == null) continue;
                contentRows += anim;
                float roleW = 26.0f;
                if (info.role != null) {
                    roleW = Math.max(roleW, Render2D.textWidth(TEXT_FONT, info.role, 5.5f) + 8.0f);
                }
                float nameWidth = Render2D.textWidth(TEXT_FONT, info.name, 7.0f);
                float statusWidth = Render2D.textWidth(TEXT_FONT, info.status, 5.5f) + 14.0f;
                float rowWidth = 8.0f + roleW + 6.0f + 10.0f + 5.0f + nameWidth + 8.0f + statusWidth + 8.0f;
                targetWidth = Math.max(rowWidth, targetWidth);
            }
        }
        float targetHeight = 20.0f + contentRows * 16.0f + 4.0f;
        this.animatedWidth = Staff.smooth(this.animatedWidth, targetWidth, deltaTime, 8.0f);
        this.animatedHeight = Staff.smooth(this.animatedHeight, targetHeight, deltaTime, 8.0f);
        if (Math.abs(this.animatedWidth - targetWidth) < 0.3f) {
            this.animatedWidth = targetWidth;
        }
        if (Math.abs(this.animatedHeight - targetHeight) < 0.3f) {
            this.animatedHeight = targetHeight;
        }
        this.size(this.animatedWidth, this.animatedHeight);
        return new StaffState(preview, alpha, x, f, this.animatedWidth, this.animatedHeight);
    }

    private void renderStaff(StaffState state) {
        float x = state.x;
        float y = state.y;
        float w = state.width;
        float h = state.height;
        int bgAlpha = (int)(255.0f * state.alpha);
        Staff.drawPanel(x, y, w, h, bgAlpha, 5.0f);
        Staff.drawIosIndicator(x, y, w, h, bgAlpha);
        Staff.drawPanelHeader(x, y, w, "\u041f\u0435\u0440\u0441\u043e\u043d\u0430\u043b", "c", bgAlpha);
        float rowY = y + 20.0f;
        if (state.preview) {
            String defaultSkin = this.defaultSkin("Moderator");
            this.drawStaffRow(x, rowY, this.animatedWidth, "\u0425\u0435\u043b\u043f\u0435\u0440", new Color(100, 100, 255), defaultSkin, "Toffixxx ", "\u0418\u0413\u0420\u0410\u0415\u0422", new Color(50, 200, 50), 1.0f, (int)(255.0f * state.alpha));
        } else {
            for (Map.Entry<String, Float> entry : this.staffAnimations.entrySet()) {
                StaffInfo info;
                float anim = entry.getValue().floatValue();
                if (anim <= 0.0f || (info = this.staffMap.get(entry.getKey())) == null) continue;
                int rowAlpha = (int)(255.0f * anim * state.alpha);
                float slide = (1.0f - anim) * -16.0f;
                float lift = Staff.rowAppearLift(anim);
                this.drawStaffRow(x + slide, rowY + lift, this.animatedWidth, info.role, info.roleColor, info.skin, info.name, info.status, info.statusColor, anim, rowAlpha);
                rowY += anim * 16.0f;
            }
        }
    }

    private void drawStaffRow(float x, float rowY, float width, String role, Color roleColor, String skin, String name, String status, Color statusColor, float animation, int alpha) {
        float centerY = rowY + 8.0f;
        int textColor = Staff.withAlpha(TEXT_COLOR, alpha);
        float pad = 8.0f;
        float gap = 6.0f;
        float gapName = 5.0f;
        float roleW = 26.0f;
        if (role != null) {
            roleW = Math.max(roleW, Render2D.textWidth(TEXT_FONT, role, 5.5f) + 8.0f);
        }
        float roleX = x + 8.0f;
        float faceX = roleX + roleW + 6.0f;
        float nameX = faceX + 10.0f + 5.0f;
        String cleanName = name == null || name.isEmpty() ? "\u0418\u0433\u0440\u043e\u043a" : name;
        float statusW = Render2D.textWidth(TEXT_FONT, status, 5.5f) + 14.0f;
        float statusX = x + width - statusW - 8.0f;
        Render2D.text(TEXT_FONT, cleanName, nameX, centerY - 3.0f, 7.0f, textColor);
        int roleBgAlpha = (int)((float)alpha * 0.22f);
        int roleBgColor = role != null ? new Color(roleColor.getRed(), roleColor.getGreen(), roleColor.getBlue(), roleBgAlpha).getRGB() : new Color(50, 50, 55, (int)((float)alpha * 0.4f)).getRGB();
        Render2D.rect(roleX, centerY - 4.5f, roleW, 9.0f, 2.5f, roleBgColor);
        if (role != null) {
            float roleTextW = Render2D.textWidth(TEXT_FONT, role, 5.5f);
            Render2D.text(TEXT_FONT, role, roleX + (roleW - roleTextW) / 2.0f, centerY - 3.0f, 5.5f, new Color(roleColor.getRed(), roleColor.getGreen(), roleColor.getBlue(), alpha).getRGB());
        }
        int statusBgAlpha = (int)((float)alpha * 0.18f);
        Render2D.rect(statusX, centerY - 4.5f, statusW, 9.0f, 2.5f, new Color(statusColor.getRed(), statusColor.getGreen(), statusColor.getBlue(), statusBgAlpha).getRGB());
        Render2D.rect(statusX + 4.0f, centerY - 1.5f, 3.0f, 3.0f, 1.5f, new Color(statusColor.getRed(), statusColor.getGreen(), statusColor.getBlue(), alpha).getRGB());
        Render2D.text(TEXT_FONT, status, statusX + 11.0f, centerY - 3.0f, 5.5f, new Color(statusColor.getRed(), statusColor.getGreen(), statusColor.getBlue(), alpha).getRGB());
        this.drawFace(skin, faceX, centerY - 5.0f, alpha);
    }

    private void drawFace(String skin, float faceX, float faceY, int alpha) {
        int color = ColorUtil.rgba(255, 255, 255, alpha);
        String texture = skin == null || skin.isBlank() ? this.defaultSkin("default") : skin;
        boolean base = this.renderSkinPart(texture, faceX, faceY, 10.0f, 0.125f, 0.125f, 0.25f, 0.25f, color);
        boolean overlay = this.renderSkinPart(texture, faceX, faceY, 10.0f, 0.625f, 0.125f, 0.75f, 0.25f, color);
        if (!base && !overlay) {
            Render2D.image(texture, faceX, faceY, 10.0f, 2.0f, color);
        }
    }

    private boolean renderSkinPart(String texture, float x, float y, float size, float u0, float v0, float u1, float v1, int color) {
        if (texture == null || texture.isBlank() || color >>> 24 == 0) {
            return false;
        }
        Render2D.imageUvNearest(texture, x, y, size, size, 2.0f, 1.0f, u0, v0, u1, v1, color);
        return true;
    }

    private String skin(PlayerEntity player, PlayerListEntry info, String name) {
        try {
            if (player instanceof AbstractClientPlayerEntity) {
                AbstractClientPlayerEntity clientPlayer = (AbstractClientPlayerEntity)player;
                return clientPlayer.getSkin().comp_1626().comp_3627().toString();
            }
            if (info != null) {
                return info.getSkinTextures().comp_1626().comp_3627().toString();
            }
        }
        catch (RuntimeException runtimeException) {
            // empty catch block
        }
        return this.defaultSkin(name);
    }

    private String defaultSkin(String name) {
        return ((name == null ? 0 : name.hashCode()) & 1) == 0 ? "minecraft:textures/entity/player/wide/steve.png" : "minecraft:textures/entity/player/slim/alex.png";
    }

    private boolean isStaffPrefix(String text) {
        String low = text.toLowerCase();
        return low.contains("\u0441\u0442\u0430\u0436\u0435\u0440") || low.contains("\u0445\u0435\u043b\u043f\u0435\u0440") || low.contains("\u0430\u0434\u043c\u0438\u043d") || low.contains("\u043c\u043e\u0434\u0435\u0440") || low.contains("\u044e\u0442\u0443\u0431\u0435\u0440") || low.contains("\u0432\u043b\u0430\u0434\u0435\u043b\u0435\u0446") || low.contains("\u043a\u0443\u0440\u0430\u0442\u043e\u0440") || low.contains("owner") || low.contains("admin") || low.contains("mod") || low.contains("helper") || low.contains("support");
    }

    private String detectRole(String prefix) {
        if (prefix.contains("\u0432\u043b\u0430\u0434\u0435\u043b\u0435\u0446") || prefix.contains("owner")) {
            return "\u0412\u043b\u0430\u0434\u0435\u043b\u0435\u0446";
        }
        if (prefix.contains("\u0430\u0434\u043c\u0438\u043d") || prefix.contains("admin")) {
            return "\u0410\u0434\u043c\u0438\u043d";
        }
        if (prefix.contains("\u043c\u043e\u0434\u0435\u0440") || prefix.contains("mod")) {
            return "\u041c\u043e\u0434\u0435\u0440";
        }
        if (prefix.contains("\u0445\u0435\u043b\u043f\u0435\u0440") || prefix.contains("helper")) {
            return "\u0425\u0435\u043b\u043f\u0435\u0440";
        }
        if (prefix.contains("\u0441\u0442\u0430\u0436\u0435\u0440")) {
            return "\u0421\u0442\u0430\u0436\u0451\u0440";
        }
        if (prefix.contains("\u044e\u0442\u0443\u0431\u0435\u0440") || prefix.contains("youtube")) {
            return "\u042e\u0422\u0443\u0431\u0435\u0440";
        }
        if (prefix.contains("\u043a\u0443\u0440\u0430\u0442\u043e\u0440")) {
            return "\u041a\u0443\u0440\u0430\u0442\u043e\u0440";
        }
        if (prefix.contains("support")) {
            return "\u0421\u0430\u043f\u043f\u043e\u0440\u0442";
        }
        return "Staff";
    }

    private Color detectRoleColor(String prefix) {
        if (prefix.contains("\u0432\u043b\u0430\u0434\u0435\u043b\u0435\u0446") || prefix.contains("owner")) {
            return new Color(255, 50, 50);
        }
        if (prefix.contains("\u0430\u0434\u043c\u0438\u043d") || prefix.contains("admin")) {
            return new Color(255, 75, 75);
        }
        if (prefix.contains("\u043c\u043e\u0434\u0435\u0440") || prefix.contains("mod")) {
            return new Color(75, 150, 255);
        }
        if (prefix.contains("\u0445\u0435\u043b\u043f\u0435\u0440") || prefix.contains("helper")) {
            return new Color(100, 100, 255);
        }
        if (prefix.contains("\u0441\u0442\u0430\u0436\u0435\u0440")) {
            return new Color(150, 255, 150);
        }
        if (prefix.contains("\u044e\u0442\u0443\u0431\u0435\u0440")) {
            return new Color(255, 50, 50);
        }
        if (prefix.contains("\u043a\u0443\u0440\u0430\u0442\u043e\u0440")) {
            return new Color(255, 150, 50);
        }
        return new Color(150, 150, 150);
    }

    private record StaffState(boolean preview, float alpha, float x, float y, float width, float height) {
    }

    private static class StaffInfo {
        String name;
        String role;
        Color roleColor;
        String skin;
        String status;
        Color statusColor;

        StaffInfo(String name, String role, Color roleColor, String skin, String status, Color statusColor) {
            this.name = name;
            this.role = role;
            this.roleColor = roleColor;
            this.skin = skin;
            this.status = status;
            this.statusColor = statusColor;
        }
    }
}

