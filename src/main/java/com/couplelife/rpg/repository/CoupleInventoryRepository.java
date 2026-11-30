package com.couplelife.rpg.repository;

import com.couplelife.rpg.model.entity.CoupleInventory;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CoupleInventoryRepository extends JpaRepository<CoupleInventory, Long> {

    @EntityGraph(attributePaths = {"item"})
    List<CoupleInventory> findByCoupleId(Long coupleId);

    boolean existsByCoupleIdAndItemId(Long coupleId, Long itemId);
}
