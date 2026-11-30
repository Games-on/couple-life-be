package com.couplelife.rpg.dto.quest;

import com.couplelife.rpg.model.enums.CycleType;
import com.couplelife.rpg.model.enums.QuestStatus;
import com.couplelife.rpg.model.enums.StatType;

import java.time.Instant;

public record QuestResponseDto(
        Long id,
        Long coupleId,
        Long assigneeId,
        String title,
        CycleType cycleType,
        StatType statType,
        Long expReward,
        Long goldReward,
        QuestStatus status,
        Instant createdAt,
        Instant completedAt
) {
}
