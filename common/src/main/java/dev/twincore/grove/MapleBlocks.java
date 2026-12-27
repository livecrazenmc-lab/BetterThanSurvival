package dev.twincore.grove;

import dev.twincore.mixin.FireBlockAccessor;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.util.random.WeightedList;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.grower.TreeGrower;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.properties.BlockSetType;
import net.minecraft.world.level.block.state.properties.WoodType;
import net.minecraft.world.level.material.MapColor;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Optional;
import java.util.function.BiConsumer;
import java.util.function.Function;

import static dev.twincore.TwinCore.id;

public final class MapleBlocks {
    private static final WoodType MAPLE = new WoodType("twincore_maple", BlockSetType.DEFAULT_WOOD);
    private static final Map<Identifier, Block> BLOCKS = new LinkedHashMap<>();

    public static final Block STRIPPED_LOG = wood("stripped_maple_log", Blocks.STRIPPED_BIRCH_LOG, RotatedPillarBlock::new);
    public static final Block STRIPPED_WOOD = wood("stripped_maple_wood", Blocks.STRIPPED_BIRCH_WOOD, RotatedPillarBlock::new);
    public static final Block LOG = wood("maple_log", Blocks.BIRCH_LOG, p -> new MapleLogBlock(p, STRIPPED_LOG));
    public static final Block WOOD = wood("maple_wood", Blocks.BIRCH_WOOD, p -> new MapleLogBlock(p, STRIPPED_WOOD));
    public static final Block PLANKS = wood("maple_planks", Blocks.BIRCH_PLANKS, Block::new);
    public static final Block SLAB = wood("maple_slab", Blocks.BIRCH_SLAB, SlabBlock::new);
    public static final Block STAIRS = wood("maple_stairs", Blocks.BIRCH_STAIRS, p -> new StairBlock(PLANKS.defaultBlockState(), p) {});
    public static final Block FENCE = wood("maple_fence", Blocks.BIRCH_FENCE, FenceBlock::new);
    public static final Block GATE = wood("maple_fence_gate", Blocks.BIRCH_FENCE_GATE, p -> new FenceGateBlock(MAPLE, p));
    public static final Block DOOR = wood("maple_door", Blocks.BIRCH_DOOR, p -> new DoorBlock(MAPLE.setType(), p) {});
    public static final Block TRAPDOOR = wood("maple_trapdoor", Blocks.BIRCH_TRAPDOOR, p -> new TrapDoorBlock(MAPLE.setType(), p) {});
    public static final Block BUTTON = wood("maple_button", Blocks.BIRCH_BUTTON, p -> new ButtonBlock(MAPLE.setType(), 30, p) {});
    public static final Block PLATE = wood("maple_pressure_plate", Blocks.BIRCH_PRESSURE_PLATE, p -> new PressurePlateBlock(MAPLE.setType(), p) {});
    public static final Block SHELF = wood("maple_shelf", Blocks.BIRCH_SHELF, ShelfBlock::new);
    public static final Block SIGN = wood("maple_sign", Blocks.BIRCH_SIGN, p -> new StandingSignBlock(MAPLE, p));
    public static final Block WALL_SIGN = wood("maple_wall_sign", Blocks.BIRCH_WALL_SIGN,
            p -> new WallSignBlock(MAPLE, p.overrideLootTable(SIGN.getLootTable()).overrideDescription(SIGN.getDescriptionId())));
    public static final Block HANGING_SIGN = wood("maple_hanging_sign", Blocks.BIRCH_HANGING_SIGN, p -> new CeilingHangingSignBlock(MAPLE, p));
    public static final Block WALL_HANGING_SIGN = wood("maple_wall_hanging_sign", Blocks.BIRCH_WALL_HANGING_SIGN,
            p -> new WallHangingSignBlock(MAPLE, p.overrideLootTable(HANGING_SIGN.getLootTable()).overrideDescription(HANGING_SIGN.getDescriptionId())));
    public static final Block LEAVES = block("maple_leaves", Blocks.BIRCH_LEAVES,
            p -> new LeavesBlock(Optional.empty(), p.mapColor(MapColor.COLOR_ORANGE)));
    public static final Block LITTER = block("maple_leaf_litter", Blocks.LEAF_LITTER, LeafLitterBlock::new);
    public static final Block SAPLING = block("maple_sapling", Blocks.BIRCH_SAPLING, MapleBlocks::sapling);
    public static final Block CLOUDBERRY = block("cloudberry_bush", Blocks.SWEET_BERRY_BUSH, CloudberryBushBlock::new);

    private MapleBlocks() {}

    private static Block sapling(BlockBehaviour.Properties properties) {
        var tree = ResourceKey.create(Registries.FEATURE, id("maple"));
        var grower = new TreeGrower(WeightedList.of(tree), WeightedList.of(), WeightedList.of(), tree);
        return new SaplingBlock(grower, properties) {};
    }

    private static Block wood(String name, Block base, Function<BlockBehaviour.Properties, Block> factory) {
        return block(name, base, p -> factory.apply(p.mapColor(MapColor.TERRACOTTA_ORANGE)));
    }

    private static Block block(String name, Block base, Function<BlockBehaviour.Properties, Block> factory) {
        var key = ResourceKey.create(Registries.BLOCK, id(name));
        var block = factory.apply(BlockBehaviour.Properties.ofFullCopy(base).setId(key));
        BLOCKS.put(key.identifier(), block);
        return block;
    }

    public static void register(BiConsumer<Identifier, Block> register) {
        BLOCKS.forEach(register);
        var pot = id("potted_maple_sapling");
        var properties = BlockBehaviour.Properties.ofFullCopy(Blocks.POTTED_BIRCH_SAPLING)
                .setId(ResourceKey.create(Registries.BLOCK, pot));
        register.accept(pot, new FlowerPotBlock(SAPLING, properties));
        var fire = (FireBlockAccessor) Blocks.FIRE;
        for (var log : new Block[]{LOG, WOOD, STRIPPED_LOG, STRIPPED_WOOD}) {
            fire.twincore$setFlammable(log, 5, 5);
        }
        for (var plank : new Block[]{PLANKS, STAIRS, SLAB, FENCE, GATE}) {
            fire.twincore$setFlammable(plank, 5, 20);
        }
        fire.twincore$setFlammable(LEAVES, 30, 60);
        fire.twincore$setFlammable(LITTER, 60, 100);
        fire.twincore$setFlammable(SHELF, 30, 20);
    }
}
