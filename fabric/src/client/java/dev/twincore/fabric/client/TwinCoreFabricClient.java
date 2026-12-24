package dev.twincore.fabric.client;

import dev.twincore.client.TwinCoreClient;
import net.fabricmc.api.ClientModInitializer;

public final class TwinCoreFabricClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        TwinCoreClient.initialize("Fabric");
    }
}
