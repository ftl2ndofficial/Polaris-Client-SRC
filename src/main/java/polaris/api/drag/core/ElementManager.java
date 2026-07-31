package polaris.api.drag.core;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.Reader;
import java.nio.charset.StandardCharsets;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.nio.file.attribute.FileAttribute;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.client.gui.Click;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.ChatScreen;
import polaris.api.config.ConfigManager;
import polaris.api.drag.core.ElementComponent;
import polaris.api.drag.core.ElementContextMenu;
import polaris.api.drag.core.ElementScreen;
import polaris.utils.render.LoadingVisualGuard;
import polaris.utils.render.ui.Render2D;

public final class ElementManager {
    private static final ElementManager INSTANCE = new ElementManager();
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().disableHtmlEscaping().create();
    private static final String FILE_NAME = "drags.polaris";
    private static final float HIT_PADDING = 3.0f;
    private final Map<String, ElementComponent> components = new LinkedHashMap<String, ElementComponent>();
    private final Map<String, SavedElement> pendingStates = new LinkedHashMap<String, SavedElement>();
    private final List<ElementComponent> sortedScratch = new ArrayList<ElementComponent>();
    private ElementComponent active;
    private ElementScreen screen = new ElementScreen(1.0f, 1.0f, 1.0f);
    private int nextOrder;
    private boolean loaded;
    private long lastFrameNs = System.nanoTime();

    private ElementManager() {
    }

    public static ElementManager getInstance() {
        return INSTANCE;
    }

