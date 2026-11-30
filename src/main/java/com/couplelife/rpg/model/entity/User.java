package com.couplelife.rpg.model.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.Instant;

@Entity
@Table(name = "users")
@Getter
@Setter
@NoArgsConstructor
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "couple_id", nullable = false)
    private Couple couple;

    @Column(nullable = false, unique = true)
    private String username;

    @Column(name = "password_hash")
    private String passwordHash;

    @Column(nullable = false)
    private String role = "ROLE_PLAYER";

    @Column(name = "personal_gold", nullable = false)
    private Long personalGold = 0L;

    @Column(nullable = false)
    private Integer level = 1;

    @Column(name = "str_exp", nullable = false)
    private Long strExp = 0L;

    @Column(name = "int_exp", nullable = false)
    private Long intExp = 0L;

    @Column(name = "wea_exp", nullable = false)
    private Long weaExp = 0L;

    @Column(name = "cha_exp", nullable = false)
    private Long chaExp = 0L;

    @Column(name = "equipped_outfit_id")
    private Long equippedOutfitId;

    @Column(name = "created_at", nullable = false, updatable = false)
    private Instant createdAt = Instant.now();

    @Column(name = "updated_at", nullable = false)
    private Instant updatedAt = Instant.now();

    @PreUpdate
    public void preUpdate() {
        this.updatedAt = Instant.now();
    }
}
