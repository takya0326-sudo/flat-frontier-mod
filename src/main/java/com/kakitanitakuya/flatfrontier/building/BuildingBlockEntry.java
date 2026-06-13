package com.kakitanitakuya.flatfrontier.building;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.resources.Identifier;

import java.util.Map;

/**
 * 建物を構成する 1 ブロック。建物原点（0,0,0）からの相対座標で配置します。
 *
 * <p>{@code properties} はブロック状態プロパティを汎用的な文字列マップとして保持します。
 * これにより以下のような任意のプロパティに対応できます（パース側はまだ未実装）。
 * <ul>
 *     <li>階段: {@code facing} / {@code half} / {@code shape}</li>
 *     <li>ハーフブロック: {@code type}</li>
 *     <li>ドア・トラップドア: {@code facing} / {@code half} / {@code open} / {@code hinge} など</li>
 * </ul>
 * 文字列マップにしておくことで、ブロック種別ごとに専用クラスを増やさず将来拡張できます。
 *
 * @param x          建物原点からの相対 X
 * @param y          建物原点からの相対 Y
 * @param z          建物原点からの相対 Z
 * @param block      ブロック ID（例: {@code minecraft:oak_stairs}）
 * @param properties ブロック状態プロパティ（任意。省略時は空マップ）
 */
public record BuildingBlockEntry(int x, int y, int z, Identifier block, Map<String, String> properties) {

    /** ブロック状態プロパティ用の汎用 Codec（key/value とも文字列）。 */
    public static final Codec<Map<String, String>> PROPERTIES_CODEC =
            Codec.unboundedMap(Codec.STRING, Codec.STRING);

    public static final Codec<BuildingBlockEntry> CODEC = RecordCodecBuilder.create(instance -> instance.group(
            Codec.INT.fieldOf("x").forGetter(BuildingBlockEntry::x),
            Codec.INT.fieldOf("y").forGetter(BuildingBlockEntry::y),
            Codec.INT.fieldOf("z").forGetter(BuildingBlockEntry::z),
            Identifier.CODEC.fieldOf("block").forGetter(BuildingBlockEntry::block),
            PROPERTIES_CODEC.optionalFieldOf("properties", Map.of()).forGetter(BuildingBlockEntry::properties)
    ).apply(instance, BuildingBlockEntry::new));

    /** プロパティが定義されているかどうか。 */
    public boolean hasProperties() {
        return !properties.isEmpty();
    }
}
