package polaris.protect;

import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.nio.file.attribute.FileAttribute;
import java.security.CodeSource;
import java.security.MessageDigest;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicBoolean;
import polaris.protect.Protect;

public final class NativeGuard {
    public static final String PRIMARY_LIB = "cataguard";
    public static final String FALLBACK_LIB = "obfcore";
    private static final AtomicBoolean INIT = new AtomicBoolean(false);
    private static volatile boolean nativeReady;
    private static volatile String jarFingerprint;
    private static volatile boolean tampered;

    private NativeGuard() {
    }

    public static void init() {
        if (!INIT.compareAndSet(false, true)) {
            return;
        }
        try {
            jarFingerprint = NativeGuard.fingerprintSelf();
            boolean bl = nativeReady = NativeGuard.loadNative(PRIMARY_LIB) || NativeGuard.loadNative(FALLBACK_LIB);
            if (nativeReady) {
                try {
                    NativeGuard.nativePing();
                }
                catch (UnsatisfiedLinkError unsatisfiedLinkError) {
                    // empty catch block
                }
            }
            tampered = false;
        }
        catch (Throwable t) {
            nativeReady = false;
            tampered = true;
        }
    }

    public static boolean isNativeReady() {
        return nativeReady;
    }

    public static boolean isTampered() {
        return tampered;
    }

    public static String jarFingerprint() {
        return jarFingerprint;
    }

    @Protect(value="gate")
    public static boolean allowSensitive() {
        boolean expectsNative;
        if (tampered) {
            return false;
        }
        boolean bl = expectsNative = NativeGuard.resourceExists("/META-INF/cataguard/native/win-x64/cataguard.dll") || NativeGuard.resourceExists("/META-INF/cataguard/native/win-x64/obfcore.dll") || NativeGuard.resourceExists("/META-INF/cataguard/native/linux-x64/libcataguard.so") || NativeGuard.resourceExists("/META-INF/cataguard/native/linux-x64/libobfcore.so");
        return !expectsNative || nativeReady;
    }

    private static boolean resourceExists(String path) {
        boolean bl;
        block8: {
            InputStream in = NativeGuard.class.getResourceAsStream(path);
            try {
                boolean bl2 = bl = in != null;
                if (in == null) break block8;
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
                catch (Throwable t) {
                    return false;
                }
            }
            in.close();
        }
        return bl;
    }

    private static boolean loadNative(String libraryName) {
        try {
            Path extracted;
            String resourcePath = NativeGuard.resourcePath(libraryName);
            if (resourcePath != null && (extracted = NativeGuard.extract(resourcePath)) != null) {
                System.load(extracted.toAbsolutePath().toString());
                return true;
            }
        }
        catch (Throwable resourcePath) {
            // empty catch block
        }
        try {
            System.loadLibrary(libraryName);
            return true;
        }
        catch (Throwable ignored) {
            return false;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static Path extract(String resourcePath) {
        try (InputStream in = NativeGuard.class.getResourceAsStream(resourcePath);){
            if (in == null) {
                Path path2 = null;
                return path2;
            }
            String suffix = resourcePath.endsWith(".dll") ? ".dll" : ".so";
            Path temp = Files.createTempFile("polaris-native-", suffix, new FileAttribute[0]);
            Files.copy(in, temp, StandardCopyOption.REPLACE_EXISTING);
            temp.toFile().deleteOnExit();
            Path path = temp;
            return path;
        }
        catch (Throwable t) {
            return null;
        }
    }

    private static String resourcePath(String libraryName) {
        String os = NativeGuard.lower(System.getProperty("os.name", ""));
        String arch = NativeGuard.lower(System.getProperty("os.arch", ""));
        if (os.contains("win") && NativeGuard.isX64(arch)) {
            return "/META-INF/cataguard/native/win-x64/" + libraryName + ".dll";
        }
        if (os.contains("linux") && NativeGuard.isX64(arch)) {
            return "/META-INF/cataguard/native/linux-x64/lib" + libraryName + ".so";
        }
        return null;
    }

    private static boolean isX64(String arch) {
        return arch.contains("amd64") || arch.contains("x86_64");
    }

    private static String lower(String s) {
        return s.toLowerCase(Locale.ROOT);
    }

    private static String fingerprintSelf() {
        try {
            CodeSource codeSource = NativeGuard.class.getProtectionDomain().getCodeSource();
            if (codeSource == null || codeSource.getLocation() == null) {
                return "dev";
            }
            Path path = Path.of(codeSource.getLocation().toURI());
            if (!Files.isRegularFile(path, new LinkOption[0])) {
                return "classpath";
            }
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            byte[] all = Files.readAllBytes(path);
            int n = all.length;
            int head = Math.min(n, 65536);
            int tail = Math.min(n, 65536);
            md.update(all, 0, head);
            if (n > head) {
                md.update(all, n - tail, tail);
            }
            md.update(NativeGuard.intBytes(n));
            byte[] dig = md.digest();
            StringBuilder sb = new StringBuilder(16);
            for (int i = 0; i < 8 && i < dig.length; ++i) {
                sb.append(String.format("%02x", dig[i]));
            }
            return sb.toString();
        }
        catch (Throwable t) {
            return "unknown";
        }
    }

    private static byte[] intBytes(int v) {
        return new byte[]{(byte)(v >>> 24), (byte)(v >>> 16), (byte)(v >>> 8), (byte)v};
    }

    private static native void nativePing();

    static {
        jarFingerprint = "";
    }
}

