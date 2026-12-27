package dev.twincore.mixin;

import dev.twincore.grove.GroveItems;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.item.CreativeModeTab;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(CreativeModeTab.class)
abstract class CreativeTabMixin {
    @Inject(method = "buildContents", at = @At("TAIL"))
    private void twincore$addGroveItems(CreativeModeTab.ItemDisplayParameters parameters, CallbackInfo ci) {
        var tab = (CreativeModeTab) (Object) this;
        BuiltInRegistries.CREATIVE_MODE_TAB.getResourceKey(tab).ifPresent(key -> GroveItems.fillTab(key, tab));
    }
}
