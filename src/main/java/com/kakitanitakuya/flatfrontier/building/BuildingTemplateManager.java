package com.kakitanitakuya.flatfrontier.building;

import com.kakitanitakuya.flatfrontier.FlatFrontier;
import net.minecraft.resources.FileToIdConverter;
import net.minecraft.resources.Identifier;
import net.minecraft.server.packs.resources.ResourceManager;
import net.minecraft.server.packs.resources.SimpleJsonResourceReloadListener;
import net.minecraft.util.profiling.ProfilerFiller;

import java.util.Map;

/**
 * {@code data/flatfrontier/buildings/*.json} を読み込んで {@link BuildingTemplate} に変換する
 * リロードリスナー。
 *
 * <p>サーバーリソースのリロード（ワールド読み込み時・{@code /reload} 実行時）に発火します。
 * 開発用クライアント（runClient）でシングルプレイのワールドに入った時点でも読み込まれます。
 *
 * <p>現状は読み込んだ結果をログ出力し、静的マップに保持するだけです。
 * 実際のワールド配置はまだ行いません。
 */
public class BuildingTemplateManager extends SimpleJsonResourceReloadListener<BuildingTemplate> {

    /** リロードリスナーの識別子。 */
    public static final Identifier ID = Identifier.fromNamespaceAndPath(FlatFrontier.MOD_ID, "buildings");

    /** {@code data/<namespace>/buildings/*.json} を走査する converter。 */
    private static final FileToIdConverter LISTER = FileToIdConverter.json("buildings");

    /** 直近に読み込んだ建物テンプレート（id -> template）。 */
    private static volatile Map<Identifier, BuildingTemplate> templates = Map.of();

    public BuildingTemplateManager() {
        super(BuildingTemplate.CODEC, LISTER);
    }

    @Override
    protected void apply(Map<Identifier, BuildingTemplate> parsed, ResourceManager manager, ProfilerFiller profiler) {
        templates = Map.copyOf(parsed);

        FlatFrontier.LOGGER.info("[Flat Frontier] Loading building templates from data/<namespace>/buildings/ ...");
        parsed.forEach((id, template) -> FlatFrontier.LOGGER.info(
                "[Flat Frontier] Loaded building template: {} blocks={} markers={}",
                template.buildingId(),
                template.blocks().size(),
                template.markers().size()));
        FlatFrontier.LOGGER.info("[Flat Frontier] Total building templates loaded: {}", templates.size());
    }

    /** 読み込み済みの全テンプレート（不変マップ）。 */
    public static Map<Identifier, BuildingTemplate> getTemplates() {
        return templates;
    }

    /** ファイル ID（例: {@code flatfrontier:general_store_lv1}）でテンプレートを取得。未読み込みなら null。 */
    public static BuildingTemplate get(Identifier id) {
        return templates.get(id);
    }
}
