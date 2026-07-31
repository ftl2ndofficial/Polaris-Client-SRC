package polaris.utils.cosmetics;

import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.nio.file.attribute.FileAttribute;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.stream.Stream;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.client.texture.NativeImage;
import net.minecraft.client.texture.NativeImageBackedTexture;
import net.minecraft.client.texture.AbstractTexture;
import net.minecraft.util.Identifier;
import net.minecraft.client.MinecraftClient;
import polaris.utils.cosmetics.CosmeticEntry;
import polaris.utils.render.ui.Render2D;

public final class CosmeticsRepository {
    private static final String FOLDER = "cosmetics";
    private static final String AVATAR_FILE = "avatar.json";
    private static final String PREVIEW_FILE = "avatar.png";
    private static final String HEAD_PREFIX = "head-";
    private static final String WEAPON_PREFIX = "weapon-";
    private static final List<CosmeticEntry> entries = new ArrayList<CosmeticEntry>();
    private static boolean scanned;

    private CosmeticsRepository() {
    }

    public static Path directory() {
        return FabricLoader.getInstance().getGameDir().resolve("Polaris").resolve(FOLDER);
    }

    public static List<CosmeticEntry> all() {
        if (!scanned) {
            CosmeticsRepository.rescan();
        }
        return entries;
    }

    public static List<CosmeticEntry> of(CosmeticEntry.Kind kind) {
        ArrayList<CosmeticEntry> filtered = new ArrayList<CosmeticEntry>();
        for (CosmeticEntry entry : CosmeticsRepository.all()) {
            if (entry.kind() != kind) continue;
            filtered.add(entry);
        }
        return filtered;
    }

    public static CosmeticEntry byId(String id) {
        if (id == null || id.isBlank()) {
            return null;
        }
        for (CosmeticEntry entry : CosmeticsRepository.all()) {
            if (!entry.id().equals(id)) continue;
            return entry;
        }
        return null;
    }

    public static void rescan() {
        scanned = true;
        entries.clear();
        Path root = CosmeticsRepository.directory();
        if (!Files.isDirectory(root, new LinkOption[0])) {
            try {
                Files.createDirectories(root, new FileAttribute[0]);
            }
            catch (Throwable throwable) {
                // empty catch block
            }
            return;
        }
        try (Stream<Path> stream = Files.list(root);){
            stream.filter(x$0 -> Files.isDirectory(x$0, new LinkOption[0])).filter(dir -> Files.isRegularFile(dir.resolve(AVATAR_FILE), new LinkOption[0])).forEach(dir -> entries.add(CosmeticsRepository.toEntry(dir)));
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        entries.sort(Comparator.comparing(e -> e.kind().ordinal()).thenComparing(e -> e.displayName().toLowerCase(Locale.ROOT)));
    }

    private static CosmeticEntry toEntry(Path dir) {
        String label;
        CosmeticEntry.Kind kind;
        String folderName = dir.getFileName().toString();
        String lower = folderName.toLowerCase(Locale.ROOT);
        if (lower.startsWith(HEAD_PREFIX)) {
            kind = CosmeticEntry.Kind.HEAD;
            label = folderName.substring(HEAD_PREFIX.length());
        } else if (lower.startsWith(WEAPON_PREFIX)) {
            kind = CosmeticEntry.Kind.WEAPON;
            label = folderName.substring(WEAPON_PREFIX.length());
        } else {
            kind = CosmeticEntry.Kind.MODEL;
            label = folderName;
        }
        int dash = label.indexOf(" - ");
        if (dash > 0) {
            label = label.substring(0, dash);
        }
        return new CosmeticEntry(dir, folderName, label.replace('_', ' ').trim(), kind);
    }

    public static Identifier preview(CosmeticEntry entry) {
        Identifier identifier2;
        block11: {
            if (entry == null) {
                return null;
            }
            if (entry.previewLoaded()) {
                return entry.preview();
            }
            entry.setPreview(null);
            Path file = entry.folder().resolve(PREVIEW_FILE);
            if (!Files.isRegularFile(file, new LinkOption[0])) {
                return null;
            }
            InputStream in = Files.newInputStream(file, new OpenOption[0]);
            try {
                NativeImage image = NativeImage.read((InputStream)in);
                Identifier id = Identifier.of((String)"cataclysm", (String)("cosmetics/" + CosmeticsRepository.sanitize(entry.id())));
                MinecraftClient.getInstance().getTextureManager().registerTexture(id, (AbstractTexture)new NativeImageBackedTexture(entry::id, image));
                Render2D.invalidateImageTexture(id);
                entry.setPreview(id);
                identifier2 = id;
                if (in == null) break block11;
            }
            catch (Throwable throwable) {
                try {
                    if (in != null) {
                        try {
                            in.close();
                        }
                        catch (Throwable throwable2) {
                            throwable.addSuppressed(throwable2);
                        }
                    }
                    throw throwable;
                }
                catch (Throwable ignored) {
                    return null;
                }
            }
            in.close();
        }
        return identifier2;
    }

    private static String sanitize(String raw) {
        StringBuilder out = new StringBuilder(raw.length());
        for (int n : raw.toLowerCase(Locale.ROOT).toCharArray()) {
            out.append((char)(n >= 97 && n <= 122 || n >= 48 && n <= 57 || n == 95 || n == 46 || n == 45 ? n : 95));
        }
        return out.toString();
    }
}

