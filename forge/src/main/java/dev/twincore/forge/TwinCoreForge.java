package dev.twincore.forge;

import dev.twincore.TwinCore;
import dev.twincore.grove.GroveItems;
import dev.twincore.grove.MapleBlocks;
import dev.twincore.grove.MapleBoats;
import net.minecraft.core.registries.Registries;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.registries.RegisterEvent;

@Mod(TwinCore.ID)
public final class TwinCoreForge {
    public TwinCoreForge(FMLJavaModLoadingContext context) {
        RegisterEvent.getBus(context.getModBusGroup()).addListener(TwinCoreForge::register);
        FMLCommonSetupEvent.getBus(context.getModBusGroup())
                .addListener(event -> TwinCore.initialize("Forge"));
    }

    private static void register(RegisterEvent event) {
        event.register(Registries.BLOCK, registry -> MapleBlocks.register(registry::register));
        event.register(Registries.ENTITY_TYPE, registry -> MapleBoats.register(registry::register));
        event.register(Registries.ITEM, registry -> GroveItems.register(registry::register));
    }
}
