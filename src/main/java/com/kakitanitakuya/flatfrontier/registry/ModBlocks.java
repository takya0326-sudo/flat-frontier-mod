package com.kakitanitakuya.flatfrontier.registry;

import com.kakitanitakuya.flatfrontier.FlatFrontier;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;

/**
 * ブロックの登録を担当します。
 */
public final class ModBlocks {

    public static final DeferredRegister.Blocks BLOCKS =
            DeferredRegister.createBlocks(FlatFrontier.MOD_ID);

    /** テスト用ブロック：開拓木材 (flatfrontier:frontier_planks) */
    public static final DeferredBlock<Block> FRONTIER_PLANKS = BLOCKS.registerSimpleBlock(
            "frontier_planks",
            (BlockBehaviour.Properties properties) -> properties
                    .mapColor(MapColor.WOOD)
                    .strength(2.0F, 3.0F)
    );

    private ModBlocks() {
    }

    public static void register(IEventBus modEventBus) {
        BLOCKS.register(modEventBus);
    }
}
