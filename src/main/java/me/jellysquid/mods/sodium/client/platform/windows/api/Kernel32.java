package me.jellysquid.mods.sodium.client.platform.windows.api;

import org.jetbrains.annotations.Nullable;

public class Kernel32 {
    public static void setEnvironmentVariable(String name, @Nullable String value) {
        net.caffeinemc.mods.sodium.client.platform.windows.api.Kernel32.setEnvironmentVariable(name, value);
    }

    public static long getCommandLine() {
        return net.caffeinemc.mods.sodium.client.platform.windows.api.Kernel32.getCommandLine();
    }

    public static long getModuleHandleByNames(String[] names) {
        return net.caffeinemc.mods.sodium.client.platform.windows.api.Kernel32.getModuleHandleByNames(names);
    }

    public static long getModuleHandleByName(String name) {
        return net.caffeinemc.mods.sodium.client.platform.windows.api.Kernel32.getModuleHandleByName(name);
    }

    public static String getModuleFileName(long phModule) {
        return net.caffeinemc.mods.sodium.client.platform.windows.api.Kernel32.getModuleFileName(phModule);
    }

    public static int getLastError() {
        return net.caffeinemc.mods.sodium.client.platform.windows.api.Kernel32.getLastError();
    }
}
