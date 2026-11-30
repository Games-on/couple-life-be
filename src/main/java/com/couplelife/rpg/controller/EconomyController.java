package com.couplelife.rpg.controller;

import com.couplelife.rpg.common.ApiResponse;
import com.couplelife.rpg.dto.economy.GoldBalanceResponseDto;
import com.couplelife.rpg.dto.economy.GoldTransferRequestDto;
import com.couplelife.rpg.service.EconomyService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/economy")
public class EconomyController {

    private final EconomyService economyService;

    public EconomyController(EconomyService economyService) {
        this.economyService = economyService;
    }

    @GetMapping("/balance")
    public ResponseEntity<ApiResponse<GoldBalanceResponseDto>> getBalance(
            @RequestParam Long coupleId,
            @RequestParam Long userId
    ) {
        return ResponseEntity.ok(ApiResponse.ok(economyService.getBalance(coupleId, userId)));
    }

    @PostMapping("/couple/{coupleId}/deposit")
    public ResponseEntity<ApiResponse<GoldBalanceResponseDto>> depositToCoupleFund(
            @PathVariable Long coupleId,
            @Valid @RequestBody GoldTransferRequestDto dto
    ) {
        GoldBalanceResponseDto updated = economyService.depositToCoupleFund(coupleId, dto);
        return ResponseEntity.ok(ApiResponse.ok("Gold deposited to couple fund successfully", updated));
    }
}
