package com.couplelife.rpg.controller;

import com.couplelife.rpg.common.ApiResponse;
import com.couplelife.rpg.dto.journal.CreateDailyLearningRequestDto;
import com.couplelife.rpg.dto.journal.DailyLearningResponseDto;
import com.couplelife.rpg.service.DailyLearningService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/daily-learnings")
public class DailyLearningController {

    private final DailyLearningService dailyLearningService;

    public DailyLearningController(DailyLearningService dailyLearningService) {
        this.dailyLearningService = dailyLearningService;
    }

    @GetMapping("/couple/{coupleId}")
    public ResponseEntity<ApiResponse<List<DailyLearningResponseDto>>> getByCoupleId(@PathVariable Long coupleId) {
        return ResponseEntity.ok(ApiResponse.ok(dailyLearningService.getByCoupleId(coupleId)));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<DailyLearningResponseDto>> createLearning(@Valid @RequestBody CreateDailyLearningRequestDto dto) {
        DailyLearningResponseDto created = dailyLearningService.createLearning(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.ok("Daily learning entry created", created));
    }
}
