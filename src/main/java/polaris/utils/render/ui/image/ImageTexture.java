package polaris.utils.render.ui.image;

import net.minecraft.client.texture.TextureSetup;
import net.minecraft.util.Identifier;

record ImageTexture(Identifier id, TextureSetup setup, boolean nearestFilter, int width, int height) {
    float drawWidth(float size) {
        if (this.width <= 0 || this.height <= 0 || this.width >= this.height) {
            return size;
        }
        return size * ((float)this.width / (float)this.height);
    }

    float drawHeight(float size) {
        if (this.width <= 0 || this.height <= 0 || this.height >= this.width) {
            return size;
        }
        return size * ((float)this.height / (float)this.width);
    }
}

