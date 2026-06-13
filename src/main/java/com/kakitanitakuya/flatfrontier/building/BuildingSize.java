package com.kakitanitakuya.flatfrontier.building;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;

/**
 * 建物の寸法（ブロック数）。
 */
public record BuildingSize(int x, int y, int z) {

    public static final Codec<BuildingSize> CODEC = RecordCodecBuilder.create(instance -> instance.group(
            Codec.INT.fieldOf("x").forGetter(BuildingSize::x),
            Codec.INT.fieldOf("y").forGetter(BuildingSize::y),
            Codec.INT.fieldOf("z").forGetter(BuildingSize::z)
    ).apply(instance, BuildingSize::new));
}
