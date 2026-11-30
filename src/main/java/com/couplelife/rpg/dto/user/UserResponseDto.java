package com.couplelife.rpg.dto.user;

public record UserResponseDto(
        Long id,
        Long coupleId,
        String username,
        Long personalGold,
        Integer level,
        Long strExp,
        Long intExp,
        Long weaExp,
        Long chaExp,
        Long equippedOutfitId
) {
}
