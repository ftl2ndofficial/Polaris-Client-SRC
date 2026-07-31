package polaris.screens.mainmenu;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import net.minecraft.client.texture.NativeImage;
import net.minecraft.client.texture.TextureManager;
import net.minecraft.client.input.KeyInput;
import net.minecraft.client.gui.Click;
import net.minecraft.network.NetworkingBackend;
import net.minecraft.text.Text;
import net.minecraft.text.Style;
import net.minecraft.util.Identifier;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.ConfirmScreen;
import net.minecraft.client.gui.screen.multiplayer.ConnectScreen;
import net.minecraft.client.gui.screen.multiplayer.DirectConnectScreen;
import net.minecraft.client.gui.screen.multiplayer.AddServerScreen;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.TextColor;
import net.minecraft.client.network.ServerAddress;
import net.minecraft.client.option.ServerList;
import net.minecraft.client.network.ServerInfo;
import net.minecraft.client.network.MultiplayerServerListPinger;
import net.minecraft.client.gui.screen.world.WorldIcon;
import polaris.screens.mainmenu.RockstarMenuChrome;
import polaris.utils.render.color.ColorUtil;
import polaris.utils.render.ui.Render2D;
import polaris.utils.render.ui.font.FontType;
import polaris.utils.render.ui.gif.GifRenderer;
import polaris.utils.render.ui.gif.MainMenuGifPreloader;

