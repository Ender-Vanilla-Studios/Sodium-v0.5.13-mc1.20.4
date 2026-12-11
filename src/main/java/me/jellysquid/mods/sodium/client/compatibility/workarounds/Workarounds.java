package me.jellysquid.mods.sodium.client.compatibility.workarounds;

/**
 * Provides compatibility with the legacy workaround API. The actual detection and application of the workarounds
 * is implemented by the platform-specific implementation of Sodium.
 */
public class Workarounds {
    public static void init() {
        net.caffeinemc.mods.sodium.client.compatibility.workarounds.Workarounds.init();
    }

    public static boolean isWorkaroundEnabled(Reference id) {
        return net.caffeinemc.mods.sodium.client.compatibility.workarounds.Workarounds
                .isWorkaroundEnabled(convertReference(id));
    }

    private static net.caffeinemc.mods.sodium.client.compatibility.workarounds.Workarounds.Reference convertReference(Reference id) {
        return switch (id) {
            case NVIDIA_THREADED_OPTIMIZATIONS ->
                    net.caffeinemc.mods.sodium.client.compatibility.workarounds.Workarounds.Reference.NVIDIA_THREADED_OPTIMIZATIONS_BROKEN;
            case NO_ERROR_CONTEXT_UNSUPPORTED ->
                    net.caffeinemc.mods.sodium.client.compatibility.workarounds.Workarounds.Reference.NO_ERROR_CONTEXT_UNSUPPORTED;
        };
    }

    public enum Reference {
        /**
         * The NVIDIA driver applies "Threaded Optimizations" when Minecraft is detected, causing severe
         * performance issues and crashes.
         * <a href="https://github.com/CaffeineMC/sodium-fabric/issues/1816">GitHub Issue</a>
         */
        NVIDIA_THREADED_OPTIMIZATIONS,

        /**
         * Requesting a No Error Context causes a crash at startup when using a Wayland session.
         * <a href="https://github.com/CaffeineMC/sodium-fabric/issues/1624">GitHub Issue</a>
         */
        NO_ERROR_CONTEXT_UNSUPPORTED,
    }
}
