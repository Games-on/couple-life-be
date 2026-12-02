package com.couplelife.rpg.dto.inventory;

import com.couplelife.rpg.model.enums.ItemType;

public record ItemResponseDto(
        Long id,
        String name,
        ItemType type,
        Long price,
        String assetUrl,
        String description,
        String slotCategory,
        Integer tier,
        String roomZone
) {
}
