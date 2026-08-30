package polaris.protect;
import polaris.module.misc.auction.*;
import polaris.module.misc.auction.AuctionItem;
import polaris.module.misc.auction.AuctionCategory;

import polaris.module.Module;
import polaris.event.Event;
import polaris.setting.Setting;


import polaris.module.*;
import polaris.module.combat.*;
import polaris.module.movement.*;
import polaris.module.visual.*;
import polaris.module.player.*;
import polaris.module.misc.*;
import polaris.setting.*;
import polaris.gui.*;
import polaris.event.*;
import polaris.render.*;
import polaris.manager.*;
import polaris.util.*;
import polaris.core.*;


import polaris.core.ZTQCLHvB4;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.security.CodeSource;
import java.security.MessageDigest;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicBoolean;

public final class NativeGuard {
   public static final String PRIMARY_LIB = "cataguard";
   public static final String FALLBACK_LIB = "obfcore";
   public static final AtomicBoolean INIT = new AtomicBoolean(false);
   public static volatile boolean nativeReady;
   public static volatile String jarFingerprint = "";
   public static volatile boolean tampered;

   public NativeGuard() {
   }

   public static void init() {
      if (INIT.compareAndSet(false, true)) {
         try {
            jarFingerprint = fingerprintSelf();
            nativeReady = loadNative("cataguard") || loadNative("obfcore");
            if (nativeReady) {
               try {
                  nativePing();
               } catch (UnsatisfiedLinkError var1) {
               }
            }

            tampered = false;
         } catch (Throwable t) {
            nativeReady = false;
            tampered = true;
         }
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

   @Protect("gate")
   public static boolean allowSensitive() {
      if (tampered) {
         return false;
      }

      boolean expectsNative = resourceExists("/META-INF/cataguard/native/win-x64/cataguard.dll")
         || resourceExists("/META-INF/cataguard/native/win-x64/obfcore.dll")
         || resourceExists("/META-INF/cataguard/native/linux-x64/libcataguard.so")
         || resourceExists("/META-INF/cataguard/native/linux-x64/libobfcore.so");
      return !expectsNative || nativeReady;
   }

   public static boolean resourceExists(String path) {
      try (InputStream in = NativeGuard.class.getResourceAsStream(path)) {
         return in != null;
      } catch (Throwable t) {
         return false;
      }
   }

   public static boolean loadNative(String libraryName) {
      try {
         String resourcePath = resourcePath(libraryName);
         if (resourcePath != null) {
            Path extracted = extract(resourcePath);
            if (extracted != null) {
               System.load(extracted.toAbsolutePath().toString());
               return true;
            }
         }
      } catch (Throwable var4) {
      }

      try {
         System.loadLibrary(libraryName);
         return true;
      } catch (Throwable ignored) {
         return false;
      }
   }

   public static Path extract(String resourcePath) {
      try (InputStream in = NativeGuard.class.getResourceAsStream(resourcePath)) {
         if (in == null) {
            return null;
         }

         String suffix = resourcePath.endsWith(".dll")
            ? ".dll"
            : ".so";
         Path temp = Files.createTempFile("polaris-native-", suffix);
         Files.copy(in, temp, StandardCopyOption.REPLACE_EXISTING);
         temp.toFile().deleteOnExit();
         return temp;
      } catch (Throwable t) {
         return null;
      }
   }

   public static String resourcePath(String libraryName) {
      String os = lower(System.getProperty("os.name", ""));
      String arch = lower(System.getProperty("os.arch", ""));
      if (os.contains("win") && isX64(arch)) {
         return "/META-INF/cataguard/native/win-x64/" + libraryName + ".dll";
      } else {
         return os.contains("linux") && isX64(arch) ? "/META-INF/cataguard/native/linux-x64/lib" + libraryName + ".so" : null;
      }
   }

   public static boolean isX64(String arch) {
      return arch.contains("amd64") || arch.contains("x86_64");
   }

   public static String lower(String s) {
      return s.toLowerCase(Locale.ROOT);
   }

   public static String fingerprintSelf() {
      try {
         CodeSource codeSource = NativeGuard.class.getProtectionDomain().getCodeSource();
         if (codeSource != null && codeSource.getLocation() != null) {
            Path path = Path.of(codeSource.getLocation().toURI());
            if (!Files.isRegularFile(path)) {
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

            md.update(intBytes(n));
            byte[] dig = md.digest();
            StringBuilder sb = new StringBuilder(16);

            for (int i = 0; i < 8 && i < dig.length; i++) {
               sb.append(String.format("%02x", dig[i]));
            }

            return sb.toString();
         } else {
            return "dev";
         }
      } catch (Throwable t) {
         return "unknown";
      }
   }

   private static byte[] intBytes(int v) {
      return new byte[]{(byte)(v >>> 24), (byte)(v >>> 16), (byte)(v >>> 8), (byte)v};
   }

   public static void nativePing() {
   }
}
