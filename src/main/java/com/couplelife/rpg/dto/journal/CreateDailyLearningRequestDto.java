package com.couplelife.rpg.dto.journal;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record CreateDailyLearningRequestDto(
        @NotNull(message = "Couple ID is required")
        Long coupleId,

        @NotNull(message = "User ID is required")
        Long userId,

        @NotBlank(message = "Content cannot be blank")
        String content
) {
}
