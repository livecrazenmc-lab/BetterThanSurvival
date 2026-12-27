package dev.twincore.grove;

import net.minecraft.core.Direction;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.dispenser.DispenseBehaviorIds;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.food.Foods;
import net.minecraft.world.item.*;
import net.minecraft.world.item.component.ItemContainerContents;
import net.minecraft.world.level.block.Block;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.function.BiConsumer;

import static dev.twincore.TwinCore.id;
import static dev.twincore.grove.MapleBlocks.*;
import static net.minecraft.world.level.storage.loot.providers.number.ints.ContextIntProviders.*;

public final class GroveItems {
    private static final Map<Identifier, Item> ITEMS = new LinkedHashMap<>();
    public static final Item BOAT = boat("maple_boat", MapleBoats.BOAT);
    public static final Item CHEST_BOAT = boat("maple_chest_boat", MapleBoats.CHEST_BOAT);

    private GroveItems() {}

    private static Item.Properties properties(String name) {
        return new Item.Properties().setId(ResourceKey.create(Registries.ITEM, id(name)));
    }

    private static Item boat(String name, EntityType<?> type) {
        return new BoatItem(properties(name).stacksTo(1).spawns(type)
                .dispensed(DispenseBehaviorIds.BOAT).cookingFuel(COOKING_TIME_BOATS));
    }

    private static void block(String name, Block block) {
        var p = properties(name).useBlockDescriptionPrefix();
        switch (name) {
            case "maple_leaves" -> p.compostable(COMPOSTABLE_LOW);
            case "maple_sapling", "maple_leaf_litter" -> p.compostable(COMPOSTABLE_LOW).cookingFuel(COOKING_TIME_DRY_PLANTS);
            case "maple_slab" -> p.cookingFuel(COOKING_TIME_WOOD_SLABS);
            case "maple_button" -> p.cookingFuel(COOKING_TIME_WOOD_ITEMS_EXTRA_SMALL);
            case "maple_shelf" -> p.cookingFuel(COOKING_TIME_WOOD_BLOCKS).component(DataComponents.CONTAINER, ItemContainerContents.EMPTY);
            default -> p.cookingFuel(COOKING_TIME_WOOD_BLOCKS);
        }
        ITEMS.put(id(name), new BlockItem(block, p));
    }

    public static void register(BiConsumer<Identifier, Item> register) {
        block("maple_log", LOG);
        block("maple_wood", WOOD);
        block("stripped_maple_log", STRIPPED_LOG);
        block("stripped_maple_wood", STRIPPED_WOOD);
        block("maple_planks", PLANKS);
        block("maple_stairs", STAIRS);
        block("maple_slab", SLAB);
        block("maple_fence", FENCE);
        block("maple_fence_gate", GATE);
        ITEMS.put(id("maple_door"), new DoubleHighBlockItem(DOOR, properties("maple_door")
                .useBlockDescriptionPrefix().cookingFuel(COOKING_TIME_WOOD_ITEMS_LARGE)));
        block("maple_trapdoor", TRAPDOOR);
        block("maple_pressure_plate", PLATE);
        block("maple_button", BUTTON);
        block("maple_shelf", SHELF);
        ITEMS.put(id("maple_sign"), new StandingAndWallBlockItem(SIGN, WALL_SIGN, Direction.DOWN,
                properties("maple_sign").useBlockDescriptionPrefix().stacksTo(16).signText().cookingFuel(COOKING_TIME_WOOD_ITEMS_LARGE)));
        ITEMS.put(id("maple_hanging_sign"), new HangingSignItem(HANGING_SIGN, WALL_HANGING_SIGN,
                properties("maple_hanging_sign").useBlockDescriptionPrefix().stacksTo(16).signText().cookingFuel(COOKING_TIME_HANGING_SIGNS)));
        block("maple_leaves", LEAVES);
        block("maple_leaf_litter", LITTER);
        block("maple_sapling", SAPLING);
        ITEMS.put(id("cloudberries"), new BlockItem(CLOUDBERRY, properties("cloudberries")
                .useItemDescriptionPrefix().food(Foods.SWEET_BERRIES).compostable(COMPOSTABLE_LOW)));
        ITEMS.put(id("maple_boat"), BOAT);
        ITEMS.put(id("maple_chest_boat"), CHEST_BOAT);
        ITEMS.forEach(register);
    }

    public static void fillTab(ResourceKey<CreativeModeTab> tab, CreativeModeTab target) {
        ITEMS.forEach((key, item) -> {
            var category = switch (key.getPath()) {
                case "maple_leaves", "maple_sapling", "maple_leaf_litter" -> "natural_blocks";
                case "maple_sign", "maple_hanging_sign", "maple_shelf" -> "functional_blocks";
                case "maple_boat", "maple_chest_boat" -> "tools_and_utilities";
                case "cloudberries" -> "food_and_drinks";
                default -> "building_blocks";
            };
            if (tab.identifier().equals(Identifier.withDefaultNamespace(category))) {
                target.getDisplayItems().add(item.getDefaultInstance());
                target.getSearchTabDisplayItems().add(item.getDefaultInstance());
            }
        });
    }
}
