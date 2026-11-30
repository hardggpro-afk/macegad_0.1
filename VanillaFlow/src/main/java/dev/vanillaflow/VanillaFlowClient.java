package dev.vanillaflow;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientLifecycleEvents;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Minimal, client-only FastStart instrumentation.
 * It records startup milestones without changing vanilla gameplay or visuals.
 */
public final class VanillaFlowClient implements ClientModInitializer {
    private static final long CLASS_LOAD_NANOS = System.nanoTime();
    private static final Logger LOGGER = LoggerFactory.getLogger("VanillaFlow");

    @Override
    public void onInitializeClient() {
        final long entrypointStart = System.nanoTime();
        final long initElapsedMs = nanosToMillis(entrypointStart - CLASS_LOAD_NANOS);

        ClientLifecycleEvents.CLIENT_STARTED.register(client -> {
            long readyElapsedMs = nanosToMillis(System.nanoTime() - CLASS_LOAD_NANOS);
            LOGGER.info("FastStart milestones: client entrypoint={} ms; client started={} ms.",
                    initElapsedMs, readyElapsedMs);
        });

        LOGGER.info("VanillaFlow FastStart instrumentation initialized in {} ms.", initElapsedMs);
    }

    private static long nanosToMillis(long nanos) {
        return nanos / 1_000_000L;
    }
}
