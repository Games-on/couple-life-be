package com.couplelife.rpg.service;

import com.couplelife.rpg.common.AppException;
import com.couplelife.rpg.dto.inventory.CoupleInventoryResponseDto;
import com.couplelife.rpg.dto.inventory.EquipItemRequestDto;
import com.couplelife.rpg.dto.inventory.ItemResponseDto;
import com.couplelife.rpg.dto.inventory.PlaceDecorRequestDto;
import com.couplelife.rpg.dto.inventory.PurchaseItemRequestDto;
import com.couplelife.rpg.model.entity.Couple;
import com.couplelife.rpg.model.entity.CoupleInventory;
import com.couplelife.rpg.model.entity.Item;
import com.couplelife.rpg.model.entity.User;
import com.couplelife.rpg.model.enums.ItemType;
import com.couplelife.rpg.repository.CoupleInventoryRepository;
import com.couplelife.rpg.repository.CoupleRepository;
import com.couplelife.rpg.repository.ItemRepository;
import com.couplelife.rpg.repository.UserRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class InventoryService {

    private record PresetSlot(
            int minHouseLevel,
            int floorNumber,
            String slotCode,
            String assetUrl,
            int gridX,
            int gridY,
            int rotation
    ) {}

    private static final List<PresetSlot> HOUSE_PRESETS = List.of(
            // Level 1+ Starter Cozy Studio (Floor 1)
            new PresetSlot(1, 1, "MASTER_BED", "/assets/decor/bedroom/double_bed.png", 1, 1, 0),
            new PresetSlot(1, 1, "LIVING_ROOM_DESK", "/assets/decor/desk_dual_monitor_dev.png", 2, 6, 0),
            new PresetSlot(1, 1, "LIVING_SOFA", "/assets/decor/sofa_beige_cozy.png", 6, 3, 0),
            new PresetSlot(1, 1, "PLANT_CORNER", "/assets/decor/decor/potted_plant.png", 1, 7, 0),

            // Level 2+ Multi-Zone 1-Floor House (Bedroom, Living/Kitchen, Bathroom)
            new PresetSlot(2, 1, "BED_WARDROBE", "/assets/decor/bedroom/wardrobe.png", 4, 1, 0),
            new PresetSlot(2, 1, "LIVING_COFFEE_TABLE", "/assets/decor/living_room/coffee_table.png", 4, 8, 0),
            new PresetSlot(2, 1, "LIVING_TV", "/assets/decor/living_room/tv_stand.png", 1, 8, 0),
            new PresetSlot(2, 1, "KITCHEN_COUNTER", "/assets/decor/kitchen_counter_stove.png", 8, 1, 0),
            new PresetSlot(2, 1, "KITCHEN_FRIDGE", "/assets/decor/kitchen/refrigerator.png", 10, 1, 0),
            new PresetSlot(2, 1, "BATH_SHOWER", "/assets/decor/bathroom/shower_box.png", 10, 8, 0),
            new PresetSlot(2, 1, "BATH_VANITY", "/assets/decor/bathroom/bathroom_vanity.png", 8, 10, 0),
            new PresetSlot(2, 1, "BATH_TOILET", "/assets/decor/bathroom/toilet.png", 10, 10, 0),

            // Level 3+ 2-Floor Modern Villa (Floor 1: Living + Kitchen + Bath + Stairs, Floor 2: Bedroom + Study)
            new PresetSlot(3, 1, "STAIRS_F1", "/assets/decor/stairs_spiral_modern.png", 6, 1, 0),
            new PresetSlot(3, 1, "LIVING_SOFA", "/assets/decor/living_room/l_shaped_sofa.png", 3, 8, 0),
            new PresetSlot(3, 1, "KITCHEN_COUNTER", "/assets/decor/kitchen/kitchen_cabinet.png", 9, 1, 0),
            new PresetSlot(3, 1, "KITCHEN_DINING", "/assets/decor/kitchen/dining_table.png", 10, 4, 0),
            new PresetSlot(3, 2, "MASTER_BED", "/assets/decor/bed_queen_pastel.png", 2, 2, 0),
            new PresetSlot(3, 2, "BED_WARDROBE", "/assets/decor/bedroom/wardrobe.png", 5, 1, 0),
            new PresetSlot(3, 2, "BED_VANITY", "/assets/decor/bedroom/vanity_table.png", 1, 4, 0),
            new PresetSlot(3, 2, "LIVING_ROOM_DESK", "/assets/decor/study/study_desk.png", 9, 2, 0),
            new PresetSlot(3, 2, "STUDY_BOOKSHELF", "/assets/decor/study/bookshelf.png", 12, 2, 0),
            new PresetSlot(3, 2, "F2_ARMCHAIR", "/assets/decor/living_room/armchair.png", 9, 10, 0),
            new PresetSlot(3, 2, "F2_LAMP", "/assets/decor/decor/floor_lamps.png", 11, 10, 0),

            // Level 4+ 3-Floor Mansion (Floor 3: Study/Studio & Sky Lounge)
            new PresetSlot(4, 1, "STAIRS_F1", "/assets/decor/stairs_wood_glass.png", 7, 1, 0),
            new PresetSlot(4, 3, "F3_RUG", "/assets/decor/decor/rugs.png", 4, 5, 0),
            new PresetSlot(4, 3, "F3_SHELVES", "/assets/decor/decor/decor_shelves.png", 2, 1, 0),
            new PresetSlot(4, 3, "F3_SMALL_DECOR", "/assets/decor/decor/small_decor.png", 6, 2, 0),
            new PresetSlot(4, 3, "F3_PLANT", "/assets/decor/plant_monstera.png", 12, 12, 0)
    );

    private final ItemRepository itemRepository;
    private final CoupleInventoryRepository inventoryRepository;
    private final CoupleRepository coupleRepository;
    private final UserRepository userRepository;

    public InventoryService(
            ItemRepository itemRepository,
            CoupleInventoryRepository inventoryRepository,
            CoupleRepository coupleRepository,
            UserRepository userRepository
    ) {
        this.itemRepository = itemRepository;
        this.inventoryRepository = inventoryRepository;
        this.coupleRepository = coupleRepository;
        this.userRepository = userRepository;
    }

    @Transactional(readOnly = true)
    public List<ItemResponseDto> getAllItems() {
        return itemRepository.findAll().stream().map(this::mapItemToDto).toList();
    }

    @Transactional(readOnly = true)
    public List<ItemResponseDto> getItemsByType(ItemType type) {
        return itemRepository.findByType(type).stream().map(this::mapItemToDto).toList();
    }

    @Transactional(readOnly = true)
    public List<CoupleInventoryResponseDto> getCoupleInventory(Long coupleId) {
        return inventoryRepository.findByCoupleId(coupleId).stream().map(this::mapInventoryToDto).toList();
    }

    @Transactional(readOnly = true)
    public List<ItemResponseDto> getItemUpgrades(Long itemId) {
        Item current = itemRepository.findById(itemId)
                .orElseThrow(() -> new AppException("Item not found with id: " + itemId, HttpStatus.NOT_FOUND));
        if (current.getSlotCategory() == null) {
            return List.of();
        }
        int currentTier = current.getTier() != null ? current.getTier() : 1;
        return itemRepository
                .findBySlotCategoryAndTierGreaterThanOrderByTierAscPriceAsc(current.getSlotCategory(), currentTier)
                .stream()
                .map(this::mapItemToDto)
                .toList();
    }

    @Transactional
    public CoupleInventoryResponseDto purchaseItem(PurchaseItemRequestDto dto) {
        Item item = itemRepository.findById(dto.itemId())
                .orElseThrow(() -> new AppException("Item not found with id: " + dto.itemId(), HttpStatus.NOT_FOUND));

        Couple couple = coupleRepository.findByIdForUpdate(dto.coupleId())
                .orElseThrow(() -> new AppException("Couple not found: " + dto.coupleId(), HttpStatus.NOT_FOUND));

        // Unique collectible categories (House, Car, Outfit) cannot be bought twice
        if (item.getType() != ItemType.DECOR
                && inventoryRepository.existsByCoupleIdAndItemId(couple.getId(), item.getId())) {
            throw new AppException("Bạn đã sở hữu vật phẩm này! Hãy mở Kho Đồ để trang bị.", HttpStatus.BAD_REQUEST);
        }

        User buyer = null;
        if (dto.useCoupleFund()) {
            if (couple.getCoupleGold() < item.getPrice()) {
                throw new AppException("Quỹ Chung không đủ! Cần " + item.getPrice() + " G (hiện có " + couple.getCoupleGold() + " G).", HttpStatus.BAD_REQUEST);
            }
            couple.setCoupleGold(couple.getCoupleGold() - item.getPrice());
        } else {
            if (dto.userId() == null) {
                throw new AppException("User ID is required when purchasing with personal gold", HttpStatus.BAD_REQUEST);
            }
            buyer = userRepository.findByIdForUpdate(dto.userId())
                    .orElseThrow(() -> new AppException("User not found: " + dto.userId(), HttpStatus.NOT_FOUND));

            if (buyer.getPersonalGold() < item.getPrice()) {
                throw new AppException("Vàng Riêng không đủ! Cần " + item.getPrice() + " G (hiện có " + buyer.getPersonalGold() + " G).", HttpStatus.BAD_REQUEST);
            }
            buyer.setPersonalGold(buyer.getPersonalGold() - item.getPrice());
            if (item.getType() == ItemType.OUTFIT) {
                buyer.setEquippedOutfitId(item.getId());
            }
            userRepository.save(buyer);
        }

        // Auto-equip newly purchased House or Car
        if (item.getType() == ItemType.HOUSE) {
            int houseLevel = extractHouseLevel(item);
            couple.setHouseLevel(houseLevel);
            couple.setActiveHouseItemId(item.getId());
            coupleRepository.save(couple);
            syncHousePresetFurniture(couple, houseLevel);
        } else if (item.getType() == ItemType.CAR) {
            couple.setActiveCarId(item.getId());
            coupleRepository.save(couple);
        } else {
            coupleRepository.save(couple);
        }

        // In-place furniture upgrade replacement when replaceInventoryId is provided
        if (item.getType() == ItemType.DECOR && dto.replaceInventoryId() != null) {
            CoupleInventory existingInv = inventoryRepository.findById(dto.replaceInventoryId())
                    .orElseThrow(() -> new AppException("Inventory item to replace not found: " + dto.replaceInventoryId(), HttpStatus.NOT_FOUND));
            if (!existingInv.getCoupleId().equals(couple.getId())) {
                throw new AppException("Vật phẩm thay thế không thuộc kho đồ của hai bạn", HttpStatus.FORBIDDEN);
            }
            existingInv.setItem(item);
            CoupleInventory replaced = inventoryRepository.save(existingInv);
            return mapInventoryToDto(replaced);
        }

        CoupleInventory inv = new CoupleInventory();
        inv.setCoupleId(couple.getId());
        inv.setItem(item);
        if (item.getType() == ItemType.HOUSE) {
            inv.setSlotCode("HOUSE_SLOT");
        } else if (item.getType() == ItemType.CAR) {
            inv.setSlotCode("GARAGE");
        } else if (item.getType() == ItemType.OUTFIT) {
            inv.setSlotCode("WARDROBE");
        }
        CoupleInventory saved = inventoryRepository.save(inv);

        return mapInventoryToDto(saved);
    }

    @Transactional
    public CoupleInventoryResponseDto equipItem(EquipItemRequestDto dto) {
        Couple couple = coupleRepository.findByIdForUpdate(dto.coupleId())
                .orElseThrow(() -> new AppException("Couple not found: " + dto.coupleId(), HttpStatus.NOT_FOUND));

        CoupleInventory inv = inventoryRepository.findById(dto.inventoryId())
                .orElseThrow(() -> new AppException("Inventory item not found: " + dto.inventoryId(), HttpStatus.NOT_FOUND));

        if (!inv.getCoupleId().equals(couple.getId())) {
            throw new AppException("Vật phẩm này không thuộc kho đồ của hai bạn", HttpStatus.FORBIDDEN);
        }

        Item item = inv.getItem();
        switch (item.getType()) {
            case HOUSE -> {
                int houseLevel = extractHouseLevel(item);
                couple.setHouseLevel(houseLevel);
                couple.setActiveHouseItemId(item.getId());
                coupleRepository.save(couple);
                syncHousePresetFurniture(couple, houseLevel);
            }
            case CAR -> {
                couple.setActiveCarId(item.getId());
                coupleRepository.save(couple);
            }
            case OUTFIT -> {
                if (dto.userId() == null) {
                    throw new AppException("User ID is required when equipping an outfit", HttpStatus.BAD_REQUEST);
                }
                User user = userRepository.findByIdForUpdate(dto.userId())
                        .orElseThrow(() -> new AppException("User not found: " + dto.userId(), HttpStatus.NOT_FOUND));
                if (!user.getCouple().getId().equals(couple.getId())) {
                    throw new AppException("User does not belong to this couple", HttpStatus.FORBIDDEN);
                }
                user.setEquippedOutfitId(item.getId());
                userRepository.save(user);
            }
            default -> throw new AppException("Vật phẩm loại " + item.getType() + " dùng để bài trí trực tiếp vào phòng", HttpStatus.BAD_REQUEST);
        }

        return mapInventoryToDto(inv);
    }

    @Transactional
    public CoupleInventoryResponseDto placeDecor(Long inventoryId, PlaceDecorRequestDto dto) {
        CoupleInventory inv = inventoryRepository.findById(inventoryId)
                .orElseThrow(() -> new AppException("Inventory item not found: " + inventoryId, HttpStatus.NOT_FOUND));

        if (dto.slotCode() != null) inv.setSlotCode(dto.slotCode());
        if (dto.gridX() != null) inv.setGridX(dto.gridX());
        if (dto.gridY() != null) inv.setGridY(dto.gridY());
        if (dto.rotation() != null) {
            inv.setRotation(Math.floorMod(dto.rotation(), 4));
        }
        if (dto.floorNumber() != null) {
            inv.setFloorNumber(Math.max(1, Math.min(3, dto.floorNumber())));
        }

        CoupleInventory saved = inventoryRepository.save(inv);
        return mapInventoryToDto(saved);
    }

    @Transactional
    public CoupleInventoryResponseDto unplaceDecor(Long inventoryId) {
        CoupleInventory inv = inventoryRepository.findById(inventoryId)
                .orElseThrow(() -> new AppException("Inventory item not found: " + inventoryId, HttpStatus.NOT_FOUND));

        inv.setSlotCode(null);
        inv.setGridX(null);
        inv.setGridY(null);
        inv.setRotation(0);
        inv.setFloorNumber(1);

        CoupleInventory saved = inventoryRepository.save(inv);
        return mapInventoryToDto(saved);
    }

    private void syncHousePresetFurniture(Couple couple, int houseLevel) {
        List<CoupleInventory> existingList = inventoryRepository.findByCoupleId(couple.getId());
        Map<String, CoupleInventory> bySlot = existingList.stream()
                .filter(inv -> inv.getSlotCode() != null)
                .collect(Collectors.toMap(CoupleInventory::getSlotCode, inv -> inv, (a, b) -> a));

        // Highest-tier preset per slotCode applicable for the target houseLevel
        Map<String, PresetSlot> targetPresets = new java.util.LinkedHashMap<>();
        for (PresetSlot slot : HOUSE_PRESETS) {
            if (slot.minHouseLevel() <= houseLevel) {
                targetPresets.put(slot.slotCode(), slot);
            }
        }

        for (PresetSlot preset : targetPresets.values()) {
            Item presetItem = itemRepository.findFirstByAssetUrl(preset.assetUrl()).orElse(null);
            if (presetItem == null) continue;

            CoupleInventory existing = bySlot.get(preset.slotCode());
            if (existing == null) {
                CoupleInventory created = new CoupleInventory();
                created.setCoupleId(couple.getId());
                created.setItem(presetItem);
                created.setSlotCode(preset.slotCode());
                created.setFloorNumber(preset.floorNumber());
                created.setGridX(preset.gridX());
                created.setGridY(preset.gridY());
                created.setRotation(preset.rotation());
                inventoryRepository.save(created);
            } else {
                int existingTier = existing.getItem().getTier() != null ? existing.getItem().getTier() : 1;
                int presetTier = presetItem.getTier() != null ? presetItem.getTier() : 1;
                if (existingTier < presetTier) {
                    existing.setItem(presetItem);
                }
                // Relocate floor/coordinates only when moving up to a multi-floor house or unplaced
                if (existing.getFloorNumber() == null || (houseLevel >= 3 && existing.getFloorNumber() != preset.floorNumber())) {
                    existing.setFloorNumber(preset.floorNumber());
                    existing.setGridX(preset.gridX());
                    existing.setGridY(preset.gridY());
                }
                inventoryRepository.save(existing);
            }
        }
    }

    private int extractHouseLevel(Item item) {
        String combined = (item.getName() + " " + item.getAssetUrl()).toLowerCase();
        if (combined.contains("lv4") || combined.contains("cấp 4")) return 4;
        if (combined.contains("lv3") || combined.contains("cấp 3")) return 3;
        if (combined.contains("lv2") || combined.contains("cấp 2")) return 2;
        return 1;
    }

    public ItemResponseDto mapItemToDto(Item item) {
        return new ItemResponseDto(
                item.getId(),
                item.getName(),
                item.getType(),
                item.getPrice(),
                item.getAssetUrl(),
                item.getDescription(),
                item.getSlotCategory(),
                item.getTier() != null ? item.getTier() : 1,
                item.getRoomZone()
        );
    }

    public CoupleInventoryResponseDto mapInventoryToDto(CoupleInventory inv) {
        return new CoupleInventoryResponseDto(
                inv.getId(),
                inv.getCoupleId(),
                mapItemToDto(inv.getItem()),
                inv.getSlotCode(),
                inv.getGridX(),
                inv.getGridY(),
                inv.getRotation() != null ? inv.getRotation() : 0,
                inv.getFloorNumber() != null ? inv.getFloorNumber() : 1,
                inv.getAcquiredAt()
        );
    }
}
