package com.couplelife.rpg.dto.user;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record CreateUserRequestDto(
        @NotBlank(message = "Username is required")
        String username,

        @NotNull(message = "Couple ID is required")
        Long coupleId
) {
}
