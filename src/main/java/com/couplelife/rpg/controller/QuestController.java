package com.couplelife.rpg.controller;

import com.couplelife.rpg.common.ApiResponse;
import com.couplelife.rpg.dto.quest.CompleteQuestResponseDto;
import com.couplelife.rpg.dto.quest.CreateQuestRequestDto;
import com.couplelife.rpg.dto.quest.QuestResponseDto;
import com.couplelife.rpg.service.QuestService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/quests")
public class QuestController {

    private final QuestService questService;

    public QuestController(QuestService questService) {
        this.questService = questService;
    }

    @GetMapping("/couple/{coupleId}")
    public ResponseEntity<ApiResponse<List<QuestResponseDto>>> getQuestsByCoupleId(@PathVariable Long coupleId) {
        return ResponseEntity.ok(ApiResponse.ok(questService.getQuestsByCoupleId(coupleId)));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<QuestResponseDto>> createQuest(@Valid @RequestBody CreateQuestRequestDto dto) {
        QuestResponseDto created = questService.createQuest(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.ok("Quest created successfully", created));
    }

    @PostMapping("/{id}/complete")
    public ResponseEntity<ApiResponse<CompleteQuestResponseDto>> completeQuest(@PathVariable Long id) {
        CompleteQuestResponseDto completed = questService.completeQuest(id);
        return ResponseEntity.ok(ApiResponse.ok("Quest completed successfully!", completed));
    }
}
