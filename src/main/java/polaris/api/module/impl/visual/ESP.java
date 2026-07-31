package polaris.api.module.impl.visual;

import java.awt.Color;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.IdentityHashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.decoration.ArmorStandEntity;
import net.minecraft.entity.ItemEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import net.minecraft.text.Text;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.util.math.MathHelper;
import net.minecraft.client.option.Perspective;
import net.minecraft.registry.Registries;
import net.minecraft.entity.decoration.DisplayEntity;
import polaris.api.events.annotation.SubscribeEvent;
import polaris.api.events.impl.DrawEvent;
import polaris.api.events.impl.WorldRenderEvent;
import polaris.api.module.Module;
import polaris.api.module.ModuleCategory;
import polaris.api.module.impl.combat.AntiBot;
import polaris.api.module.impl.visual.esp.EspColors;
import polaris.api.module.impl.visual.esp.EspGeometry;
import polaris.api.module.impl.visual.esp.EspHealthTracker;
import polaris.api.module.impl.visual.esp.EspTagRenderer;
import polaris.api.module.impl.visual.esp.EspVisualRenderer;
import polaris.api.module.impl.visual.esp.PlayerTagResolver;
import polaris.api.settings.impl.ColorSetting;
import polaris.api.settings.impl.ModeSetting;
import polaris.api.settings.impl.MultiModeSetting;
import polaris.api.settings.impl.NumberSetting;
import polaris.utils.render.item.RenderItem;
import polaris.utils.repository.friend.FriendUtils;

