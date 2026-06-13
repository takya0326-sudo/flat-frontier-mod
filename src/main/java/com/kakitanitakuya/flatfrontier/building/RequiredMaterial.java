package com.kakitanitakuya.flatfrontier.building;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.resources.Identifier;

/**
 * 建物建設に必要な材料 1 種。
 *
 * @param item  アイテム ID（例: {@code minecraft:oak_planks}）
 * @param count 必要個数
 */
public record RequiredMaterial(Identifier item, int count) {

    public static final Codec<RequiredMaterial> CODEC = RecordCodecBuilder.create(instance -> instance.group(
            Identifier.CODEC.fieldOf("item").forGetter(RequiredMaterial::item),
            Codec.INT.fieldOf("count").forGetter(RequiredMaterial::count)
    ).apply(instance, RequiredMaterial::new));
}
