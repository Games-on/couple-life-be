package com.couplelife.rpg.dto.economy;

public record GoldBalanceResponseDto(
        Long coupleId,
        Long coupleGold,
        Long userId,
        Long personalGold
) {
}
