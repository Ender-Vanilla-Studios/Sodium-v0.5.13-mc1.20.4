package me.jellysquid.mods.sodium.client.compatibility.checks;

import net.caffeinemc.mods.sodium.client.compatibility.environment.OsUtils;
import net.caffeinemc.mods.sodium.client.platform.NativeWindowHandle;
import net.minecraft.client.MinecraftClient;
import org.jetbrains.annotations.Nullable;
import org.lwjgl.glfw.GLFWNativeWin32;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Utility class for determining whether the current process has been injected into or otherwise modified. This should
 * generally only be accessed after OpenGL context creation, as most third-party software waits until the OpenGL ICD
 * is initialized before injecting.
 */
public class ModuleScanner {
    private static final Logger LOGGER = LoggerFactory.getLogger("Sodium-Win32ModuleChecks");

    public static void checkModules() {
        net.caffeinemc.mods.sodium.client.compatibility.checks.ModuleScanner
                .checkModules(getWindowHandle());
    }

    private static @Nullable NativeWindowHandle getWindowHandle() {
        if (OsUtils.getOs() != OsUtils.OperatingSystem.WIN) {
            return null;
        }

        try {
            var client = MinecraftClient.getInstance();

            if (client == null) {
                return null;
            }

            var window = client.getWindow();

            if (window == null) {
                return null;
            }

            return new Win32WindowHandle(GLFWNativeWin32.glfwGetWin32Window(window.getHandle()));
        } catch (Throwable t) {
            LOGGER.warn("Failed to determine the native window handle", t);
            return null;
        }
    }

    private record Win32WindowHandle(long handle) implements NativeWindowHandle {
        @Override
        public long getWin32Handle() {
            return this.handle;
        }
    }
}
