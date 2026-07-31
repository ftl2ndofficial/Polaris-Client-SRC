package polaris.api.module.impl.visual.esp;

import polaris.utils.render.ui.font.FontType;

record TagPart(FontType font, String text, int color, float yOffset) {
    TagPart(FontType font, String text, int color) {
        this(font, text, color, 0.0f);
    }

    TagPart withYOffset(float yOffset) {
        return new TagPart(this.font, this.text, this.color, yOffset);
    }
}

