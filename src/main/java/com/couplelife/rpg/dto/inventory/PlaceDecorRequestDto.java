package com.couplelife.rpg.dto.inventory;

public record PlaceDecorRequestDto(
        String slotCode,
        Integer gridX,
        Integer gridY,
        Integer rotation,
        Integer floorNumber
) {
}
