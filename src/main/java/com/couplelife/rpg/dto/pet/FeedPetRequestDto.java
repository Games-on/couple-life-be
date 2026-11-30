package com.couplelife.rpg.dto.pet;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record FeedPetRequestDto(
        @NotNull(message = "Couple ID is required")
        Long coupleId,

        @NotNull(message = "Food amount is required")
        @Positive(message = "Food amount must be positive")
        Integer amount
) {
}
