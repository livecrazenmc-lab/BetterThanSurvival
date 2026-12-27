package dev.twincore.mixin.client;

import dev.twincore.TwinCore;
import dev.twincore.client.MapleBoatRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.EntityRenderers;
import net.minecraft.core.Registry;
import net.minecraft.core.WritableRegistry;
import net.minecraft.world.entity.vehicle.boat.AbstractBoat;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(EntityRenderers.class)
abstract class BoatRendererMixin {
    @Inject(method = "bootstrap", at = @At("TAIL"))
    private static void twincore$registerBoats(WritableRegistry<EntityRendererProvider<?>> registry, CallbackInfo ci) {
        EntityRendererProvider<AbstractBoat> boat = context -> new MapleBoatRenderer(context, false);
        EntityRendererProvider<AbstractBoat> chestBoat = context -> new MapleBoatRenderer(context, true);
        Registry.register(registry, TwinCore.id("maple_boat"), boat);
        Registry.register(registry, TwinCore.id("maple_chest_boat"), chestBoat);
    }
}
