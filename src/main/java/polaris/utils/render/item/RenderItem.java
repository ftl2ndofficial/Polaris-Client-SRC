package polaris.utils.render.item;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.systems.RenderPass;
import net.fabricmc.fabric.api.resource.v1.ResourceLoader;
import net.fabricmc.fabric.api.resource.v1.reloader.SimpleResourceReloader;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Identifier;
import net.minecraft.resource.ResourceType;
import net.minecraft.resource.ResourceReloader;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.registry.Registries;
import polaris.utils.render.color.ColorUtil;
import polaris.utils.render.item.BuiltRenderItem;
import polaris.utils.render.item.CustomItemRenderer;
import polaris.utils.render.item.RenderItemOptions;
import polaris.utils.render.ui.Render2D;
import polaris.utils.render.ui.font.FontType;

public final class RenderItem {
    private static boolean reloadListenerRegistered;

    private RenderItem() {
    }

    public static void init() {
        RenderItem.registerReloadListener();
    }

    public static void beginFrame(DrawContext graphics) {
        RenderItem.renderer().beginFrame(graphics);
    }

    public static void flush() {
        RenderItem.renderer().flush();
    }

    public static void item(String id, float x, float y, float size) {
        RenderItem.item(RenderItem.stackOf(id), x, y, size, RenderItemOptions.defaults());
    }

    public static void item(String id, float x, float y, float size, RenderItemOptions options) {
        RenderItem.item(RenderItem.stackOf(id), x, y, size, options);
    }

    public static void item(ItemStack stack, float x, float y, float size) {
        RenderItem.item(stack, x, y, size, RenderItemOptions.defaults());
    }

    public static void item(ItemStack stack, float x, float y, float size, float alpha) {
        RenderItem.item(stack, x, y, size, RenderItemOptions.decorated(alpha));
    }

    public static void item(ItemStack stack, float x, float y, float size, RenderItemOptions options) {
        BuiltRenderItem item = new BuiltRenderItem(stack, x, y, size, options, 0);
        RenderItem.renderer().enqueue(item);
        RenderItem.drawDecorations(item);
    }

    public static void close() {
        CustomItemRenderer.closeInstance();
    }

    public static void beginGuiFrame() {
        RenderItem.renderer().beginGuiFrame();
    }

    public static void prepareBuffers() {
        RenderItem.renderer().prepareBuffers();
    }

    public static boolean isItemPipeline(RenderPipeline pipeline) {
        return RenderItem.renderer().isItemPipeline(pipeline);
    }

    public static void bindParams(RenderPass renderPass) {
        RenderItem.renderer().bindParams(renderPass);
    }

    public static void clearCaches() {
        RenderItem.renderer().clearCaches();
    }

    private static void drawDecorations(BuiltRenderItem item) {
        if (item == null || !item.visible()) {
            return;
        }
        ItemStack stack = item.stack();
        RenderItemOptions options = item.options();
        if (options.showDurability() && stack.isItemBarVisible()) {
            RenderItem.drawDurabilityBar(stack, item.x(), item.y(), item.size(), options.alpha());
        }
        if (options.showCount() && stack.getCount() > 1) {
            RenderItem.drawCount(stack.getCount(), item.x(), item.y(), item.size(), options.alpha());
        }
    }

    private static void drawDurabilityBar(ItemStack stack, float x, float y, float size, float alpha) {
        float barWidth = Math.max(8.0f, size * 0.78f);
        float barHeight = Math.max(1.5f, size * 0.07f);
        float barX = x + (size - barWidth) * 0.5f;
        float barY = y + size - barHeight - Math.max(1.0f, size * 0.08f);
        float fill = Math.max(0.0f, Math.min(1.0f, (float)stack.getItemBarStep() / 13.0f));
        int barColor = stack.getItemBarColor();
        Render2D.rect(barX, barY, barWidth, barHeight, barHeight * 0.5f, ColorUtil.rgba(0, 0, 0, Math.round(150.0f * alpha)));
        Render2D.rect(barX, barY, Math.max(1.0f, barWidth * fill), barHeight, barHeight * 0.5f, ColorUtil.rgba(barColor >>> 16 & 0xFF, barColor >>> 8 & 0xFF, barColor & 0xFF, Math.round(240.0f * alpha)));
    }

    private static void drawCount(int count, float x, float y, float size, float alpha) {
        String text = Integer.toString(count);
        float textSize = Math.max(4.0f, Math.min(6.0f, size * 0.5f));
        float textWidth = Render2D.textWidth(FontType.SEMIBOLD, text, textSize);
        float textX = x + size - textWidth + size * 0.08f;
        float textY = y + size - textSize + size * 0.04f;
        float shadowOffset = Math.max(0.35f, Math.min(0.75f, size * 0.07f));
        int shadowAlpha = Math.round(170.0f * alpha);
        int textAlpha = Math.round(255.0f * alpha);
        Render2D.text(FontType.SEMIBOLD, text, textX + shadowOffset, textY + shadowOffset, textSize, ColorUtil.rgba(0, 0, 0, shadowAlpha));
        Render2D.text(FontType.SEMIBOLD, text, textX, textY, textSize, ColorUtil.rgba(255, 255, 255, textAlpha));
    }

    private static ItemStack stackOf(String rawId) {
        Identifier id;
        if (rawId == null || rawId.isBlank()) {
            return ItemStack.EMPTY;
        }
        Identifier identifier2 = id = rawId.indexOf(58) >= 0 ? Identifier.tryParse((String)rawId.trim()) : Identifier.ofVanilla((String)rawId.trim());
        if (id == null) {
            return ItemStack.EMPTY;
        }
        Item item = Registries.ITEM.getOptionalValue(id).orElse(null);
        return item == null ? ItemStack.EMPTY : item.getDefaultStack();
    }

    private static CustomItemRenderer renderer() {
        return CustomItemRenderer.getInstance();
    }

    private static void registerReloadListener() {
        if (reloadListenerRegistered) {
            return;
        }
        Identifier id = Identifier.of((String)"cataclysm", (String)"render_item_cache");
        ResourceLoader.get((ResourceType)ResourceType.CLIENT_RESOURCES).registerReloader(id, (ResourceReloader)new SimpleResourceReloader<Void>(){

            protected Void prepare(ResourceReloader.Store state) {
                return null;
            }

            protected void apply(Void prepared, ResourceReloader.Store state) {
                RenderItem.clearCaches();
            }
        });
        reloadListenerRegistered = true;
    }
}

