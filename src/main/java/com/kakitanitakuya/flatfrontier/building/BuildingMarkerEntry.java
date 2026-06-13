package com.kakitanitakuya.flatfrontier.building;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.Direction;

import java.util.Optional;

/**
 * 建物内の機能マーカー。建物原点（0,0,0）からの相対座標で表します。
 *
 * <p>{@code type} は用途を表す文字列で、現状は自由形式（例: {@code entrance},
 * {@code road_connection}, {@code npc_spawn}, {@code shop_counter}）。
 * 将来的に enum / レジストリ化して拡張する想定です。
 *
 * @param type      マーカー種別
 * @param x         建物原点からの相対 X
 * @param y         建物原点からの相対 Y
 * @param z         建物原点からの相対 Z
 * @param direction 向き（任意。entrance など向きが意味を持つマーカーで使用）
 */
public record BuildingMarkerEntry(String type, int x, int y, int z, Optional<Direction> direction) {

    public static final Codec<BuildingMarkerEntry> CODEC = RecordCodecBuilder.create(instance -> instance.group(
            Codec.STRING.fieldOf("type").forGetter(BuildingMarkerEntry::type),
            Codec.INT.fieldOf("x").forGetter(BuildingMarkerEntry::x),
            Codec.INT.fieldOf("y").forGetter(BuildingMarkerEntry::y),
            Codec.INT.fieldOf("z").forGetter(BuildingMarkerEntry::z),
            Direction.CODEC.optionalFieldOf("direction").forGetter(BuildingMarkerEntry::direction)
    ).apply(instance, BuildingMarkerEntry::new));
}