public final class CustomMultiplayerScreen
extends Screen {
    private static final float ROW_H = 38.0f;
    private static final float ROW_CONTENT = 34.0f;
    private static final float ROW_WIDTH = 305.0f;
    private static final float MOTD_MAX_W = 271.0f;
    private static final int MOTD_DEFAULT = ColorUtil.rgba(128, 128, 128, 255);
    private final Screen parent;
    private final MinecraftClient mc = MinecraftClient.getInstance();
    private ServerList servers;
    private final MultiplayerServerListPinger pinger = new MultiplayerServerListPinger();
    private NetworkingBackend eventLoops;
    private final Map<String, IconSlot> icons = new HashMap<String, IconSlot>();
    private int selected = -1;
    private float scroll;
    private long lastClickMs;
    private GifRenderer backgroundGif;
    private final List<UiButton> buttons = new ArrayList<UiButton>();
    private RockstarMenuChrome.PanelGeom panel;
    private float listTop;
    private float listBottom;
    private float rowLeft;

    public CustomMultiplayerScreen(Screen parent) {
        super((Text)Text.literal((String)"Multiplayer"));
        this.parent = parent;
    }

    protected void init() {
        super.init();
        this.backgroundGif = MainMenuGifPreloader.background();
        if (this.backgroundGif != null && !this.backgroundGif.isReady() && !this.backgroundGif.isFailed()) {
            this.backgroundGif.ensureLoaded();
        }
        this.servers = new ServerList(this.mc);
        this.servers.loadFile();
        this.selected = this.servers.size() > 0 ? 0 : -1;
        this.rebuildLayout();
        this.pingAll();
    }

    public void removed() {
        this.pinger.cancel();
        this.eventLoops = null;
        for (IconSlot slot : this.icons.values()) {
            try {
                slot.icon.close();
            }
            catch (Throwable throwable) {}
        }
        this.icons.clear();
        super.removed();
    }

    public void tick() {
        this.pinger.tick();
        super.tick();
    }

    private void rebuildLayout() {
        this.buttons.clear();
        float dw = Render2D.getFixedScaledWidth();
        float dh = Render2D.getFixedScaledHeight();
        this.panel = RockstarMenuChrome.panelMulti(dw, dh);
        this.listTop = this.panel.y() + 10.0f;
        this.listBottom = this.panel.y() + this.panel.h() - 10.0f;
        this.rowLeft = dw * 0.5f - 150.0f;
        float by1 = dh - 52.0f;
        float by2 = dh - 28.0f;
        this.buttons.add(new UiButton("join", "\u0412\u043e\u0439\u0442\u0438", dw * 0.5f - 154.0f, by1, 100.0f, 20.0f, true));
        this.buttons.add(new UiButton("direct", "\u041f\u0440\u044f\u043c\u043e\u0435 \u043f\u043e\u0434\u043a\u043b\u044e\u0447\u0435\u043d\u0438\u0435", dw * 0.5f - 50.0f, by1, 100.0f, 20.0f, false));
        this.buttons.add(new UiButton("add", "\u0414\u043e\u0431\u0430\u0432\u0438\u0442\u044c", dw * 0.5f + 54.0f, by1, 100.0f, 20.0f, false));
        this.buttons.add(new UiButton("edit", "\u0418\u0437\u043c\u0435\u043d\u0438\u0442\u044c", dw * 0.5f - 154.0f, by2, 70.0f, 20.0f, false));
        this.buttons.add(new UiButton("delete", "\u0423\u0434\u0430\u043b\u0438\u0442\u044c", dw * 0.5f - 74.0f, by2, 70.0f, 20.0f, false));
        this.buttons.add(new UiButton("refresh", "\u041e\u0431\u043d\u043e\u0432\u0438\u0442\u044c", dw * 0.5f + 4.0f, by2, 70.0f, 20.0f, false));
        this.buttons.add(new UiButton("back", "\u041e\u0442\u043c\u0435\u043d\u0430", dw * 0.5f + 80.0f, by2, 75.0f, 20.0f, false));
    }

    private void pingAll() {
        if (this.servers == null) {
            return;
        }
        if (this.eventLoops == null) {
            this.eventLoops = NetworkingBackend.remote((boolean)false);
        }
        for (int i = 0; i < this.servers.size(); ++i) {
            ServerInfo data = this.servers.get(i);
            try {
                data.setStatus(ServerInfo.Status.INITIAL);
                this.pinger.add(data, () -> {}, () -> {}, this.eventLoops);
                continue;
            }
            catch (Throwable throwable) {
                // empty catch block
            }
        }
    }

    public void render(DrawContext g, int mouseX, int mouseY, float partialTick) {
        float dw = Render2D.getFixedScaledWidth();
        float dh = Render2D.getFixedScaledHeight();
        float mx = Render2D.guiToFixed(mouseX);
        float my = Render2D.guiToFixed(mouseY);
        if (this.buttons.isEmpty() || this.panel == null) {
            this.rebuildLayout();
        }
        float listH = Math.max(1.0f, this.listBottom - this.listTop);
        float maxScroll = Math.max(0.0f, (float)this.servers.size() * 38.0f - listH + 4.0f);
        this.scroll = Math.max(0.0f, Math.min(this.scroll, maxScroll));
        Render2D.beginFrame(g);
        Render2D.rect(0.0f, 0.0f, dw, dh, 0.0f, ColorUtil.rgba(6, 8, 12, 255));
        if (this.backgroundGif != null) {
            this.backgroundGif.renderCover(0.0f, 0.0f, dw, dh, ColorUtil.rgba(255, 255, 255, 255));
        }
        Render2D.rect(0.0f, 0.0f, dw, dh, 0.0f, ColorUtil.rgba(0, 0, 0, 90));
        RockstarMenuChrome.drawPanel(this.panel, false);
        String title = "\u041c\u043d\u043e\u0433\u043e\u043f\u043e\u043b\u044c\u0437\u043e\u0432\u0430\u0442\u0435\u043b\u044c\u0441\u043a\u0430\u044f \u0438\u0433\u0440\u0430";
        float titleSize = 10.0f;
        float tw = Render2D.textWidth(FontType.SEMIBOLD, title, titleSize);
        Render2D.text(FontType.SEMIBOLD, title, dw * 0.5f - tw * 0.5f, this.panel.y() - 18.0f, titleSize, RockstarMenuChrome.COL_TEXT);
        Render2D.pushScissor(g, this.panel.x() + 1.0f, this.panel.y() + 1.0f, this.panel.w() - 2.0f, this.panel.h() - 2.0f);
        if (this.servers.size() == 0) {
            String empty = "\u0421\u043f\u0438\u0441\u043e\u043a \u0441\u0435\u0440\u0432\u0435\u0440\u043e\u0432 \u043f\u0443\u0441\u0442";
            float ew = Render2D.textWidth(FontType.SEMIBOLD, empty, 8.5f);
            Render2D.text(FontType.SEMIBOLD, empty, dw * 0.5f - ew * 0.5f, this.listTop + 24.0f, 8.5f, RockstarMenuChrome.COL_TEXT_DIM);
        } else {
            for (int i = 0; i < this.servers.size(); ++i) {
                float ry = this.listTop + 4.0f - this.scroll + (float)i * 38.0f;
                if (ry + 34.0f < this.listTop || ry > this.listBottom) continue;
                this.drawServerRow(i, ry, mx, my);
            }
        }
        Render2D.popScissor(g);
        for (UiButton b : this.buttons) {
            this.drawButton(b);
        }
        Render2D.flush();
    }

    private void drawServerRow(int index, float y, float mx, float my) {
        boolean hovIcon;
        ServerInfo data = this.servers.get(index);
        boolean sel = index == this.selected;
        boolean bl = hovIcon = mx >= this.rowLeft && mx <= this.rowLeft + 32.0f && my >= y && my <= y + 32.0f;
        if (sel) {
            Render2D.rect(this.rowLeft - 2.0f, y - 2.0f, 309.0f, 38.0f, 0.0f, ColorUtil.rgba(128, 128, 128, 255));
            Render2D.rect(this.rowLeft - 1.0f, y - 1.0f, 307.0f, 36.0f, 0.0f, ColorUtil.rgba(0, 0, 0, 255));
        }
        Render2D.rect(this.rowLeft, y, 32.0f, 32.0f, 0.0f, ColorUtil.rgba(40, 42, 50, 255));
        Identifier iconId = this.syncIcon(data);
        if (iconId != null) {
            Render2D.image(iconId.toString(), this.rowLeft, y, 32.0f, 32.0f, 0.0f, ColorUtil.rgba(255, 255, 255, 255));
        }
        if (hovIcon) {
            Render2D.rect(this.rowLeft, y, 32.0f, 32.0f, 3.0f, ColorUtil.rgba(255, 255, 255, 128));
        }
        String name = data.name == null || data.name.isBlank() ? "\u0421\u0435\u0440\u0432\u0435\u0440" : data.name;
        Render2D.text(FontType.SEMIBOLD, name, this.rowLeft + 35.0f, y + 1.0f, 8.5f, RockstarMenuChrome.COL_TEXT);
        if (data.label != null) {
            this.drawStyledMotd(data.label, this.rowLeft + 35.0f, y + 12.0f, 271.0f, 7.5f);
        }
        String online = CustomMultiplayerScreen.onlineLabel(data);
        String ping = CustomMultiplayerScreen.pingLabel(data);
        float right = this.rowLeft + 299.0f;
        if (!ping.isEmpty()) {
            float pingW = Render2D.textWidth(FontType.SEMIBOLD, ping, 7.5f);
            Render2D.text(FontType.SEMIBOLD, ping, right - pingW, y, 7.5f, CustomMultiplayerScreen.pingColor(data));
            right -= pingW + 6.0f;
        }
        if (!online.isEmpty()) {
            float onlineW = Render2D.textWidth(FontType.SEMIBOLD, online, 7.5f);
            Render2D.text(FontType.SEMIBOLD, online, right - onlineW, y, 7.5f, ColorUtil.rgba(180, 180, 180, 240));
        }
    }

    private Identifier syncIcon(ServerInfo data) {
        byte[] bytes;
        String key = data.address == null ? "" : data.address;
        IconSlot slot = this.icons.get(key);
        if (slot == null) {
            slot = new IconSlot(WorldIcon.forServer((TextureManager)this.mc.getTextureManager(), (String)key));
            this.icons.put(key, slot);
        }
        if (!Arrays.equals(bytes = data.getFavicon(), slot.lastBytes)) {
            try {
                if (bytes == null) {
                    slot.icon.destroy();
                } else {
                    NativeImage image = NativeImage.read((byte[])bytes);
                    slot.icon.load(image);
                    Render2D.invalidateImageTexture(slot.icon.getTextureId());
                }
                slot.lastBytes = bytes == null ? null : Arrays.copyOf(bytes, bytes.length);
            }
            catch (Throwable t) {
                try {
                    slot.icon.destroy();
                }
                catch (Throwable throwable) {
                    // empty catch block
                }
                slot.lastBytes = null;
            }
        }
        return slot.icon.getTextureId();
    }

    private void drawStyledMotd(Text motd, float x, float y, float maxW, float size) {
        float lineH = size + 1.5f;
        float[] penX = new float[]{x};
        float[] penY = new float[]{y};
        float[] used = new float[]{0.0f};
        int[] line = new int[]{0};
        motd.visit((style, text) -> {
            if (text == null || text.isEmpty() || line[0] >= 2) {
                return Optional.empty();
            }
            int color = CustomMultiplayerScreen.styleToRgba(style, MOTD_DEFAULT);
            String[] parts = text.split("\n", -1);
            for (int p = 0; p < parts.length; ++p) {
                float remaining;
                String chunk;
                if (p > 0) {
                    line[0] = line[0] + 1;
                    if (line[0] >= 2) {
                        return Optional.of(Boolean.TRUE);
                    }
                    penX[0] = x;
                    penY[0] = y + (float)line[0] * lineH;
                    used[0] = 0.0f;
                }
                if ((chunk = parts[p]).isEmpty() || (remaining = maxW - used[0]) <= 1.0f) continue;
                String draw = chunk;
                float w = Render2D.textWidth(FontType.REGULARNEW, draw, size);
                if (w > remaining) {
                    draw = CustomMultiplayerScreen.ellipsize(draw, remaining, size);
                    w = Render2D.textWidth(FontType.REGULARNEW, draw, size);
                }
                if (draw.isEmpty()) continue;
                Render2D.text(FontType.REGULARNEW, draw, penX[0], penY[0], size, color);
                penX[0] = penX[0] + w;
                used[0] = used[0] + w;
            }
            return Optional.empty();
        }, Style.EMPTY);
    }

    private static int styleToRgba(Style style, int fallback) {
        if (style == null) {
            return fallback;
        }
        TextColor tc = style.getColor();
        if (tc == null) {
            return fallback;
        }
        int rgb = tc.getRgb() & 0xFFFFFF;
        return 0xFF000000 | rgb;
    }

    private static String onlineLabel(ServerInfo data) {
        String s;
        ServerInfo.Status state = data.getStatus();
        if (state == ServerInfo.Status.PINGING || state == ServerInfo.Status.INITIAL) {
            return "\u2026";
        }
        if (state == ServerInfo.Status.UNREACHABLE) {
            return "\u2013";
        }
        if (data.players != null) {
            return MultiplayerServerListPinger.createPlayerCountText((int)data.players.comp_1280(), (int)data.players.comp_1279()).getString();
        }
        if (data.playerCountLabel != null && (s = data.playerCountLabel.getString()) != null && !s.isBlank()) {
            return s;
        }
        return state == ServerInfo.Status.SUCCESSFUL || state == ServerInfo.Status.INCOMPATIBLE ? "?" : "\u2026";
    }

    private static String pingLabel(ServerInfo data) {
        ServerInfo.Status state = data.getStatus();
        if (state == ServerInfo.Status.PINGING || state == ServerInfo.Status.INITIAL) {
            return "";
        }
        if (state == ServerInfo.Status.UNREACHABLE) {
            return "";
        }
        if (data.ping < 0L) {
            return "";
        }
        return data.ping + "ms";
    }

    private static int pingColor(ServerInfo data) {
        long p = data.ping;
        if (p < 0L) {
            return ColorUtil.rgba(128, 128, 128, 230);
        }
        if (p < 80L) {
            return ColorUtil.rgba(85, 255, 85, 255);
        }
        if (p < 150L) {
            return ColorUtil.rgba(255, 255, 85, 255);
        }
        if (p < 300L) {
            return ColorUtil.rgba(255, 170, 0, 255);
        }
        return ColorUtil.rgba(255, 85, 85, 255);
    }

    private static String ellipsize(String text, float maxW, float size) {
        if (Render2D.textWidth(FontType.REGULARNEW, text, size) <= maxW) {
            return text;
        }
        String ell = "\u2026";
        int lo = 0;
        int hi = text.length();
        while (lo < hi) {
            int mid = lo + hi + 1 >>> 1;
            if (Render2D.textWidth(FontType.REGULARNEW, text.substring(0, mid) + ell, size) <= maxW) {
                lo = mid;
                continue;
            }
            hi = mid - 1;
        }
        return lo <= 0 ? ell : text.substring(0, lo) + ell;
    }

    private void drawButton(UiButton b) {
        if (b.primary) {
            Render2D.rect(b.x, b.y, b.w, b.h, 3.0f, RockstarMenuChrome.COL_ACCENT);
        } else {
            Render2D.rect(b.x, b.y, b.w, b.h, 3.0f, RockstarMenuChrome.COL_SECOND);
        }
        Render2D.outline(b.x, b.y, b.w, b.h, 3.0f, 0.8f, RockstarMenuChrome.COL_FOURS_OUTLINE);
        float size = 8.5f;
        float tw = Render2D.textWidth(FontType.SEMIBOLD, b.label, size);
        Render2D.text(FontType.SEMIBOLD, b.label, b.x + (b.w - tw) * 0.5f, b.y + 3.0f, size, RockstarMenuChrome.COL_TEXT);
    }

    public boolean mouseClicked(Click event, boolean doubled) {
        float mx = (float)Render2D.guiToFixed(event.comp_4798());
        float my = (float)Render2D.guiToFixed(event.comp_4799());
        if (event.button() == 0) {
            int idx;
            if (my >= this.listTop && my <= this.listBottom && mx >= this.rowLeft && mx <= this.rowLeft + 305.0f && (idx = (int)((my - this.listTop + this.scroll - 4.0f) / 38.0f)) >= 0 && idx < this.servers.size()) {
                long now = System.currentTimeMillis();
                float localX = mx - this.rowLeft;
                float localY = my - (this.listTop + 4.0f - this.scroll + (float)idx * 38.0f);
                if (localX >= 0.0f && localX <= 32.0f && localY >= 0.0f && localY <= 32.0f) {
                    this.selected = idx;
                    if (localX < 16.0f) {
                        this.swapSelected(localY < 16.0f ? -1 : 1);
                    } else {
                        this.joinSelected();
                    }
                    return true;
                }
                if (idx == this.selected && now - this.lastClickMs < 250L) {
                    this.joinSelected();
                    return true;
                }
                this.selected = idx;
                this.lastClickMs = now;
                return true;
            }
            for (UiButton b : this.buttons) {
                if (!b.contains(mx, my)) continue;
                this.onAction(b.id);
                return true;
            }
        }
        return super.mouseClicked(event, doubled);
    }

    public boolean mouseScrolled(double mouseX, double mouseY, double horizontalAmount, double verticalAmount) {
        float mx = (float)Render2D.guiToFixed(mouseX);
        float my = (float)Render2D.guiToFixed(mouseY);
        if (my >= this.listTop && my <= this.listBottom && mx >= this.rowLeft - 20.0f && mx <= this.rowLeft + 305.0f + 20.0f) {
            this.scroll = Math.max(0.0f, this.scroll - (float)verticalAmount * 19.0f);
            return true;
        }
        return super.mouseScrolled(mouseX, mouseY, horizontalAmount, verticalAmount);
    }

    public boolean keyPressed(KeyInput event) {
        int key = event.comp_4795();
        if (key == 256) {
            this.mc.setScreen(this.parent);
            return true;
        }
        if (key == 257 || key == 335) {
            this.joinSelected();
            return true;
        }
        if (key == 261) {
            this.deleteSelected();
            return true;
        }
        if (key == 294) {
            this.refresh();
            return true;
        }
        if (key == 265 && this.selected > 0) {
            --this.selected;
            this.ensureVisible();
            return true;
        }
        if (key == 264 && this.selected < this.servers.size() - 1) {
            ++this.selected;
            this.ensureVisible();
            return true;
        }
        return super.keyPressed(event);
    }

    private void ensureVisible() {
        float y = (float)this.selected * 38.0f;
        float listH = this.listBottom - this.listTop;
        if (y < this.scroll) {
            this.scroll = y;
        } else if (y + 38.0f > this.scroll + listH) {
            this.scroll = y + 38.0f - listH;
        }
    }

    private void swapSelected(int dir) {
        if (this.selected < 0 || this.selected >= this.servers.size()) {
            return;
        }
        int target = this.selected + dir;
        if (target < 0 || target >= this.servers.size()) {
            return;
        }
        try {
            this.servers.swapEntries(this.selected, target);
            this.servers.saveFile();
            this.selected = target;
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private void onAction(String id) {
        switch (id) {
            case "join": {
                this.joinSelected();
                break;
            }
            case "direct": {
                this.openDirect();
                break;
            }
            case "add": {
                this.openAdd();
                break;
            }
            case "edit": {
                this.openEdit();
                break;
            }
            case "delete": {
                this.deleteSelected();
                break;
            }
            case "refresh": {
                this.refresh();
                break;
            }
            case "back": {
                this.mc.setScreen(this.parent);
                break;
            }
        }
    }

    private void joinSelected() {
        if (this.selected < 0 || this.selected >= this.servers.size()) {
            return;
        }
        this.join(this.servers.get(this.selected));
    }

    private void join(ServerInfo data) {
        if (data == null || data.address == null || data.address.isBlank()) {
            return;
        }
        ServerAddress address = ServerAddress.parse((String)data.address);
        ConnectScreen.connect((Screen)this, (MinecraftClient)this.mc, (ServerAddress)address, (ServerInfo)data, (boolean)false, null);
    }

    private void openDirect() {
        ServerInfo data = new ServerInfo("Minecraft Server", "", ServerInfo.ServerType.OTHER);
        this.mc.setScreen((Screen)new DirectConnectScreen((Screen)this, accepted -> {
            if (accepted) {
                this.join(data);
            } else {
                this.mc.setScreen((Screen)this);
            }
        }, data));
    }

    private void openAdd() {
        ServerInfo data = new ServerInfo("Minecraft Server", "", ServerInfo.ServerType.OTHER);
        this.mc.setScreen((Screen)new AddServerScreen((Screen)this, (Text)Text.literal((String)"\u0414\u043e\u0431\u0430\u0432\u0438\u0442\u044c \u0441\u0435\u0440\u0432\u0435\u0440"), accepted -> {
            if (accepted) {
                this.servers.add(data, false);
                this.servers.saveFile();
                this.selected = this.servers.size() - 1;
                this.pingAll();
            }
            this.mc.setScreen((Screen)this);
        }, data));
    }

    private void openEdit() {
        if (this.selected < 0 || this.selected >= this.servers.size()) {
            return;
        }
        ServerInfo original = this.servers.get(this.selected);
        ServerInfo data = new ServerInfo(original.name, original.address, original.getServerType());
        data.copyWithSettingsFrom(original);
        int idx = this.selected;
        this.mc.setScreen((Screen)new AddServerScreen((Screen)this, (Text)Text.literal((String)"\u0418\u0437\u043c\u0435\u043d\u0438\u0442\u044c \u0441\u0435\u0440\u0432\u0435\u0440"), accepted -> {
            if (accepted) {
                this.servers.set(idx, data);
                this.servers.saveFile();
                this.pingAll();
            }
            this.mc.setScreen((Screen)this);
        }, data));
    }

    private void deleteSelected() {
        if (this.selected < 0 || this.selected >= this.servers.size()) {
            return;
        }
        ServerInfo data = this.servers.get(this.selected);
        String name = data.name == null ? data.address : data.name;
        this.mc.setScreen((Screen)new ConfirmScreen(accepted -> {
            if (accepted) {
                String ip = data.address == null ? "" : data.address;
                IconSlot slot = this.icons.remove(ip);
                if (slot != null) {
                    try {
                        slot.icon.close();
                    }
                    catch (Throwable throwable) {
                        // empty catch block
                    }
                }
                this.servers.remove(data);
                this.servers.saveFile();
                if (this.selected >= this.servers.size()) {
                    this.selected = this.servers.size() - 1;
                }
            }
            this.mc.setScreen((Screen)this);
        }, (Text)Text.literal((String)"\u0423\u0434\u0430\u043b\u0438\u0442\u044c \u0441\u0435\u0440\u0432\u0435\u0440?"), (Text)Text.literal((String)("\u00ab" + name + "\u00bb \u0431\u0443\u0434\u0435\u0442 \u0443\u0434\u0430\u043b\u0451\u043d \u0438\u0437 \u0441\u043f\u0438\u0441\u043a\u0430."))));
    }

    private void refresh() {
        this.servers.loadFile();
        if (this.selected >= this.servers.size()) {
            this.selected = this.servers.size() - 1;
        }
        this.pingAll();
    }

    public void close() {
        this.mc.setScreen(this.parent);
    }

    public boolean shouldPause() {
        return false;
    }

    private static final class IconSlot {
        final WorldIcon icon;
        byte[] lastBytes;

        IconSlot(WorldIcon icon) {
            this.icon = icon;
        }
    }

    private static final class UiButton {
        final String id;
        final String label;
        final float x;
        final float y;
        final float w;
        final float h;
        final boolean primary;

        UiButton(String id, String label, float x, float y, float w, float h, boolean primary) {
            this.id = id;
            this.label = label;
            this.x = x;
            this.y = y;
            this.w = w;
            this.h = h;
            this.primary = primary;
        }

        boolean contains(float mx, float my) {
            return mx >= this.x && mx <= this.x + this.w && my >= this.y && my <= this.y + this.h;
        }
    }
}

