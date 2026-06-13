package com.kakitanitakuya.flatfrontier.building;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;

/**
 * 建物が占有する予約区画（水平方向のみ）。
 * 建物本体の {@link BuildingSize} より広く、周囲の余白や道路接続のための領域を表します。
 */
public record BuildingReservedArea(int x, int z) {

    public static final Codec<BuildingReservedArea> CODEC = RecordCodecBuilder.create(instance -> instance.group(
            Codec.INT.fieldOf("x").forGetter(BuildingReservedArea::x),
            Codec.INT.fieldOf("z").forGetter(BuildingReservedArea::z)
    ).apply(instance, BuildingReservedArea::new));
}
