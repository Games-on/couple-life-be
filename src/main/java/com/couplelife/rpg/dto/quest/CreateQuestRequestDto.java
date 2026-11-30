package com.couplelife.rpg.dto.quest;

import com.couplelife.rpg.model.enums.CycleType;
import com.couplelife.rpg.model.enums.StatType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record CreateQuestRequestDto(
        @NotNull(message = "Couple ID is required")
        Long coupleId,

        @NotNull(message = "Assignee ID is required")
        Long assigneeId,

        @NotBlank(message = "Title is required")
        String title,

        @NotNull(message = "Cycle type is required")
        CycleType cycleType,

        @NotNull(message = "Stat type is required")
        StatType statType,

        @NotNull(message = "EXP reward is required")
        @Positive(message = "EXP reward must be positive")
        Long expReward,

        @NotNull(message = "Gold reward is required")
        @Positive(message = "Gold reward must be positive")
        Long goldReward
) {
}
