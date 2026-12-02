package com.couplelife.rpg.dto.inventory;

import jakarta.validation.constraints.NotNull;

public record PurchaseItemRequestDto(
        @NotNull(message = "Couple ID is required")
        Long coupleId,

        @NotNull(message = "Item ID is required")
        Long itemId,

        @NotNull(message = "useCoupleFund indicator is required")
        Boolean useCoupleFund,

        Long userId,

        Long replaceInventoryId
) {
}
