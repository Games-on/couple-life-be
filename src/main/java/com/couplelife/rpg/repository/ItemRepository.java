package com.couplelife.rpg.repository;

import com.couplelife.rpg.model.entity.Item;
import com.couplelife.rpg.model.enums.ItemType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ItemRepository extends JpaRepository<Item, Long> {

    List<Item> findByType(ItemType type);

    Optional<Item> findFirstByAssetUrl(String assetUrl);

    List<Item> findBySlotCategoryAndTierGreaterThanOrderByTierAscPriceAsc(String slotCategory, Integer tier);
}
