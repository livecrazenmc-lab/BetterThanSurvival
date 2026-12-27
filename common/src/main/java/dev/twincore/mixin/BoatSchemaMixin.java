package dev.twincore.mixin;

import com.mojang.datafixers.schemas.Schema;
import com.mojang.datafixers.types.templates.TypeTemplate;
import net.minecraft.util.datafix.schemas.V4067;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.Map;
import java.util.function.Supplier;

@Mixin(V4067.class)
abstract class BoatSchemaMixin {
    @Inject(method = "registerEntities", at = @At("RETURN"))
    private void twincore$registerBoats(Schema schema, CallbackInfoReturnable<Map<String, Supplier<TypeTemplate>>> result) {
        var entities = result.getReturnValue();
        entities.put("twincore:maple_boat", entities.get("minecraft:birch_boat"));
        entities.put("twincore:maple_chest_boat", entities.get("minecraft:birch_chest_boat"));
    }
}
