package com.couplelife.rpg.dto.couple;

import jakarta.validation.constraints.NotBlank;

public record CreateCoupleRequestDto(
        @NotBlank(message = "Room name is required")
        String roomName
) {
}
