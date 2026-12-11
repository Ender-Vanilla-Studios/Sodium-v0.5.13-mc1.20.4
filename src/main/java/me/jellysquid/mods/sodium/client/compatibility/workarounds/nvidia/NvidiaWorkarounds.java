package me.jellysquid.mods.sodium.client.compatibility.workarounds.nvidia;

/**
 * Provides compatibility with the legacy workaround API. The actual workarounds are implemented by the
 * platform-specific implementation of Sodium.
 */
public class NvidiaWorkarounds {
    public static void install() {
        net.caffeinemc.mods.sodium.client.compatibility.workarounds.nvidia.NvidiaWorkarounds.applyEnvironmentChanges();
    }

    public static void uninstall() {
        net.caffeinemc.mods.sodium.client.compatibility.workarounds.nvidia.NvidiaWorkarounds.undoEnvironmentChanges();
    }
}
