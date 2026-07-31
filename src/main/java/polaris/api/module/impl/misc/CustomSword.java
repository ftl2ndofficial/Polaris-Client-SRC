package polaris.api.module.impl.misc;

import java.util.List;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.registry.tag.ItemTags;
import net.minecraft.component.type.CustomModelDataComponent;
import net.minecraft.component.DataComponentTypes;
import polaris.api.module.Module;
import polaris.api.module.ModuleCategory;
import polaris.api.settings.impl.BooleanSetting;
import polaris.api.settings.impl.ModeSetting;

public final class CustomSword
extends Module {
    private static final String NONE = "\u041d\u0435\u0442";
    private static final String[] MODELS = new String[]{"Abominable Blade", "Abominable Great Saber", "Abominable Scythe", "Acidic Cleaver", "Amethyst Shuriken", "Ancient Royal Great Sword", "Aquatic Sacred Blade", "Arcanethyst", "Ashura's Blade", "Awakened Lichblade", "Blood Edge", "Bloody Death", "Bramblethorn", "Brimstone Claymore", "Carian Knight's Sword", "Chrono Blade", "Corrupted Mythic Blade", "Creation Splitter", "Crescent Rose", "Cyber Katana", "Cyber Mantis Blade", "Cyber Sword", "Cybernetic Chainsaw Blade", "Cybernetic Katana", "Cybernetic Knife", "Dainsleif", "Dark Blade", "Dark Cleaver", "Death Knight's Dagger", "Death Knight's Sword", "Demigod's Unholy Blade", "Demigod's Unholy Halberd", "Demon Lord's Great Axe", "Demon Lord's Sword", "Demonic Blade", "Demonic Cleaver", "Divine Axe Rhitta", "Divine Justice", "Divine Punisher", "Divine Reaper", "Dragon Slaying blade", "Edge Of The Astral Plane", "Emberblade", "Enigma", "Epic Sword", "Estoc", "Fallen God's Spear", "Fallen God's Sword", "Floral Longsword", "Floral Sabre", "Forest Guardian's Glaive", "Frost Axe", "Frost Blade", "Frost Scythe", "Hearthflame", "Hero Sword", "Holy Moonlight Sword", "Hornet's Needle", "Icewhisper", "Jade Halberd", "Katana", "Legendary Sword", "Longsword", "Magi Scythe", "Masamune", "Mjolnir", "Molten Blade", "Molten Sword", "Muramasa", "Mystical Spellblade", "Mythic Blade", "Ocean's Rage", "Partisan", "Pharaoh's Treasure", "Pheonix Grace", "Plague Longsword", "Power Fuse Hammer", "Power Fuse Sword", "Requiem of the Ninth Abyss", "Ribbon Cleaver", "Righteous Relic", "Rivers Of Blood", "Royal Chakram", "Royal Rapier", "Sabre", "Scissor Blade", "Sculk Cleaver", "Sculk Scythe", "Sculk Sword", "Sentinel's Will", "Silverine Blade", "Soul Claws", "Soul Collector", "Soul Devourer", "Soul Edge", "Soul Harvester", "Soul Stealer", "Soulrender", "Star's Edge", "Steel Sword", "Stop Sign", "Storm Bringer", "Storm's Edge", "Sunbreak", "Tengen's Blade", "Terra Blade", "Thousand Demon Daggers", "Thunder Bringer", "Thunderbrand", "True Excalibur", "Vampiric Needle", "Wakizashi", "Watcher Claymore", "Watching Warglaive", "Waxweaver", "Whisperwind", "Wickpiercer", "Wraith Scythe", "Yoru"};
    private static CustomSword instance;
    private final BooleanSetting perSword = this.register(new BooleanSetting("\u0414\u043b\u044f \u043a\u0430\u0436\u0434\u043e\u0433\u043e \u043c\u0435\u0447\u0430", "\u0412\u044b\u0431\u0438\u0440\u0430\u0442\u044c \u043c\u043e\u0434\u0435\u043b\u044c \u043e\u0442\u0434\u0435\u043b\u044c\u043d\u043e \u0434\u043b\u044f \u043a\u0430\u0436\u0434\u043e\u0433\u043e \u0442\u0438\u043f\u0430 \u043c\u0435\u0447\u0430", false));
    private final ModeSetting modelAll = this.register(new ModeSetting("\u041c\u043e\u0434\u0435\u043b\u044c (\u043e\u0431\u0449\u0430\u044f)", "\u041c\u043e\u0434\u0435\u043b\u044c \u0434\u043b\u044f \u0432\u0441\u0435\u0445 \u043c\u0435\u0447\u0435\u0439", "Katana", MODELS));
    private final ModeSetting modelWooden = this.register(new ModeSetting("\u0414\u0435\u0440\u0435\u0432\u044f\u043d\u043d\u044b\u0439 \u043c\u0435\u0447", "\u041c\u043e\u0434\u0435\u043b\u044c \u0434\u043b\u044f \u0434\u0435\u0440\u0435\u0432\u044f\u043d\u043d\u043e\u0433\u043e \u043c\u0435\u0447\u0430", "\u041d\u0435\u0442", CustomSword.buildModelsWithNone()));
    private final ModeSetting modelStone = this.register(new ModeSetting("\u041a\u0430\u043c\u0435\u043d\u043d\u044b\u0439 \u043c\u0435\u0447", "\u041c\u043e\u0434\u0435\u043b\u044c \u0434\u043b\u044f \u043a\u0430\u043c\u0435\u043d\u043d\u043e\u0433\u043e \u043c\u0435\u0447\u0430", "\u041d\u0435\u0442", CustomSword.buildModelsWithNone()));
    private final ModeSetting modelIron = this.register(new ModeSetting("\u0416\u0435\u043b\u0435\u0437\u043d\u044b\u0439 \u043c\u0435\u0447", "\u041c\u043e\u0434\u0435\u043b\u044c \u0434\u043b\u044f \u0436\u0435\u043b\u0435\u0437\u043d\u043e\u0433\u043e \u043c\u0435\u0447\u0430", "\u041d\u0435\u0442", CustomSword.buildModelsWithNone()));
    private final ModeSetting modelGolden = this.register(new ModeSetting("\u0417\u043e\u043b\u043e\u0442\u043e\u0439 \u043c\u0435\u0447", "\u041c\u043e\u0434\u0435\u043b\u044c \u0434\u043b\u044f \u0437\u043e\u043b\u043e\u0442\u043e\u0433\u043e \u043c\u0435\u0447\u0430", "\u041d\u0435\u0442", CustomSword.buildModelsWithNone()));
    private final ModeSetting modelDiamond = this.register(new ModeSetting("\u0410\u043b\u043c\u0430\u0437\u043d\u044b\u0439 \u043c\u0435\u0447", "\u041c\u043e\u0434\u0435\u043b\u044c \u0434\u043b\u044f \u0430\u043b\u043c\u0430\u0437\u043d\u043e\u0433\u043e \u043c\u0435\u0447\u0430", "Katana", CustomSword.buildModelsWithNone()));
    private final ModeSetting modelNetherite = this.register(new ModeSetting("\u041d\u0435\u0437\u0435\u0440\u0438\u0442\u043e\u0432\u044b\u0439 \u043c\u0435\u0447", "\u041c\u043e\u0434\u0435\u043b\u044c \u0434\u043b\u044f \u043d\u0435\u0437\u0435\u0440\u0438\u0442\u043e\u0432\u043e\u0433\u043e \u043c\u0435\u0447\u0430", "Katana", CustomSword.buildModelsWithNone()));

    public CustomSword() {
        super("Custom Sword", "\u0417\u0430\u043c\u0435\u043d\u044f\u0435\u0442 \u0432\u0438\u0437\u0443\u0430\u043b\u044c\u043d\u0443\u044e \u043c\u043e\u0434\u0435\u043b\u044c \u043c\u0435\u0447\u0430 \u0432 \u0440\u0443\u043a\u0430\u0445", ModuleCategory.MISC);
        this.modelAll.visibleWhen(() -> (Boolean)this.perSword.getValue() == false);
        this.modelWooden.visibleWhen(this.perSword::getValue);
        this.modelStone.visibleWhen(this.perSword::getValue);
        this.modelIron.visibleWhen(this.perSword::getValue);
        this.modelGolden.visibleWhen(this.perSword::getValue);
        this.modelDiamond.visibleWhen(this.perSword::getValue);
        this.modelNetherite.visibleWhen(this.perSword::getValue);
        instance = this;
    }

    public static CustomSword getInstance() {
        return instance;
    }

    public ItemStack getRenderStack(ItemStack stack) {
        if (!this.isEnabled() || stack == null || stack.isEmpty() || !stack.isIn(ItemTags.SWORDS)) {
            return stack;
        }
        String modelName = this.getModelForStack(stack);
        if (modelName == null || modelName.equals(NONE)) {
            return stack;
        }
        ItemStack copy = stack.copy();
        copy.set(DataComponentTypes.CUSTOM_MODEL_DATA, (Object)new CustomModelDataComponent(List.of(), List.of(), List.of(modelName), List.of()));
        return copy;
    }

    private String getModelForStack(ItemStack stack) {
        if (!((Boolean)this.perSword.getValue()).booleanValue()) {
            return (String)this.modelAll.getValue();
        }
        if (stack.isOf(Items.WOODEN_SWORD)) {
            return (String)this.modelWooden.getValue();
        }
        if (stack.isOf(Items.STONE_SWORD)) {
            return (String)this.modelStone.getValue();
        }
        if (stack.isOf(Items.IRON_SWORD)) {
            return (String)this.modelIron.getValue();
        }
        if (stack.isOf(Items.GOLDEN_SWORD)) {
            return (String)this.modelGolden.getValue();
        }
        if (stack.isOf(Items.DIAMOND_SWORD)) {
            return (String)this.modelDiamond.getValue();
        }
        if (stack.isOf(Items.NETHERITE_SWORD)) {
            return (String)this.modelNetherite.getValue();
        }
        return (String)this.modelAll.getValue();
    }

    private static String[] buildModelsWithNone() {
        String[] result = new String[MODELS.length + 1];
        result[0] = NONE;
        System.arraycopy(MODELS, 0, result, 1, MODELS.length);
        return result;
    }
}

