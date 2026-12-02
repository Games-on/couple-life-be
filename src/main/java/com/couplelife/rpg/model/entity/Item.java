package com.couplelife.rpg.model.entity;

import com.couplelife.rpg.model.enums.ItemType;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "items")
@Getter
@Setter
@NoArgsConstructor
public class Item {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private ItemType type;

    @Column(nullable = false)
    private Long price;

    @Column(name = "asset_url", nullable = false)
    private String assetUrl;

    @Column
    private String description;

    @Column(name = "slot_category", length = 50)
    private String slotCategory;

    @Column(nullable = false)
    private Integer tier = 1;

    @Column(name = "room_zone", length = 50)
    private String roomZone;
}