    public ElementComponent register(String id, String title, float defaultX, float defaultY) {
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("Element id cannot be empty");
        }
        String key = ElementManager.normalize(id);
        ElementComponent existing = this.components.get(key);
        if (existing != null) {
            return existing;
        }
        ElementComponent component = new ElementComponent(key, title == null || title.isBlank() ? key : title, defaultX, defaultY, this.nextOrder++);
        SavedElement saved = this.pendingStates.get(key);
        if (saved != null) {
            component.applyState(saved.x, saved.y, saved.width, saved.height, saved.visible, saved.order);
            this.nextOrder = Math.max(this.nextOrder, saved.order + 1);
        }
        this.components.put(key, component);
        return component;
    }

    public List<ElementComponent> components() {
        return List.copyOf(this.components.values());
    }

    public void frame(ElementScreen screen) {
        if (screen != null && screen.valid()) {
            this.screen = screen;
        }
        long now = System.nanoTime();
        float dt = Math.min(0.05f, Math.max(0.0f, (float)(now - this.lastFrameNs) / 1.0E9f));
        this.lastFrameNs = now;
        for (ElementComponent component : this.components.values()) {
            component.clamp(this.screen);
            component.tickMotion(dt);
        }
    }

    public boolean handleMouseClicked(Click event) {
        if (event == null || !this.canEdit()) {
            return false;
        }
        float mouseX = (float)event.comp_4798();
        float mouseY = (float)event.comp_4799();
        ElementContextMenu menu = ElementContextMenu.getInstance();
        if (menu.isOpen() && menu.mouseClicked(mouseX, mouseY, event.button())) {
            return true;
        }
        this.frame(ElementScreen.current());
        ElementComponent hovered = this.topmostAt(mouseX, mouseY);
        if (event.button() == 1) {
            if (hovered == null) {
                menu.close();
                return false;
            }
            menu.open(hovered, mouseX, mouseY, this.screen, this::save);
            return true;
        }
        if (event.button() != 0) {
            return false;
        }
        menu.close();
        if (hovered == null) {
            return false;
        }
        if (hovered.locked()) {
            return true;
        }
        this.active = hovered;
        this.active.order(this.nextOrder++);
        this.active.beginMove(mouseX, mouseY);
        return true;
    }

    public void bringToFront(ElementComponent component) {
        if (component == null) {
            return;
        }
        component.order(this.nextOrder++);
        this.save();
    }

    public void resetAllPositions() {
        for (ElementComponent component : this.components.values()) {
            component.resetPosition();
            component.clamp(this.screen);
        }
        this.save();
    }

    public boolean handleMouseDragged(Click event) {
        if (event == null || this.active == null || !this.canEdit()) {
            return false;
        }
        this.active.moveTo((float)event.comp_4798(), (float)event.comp_4799(), this.screen);
        return true;
    }

    public void updateActiveElementFromMouse() {
        if (this.active == null || !this.canEdit()) {
            return;
        }
        MinecraftClient client = MinecraftClient.getInstance();
        if (client == null || client.mouse == null || client.getWindow() == null) {
            return;
        }
        ElementScreen currentScreen = ElementScreen.current();
        this.frame(currentScreen);
        float scale = Math.max(1.0E-4f, currentScreen.coordinateScale());
        float mouseX = (float)client.mouse.getScaledX(client.getWindow()) / scale;
        float mouseY = (float)client.mouse.getScaledY(client.getWindow()) / scale;
        this.active.moveTo(mouseX, mouseY, this.screen);
    }

    public boolean handleMouseReleased(Click event) {
        if (this.active == null) {
            return false;
        }
        boolean editing = this.canEdit();
        this.active.endMove();
        this.active.commitClamp(this.screen);
        this.active = null;
        this.save();
        return editing;
    }

    public void cancelActiveElement() {
        ElementContextMenu.getInstance().close();
        if (this.active == null) {
            return;
        }
        this.active.endMove();
        this.active.commitClamp(this.screen);
        this.active = null;
        this.save();
    }

    public boolean canEditCurrentScreen() {
        return this.canEdit();
    }

    public void renderEditorOverlay(DrawContext graphics, ElementScreen screen) {
        if (!this.canEdit()) {
            ElementContextMenu.getInstance().close();
            return;
        }
        this.frame(screen);
        for (ElementComponent component : this.sortedComponents()) {
            if (!component.visible()) continue;
            this.renderComponentOverlay(component);
        }
        ElementContextMenu menu = ElementContextMenu.getInstance();
        if (!menu.isOpen()) {
            return;
        }
        Render2D.beginFrame(graphics);
        float[] mouse = this.mousePosition();
        menu.render(mouse[0], mouse[1]);
        Render2D.flush();
    }

    private float[] mousePosition() {
        MinecraftClient client = MinecraftClient.getInstance();
        if (client == null || client.mouse == null || client.getWindow() == null) {
            return new float[]{-1.0f, -1.0f};
        }
        float scale = Math.max(1.0E-4f, ElementScreen.current().coordinateScale());
        return new float[]{(float)client.mouse.getScaledX(client.getWindow()) / scale, (float)client.mouse.getScaledY(client.getWindow()) / scale};
    }

    public void load() {
        this.loaded = true;
        Path file = this.configFile();
        if (!Files.exists(file, new LinkOption[0])) {
            return;
        }
        try (BufferedReader reader = Files.newBufferedReader(file, StandardCharsets.UTF_8);){
            JsonObject root = JsonParser.parseReader((Reader)reader).getAsJsonObject();
            if (root == null || !root.has("components") || !root.get("components").isJsonObject()) {
                return;
            }
            JsonObject componentsObject = root.getAsJsonObject("components");
            for (String id : componentsObject.keySet()) {
                SavedElement saved = (SavedElement)GSON.fromJson(componentsObject.get(id), SavedElement.class);
                if (saved == null || !saved.valid()) continue;
                String key = ElementManager.normalize(id);
                this.pendingStates.put(key, saved);
                ElementComponent component = this.components.get(key);
                if (component == null) continue;
                component.applyState(saved.x, saved.y, saved.width, saved.height, saved.visible, saved.order);
                this.nextOrder = Math.max(this.nextOrder, saved.order + 1);
            }
        }
        catch (Exception exception) {
            System.err.println("Failed to load element config: " + String.valueOf(file) + " (" + exception.getMessage() + ")");
        }
    }

    public void save() {
        if (!this.loaded) {
            return;
        }
        Path file = this.configFile();
        try {
            Files.createDirectories(file.getParent(), new FileAttribute[0]);
            Path temporary = file.resolveSibling(String.valueOf(file.getFileName()) + ".tmp");
            try (BufferedWriter writer = Files.newBufferedWriter(temporary, StandardCharsets.UTF_8, new OpenOption[0]);){
                JsonObject root = new JsonObject();
                root.addProperty("version", (Number)1);
                JsonObject componentsObject = new JsonObject();
                for (ElementComponent component : this.components.values()) {
                    componentsObject.add(component.id(), GSON.toJsonTree((Object)SavedElement.from(component)));
                }
                root.add("components", (JsonElement)componentsObject);
                GSON.toJson((JsonElement)root, (Appendable)writer);
            }
            try {
                Files.move(temporary, file, StandardCopyOption.REPLACE_EXISTING, StandardCopyOption.ATOMIC_MOVE);
            }
            catch (AtomicMoveNotSupportedException ignored) {
                Files.move(temporary, file, StandardCopyOption.REPLACE_EXISTING);
            }
        }
        catch (IOException exception) {
            System.err.println("Failed to save element config: " + String.valueOf(file) + " (" + exception.getMessage() + ")");
        }
    }

    private ElementComponent topmostAt(float mouseX, float mouseY) {
        ElementComponent topmost = null;
        int topmostOrder = Integer.MIN_VALUE;
        for (ElementComponent component : this.components.values()) {
            int order = component.order();
            if (order <= topmostOrder || !component.hit(mouseX, mouseY, 3.0f)) continue;
            topmost = component;
            topmostOrder = order;
        }
        return topmost;
    }

    private List<ElementComponent> sortedComponents() {
        this.sortedScratch.clear();
        this.sortedScratch.addAll(this.components.values());
        this.sortedScratch.sort(Comparator.comparingInt(ElementComponent::order));
        return this.sortedScratch;
    }

    private boolean canEdit() {
        MinecraftClient client = MinecraftClient.getInstance();
        return client != null && client.player != null && client.world != null && client.currentScreen instanceof ChatScreen && !LoadingVisualGuard.shouldSuppressHud(client);
    }

    private void renderComponentOverlay(ElementComponent component) {
    }

    private Path configFile() {
        return ConfigManager.systemDirectory().resolve(FILE_NAME);
    }

    private static String normalize(String id) {
        return id.trim().toLowerCase().replace(' ', '_');
    }

    private static final class SavedElement {
        private float x;
        private float y;
        private float width;
        private float height;
        private boolean visible = true;
        private int order;

        private SavedElement() {
        }

        private static SavedElement from(ElementComponent component) {
            SavedElement saved = new SavedElement();
            saved.x = component.targetX();
            saved.y = component.targetY();
            saved.width = component.width();
            saved.height = component.height();
            saved.visible = component.visible();
            saved.order = component.order();
            return saved;
        }

        private boolean valid() {
            return Float.isFinite(this.x) && Float.isFinite(this.y) && Float.isFinite(this.width) && Float.isFinite(this.height) && this.width > 0.0f && this.height > 0.0f;
        }
    }
}

