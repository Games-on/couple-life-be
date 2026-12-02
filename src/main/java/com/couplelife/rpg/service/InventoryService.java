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

@Service
public class InventoryService {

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
            couple.setHouseLevel(extractHouseLevel(item));
            couple.setActiveHouseItemId(item.getId());
        } else if (item.getType() == ItemType.CAR) {
            couple.setActiveCarId(item.getId());
        }

        coupleRepository.save(couple);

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
                couple.setHouseLevel(extractHouseLevel(item));
                couple.setActiveHouseItemId(item.getId());
                coupleRepository.save(couple);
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

        CoupleInventory saved = inventoryRepository.save(inv);
        return mapInventoryToDto(saved);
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
                item.getDescription()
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
                inv.getAcquiredAt()
        );
    }
}
