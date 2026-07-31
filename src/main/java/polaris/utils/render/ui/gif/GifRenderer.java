package polaris.utils.render.ui.gif;

import java.awt.AlphaComposite;
import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.image.BufferedImage;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import javax.imageio.ImageReader;
import javax.imageio.metadata.IIOMetadata;
import javax.imageio.metadata.IIOMetadataNode;
import net.minecraft.client.texture.NativeImage;
import net.minecraft.client.texture.NativeImageBackedTexture;
import net.minecraft.client.texture.AbstractTexture;
import net.minecraft.util.Identifier;
import net.minecraft.client.MinecraftClient;
import net.minecraft.resource.ResourceManager;
import org.w3c.dom.Node;
import polaris.utils.render.ui.Render2D;
import polaris.utils.render.ui.image.ImageRenderer;

public final class GifRenderer
implements AutoCloseable {
    public static final float DEFAULT_FPS = 30.0f;
    private final Identifier resourceId;
    private final Identifier textureId;
    private final float fps;
    private final AtomicBoolean loading = new AtomicBoolean(false);
    private volatile boolean ready;
    private volatile boolean failed;
    private volatile String failReason;
    private static final long DECODE_BUDGET_BYTES = 0xC000000L;
    private int frameW;
    private int frameH;
    private int[][] framePixels = new int[0][];
    private NativeImage uploadImage;
    private NativeImageBackedTexture texture;
    private int currentFrame = -1;
    private long lastFrameNs;
    private long frameDurationNs;

    public GifRenderer(Identifier resourceId) {
        this(resourceId, 30.0f);
    }

    public GifRenderer(Identifier resourceId, float fps) {
        this.resourceId = resourceId;
        this.fps = Math.max(1.0f, fps);
        this.frameDurationNs = (long)(1.0E9f / this.fps);
        this.textureId = Identifier.of((String)resourceId.getNamespace(), (String)("dynamic/gif/" + resourceId.getPath().replace('/', '_').replace('.', '_')));
    }

    public boolean isReady() {
        return this.ready && this.framePixels.length > 0 && this.texture != null;
    }

    public boolean isFailed() {
        return this.failed;
    }

    public String failReason() {
        return this.failReason;
    }

    public boolean isLoading() {
        return this.loading.get();
    }

    public int frameCount() {
        return this.framePixels.length;
    }

    public int width() {
        return this.frameW;
    }

    public int height() {
        return this.frameH;
    }

    public Identifier textureId() {
        return this.textureId;
    }

    /*
     * Exception decompiling
     */
    public Decoded decodeFrom(ResourceManager resources) throws Exception {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Started 2 blocks at once
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.getStartingBlocks(Op04StructuredStatement.java:412)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:487)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.createInitialStructuredBlock(Op03SimpleStatement.java:736)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:850)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    public void applyDecoded(Decoded decoded) {
        if (decoded == null || decoded.frames == null || decoded.frames.length == 0) {
            this.fail("No frames decoded");
            return;
        }
        try {
            this.releaseGpu();
            this.failed = false;
            this.failReason = null;
            this.frameW = decoded.width;
            this.frameH = decoded.height;
            this.framePixels = decoded.frames;
            this.uploadInitial(decoded.frames[0], decoded.width, decoded.height);
            this.ready = true;
            this.lastFrameNs = System.nanoTime();
            this.loading.set(false);
        }
        catch (Throwable t) {
            this.fail(t.getMessage() != null ? t.getMessage() : t.getClass().getSimpleName());
        }
    }

    public void markFailed(String reason) {
        this.fail(reason);
    }

    public void ensureLoaded() {
        if (this.ready || this.failed || !this.loading.compareAndSet(false, true)) {
            return;
        }
        Thread t = new Thread(this::loadBlocking, "gif-load-" + this.resourceId.getPath());
        t.setDaemon(true);
        t.start();
    }

    private void loadBlocking() {
        try {
            MinecraftClient mc = MinecraftClient.getInstance();
            if (mc == null || mc.getResourceManager() == null) {
                this.fail("Minecraft not ready");
                return;
            }
            Decoded decoded = this.decodeFrom(mc.getResourceManager());
            MinecraftClient.getInstance().execute(() -> this.applyDecoded(decoded));
        }
        catch (Throwable t) {
            this.fail(t.getMessage() != null ? t.getMessage() : t.getClass().getSimpleName());
        }
    }

    private static List<int[]> compositeFrames(ImageReader reader, int count, int screenW, int screenH) throws Exception {
        int budgetFrames;
        long bytesPerFrame = (long)screenW * (long)screenH * 4L;
        int n = budgetFrames = bytesPerFrame <= 0L ? count : (int)Math.max(1L, 0xC000000L / bytesPerFrame);
        if (budgetFrames < count) {
            System.err.println("[Polaris] GIF has " + count + " frames at " + screenW + "x" + screenH + "; keeping the first " + budgetFrames + " to stay inside the 192 MB decode budget.");
            count = budgetFrames;
        }
        ArrayList<int[]> out = new ArrayList<int[]>(count);
        BufferedImage canvas = new BufferedImage(screenW, screenH, 2);
        Graphics2D g = canvas.createGraphics();
        g.setComposite(AlphaComposite.SrcOver);
        g.setBackground(new Color(0, 0, 0, 0));
        g.clearRect(0, 0, screenW, screenH);
        BufferedImage restore = null;
        int lastDisposal = 0;
        int lastX = 0;
        int lastY = 0;
        int lastW = 0;
        int lastH = 0;
        for (int i = 0; i < count; ++i) {
            BufferedImage raw = reader.read(i);
            if (raw == null) continue;
            FrameMeta meta = GifRenderer.readFrameMeta(reader, i);
            int fx = meta.x;
            int fy = meta.y;
            int fw = raw.getWidth();
            int fh = raw.getHeight();
            if (i > 0) {
                GifRenderer.applyDisposal(g, canvas, restore, lastDisposal, lastX, lastY, lastW, lastH, screenW, screenH);
            }
            restore = meta.disposal == 3 ? GifRenderer.copyImage(canvas) : null;
            g.setComposite(AlphaComposite.SrcOver);
            g.drawImage((Image)raw, fx, fy, null);
            out.add(GifRenderer.copyArgb(canvas));
            lastDisposal = meta.disposal;
            lastX = fx;
            lastY = fy;
            lastW = fw;
            lastH = fh;
        }
        g.dispose();
        return out;
    }

    private static void applyDisposal(Graphics2D g, BufferedImage canvas, BufferedImage restore, int disposal, int x, int y, int w, int h, int sw, int sh) {
        switch (disposal) {
            case 2: {
                g.setComposite(AlphaComposite.Clear);
                g.fillRect(x, y, w, h);
                g.setComposite(AlphaComposite.SrcOver);
                break;
            }
            case 3: {
                if (restore == null) break;
                g.setComposite(AlphaComposite.Src);
                g.drawImage((Image)restore, 0, 0, null);
                g.setComposite(AlphaComposite.SrcOver);
                break;
            }
        }
    }

    private static BufferedImage copyImage(BufferedImage src) {
        BufferedImage copy = new BufferedImage(src.getWidth(), src.getHeight(), 2);
        Graphics2D g = copy.createGraphics();
        g.setComposite(AlphaComposite.Src);
        g.drawImage((Image)src, 0, 0, null);
        g.dispose();
        return copy;
    }

    private static int[] copyArgb(BufferedImage img) {
        int w = img.getWidth();
        int h = img.getHeight();
        int[] pixels = new int[w * h];
        img.getRGB(0, 0, w, h, pixels, 0, w);
        for (int i = 0; i < pixels.length; ++i) {
            int a = pixels[i] >>> 24 & 0xFF;
            if (a >= 250) {
                pixels[i] = 0xFF000000 | pixels[i] & 0xFFFFFF;
                continue;
            }
            if (a > 5) continue;
            pixels[i] = 0;
        }
        return pixels;
    }

    private static FrameMeta readFrameMeta(ImageReader reader, int index) {
        int disposal = 0;
        int x = 0;
        int y = 0;
        try {
            IIOMetadataNode imgDesc;
            IIOMetadata meta = reader.getImageMetadata(index);
            if (meta == null) {
                return new FrameMeta(0, 0, 0);
            }
            String format = meta.getNativeMetadataFormatName();
            IIOMetadataNode root = (IIOMetadataNode)meta.getAsTree(format);
            IIOMetadataNode gce = GifRenderer.getNode(root, "GraphicControlExtension");
            if (gce != null) {
                String d = gce.getAttribute("disposalMethod");
                disposal = "restoreToBackgroundColor".equals(d) ? 2 : ("restoreToPrevious".equals(d) ? 3 : ("doNotDispose".equals(d) ? 1 : 0));
            }
            if ((imgDesc = GifRenderer.getNode(root, "ImageDescriptor")) != null) {
                String xs = imgDesc.getAttribute("imageLeftPosition");
                String ys = imgDesc.getAttribute("imageTopPosition");
                if (xs != null && !xs.isEmpty()) {
                    x = Integer.parseInt(xs);
                }
                if (ys != null && !ys.isEmpty()) {
                    y = Integer.parseInt(ys);
                }
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return new FrameMeta(disposal, x, y);
    }

    private static IIOMetadataNode getNode(IIOMetadataNode root, String name) {
        if (root == null) {
            return null;
        }
        if (name.equals(root.getNodeName())) {
            return root;
        }
        for (int i = 0; i < root.getLength(); ++i) {
            Node node = root.item(i);
            if (!(node instanceof IIOMetadataNode)) continue;
            IIOMetadataNode child = (IIOMetadataNode)node;
            if (name.equals(child.getNodeName())) {
                return child;
            }
            IIOMetadataNode deep = GifRenderer.getNode(child, name);
            if (deep == null) continue;
            return deep;
        }
        return null;
    }

    private void fail(String reason) {
        this.failed = true;
        this.failReason = reason;
        this.loading.set(false);
    }

    private void uploadInitial(int[] argb, int w, int h) {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc == null) {
            throw new IllegalStateException("no mc");
        }
        this.uploadImage = new NativeImage(w, h, false);
        GifRenderer.writeArgbToNative(argb, this.uploadImage);
        this.texture = new NativeImageBackedTexture(() -> "gif/" + this.resourceId.getPath(), this.uploadImage);
        mc.getTextureManager().registerTexture(this.textureId, (AbstractTexture)this.texture);
        ImageRenderer.invalidateTexture(this.textureId);
        this.currentFrame = 0;
    }

    private void releaseGpu() {
        this.ready = false;
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc != null && mc.getTextureManager() != null && this.texture != null) {
            try {
                mc.getTextureManager().destroyTexture(this.textureId);
            }
            catch (Throwable throwable) {
                // empty catch block
            }
        }
        ImageRenderer.invalidateTexture(this.textureId);
        this.texture = null;
        this.uploadImage = null;
        this.currentFrame = -1;
    }

    private static void writeArgbToNative(int[] argb, NativeImage img) {
        int w = img.getWidth();
        int h = img.getHeight();
        int n = Math.min(argb.length, w * h);
        for (int i = 0; i < n; ++i) {
            int px = argb[i];
            int a = px >>> 24 & 0xFF;
            int r = px >>> 16 & 0xFF;
            int g = px >>> 8 & 0xFF;
            int b = px & 0xFF;
            int abgr = a << 24 | b << 16 | g << 8 | r;
            img.setColor(i % w, i / w, abgr);
        }
    }

    public void tick() {
        this.ensureLoaded();
        if (!this.isReady() || this.framePixels.length <= 1) {
            return;
        }
        long now = System.nanoTime();
        if (this.lastFrameNs == 0L) {
            this.lastFrameNs = now;
            return;
        }
        long elapsed = now - this.lastFrameNs;
        if (elapsed < this.frameDurationNs) {
            return;
        }
        int steps = (int)(elapsed / this.frameDurationNs);
        this.lastFrameNs += (long)steps * this.frameDurationNs;
        int next = (this.currentFrame + steps) % this.framePixels.length;
        if (next != this.currentFrame) {
            this.setFrame(next);
        }
    }

    private void setFrame(int index) {
        if (this.texture == null || this.framePixels.length == 0) {
            return;
        }
        index = Math.floorMod(index, this.framePixels.length);
        NativeImage pixels = this.texture.getImage();
        if (pixels == null) {
            pixels = this.uploadImage;
        }
        if (pixels == null) {
            return;
        }
        GifRenderer.writeArgbToNative(this.framePixels[index], pixels);
        this.texture.upload();
        ImageRenderer.invalidateTexture(this.textureId);
        this.currentFrame = index;
    }

    public void renderCover(float x, float y, float w, float h) {
        this.renderCover(x, y, w, h, -1);
    }

    public void renderCover(float x, float y, float w, float h, int color) {
        this.tick();
        if (!this.isReady() || this.frameW <= 0 || this.frameH <= 0) {
            return;
        }
        float scale = Math.max(w / (float)this.frameW, h / (float)this.frameH);
        float srcW = w / scale;
        float srcH = h / scale;
        float srcX = ((float)this.frameW - srcW) * 0.5f;
        float srcY = ((float)this.frameH - srcH) * 0.5f;
        float u0 = srcX / (float)this.frameW;
        float v0 = srcY / (float)this.frameH;
        float u1 = (srcX + srcW) / (float)this.frameW;
        float v1 = (srcY + srcH) / (float)this.frameH;
        String path = this.textureId.toString();
        Render2D.imageUvSmooth(path, x, y, w, h, 0.0f, 0.001f, u0, v0, u1, v1, color);
    }

    @Override
    public void close() {
        this.releaseGpu();
        this.framePixels = new int[0][];
        this.failed = false;
        this.failReason = null;
        this.loading.set(false);
    }

    public record Decoded(int width, int height, int[][] frames) {
    }

    private record FrameMeta(int disposal, int x, int y) {
    }
}

