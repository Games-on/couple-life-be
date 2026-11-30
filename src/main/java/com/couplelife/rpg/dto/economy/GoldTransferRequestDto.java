package com.couplelife.rpg.dto.economy;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record GoldTransferRequestDto(
        @NotNull(message = "User ID is required")
        Long userId,

        @NotNull(message = "Amount is required")
        @Positive(message = "Amount must be greater than zero")
        Long amount
) {
}
