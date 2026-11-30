package com.couplelife.rpg.controller;

import com.couplelife.rpg.common.ApiResponse;
import com.couplelife.rpg.dto.interaction.CreateStickyNoteRequestDto;
import com.couplelife.rpg.dto.interaction.StickyNoteResponseDto;
import com.couplelife.rpg.service.StickyNoteService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/sticky-notes")
public class StickyNoteController {

    private final StickyNoteService stickyNoteService;

    public StickyNoteController(StickyNoteService stickyNoteService) {
        this.stickyNoteService = stickyNoteService;
    }

    @GetMapping("/couple/{coupleId}")
    public ResponseEntity<ApiResponse<List<StickyNoteResponseDto>>> getNotesByCoupleId(@PathVariable Long coupleId) {
        return ResponseEntity.ok(ApiResponse.ok(stickyNoteService.getNotesByCoupleId(coupleId)));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<StickyNoteResponseDto>> createNote(@Valid @RequestBody CreateStickyNoteRequestDto dto) {
        StickyNoteResponseDto created = stickyNoteService.createNote(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.ok("Sticky note created successfully", created));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> deleteNote(@PathVariable Long id) {
        stickyNoteService.deleteNote(id);
        return ResponseEntity.ok(ApiResponse.ok("Sticky note deleted successfully", null));
    }
}
