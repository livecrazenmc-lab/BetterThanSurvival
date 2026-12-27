package dev.twincore.fabric.mixin;

import dev.twincore.TwinCore;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.network.chat.Component;
import net.minecraft.server.packs.PackLocationInfo;
import net.minecraft.server.packs.PackSelectionConfig;
import net.minecraft.server.packs.PackType;
import net.minecraft.server.packs.PathPackResources;
import net.minecraft.server.packs.repository.BuiltInPackSource;
import net.minecraft.server.packs.repository.Pack;
import net.minecraft.server.packs.repository.PackSource;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.Optional;
import java.util.function.Consumer;

@Mixin(BuiltInPackSource.class)
abstract class GrovePackMixin {
    @Shadow @Final private PackType packType;

    @Inject(method = "loadPacks", at = @At("TAIL"))
    private void twincore$loadResources(Consumer<Pack> output, CallbackInfo ci) {
        var loader = FabricLoader.getInstance();
        if (loader.isModLoaded("fabric-resource-loader-v1")) {
            return;
        }
        var mod = loader.getModContainer(TwinCore.ID).orElseThrow();
        var root = mod.findPath("pack.mcmeta").orElseThrow().getParent();
        var location = new PackLocationInfo(TwinCore.ID, Component.literal("Better Than Survival"),
                PackSource.BUILT_IN, Optional.empty());
        var selection = new PackSelectionConfig(true, Pack.Position.TOP, false);
        var pack = Pack.readMetaAndCreate(location, new PathPackResources.PathResourcesSupplier(root), packType, selection);
        if (pack != null) {
            output.accept(pack);
        }
    }
}
