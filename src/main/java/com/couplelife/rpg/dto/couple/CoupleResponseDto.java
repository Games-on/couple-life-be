package com.couplelife.rpg.dto.couple;

public record CoupleResponseDto(
        Long id,
        String roomName,
        Long coupleGold,
        Integer houseLevel,
        Long activeCarId,
        Integer streakDays
) {
}
