package com.couplelife.rpg.dto.quest;

import com.couplelife.rpg.dto.couple.CoupleResponseDto;
import com.couplelife.rpg.dto.user.UserResponseDto;

public record CompleteQuestResponseDto(
        QuestResponseDto quest,
        UserResponseDto user,
        CoupleResponseDto couple,
        boolean coOpBonusAwarded
) {
}
