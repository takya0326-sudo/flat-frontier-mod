package com.kakitanitakuya.flatfrontier.registry;

import com.kakitanitakuya.flatfrontier.FlatFrontier;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

/**
 * アイテムの登録を担当します。
 */
public final class ModItems {

    public static final DeferredRegister.Items ITEMS =
            DeferredRegister.createItems(FlatFrontier.MOD_ID);

    /** 開拓木材ブロックに対応するブロックアイテム */
    public static final DeferredItem<BlockItem> FRONTIER_PLANKS =
            ITEMS.registerSimpleBlockItem("frontier_planks", ModBlocks.FRONTIER_PLANKS);

    /** テスト用アイテム：建築ワンド (flatfrontier:building_wand)。現状は機能なし。 */
    public static final DeferredItem<Item> BUILDING_WAND =
            ITEMS.registerSimpleItem("building_wand", properties -> properties.stacksTo(1));

    private ModItems() {
    }

    public static void register(IEventBus modEventBus) {
        ITEMS.register(modEventBus);
    }
}
