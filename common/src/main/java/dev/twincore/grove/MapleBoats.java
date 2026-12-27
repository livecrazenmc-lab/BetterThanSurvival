package dev.twincore.grove;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.entity.vehicle.boat.Boat;
import net.minecraft.world.entity.vehicle.boat.ChestBoat;

import java.util.function.BiConsumer;

import static dev.twincore.TwinCore.id;

public final class MapleBoats {
    public static final EntityType<Boat> BOAT = boat("maple_boat",
            (type, level) -> new Boat(type, level, () -> GroveItems.BOAT));
    public static final EntityType<ChestBoat> CHEST_BOAT = boat("maple_chest_boat",
            (type, level) -> new ChestBoat(type, level, () -> GroveItems.CHEST_BOAT));

    private MapleBoats() {}

    private static <T extends Entity> EntityType<T> boat(String name, EntityType.EntityFactory<T> factory) {
        return EntityType.Builder.of(factory, MobCategory.MISC).noLootTable()
                .sized(1.375F, 0.5625F).eyeHeight(0.5625F).clientTrackingRange(10)
                .build(ResourceKey.create(Registries.ENTITY_TYPE, id(name)));
    }

    public static void register(BiConsumer<Identifier, EntityType<?>> register) {
        register.accept(id("maple_boat"), BOAT);
        register.accept(id("maple_chest_boat"), CHEST_BOAT);
    }
}
