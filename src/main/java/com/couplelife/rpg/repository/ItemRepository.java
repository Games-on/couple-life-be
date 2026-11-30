package com.couplelife.rpg.repository;

import com.couplelife.rpg.model.entity.Item;
import com.couplelife.rpg.model.enums.ItemType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ItemRepository extends JpaRepository<Item, Long> {

    List<Item> findByType(ItemType type);
}
