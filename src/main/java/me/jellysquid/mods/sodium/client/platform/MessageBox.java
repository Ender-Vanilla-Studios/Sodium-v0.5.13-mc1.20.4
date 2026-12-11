package me.jellysquid.mods.sodium.client.platform;

import net.caffeinemc.mods.sodium.client.compatibility.environment.OsUtils;
import net.caffeinemc.mods.sodium.client.platform.NativeWindowHandle;
import net.minecraft.client.util.Window;
import org.jetbrains.annotations.Nullable;
import org.lwjgl.glfw.GLFWNativeWin32;

public class MessageBox {
    public static void showMessageBox(@Nullable Window window,
                                      IconType icon, String title,
                                      String description,
                                      @Nullable String helpUrl)
    {
        net.caffeinemc.mods.sodium.client.platform.MessageBox.showMessageBox(
                getWindowHandle(window),
                convertIconType(icon),
                title,
                description,
                helpUrl);
    }

    private static @Nullable NativeWindowHandle getWindowHandle(@Nullable Window window) {
        if (window == null || OsUtils.getOs() != OsUtils.OperatingSystem.WIN) {
            return null;
        }

        return new Win32WindowHandle(GLFWNativeWin32.glfwGetWin32Window(window.getHandle()));
    }

    private static net.caffeinemc.mods.sodium.client.platform.MessageBox.IconType convertIconType(IconType icon) {
        return switch (icon) {
            case INFO -> net.caffeinemc.mods.sodium.client.platform.MessageBox.IconType.INFO;
            case WARNING -> net.caffeinemc.mods.sodium.client.platform.MessageBox.IconType.WARNING;
            case ERROR -> net.caffeinemc.mods.sodium.client.platform.MessageBox.IconType.ERROR;
        };
    }

    private record Win32WindowHandle(long handle) implements NativeWindowHandle {
        @Override
        public long getWin32Handle() {
            return this.handle;
        }
    }

    public enum IconType {
        INFO,
        WARNING,
        ERROR
    }
}
