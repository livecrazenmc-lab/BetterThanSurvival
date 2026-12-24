package dev.twincore;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class TwinCore {
    public static final String ID = "twincore";
    public static final Logger LOGGER = LoggerFactory.getLogger(ID);

    private TwinCore() {}

    public static void initialize(String loader) {
        LOGGER.info("Better Than Survival | {} | common", loader);
    }
}
