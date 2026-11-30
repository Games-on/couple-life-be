package com.couplelife.rpg.dto.interaction;

import java.time.Instant;

public record StickyNoteResponseDto(
        Long id,
        Long coupleId,
        Long authorId,
        String content,
        Double posX,
        Double posY,
        Instant createdAt
) {
}
