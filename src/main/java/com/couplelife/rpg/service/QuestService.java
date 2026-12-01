package com.couplelife.rpg.service;

import com.couplelife.rpg.common.AppException;
import com.couplelife.rpg.dto.couple.CoupleResponseDto;
import com.couplelife.rpg.dto.quest.CompleteQuestResponseDto;
import com.couplelife.rpg.dto.quest.CreateQuestRequestDto;
import com.couplelife.rpg.dto.quest.QuestResponseDto;
import com.couplelife.rpg.dto.user.UserResponseDto;
import com.couplelife.rpg.model.entity.Couple;
import com.couplelife.rpg.model.entity.Quest;
import com.couplelife.rpg.model.entity.User;
import com.couplelife.rpg.model.enums.CycleType;
import com.couplelife.rpg.model.enums.QuestStatus;
import com.couplelife.rpg.repository.CoupleRepository;
import com.couplelife.rpg.repository.QuestRepository;
import com.couplelife.rpg.repository.UserRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.List;

@Service
public class QuestService {

    private final QuestRepository questRepository;
    private final UserRepository userRepository;
    private final CoupleRepository coupleRepository;
    private final UserService userService;
    private final CoupleService coupleService;
    private final PetService petService;

    public QuestService(
            QuestRepository questRepository,
            UserRepository userRepository,
            CoupleRepository coupleRepository,
            UserService userService,
            CoupleService coupleService,
            PetService petService
    ) {
        this.questRepository = questRepository;
        this.userRepository = userRepository;
        this.coupleRepository = coupleRepository;
        this.userService = userService;
        this.coupleService = coupleService;
        this.petService = petService;
    }

    @Transactional(readOnly = true)
    public List<QuestResponseDto> getQuestsByCoupleId(Long coupleId) {
        return questRepository.findByCoupleId(coupleId).stream()
                .map(this::mapToDto)
                .toList();
    }

    @Transactional
    public QuestResponseDto createQuest(CreateQuestRequestDto dto) {
        User assignee = userRepository.findById(dto.assigneeId())
                .orElseThrow(() -> new AppException("Assignee not found with id: " + dto.assigneeId(), HttpStatus.NOT_FOUND));

        if (!assignee.getCouple().getId().equals(dto.coupleId())) {
            throw new AppException("Assignee does not belong to the specified couple", HttpStatus.BAD_REQUEST);
        }

        Quest quest = new Quest();
        quest.setCoupleId(dto.coupleId());
        quest.setAssigneeId(dto.assigneeId());
        quest.setTitle(dto.title());
        quest.setCycleType(dto.cycleType());
        quest.setStatType(dto.statType());
        quest.setExpReward(dto.expReward());
        quest.setGoldReward(dto.goldReward());
        quest.setStatus(QuestStatus.PENDING);

        Quest saved = questRepository.save(quest);
        return mapToDto(saved);
    }

    @Transactional
    public CompleteQuestResponseDto completeQuest(Long questId) {
        Quest quest = questRepository.findById(questId)
                .orElseThrow(() -> new AppException("Quest not found with id: " + questId, HttpStatus.NOT_FOUND));

        if (quest.getStatus() == QuestStatus.COMPLETED) {
            throw new AppException("Quest is already completed", HttpStatus.BAD_REQUEST);
        }

        User user = userRepository.findByIdForUpdate(quest.getAssigneeId())
                .orElseThrow(() -> new AppException("Assignee not found: " + quest.getAssigneeId(), HttpStatus.NOT_FOUND));

        Couple couple = coupleRepository.findByIdForUpdate(quest.getCoupleId())
                .orElseThrow(() -> new AppException("Couple not found: " + quest.getCoupleId(), HttpStatus.NOT_FOUND));

        // 1. Mark quest completed
        quest.setStatus(QuestStatus.COMPLETED);
        quest.setCompletedAt(Instant.now());
        questRepository.save(quest);

        // 2. Add stat EXP
        switch (quest.getStatType()) {
            case STRENGTH -> user.setStrExp(user.getStrExp() + quest.getExpReward());
            case INTELLIGENCE -> user.setIntExp(user.getIntExp() + quest.getExpReward());
            case WEALTH -> user.setWeaExp(user.getWeaExp() + quest.getExpReward());
            case CHARISMA -> user.setChaExp(user.getChaExp() + quest.getExpReward());
        }

        // 3. Level-up calculation: EXP_needed(Level) = 100 * (Level^1.5)
        long totalExp = user.getStrExp() + user.getIntExp() + user.getWeaExp() + user.getChaExp();
        int currentLevel = user.getLevel();
        long expNeeded = calculateExpNeeded(currentLevel);
        while (totalExp >= expNeeded) {
            currentLevel++;
            expNeeded = calculateExpNeeded(currentLevel);
        }
        user.setLevel(currentLevel);

        // 4. Award Personal Gold
        user.setPersonalGold(user.getPersonalGold() + quest.getGoldReward());
        User savedUser = userRepository.save(user);

        // 5. Co-op Bonus Check: If both completed 100% daily quests
        boolean coOpBonusAwarded = false;
        if (quest.getCycleType() == CycleType.DAILY) {
            long totalDaily = questRepository.countByCoupleIdAndCycleType(couple.getId(), CycleType.DAILY);
            long completedDaily = questRepository.countByCoupleIdAndCycleTypeAndStatus(couple.getId(), CycleType.DAILY, QuestStatus.COMPLETED);

            if (totalDaily > 0 && completedDaily == totalDaily) {
                // Award +20% bonus to Couple Fund
                long bonusGold = Math.max(1, (long) Math.floor(quest.getGoldReward() * 0.20));
                couple.setCoupleGold(couple.getCoupleGold() + bonusGold);
                couple.setStreakDays(couple.getStreakDays() + 1);
                petService.advancePetStreakIfPresent(couple.getId(), couple.getStreakDays());
                coOpBonusAwarded = true;
            }
        }
        Couple savedCouple = coupleRepository.save(couple);

        return new CompleteQuestResponseDto(
                mapToDto(quest),
                userService.mapToDto(savedUser),
                coupleService.mapToDto(savedCouple),
                coOpBonusAwarded
        );
    }

    public static long calculateExpNeeded(int level) {
        return (long) Math.floor(100.0 * Math.pow(level, 1.5));
    }

    public QuestResponseDto mapToDto(Quest quest) {
        return new QuestResponseDto(
                quest.getId(),
                quest.getCoupleId(),
                quest.getAssigneeId(),
                quest.getTitle(),
                quest.getCycleType(),
                quest.getStatType(),
                quest.getExpReward(),
                quest.getGoldReward(),
                quest.getStatus(),
                quest.getCreatedAt(),
                quest.getCompletedAt()
        );
    }
}
