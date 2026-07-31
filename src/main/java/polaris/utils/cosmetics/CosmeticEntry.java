package polaris.utils.cosmetics;

import java.nio.file.Path;
import net.minecraft.util.Identifier;

public final class CosmeticEntry {
    private final Path folder;
    private final String id;
    private final String displayName;
    private final Kind kind;
    private Identifier preview;
    private boolean previewLoaded;

    CosmeticEntry(Path folder, String id, String displayName, Kind kind) {
        this.folder = folder;
        this.id = id;
        this.displayName = displayName;
        this.kind = kind;
    }

    public Path folder() {
        return this.folder;
    }

    public String id() {
        return this.id;
    }

    public String displayName() {
        return this.displayName;
    }

    public Kind kind() {
        return this.kind;
    }

    public Identifier preview() {
        return this.preview;
    }

    boolean previewLoaded() {
        return this.previewLoaded;
    }

    void setPreview(Identifier preview) {
        this.preview = preview;
        this.previewLoaded = true;
    }

    public static enum Kind {
        MODEL("Models"),
        HEAD("Head"),
        WEAPON("Weapons");

        private final String tabName;

        private Kind(String tabName) {
            this.tabName = tabName;
        }

        public String tabName() {
            return this.tabName;
        }
    }
}

