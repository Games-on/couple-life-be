package com.couplelife.rpg.repository;

import com.couplelife.rpg.model.entity.DailyLearning;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface DailyLearningRepository extends JpaRepository<DailyLearning, Long> {

    List<DailyLearning> findByCoupleIdOrderByLearnedDateDesc(Long coupleId);
}
