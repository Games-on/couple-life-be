package com.couplelife.rpg.dto.inventory;

import jakarta.validation.constraints.NotNull;

public record EquipItemRequestDto(
        @NotNull(message = "Couple ID is required")
        Long coupleId,
        @NotNull(message = "Inventory ID is required")
        Long inventoryId,
        Long userId
) {
}
