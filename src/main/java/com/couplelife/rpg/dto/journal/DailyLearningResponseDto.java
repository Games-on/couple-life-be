package com.couplelife.rpg.dto.journal;

import java.time.Instant;
import java.time.LocalDate;

public record DailyLearningResponseDto(
        Long id,
        Long coupleId,
        Long userId,
        String content,
        LocalDate learnedDate,
        Instant createdAt
) {
}
