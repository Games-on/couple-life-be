package com.couplelife.rpg.dto.interaction;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record CreateStickyNoteRequestDto(
        @NotNull(message = "Couple ID is required")
        Long coupleId,

        @NotNull(message = "Author ID is required")
        Long authorId,

        @NotBlank(message = "Content cannot be blank")
        String content,

        Double posX,
        Double posY
) {
}
