package com.couplelife.rpg.controller;

import com.couplelife.rpg.common.ApiResponse;
import com.couplelife.rpg.dto.inventory.CoupleInventoryResponseDto;
import com.couplelife.rpg.dto.inventory.EquipItemRequestDto;
import com.couplelife.rpg.dto.inventory.ItemResponseDto;
import com.couplelife.rpg.dto.inventory.PlaceDecorRequestDto;
import com.couplelife.rpg.dto.inventory.PurchaseItemRequestDto;
import com.couplelife.rpg.model.enums.ItemType;
import com.couplelife.rpg.service.InventoryService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/inventory")
public class InventoryController {

    private final InventoryService inventoryService;

    public InventoryController(InventoryService inventoryService) {
        this.inventoryService = inventoryService;
    }

    @GetMapping("/items")
    public ResponseEntity<ApiResponse<List<ItemResponseDto>>> getItems(@RequestParam(required = false) ItemType type) {
        List<ItemResponseDto> items = (type != null)
                ? inventoryService.getItemsByType(type)
                : inventoryService.getAllItems();
        return ResponseEntity.ok(ApiResponse.ok(items));
    }

    @GetMapping("/items/{itemId}/upgrades")
    public ResponseEntity<ApiResponse<List<ItemResponseDto>>> getItemUpgrades(@PathVariable Long itemId) {
        return ResponseEntity.ok(ApiResponse.ok(inventoryService.getItemUpgrades(itemId)));
    }

    @GetMapping("/couple/{coupleId}")
    public ResponseEntity<ApiResponse<List<CoupleInventoryResponseDto>>> getCoupleInventory(@PathVariable Long coupleId) {
        return ResponseEntity.ok(ApiResponse.ok(inventoryService.getCoupleInventory(coupleId)));
    }

    @PostMapping("/purchase")
    public ResponseEntity<ApiResponse<CoupleInventoryResponseDto>> purchaseItem(@Valid @RequestBody PurchaseItemRequestDto dto) {
        CoupleInventoryResponseDto purchased = inventoryService.purchaseItem(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.ok("Item purchased successfully", purchased));
    }

    @PostMapping("/equip")
    public ResponseEntity<ApiResponse<CoupleInventoryResponseDto>> equipItem(@Valid @RequestBody EquipItemRequestDto dto) {
        CoupleInventoryResponseDto equipped = inventoryService.equipItem(dto);
        return ResponseEntity.ok(ApiResponse.ok("Item equipped successfully", equipped));
    }

    @PutMapping("/{inventoryId}/place")
    public ResponseEntity<ApiResponse<CoupleInventoryResponseDto>> placeDecor(
            @PathVariable Long inventoryId,
            @RequestBody PlaceDecorRequestDto dto
    ) {
        CoupleInventoryResponseDto placed = inventoryService.placeDecor(inventoryId, dto);
        return ResponseEntity.ok(ApiResponse.ok("Decor placed successfully", placed));
    }

    @PutMapping("/{inventoryId}/unplace")
    public ResponseEntity<ApiResponse<CoupleInventoryResponseDto>> unplaceDecor(@PathVariable Long inventoryId) {
        CoupleInventoryResponseDto stored = inventoryService.unplaceDecor(inventoryId);
        return ResponseEntity.ok(ApiResponse.ok("Decor returned to storage", stored));
    }
}
