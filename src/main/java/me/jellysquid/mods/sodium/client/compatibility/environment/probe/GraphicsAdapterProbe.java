package me.jellysquid.mods.sodium.client.compatibility.environment.probe;

import net.caffeinemc.mods.sodium.client.platform.windows.api.d3dkmt.D3DKMT;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/**
 * Probes the system for graphics adapters. The actual detection is implemented by the platform-specific
 * implementation of Sodium; this class only adapts the results to the legacy API.
 */
public class GraphicsAdapterProbe {
    private static final Logger LOGGER = LoggerFactory.getLogger("Sodium-GraphicsAdapterProbe");

    private static List<GraphicsAdapterInfo> ADAPTERS;

    public static void findAdapters() {
        LOGGER.info("Searching for graphics cards...");

        net.caffeinemc.mods.sodium.client.compatibility.environment.probe.GraphicsAdapterProbe.findAdapters();

        var results = convertAdapters(
                net.caffeinemc.mods.sodium.client.compatibility.environment.probe.GraphicsAdapterProbe.getAdapters());

        if (results.isEmpty()) {
            LOGGER.warn("No graphics cards were found. Either you have no hardware devices supporting 3D acceleration, or " +
                    "something has gone terribly wrong!");
        }

        ADAPTERS = results;
    }

    public static List<GraphicsAdapterInfo> findAdaptersCrossPlatform() {
        net.caffeinemc.mods.sodium.client.compatibility.environment.probe.GraphicsAdapterProbe.findAdapters();

        return convertAdapters(
                net.caffeinemc.mods.sodium.client.compatibility.environment.probe.GraphicsAdapterProbe.getAdapters());
    }

    public static Collection<GraphicsAdapterInfo> getAdapters() {
        if (ADAPTERS == null) {
            throw new RuntimeException("Graphics adapters not probed yet");
        }

        return ADAPTERS;
    }

    private static List<GraphicsAdapterInfo> convertAdapters(
            Collection<? extends net.caffeinemc.mods.sodium.client.compatibility.environment.probe.GraphicsAdapterInfo> adapters) {
        var results = new ArrayList<GraphicsAdapterInfo>();

        for (var adapter : adapters) {
            var vendor = convertVendor(adapter.vendor());
            var name = adapter.name();
            var version = getAdapterVersion(adapter);

            var info = new GraphicsAdapterInfo(vendor, name, version);
            results.add(info);

            LOGGER.info("Found graphics card: {}", info);
        }

        return results;
    }

    private static GraphicsAdapterVendor convertVendor(
            net.caffeinemc.mods.sodium.client.compatibility.environment.probe.GraphicsAdapterVendor vendor) {
        try {
            return GraphicsAdapterVendor.valueOf(vendor.name());
        } catch (IllegalArgumentException ignored) {
            return GraphicsAdapterVendor.UNKNOWN;
        }
    }

    private static String getAdapterVersion(
            net.caffeinemc.mods.sodium.client.compatibility.environment.probe.GraphicsAdapterInfo adapter) {
        if (adapter instanceof D3DKMT.WDDMAdapterInfo wddmAdapterInfo) {
            var driverVersion = wddmAdapterInfo.openglIcdVersion();

            if (driverVersion != null) {
                return driverVersion.toString();
            }
        }

        return "unknown";
    }
}
