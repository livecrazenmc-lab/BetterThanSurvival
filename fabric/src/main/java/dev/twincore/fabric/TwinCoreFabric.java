package dev.twincore.fabric;

import dev.twincore.TwinCore;
import net.fabricmc.api.ModInitializer;

public final class TwinCoreFabric implements ModInitializer {
    @Override
    public void onInitialize() {
        TwinCore.initialize("Fabric");
    }
}
