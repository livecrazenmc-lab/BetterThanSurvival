package dev.twincore.mixin;

import dev.twincore.grove.MapleBlocks;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.entity.BlockEntityTypes;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(BlockEntityType.class)
abstract class BlockEntityTypeMixin {
    @Inject(method = "isValid", at = @At("RETURN"), cancellable = true)
    private void twincore$acceptMaple(BlockState state, CallbackInfoReturnable<Boolean> result) {
        if (result.getReturnValueZ()) {
            return;
        }
        Object type = this;
        if (type == BlockEntityTypes.SHELF && state.is(MapleBlocks.SHELF)
                || type == BlockEntityTypes.SIGN && (state.is(MapleBlocks.SIGN) || state.is(MapleBlocks.WALL_SIGN))
                || type == BlockEntityTypes.HANGING_SIGN && (state.is(MapleBlocks.HANGING_SIGN) || state.is(MapleBlocks.WALL_HANGING_SIGN))) {
            result.setReturnValue(true);
        }
    }
}
