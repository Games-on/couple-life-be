package com.couplelife.rpg.dto.interaction;

public record PositionSyncDto(
        Long coupleId,
        Long userId,
        String username,
        double x,
        double y,
        String animation
) {
}
