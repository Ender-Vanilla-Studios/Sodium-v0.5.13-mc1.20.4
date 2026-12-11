package me.jellysquid.mods.sodium.client.platform.unix;

import org.jetbrains.annotations.Nullable;

public class Libc {
    public static void setEnvironmentVariable(String name, @Nullable String value) {
        net.caffeinemc.mods.sodium.client.platform.unix.Libc.setEnvironmentVariable(name, value);
    }
}
