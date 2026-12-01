package com.couplelife.rpg.model.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.Instant;

@Entity
@Table(name = "couples")
@Getter
@Setter
@NoArgsConstructor
public class Couple {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "room_name", nullable = false, unique = true)
    private String roomName;

    @Column(name = "couple_gold", nullable = false)
    private Long coupleGold = 0L;

    @Column(name = "house_level", nullable = false)
    private Integer houseLevel = 1;

    @Column(name = "active_house_item_id")
    private Long activeHouseItemId;

    @Column(name = "active_car_id")
    private Long activeCarId;

    @Column(name = "streak_days", nullable = false)
    private Integer streakDays = 0;

    @Column(name = "created_at", nullable = false, updatable = false)
    private Instant createdAt = Instant.now();

    @Column(name = "updated_at", nullable = false)
    private Instant updatedAt = Instant.now();

    @PreUpdate
    public void preUpdate() {
        this.updatedAt = Instant.now();
    }
}
