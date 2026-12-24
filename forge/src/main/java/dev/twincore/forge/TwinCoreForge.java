package dev.twincore.forge;

import dev.twincore.TwinCore;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

@Mod(TwinCore.ID)
public final class TwinCoreForge {
    public TwinCoreForge(FMLJavaModLoadingContext context) {
        FMLCommonSetupEvent.getBus(context.getModBusGroup())
                .addListener(event -> TwinCore.initialize("Forge"));
    }
}
