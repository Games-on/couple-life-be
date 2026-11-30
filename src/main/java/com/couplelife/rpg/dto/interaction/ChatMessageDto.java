package com.couplelife.rpg.dto.interaction;

public record ChatMessageDto(
        Long coupleId,
        Long userId,
        String username,
        String message,
        String emoji
) {
}
