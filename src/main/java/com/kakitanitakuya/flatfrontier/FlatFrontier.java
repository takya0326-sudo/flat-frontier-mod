package com.kakitanitakuya.flatfrontier;

import com.kakitanitakuya.flatfrontier.building.BuildingTemplateManager;
import com.kakitanitakuya.flatfrontier.registry.ModBlocks;
import com.kakitanitakuya.flatfrontier.registry.ModCreativeTabs;
import com.kakitanitakuya.flatfrontier.registry.ModItems;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.AddServerReloadListenersEvent;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Flat Frontier の MOD メインクラス。
 *
 * <p>スーパーフラットの拠点世界を開拓して街を発展させる MOD の起点。
 * 現状はブロック・アイテム・クリエイティブタブの登録のみを行う最小構成です。
 * 将来的に Web 建物エディタが出力する建物 JSON を読み込んで配置する機能を追加予定。
 */
@Mod(FlatFrontier.MOD_ID)
public class FlatFrontier {

    /** MOD ID。neoforge.mods.toml の modId と一致させる必要があります。 */
    public static final String MOD_ID = "flatfrontier";

    public static final Logger LOGGER = LoggerFactory.getLogger(FlatFrontier.MOD_ID);

    public FlatFrontier(IEventBus modEventBus) {
        // 各レジストリを MOD イベントバスに登録
        ModBlocks.register(modEventBus);
        ModItems.register(modEventBus);
        ModCreativeTabs.register(modEventBus);

        // 建物テンプレートローダーをサーバーリソースのリロードに登録
        // （ワールド読み込み時・/reload 時に data/flatfrontier/buildings/*.json を読み込む）
        NeoForge.EVENT_BUS.addListener(this::onAddServerReloadListeners);

        LOGGER.info("Flat Frontier initialized (mod id: {})", MOD_ID);
    }

    private void onAddServerReloadListeners(AddServerReloadListenersEvent event) {
        event.addListener(BuildingTemplateManager.ID, new BuildingTemplateManager());
    }
}
