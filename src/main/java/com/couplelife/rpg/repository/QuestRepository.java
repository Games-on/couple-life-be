package com.couplelife.rpg.repository;

import com.couplelife.rpg.model.entity.Quest;
import com.couplelife.rpg.model.enums.CycleType;
import com.couplelife.rpg.model.enums.QuestStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface QuestRepository extends JpaRepository<Quest, Long> {

    List<Quest> findByCoupleId(Long coupleId);

    List<Quest> findByAssigneeId(Long assigneeId);

    long countByCoupleIdAndCycleType(Long coupleId, CycleType cycleType);

    long countByCoupleIdAndCycleTypeAndStatus(Long coupleId, CycleType cycleType, QuestStatus status);
}
