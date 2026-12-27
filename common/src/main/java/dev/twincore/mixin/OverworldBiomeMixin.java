package dev.twincore.mixin;

import com.mojang.datafixers.util.Pair;
import dev.twincore.TwinCore;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.Biomes;
import net.minecraft.world.level.biome.Climate;
import net.minecraft.world.level.biome.OverworldBiomeBuilder;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

import java.util.function.Consumer;

@Mixin(OverworldBiomeBuilder.class)
abstract class OverworldBiomeMixin {
    @ModifyVariable(method = "addBiomes", at = @At("HEAD"), argsOnly = true)
    private Consumer<Pair<Climate.ParameterPoint, ResourceKey<Biome>>> twincore$addAmberGrove(
            Consumer<Pair<Climate.ParameterPoint, ResourceKey<Biome>>> output) {
        var grove = ResourceKey.create(Registries.BIOME, TwinCore.id("amber_grove"));
        return entry -> {
            var climate = entry.getFirst();
            if (entry.getSecond().equals(Biomes.BIRCH_FOREST) && climate.weirdness().max() < -2500) {
                output.accept(Pair.of(climate, grove));
            } else {
                output.accept(entry);
            }
        };
    }
}
