package com.couplelife.rpg.controller;

import com.couplelife.rpg.common.ApiResponse;
import com.couplelife.rpg.dto.pet.FeedPetRequestDto;
import com.couplelife.rpg.dto.pet.PetResponseDto;
import com.couplelife.rpg.service.PetService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/pets")
public class PetController {

    private final PetService petService;

    public PetController(PetService petService) {
        this.petService = petService;
    }

    @GetMapping("/couple/{coupleId}")
    public ResponseEntity<ApiResponse<PetResponseDto>> getPet(@PathVariable Long coupleId) {
        return ResponseEntity.ok(ApiResponse.ok(petService.getPetByCoupleId(coupleId)));
    }

    @PostMapping("/feed")
    public ResponseEntity<ApiResponse<PetResponseDto>> feedPet(@Valid @RequestBody FeedPetRequestDto dto) {
        PetResponseDto updated = petService.feedPet(dto);
        return ResponseEntity.ok(ApiResponse.ok("Pet fed successfully!", updated));
    }
}
