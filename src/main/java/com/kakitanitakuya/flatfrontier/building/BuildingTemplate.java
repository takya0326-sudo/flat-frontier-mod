package com.kakitanitakuya.flatfrontier.building;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.Direction;

import java.util.List;

/**
 * Web 建物エディタが出力する建物テンプレート 1 件。
 *
 * <p>{@code data/flatfrontier/buildings/&lt;id&gt;.json} を {@link #CODEC} でデコードして得ます。
 * 現状は読み込んでデータ保持するのみで、実際のワールド配置は未実装です。
 *
 * @param buildingId           建物の一意 ID（例: {@code general_store_lv1}）
 * @param buildingType         建物種別（例: {@code general_store}）
 * @param level                建物レベル
 * @param displayName          表示名（例: 雑貨屋 Lv1）
 * @param size                 建物本体の寸法
 * @param reservedArea         予約区画（水平方向）
 * @param defaultDirection     建物の正面方向の既定値
 * @param markers              機能マーカー一覧
 * @param blocks               構成ブロック一覧
 * @param requiredMaterials    建設に必要な材料一覧
 * @param constructionTimeTicks 工事に要するティック数
 * @param instantCompleteFron  即時完了に必要な通貨フロン
 */
public record BuildingTemplate(
        String buildingId,
        String buildingType,
        int level,
        String displayName,
        BuildingSize size,
        BuildingReservedArea reservedArea,
        Direction defaultDirection,
        List<BuildingMarkerEntry> markers,
        List<BuildingBlockEntry> blocks,
        List<RequiredMaterial> requiredMaterials,
        int constructionTimeTicks,
        int instantCompleteFron
) {

    public static final Codec<BuildingTemplate> CODEC = RecordCodecBuilder.create(instance -> instance.group(
            Codec.STRING.fieldOf("building_id").forGetter(BuildingTemplate::buildingId),
            Codec.STRING.fieldOf("building_type").forGetter(BuildingTemplate::buildingType),
            Codec.INT.fieldOf("level").forGetter(BuildingTemplate::level),
            Codec.STRING.fieldOf("display_name").forGetter(BuildingTemplate::displayName),
            BuildingSize.CODEC.fieldOf("size").forGetter(BuildingTemplate::size),
            BuildingReservedArea.CODEC.fieldOf("reserved_area").forGetter(BuildingTemplate::reservedArea),
            Direction.CODEC.fieldOf("default_direction").forGetter(BuildingTemplate::defaultDirection),
            BuildingMarkerEntry.CODEC.listOf().optionalFieldOf("markers", List.of()).forGetter(BuildingTemplate::markers),
            BuildingBlockEntry.CODEC.listOf().optionalFieldOf("blocks", List.of()).forGetter(BuildingTemplate::blocks),
            RequiredMaterial.CODEC.listOf().optionalFieldOf("required_materials", List.of()).forGetter(BuildingTemplate::requiredMaterials),
            Codec.INT.optionalFieldOf("construction_time_ticks", 0).forGetter(BuildingTemplate::constructionTimeTicks),
            Codec.INT.optionalFieldOf("instant_complete_fron", 0).forGetter(BuildingTemplate::instantCompleteFron)
    ).apply(instance, BuildingTemplate::new));
}
