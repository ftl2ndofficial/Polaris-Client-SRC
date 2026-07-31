package polaris.utils.window;

import com.sun.jna.Memory;
import com.sun.jna.Native;
import com.sun.jna.Pointer;
import com.sun.jna.platform.win32.WinDef;
import com.sun.jna.platform.win32.WinNT;
import com.sun.jna.win32.StdCallLibrary;
import java.util.Locale;
import org.lwjgl.glfw.GLFWNativeWin32;

public final class WindowStyle {
    private static final int DWMWA_USE_IMMERSIVE_DARK_MODE = 20;

    private WindowStyle() {
    }

    public static void setDarkMode(long windowHandle, boolean enabled) {
        if (!WindowStyle.isWindows() || windowHandle == 0L) {
            return;
        }
        long hwnd = GLFWNativeWin32.glfwGetWin32Window((long)windowHandle);
        if (hwnd == 0L) {
            return;
        }
        Memory darkModeEnabled = new Memory(4L);
        darkModeEnabled.setInt(0L, enabled ? 1 : 0);
        DwmApi.INSTANCE.DwmSetWindowAttribute(new WinDef.HWND(new Pointer(hwnd)), 20, (Pointer)darkModeEnabled, 4);
    }

    private static boolean isWindows() {
        String osName = System.getProperty("os.name", "");
        return osName.toLowerCase(Locale.ROOT).contains("win");
    }

    public static interface DwmApi
    extends StdCallLibrary {
        public static final DwmApi INSTANCE = (DwmApi)Native.load((String)"dwmapi", DwmApi.class);

        public WinNT.HRESULT DwmSetWindowAttribute(WinDef.HWND var1, int var2, Pointer var3, int var4);
    }
}

