package com.couplelife.rpg.dto.pet;

public record PetResponseDto(
        Long id,
        Long coupleId,
        String name,
        String stage,
        Integer hunger,
        Integer streakProgress,
        Boolean isHatched
) {
}
