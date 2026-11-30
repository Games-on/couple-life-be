package com.couplelife.rpg.model.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.Instant;

@Entity
@Table(name = "pets")
@Getter
@Setter
@NoArgsConstructor
public class Pet {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "couple_id", nullable = false)
    private Long coupleId;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private String stage = "EGG"; // EGG, BABY, ADULT

    @Column(nullable = false)
    private Integer hunger = 100;

    @Column(name = "streak_progress", nullable = false)
    private Integer streakProgress = 0;

    @Column(name = "is_hatched", nullable = false)
    private Boolean isHatched = false;

    @Column(name = "created_at", nullable = false, updatable = false)
    private Instant createdAt = Instant.now();

    @Column(name = "updated_at", nullable = false)
    private Instant updatedAt = Instant.now();

    @PreUpdate
    public void preUpdate() {
        this.updatedAt = Instant.now();
    }
}
