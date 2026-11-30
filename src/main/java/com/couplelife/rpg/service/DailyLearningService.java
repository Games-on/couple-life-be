package com.couplelife.rpg.service;

import com.couplelife.rpg.dto.journal.CreateDailyLearningRequestDto;
import com.couplelife.rpg.dto.journal.DailyLearningResponseDto;
import com.couplelife.rpg.model.entity.DailyLearning;
import com.couplelife.rpg.repository.DailyLearningRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service
public class DailyLearningService {

    private final DailyLearningRepository repository;

    public DailyLearningService(DailyLearningRepository repository) {
        this.repository = repository;
    }

    @Transactional(readOnly = true)
    public List<DailyLearningResponseDto> getByCoupleId(Long coupleId) {
        return repository.findByCoupleIdOrderByLearnedDateDesc(coupleId).stream()
                .map(this::mapToDto)
                .toList();
    }

    @Transactional
    public DailyLearningResponseDto createLearning(CreateDailyLearningRequestDto dto) {
        DailyLearning learning = new DailyLearning();
        learning.setCoupleId(dto.coupleId());
        learning.setUserId(dto.userId());
        learning.setContent(dto.content());
        learning.setLearnedDate(LocalDate.now());

        DailyLearning saved = repository.save(learning);
        return mapToDto(saved);
    }

    public DailyLearningResponseDto mapToDto(DailyLearning learning) {
        return new DailyLearningResponseDto(
                learning.getId(),
                learning.getCoupleId(),
                learning.getUserId(),
                learning.getContent(),
                learning.getLearnedDate(),
                learning.getCreatedAt()
        );
    }
}
