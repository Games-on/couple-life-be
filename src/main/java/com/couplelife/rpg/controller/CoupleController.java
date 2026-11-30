package com.couplelife.rpg.controller;

import com.couplelife.rpg.common.ApiResponse;
import com.couplelife.rpg.dto.couple.CoupleResponseDto;
import com.couplelife.rpg.dto.couple.CreateCoupleRequestDto;
import com.couplelife.rpg.service.CoupleService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/couples")
public class CoupleController {

    private final CoupleService coupleService;

    public CoupleController(CoupleService coupleService) {
        this.coupleService = coupleService;
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<CoupleResponseDto>> getCoupleById(@PathVariable Long id) {
        return ResponseEntity.ok(ApiResponse.ok(coupleService.getCoupleById(id)));
    }

    @GetMapping("/room/{roomName}")
    public ResponseEntity<ApiResponse<CoupleResponseDto>> getCoupleByRoomName(@PathVariable String roomName) {
        return ResponseEntity.ok(ApiResponse.ok(coupleService.getCoupleByRoomName(roomName)));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<CoupleResponseDto>> createCouple(@Valid @RequestBody CreateCoupleRequestDto dto) {
        CoupleResponseDto created = coupleService.createCouple(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.ok("Couple room created successfully", created));
    }
}
