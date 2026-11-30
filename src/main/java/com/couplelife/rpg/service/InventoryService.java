package com.couplelife.rpg.service;

import com.couplelife.rpg.common.AppException;
import com.couplelife.rpg.dto.inventory.CoupleInventoryResponseDto;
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

        if (dto.useCoupleFund()) {
            if (couple.getCoupleGold() < item.getPrice()) {
                throw new AppException("Insufficient Couple Fund. Price: " + item.getPrice() + ", Available: " + couple.getCoupleGold(), HttpStatus.BAD_REQUEST);
            }
            couple.setCoupleGold(couple.getCoupleGold() - item.getPrice());
        } else {
            if (dto.userId() == null) {
                throw new AppException("User ID is required when purchasing with personal gold", HttpStatus.BAD_REQUEST);
            }
            User user = userRepository.findByIdForUpdate(dto.userId())
                    .orElseThrow(() -> new AppException("User not found: " + dto.userId(), HttpStatus.NOT_FOUND));

            if (user.getPersonalGold() < item.getPrice()) {
                throw new AppException("Insufficient Personal Gold. Price: " + item.getPrice() + ", Available: " + user.getPersonalGold(), HttpStatus.BAD_REQUEST);
            }
            user.setPersonalGold(user.getPersonalGold() - item.getPrice());
            if (item.getType() == ItemType.OUTFIT) {
                user.setEquippedOutfitId(item.getId());
            }
            userRepository.save(user);
        }

        // Apply special item types
        if (item.getType() == ItemType.HOUSE) {
            // E.g. House Lv 2, 3, 4
            int level = extractHouseLevel(item.getName());
            couple.setHouseLevel(level);
        } else if (item.getType() == ItemType.CAR) {
            couple.setActiveCarId(item.getId());
        }

        coupleRepository.save(couple);

        CoupleInventory inv = new CoupleInventory();
        inv.setCoupleId(couple.getId());
        inv.setItem(item);
        CoupleInventory saved = inventoryRepository.save(inv);

        return mapInventoryToDto(saved);
    }

    @Transactional
    public CoupleInventoryResponseDto placeDecor(Long inventoryId, PlaceDecorRequestDto dto) {
        CoupleInventory inv = inventoryRepository.findById(inventoryId)
                .orElseThrow(() -> new AppException("Inventory item not found: " + inventoryId, HttpStatus.NOT_FOUND));

        inv.setSlotCode(dto.slotCode());
        inv.setGridX(dto.gridX());
        inv.setGridY(dto.gridY());

        CoupleInventory saved = inventoryRepository.save(inv);
        return mapInventoryToDto(saved);
    }

    private int extractHouseLevel(String name) {
        if (name.contains("2")) return 2;
        if (name.contains("3")) return 3;
        if (name.contains("4")) return 4;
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
                inv.getAcquiredAt()
        );
    }
}
