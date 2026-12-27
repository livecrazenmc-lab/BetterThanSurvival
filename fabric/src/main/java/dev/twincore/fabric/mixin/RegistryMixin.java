package dev.twincore.fabric.mixin;

import dev.twincore.grove.GroveItems;
import dev.twincore.grove.MapleBlocks;
import dev.twincore.grove.MapleBoats;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(BuiltInRegistries.class)
abstract class RegistryMixin {
    @Inject(method = "bootStrap", at = @At("HEAD"))
    private static void twincore$register(CallbackInfo ci) {
        MapleBlocks.register((id, block) -> {
            Registry.register(BuiltInRegistries.BLOCK, id, block);
            for (var state : block.getStateDefinition().getPossibleStates()) {
                Block.BLOCK_STATE_REGISTRY.add(state);
                state.initCache();
            }
        });
        MapleBoats.register((id, boat) -> Registry.register(BuiltInRegistries.ENTITY_TYPE, id, boat));
        GroveItems.register((id, item) -> {
            if (item instanceof BlockItem blockItem) {
                blockItem.registerBlocks(Item.BY_BLOCK, item);
            }
            Registry.register(BuiltInRegistries.ITEM, id, item);
        });
    }
}
