package com.couplelife.rpg.dto.inventory;

import java.time.Instant;

public record CoupleInventoryResponseDto(
        Long id,
        Long coupleId,
        ItemResponseDto item,
        String slotCode,
        Integer gridX,
        Integer gridY,
        Integer rotation,
        Integer floorNumber,
        Instant acquiredAt
) {
}
