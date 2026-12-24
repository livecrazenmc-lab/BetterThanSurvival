package dev.twincore.client;

import dev.twincore.TwinCore;

public final class TwinCoreClient {
    private TwinCoreClient() {}

    public static void initialize(String loader) {
        TwinCore.LOGGER.info("Better Than Survival | {} | client", loader);
    }
}
