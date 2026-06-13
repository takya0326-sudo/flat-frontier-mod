package com.kakitanitakuya.flatfrontier.registry;

import com.kakitanitakuya.flatfrontier.FlatFrontier;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

/**
 * クリエイティブタブの登録を担当します。
 */
public final class ModCreativeTabs {

    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, FlatFrontier.MOD_ID);

    /** Flat Frontier 用クリエイティブタブ */
    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> FLAT_FRONTIER_TAB =
            CREATIVE_MODE_TABS.register("flat_frontier", () -> CreativeModeTab.builder()
                    .title(Component.translatable("itemGroup.flatfrontier"))
                    .icon(() -> ModItems.FRONTIER_PLANKS.get().getDefaultInstance())
                    .displayItems((parameters, output) -> {
                        output.accept(ModItems.FRONTIER_PLANKS.get());
                        output.accept(ModItems.BUILDING_WAND.get());
                    })
                    .build());

    private ModCreativeTabs() {
    }

    public static void register(IEventBus modEventBus) {
        CREATIVE_MODE_TABS.register(modEventBus);
    }
}
