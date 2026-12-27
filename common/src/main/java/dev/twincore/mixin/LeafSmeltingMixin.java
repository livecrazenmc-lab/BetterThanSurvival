package dev.twincore.mixin;

import dev.twincore.grove.MapleBlocks;
import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.SingleItemRecipe;
import net.minecraft.world.item.crafting.SingleRecipeInput;
import net.minecraft.world.item.crafting.SmeltingRecipe;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(SingleItemRecipe.class)
abstract class LeafSmeltingMixin {
    @Shadow
    protected abstract ItemStackTemplate result();

    @Inject(method = "matches(Lnet/minecraft/world/item/crafting/SingleRecipeInput;Lnet/minecraft/world/level/Level;)Z",
            at = @At("HEAD"), cancellable = true)
    private void twincore$reserveMapleLeaves(SingleRecipeInput input, Level level, CallbackInfoReturnable<Boolean> match) {
        if ((Object) this instanceof SmeltingRecipe && result().item().value() == Items.LEAF_LITTER
                && input.item().is(MapleBlocks.LEAVES.asItem())) {
            match.setReturnValue(false);
        }
    }
}