public final class ESP
extends Module {
    private static final Comparator<RenderEntry> RENDER_DISTANCE_COMPARATOR = Comparator.comparingDouble(RenderEntry::distanceSqr).reversed();
    private static final Comparator<CompactItemRowAccumulator> COMPACT_ITEM_ROW_COMPARATOR = Comparator.comparing(CompactItemRowAccumulator::id).thenComparing(CompactItemRowAccumulator::name);
    private final MultiModeSetting targets = this.register(new MultiModeSetting("Targets", "Entities rendered by ESP.", new String[]{"Players", "Items"}, "Players", "Items"));
    private final MultiModeSetting elements = this.register(new MultiModeSetting("Render", "ESP parts to draw.", new String[]{"Name", "2D Box", "3D Box", "Potions", "Equipment"}, "Name", "2D Box", "Potions", "Equipment"));
    private final MultiModeSetting tagElements = this.register(new MultiModeSetting("Tag Elements", "Parts shown inside player name tags.", new String[]{"Head", "Friend Prefix", "Donation", "Prefix", "Suffix", "Health"}, "Head", "Friend Prefix", "Donation", "Prefix", "Suffix", "Health"));
    private final ModeSetting itemMode = this.register(new ModeSetting("Items Mode", "Ground item ESP label style.", "Normal", "Normal", "Compact"));
    private final NumberSetting range = this.register(new NumberSetting("Range", "Maximum ESP render distance.", 128.0, 16.0, 256.0, 1.0));
    private final ColorSetting playerColor = this.register(new ColorSetting("Player Color", "Player ESP color.", new Color(127, 242, 255, 210)));
    private final ColorSetting friendColor = this.register(new ColorSetting("Friend Color", "Friend ESP color.", new Color(70, 255, 120, 220)));
    private static ESP instance;
    private final List<Entity> trackedEntities = new ArrayList<Entity>();
    private final Set<Entity> seenEntities = Collections.newSetFromMap(new IdentityHashMap());
    private final List<RenderEntry> renderEntries = new ArrayList<RenderEntry>();
    private final List<RenderEntry> compactItemEntries = new ArrayList<RenderEntry>();
    private final List<CompactItemCluster> compactItemClusters = new ArrayList<CompactItemCluster>();
    private final EspHealthTracker healthTracker = new EspHealthTracker();
    private final PlayerTagResolver playerTagResolver = new PlayerTagResolver();
    private final EspTagRenderer tagRenderer = new EspTagRenderer(this.playerTagResolver, this.healthTracker);

    public ESP() {
        super("ESP", "Highlights players and items through walls.", ModuleCategory.VISUAL);
        instance = this;
    }

    public static boolean shouldHideVanillaName(Entity entity) {
        return instance != null && instance.isEnabled() && instance.shouldHideVanillaNameInternal(entity);
    }

    public static boolean shouldSuppressServerTagEntity(Entity entity) {
        return instance != null && instance.isEnabled() && instance.shouldSuppressServerTagEntityInternal(entity);
    }

    public static void captureServerHealth(Entity entity, Text scoreText) {
        if (instance != null && instance.isEnabled()) {
            ESP.instance.healthTracker.capture(entity, scoreText);
        }
    }

    public static Float resolveHudHealth(LivingEntity entity) {
        return ESP.resolveHudHealth(entity, true);
    }

    public static Float resolveHudHealth(LivingEntity entity, boolean includeAbsorption) {
        return instance != null && instance.isEnabled() && entity != null ? Float.valueOf(ESP.instance.healthTracker.resolveDisplayHealth(entity, includeAbsorption)) : null;
    }

    @Override
    public void onTick(MinecraftClient client) {
        this.healthTracker.prune();
        this.rebuildTargets(client);
    }

    @Override
    protected void onDisable() {
        this.trackedEntities.clear();
        this.healthTracker.clear();
        this.seenEntities.clear();
        this.renderEntries.clear();
        this.compactItemEntries.clear();
        this.compactItemClusters.clear();
    }

    @SubscribeEvent
    private void onWorldRender(WorldRenderEvent event) {
        if (!this.elements.isSelected("3D Box") || ESP.mc.player == null || ESP.mc.world == null) {
            return;
        }
        for (Entity entity : this.trackedEntities) {
            if (!this.isValidTarget(entity)) continue;
            Box box = EspGeometry.interpolatedBox(entity, event.getPartialTicks()).expand(0.02);
            int color = this.colorFor(entity);
            EspVisualRenderer.draw3DCornerBox(box, color, EspVisualRenderer.resolve3DLineWidth(mc, box));
        }
    }

    @SubscribeEvent
    private void onDraw(DrawEvent event) {
        if (ESP.mc.player == null || ESP.mc.world == null || mc.getWindow() == null) {
            return;
        }
        EspGeometry.ProjectionContext context = EspGeometry.createProjectionContext(mc, event.getPartialTicks());
        if (context == null) {
            return;
        }
        boolean draw2DBox = this.elements.isSelected("2D Box");
        boolean drawName = this.elements.isSelected("Name");
        boolean drawHealth = this.tagElements.isSelected("Health");
        boolean drawPotions = this.elements.isSelected("Potions");
        boolean drawEquipment = this.elements.isSelected("Equipment");
        if (!(draw2DBox || drawName || drawPotions || drawEquipment)) {
            return;
        }
        List<RenderEntry> entries = this.collectRenderEntries(context);
        if (entries.isEmpty()) {
            return;
        }
        if (entries.size() > 1) {
            entries.sort(RENDER_DISTANCE_COMPARATOR);
        }
        DrawContext graphics = event.getGraphics();
        if (drawEquipment || drawName) {
            RenderItem.beginFrame(graphics);
        }
        boolean compactItems = this.itemMode.is("Compact");
        this.compactItemEntries.clear();
        for (RenderEntry entry : entries) {
            Entity entity = entry.entity();
            EspGeometry.ScreenBox box = entry.screenBox();
            float alpha = this.alphaForDistance(entry.distanceSqr());
            if (draw2DBox) {
                EspVisualRenderer.draw2DBox(box, entry.color(), alpha);
            }
            if (drawEquipment && entity instanceof PlayerEntity) {
                PlayerEntity player = (PlayerEntity)entity;
                this.tagRenderer.drawEquipment(player, box, entry.topAnchor(), alpha);
            }
            if (drawPotions && entity instanceof LivingEntity) {
                LivingEntity living = (LivingEntity)entity;
                this.tagRenderer.drawPotions(living, box, alpha);
            }
            if (compactItems && drawName && entity instanceof ItemEntity) {
                this.compactItemEntries.add(entry);
                continue;
            }
            if (!drawName) continue;
            this.tagRenderer.drawTag(entity, box, entry.topAnchor(), drawHealth, alpha, this.tagElements, mc, graphics);
        }
        if (!this.compactItemEntries.isEmpty()) {
            this.drawCompactItemTags(this.compactItemEntries, graphics, context);
        }
        if (drawEquipment || drawName) {
            RenderItem.flush();
        }
    }

    private void drawCompactItemTags(List<RenderEntry> itemEntries, DrawContext graphics, EspGeometry.ProjectionContext context) {
        this.compactItemClusters.clear();
        for (RenderEntry entry : itemEntries) {
            ItemEntity item;
            Vec3d position;
            Entity entity2 = entry.entity();
            if (!(entity2 instanceof ItemEntity) || !EspGeometry.isFinite(position = (item = (ItemEntity)entity2).getLerpedPos(context.tickDelta()))) continue;
            CompactItemCluster cluster = null;
            for (CompactItemCluster candidate : this.compactItemClusters) {
                if (!candidate.accepts(position)) continue;
                cluster = candidate;
                break;
            }
            if (cluster == null) {
                cluster = new CompactItemCluster(position);
                this.compactItemClusters.add(cluster);
            }
            cluster.add(item, position, this.alphaForDistance(entry.distanceSqr()));
        }
        for (CompactItemCluster cluster : this.compactItemClusters) {
            Vec3d anchor = cluster.anchor();
            EspGeometry.ScreenPoint screen = EspGeometry.projectWorldToScreenSpace(anchor, context);
            if (screen == null || screen.z() < 0.0 || screen.z() > 1.0) continue;
            double marginX = (double)context.screenWidth() * 0.35;
            double marginY = (double)context.screenHeight() * 0.35;
            if (screen.x() < -marginX || screen.x() > (double)context.screenWidth() + marginX || screen.y() < -marginY || screen.y() > (double)context.screenHeight() + marginY) continue;
            EspVisualRenderer.drawCompactItemTag(cluster.rows(), screen.x(), screen.y(), cluster.alpha(), graphics);
        }
    }

    private List<RenderEntry> collectRenderEntries(EspGeometry.ProjectionContext context) {
        this.renderEntries.clear();
        for (Entity entity : this.trackedEntities) {
            EspGeometry.ScreenBox screenBox;
            if (!this.isValidTarget(entity) || (screenBox = EspGeometry.projectEntityBox(entity, context)) == null || !EspGeometry.isOnScreen(screenBox, context)) continue;
            EspGeometry.ScreenAnchor topAnchor = EspGeometry.resolveTopAnchor(entity, context, screenBox);
            Vec3d interpolated = entity.getLerpedPos(context.tickDelta());
            this.renderEntries.add(new RenderEntry(entity, screenBox, topAnchor, context.cameraPos().squaredDistanceTo(interpolated), this.colorFor(entity)));
        }
        return this.renderEntries;
    }

    private void rebuildTargets(MinecraftClient client) {
        this.trackedEntities.clear();
        if (client == null || client.world == null || client.player == null) {
            return;
        }
        this.seenEntities.clear();
        if (this.targets.isSelected("Players")) {
            for (PlayerEntity player : client.world.getPlayers()) {
                this.addIfValid(this.seenEntities, (Entity)player);
            }
        }
        if (this.targets.isSelected("Items")) {
            for (Entity entity : client.world.getEntities()) {
                if (entity instanceof PlayerEntity) continue;
                this.addIfValid(this.seenEntities, entity);
            }
        }
    }

    private void addIfValid(Set<Entity> seen, Entity entity) {
        if (this.isValidTarget(entity) && seen.add(entity)) {
            this.trackedEntities.add(entity);
        }
    }

    private boolean isValidTarget(Entity entity) {
        if (entity == null || entity.isRemoved() || ESP.mc.player == null || ESP.mc.world == null) {
            return false;
        }
        if (entity == ESP.mc.player && ESP.mc.options.getPerspective() == Perspective.FIRST_PERSON) {
            return false;
        }
        if (this.range.getFloat() > 0.0f && entity != ESP.mc.player && ESP.mc.player.squaredDistanceTo(entity) > (double)(this.range.getFloat() * this.range.getFloat())) {
            return false;
        }
        if (!EspGeometry.isFinite(entity.getEntityPos())) {
            return false;
        }
        if (entity instanceof PlayerEntity) {
            PlayerEntity player = (PlayerEntity)entity;
            return this.targets.isSelected("Players") && !player.isSpectator() && !AntiBot.shouldIgnore(player);
        }
        if (entity instanceof ItemEntity) {
            ItemEntity item = (ItemEntity)entity;
            return this.targets.isSelected("Items") && !item.getStack().isEmpty();
        }
        return false;
    }

    private boolean shouldHideVanillaNameInternal(Entity entity) {
        if (!this.shouldHidePlayerLabels()) {
            return false;
        }
        if (entity instanceof PlayerEntity) {
            PlayerEntity player = (PlayerEntity)entity;
            return this.isPlayerLabelTarget(player);
        }
        return this.isServerTagEntity(entity) && this.isPlayerServerTagEntity(entity);
    }

    private boolean shouldSuppressServerTagEntityInternal(Entity entity) {
        if (!this.shouldHidePlayerLabels() || !this.isServerTagEntity(entity)) {
            return false;
        }
        return this.isPlayerServerTagEntity(entity);
    }

    private boolean shouldHidePlayerLabels() {
        return this.elements.isSelected("Name") && this.targets.isSelected("Players") && ESP.mc.player != null && ESP.mc.world != null;
    }

    private boolean isPlayerLabelTarget(PlayerEntity player) {
        if (player == null || player.isRemoved() || player.isSpectator() || AntiBot.shouldIgnore(player)) {
            return false;
        }
        if (player == ESP.mc.player && ESP.mc.options.getPerspective() == Perspective.FIRST_PERSON) {
            return false;
        }
        if (this.range.getFloat() > 0.0f && player != ESP.mc.player && ESP.mc.player.squaredDistanceTo((Entity)player) > (double)(this.range.getFloat() * this.range.getFloat())) {
            return false;
        }
        return EspGeometry.isFinite(player.getEntityPos());
    }

    private boolean isServerTagEntity(Entity entity) {
        if (entity == null || entity instanceof PlayerEntity) {
            return false;
        }
        if (entity instanceof DisplayEntity.TextDisplayEntity) {
            return true;
        }
        if (entity instanceof ArmorStandEntity) {
            ArmorStandEntity armorStand = (ArmorStandEntity)entity;
            return armorStand.hasCustomName() || armorStand.shouldRenderName() || armorStand.isMarker();
        }
        return entity.hasCustomName() && entity.shouldRenderName();
    }

    private boolean isPlayerServerTagEntity(Entity tagEntity) {
        if (tagEntity == null || !EspGeometry.isFinite(tagEntity.getEntityPos())) {
            return false;
        }
        String tagText = this.serverTagText(tagEntity);
        if (tagText.isBlank()) {
            return false;
        }
        for (PlayerEntity player : ESP.mc.world.getPlayers()) {
            if (!this.isPlayerLabelTarget(player) || !this.isAttachedPlayerServerTag(tagEntity, player, tagText)) continue;
            return true;
        }
        return false;
    }

    private boolean isAttachedPlayerServerTag(Entity tagEntity, PlayerEntity player, String tagText) {
        if (this.containsPlayerName(tagText, player)) {
            return this.isNearPlayerNameLabel(tagEntity, player);
        }
        return this.looksLikeHealthTag(tagText) && this.isNearPlayerHealthLabel(tagEntity, player);
    }

    private boolean isNearPlayerNameLabel(Entity tagEntity, PlayerEntity player) {
        double horizontalLimit;
        double dz;
        double dx = tagEntity.getX() - player.getX();
        if (dx * dx + (dz = tagEntity.getZ() - player.getZ()) * dz > (horizontalLimit = 1.1) * horizontalLimit) {
            return false;
        }
        double aboveFeet = tagEntity.getY() - player.getY();
        return aboveFeet >= 1.2 && aboveFeet <= 4.4;
    }

    private boolean isNearPlayerHealthLabel(Entity tagEntity, PlayerEntity player) {
        double horizontalLimit;
        double dz;
        double dx = tagEntity.getX() - player.getX();
        if (dx * dx + (dz = tagEntity.getZ() - player.getZ()) * dz > (horizontalLimit = 0.95) * horizontalLimit) {
            return false;
        }
        double aboveFeet = tagEntity.getY() - player.getY();
        return aboveFeet >= 1.25 && aboveFeet <= 3.35;
    }

    private String serverTagText(Entity entity) {
        Text text = null;
        if (entity instanceof DisplayEntity.TextDisplayEntity) {
            DisplayEntity.TextDisplayEntity textDisplay = (DisplayEntity.TextDisplayEntity)entity;
            text = textDisplay.getText();
        }
        if (text == null) {
            text = entity.getCustomName();
        }
        return this.cleanServerTagText(text == null ? "" : text.getString());
    }

    private boolean containsPlayerName(String tagText, PlayerEntity player) {
        String compactTag = this.compactSearchText(tagText);
        String scoreboardName = this.compactSearchText(player.getNameForScoreboard());
        String displayName = this.compactSearchText(player.getName().getString());
        return !scoreboardName.isBlank() && compactTag.contains(scoreboardName) || !displayName.isBlank() && compactTag.contains(displayName);
    }

    private boolean looksLikeHealthTag(String tagText) {
        String cleaned = this.cleanServerTagText(tagText).toLowerCase(Locale.ROOT);
        if (cleaned.isBlank()) {
            return false;
        }
        boolean hasHealthMarker = cleaned.contains("hp") || cleaned.contains("\u0445\u043f") || cleaned.indexOf(10084) >= 0 || cleaned.indexOf(9829) >= 0;
        int digits = 0;
        int invalid = 0;
        for (int i = 0; i < cleaned.length(); ++i) {
            char c = cleaned.charAt(i);
            if (Character.isDigit(c)) {
                ++digits;
                continue;
            }
            if (Character.isWhitespace(c) || c == '.' || c == ',' || c == '/' || c == '\u2764' || c == '\u2665' || c == '[' || c == ']' || c == '(' || c == ')' || c == 'h' || c == 'p' || c == '\u0445' || c == '\u043f') continue;
            ++invalid;
        }
        return digits > 0 && invalid == 0 && (hasHealthMarker || cleaned.trim().length() <= 4);
    }

    private String cleanServerTagText(String text) {
        if (text == null || text.isBlank()) {
            return "";
        }
        StringBuilder builder = new StringBuilder(text.length());
        boolean skipFormatting = false;
        for (int i = 0; i < text.length(); ++i) {
            char c = text.charAt(i);
            if (skipFormatting) {
                skipFormatting = false;
                continue;
            }
            if (c == '\u00a7') {
                skipFormatting = true;
                continue;
            }
            if (Character.isISOControl(c)) continue;
            builder.append(c);
        }
        return builder.toString().trim();
    }

    private String compactSearchText(String text) {
        String cleaned = this.cleanServerTagText(text).toLowerCase(Locale.ROOT);
        if (cleaned.isBlank()) {
            return "";
        }
        StringBuilder builder = new StringBuilder(cleaned.length());
        for (int i = 0; i < cleaned.length(); ++i) {
            char c = cleaned.charAt(i);
            if (!Character.isLetterOrDigit(c) && c != '_') continue;
            builder.append(c);
        }
        return builder.toString();
    }

    private int colorFor(Entity entity) {
        if (entity instanceof PlayerEntity) {
            PlayerEntity player = (PlayerEntity)entity;
            return FriendUtils.isFriend((Entity)player) ? this.friendColor.getValue().getRGB() : this.playerColor.getValue().getRGB();
        }
        return EspColors.ITEM;
    }

    private float alphaForDistance(double distanceSqr) {
        double distance = Math.sqrt(Math.max(0.0, distanceSqr));
        return (float)MathHelper.clamp((double)(1.0 - (distance - 96.0) / 80.0), (double)0.48, (double)1.0);
    }

    private static String cleanItemName(String text) {
        if (text == null || text.isBlank()) {
            return "";
        }
        StringBuilder builder = new StringBuilder(text.length());
        boolean skipFormatting = false;
        for (int i = 0; i < text.length(); ++i) {
            char c = text.charAt(i);
            if (skipFormatting) {
                skipFormatting = false;
                continue;
            }
            if (c == '\u00a7') {
                skipFormatting = true;
                continue;
            }
            if (Character.isISOControl(c)) continue;
            builder.append(c);
        }
        return builder.toString().trim();
    }

    private record RenderEntry(Entity entity, EspGeometry.ScreenBox screenBox, EspGeometry.ScreenAnchor topAnchor, double distanceSqr, int color) {
    }

    private static final class CompactItemCluster {
        private double worldX;
        private double worldY;
        private double worldZ;
        private double anchorY;
        private float alpha;
        private int entries;
        private final Map<CompactItemKey, CompactItemRowAccumulator> rows = new LinkedHashMap<CompactItemKey, CompactItemRowAccumulator>();
        private final List<CompactItemRowAccumulator> sortedRows = new ArrayList<CompactItemRowAccumulator>();
        private final List<EspVisualRenderer.ItemTagRow> renderRows = new ArrayList<EspVisualRenderer.ItemTagRow>();

        private CompactItemCluster(Vec3d first) {
            this.worldX = first.x;
            this.worldY = first.y;
            this.worldZ = first.z;
            this.anchorY = first.y + 0.72;
        }

        private boolean accepts(Vec3d position) {
            double dx = position.x - this.worldX;
            double dy = Math.abs(position.y - this.worldY);
            double dz = position.z - this.worldZ;
            return dx * dx + dz * dz <= 7.29 && dy <= 1.75;
        }

        private void add(ItemEntity item, Vec3d position, float entryAlpha) {
            double nextWeight = (double)this.entries + 1.0;
            this.worldX = (this.worldX * (double)this.entries + position.x) / nextWeight;
            this.worldY = (this.worldY * (double)this.entries + position.y) / nextWeight;
            this.worldZ = (this.worldZ * (double)this.entries + position.z) / nextWeight;
            this.anchorY = Math.max(this.anchorY, position.y + 0.72);
            this.alpha = Math.max(this.alpha, entryAlpha);
            ++this.entries;
            ItemStack stack = item.getStack();
            String name = ESP.cleanItemName(stack.getName().getString());
            String id = Registries.ITEM.getId((Object)stack.getItem()).toString();
            CompactItemKey key = new CompactItemKey(id, name);
            this.rows.computeIfAbsent(key, ignored -> new CompactItemRowAccumulator(stack.copy(), id, name)).add(stack.getCount());
        }

        private List<EspVisualRenderer.ItemTagRow> rows() {
            this.sortedRows.clear();
            this.sortedRows.addAll(this.rows.values());
            if (this.sortedRows.size() > 1) {
                this.sortedRows.sort(COMPACT_ITEM_ROW_COMPARATOR);
            }
            this.renderRows.clear();
            for (CompactItemRowAccumulator row : this.sortedRows) {
                this.renderRows.add(new EspVisualRenderer.ItemTagRow(row.stack(), row.name(), row.count()));
            }
            return this.renderRows;
        }

        private Vec3d anchor() {
            return new Vec3d(this.worldX, this.anchorY, this.worldZ);
        }

        private float alpha() {
            return this.alpha;
        }
    }

    private static final class CompactItemRowAccumulator {
        private final ItemStack stack;
        private final String id;
        private final String name;
        private int count;

        private CompactItemRowAccumulator(ItemStack stack, String id, String name) {
            this.stack = stack;
            this.id = id;
            this.name = name;
            this.stack.setCount(1);
        }

        private void add(int amount) {
            this.count = Math.max(1, Math.min(Integer.MAX_VALUE, this.count + Math.max(1, amount)));
        }

        private String id() {
            return this.id;
        }

        private ItemStack stack() {
            return this.stack;
        }

        private String name() {
            return this.name;
        }

        private int count() {
            return this.count;
        }
    }

    private record CompactItemKey(String id, String name) {
    }
}

