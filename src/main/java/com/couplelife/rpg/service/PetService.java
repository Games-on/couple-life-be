package com.couplelife.rpg.service;

import com.couplelife.rpg.common.AppException;
import com.couplelife.rpg.dto.pet.FeedPetRequestDto;
import com.couplelife.rpg.dto.pet.PetResponseDto;
import com.couplelife.rpg.model.entity.Pet;
import com.couplelife.rpg.repository.PetRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class PetService {

    private final PetRepository petRepository;

    public PetService(PetRepository petRepository) {
        this.petRepository = petRepository;
    }

    @Transactional(readOnly = true)
    public PetResponseDto getPetByCoupleId(Long coupleId) {
        Pet pet = petRepository.findByCoupleId(coupleId)
                .orElseThrow(() -> new AppException("Pet not found for couple id: " + coupleId, HttpStatus.NOT_FOUND));
        return mapToDto(pet);
    }

    @Transactional
    public PetResponseDto feedPet(FeedPetRequestDto dto) {
        Pet pet = petRepository.findByCoupleId(dto.coupleId())
                .orElseThrow(() -> new AppException("Pet not found for couple id: " + dto.coupleId(), HttpStatus.NOT_FOUND));

        int newHunger = Math.min(100, pet.getHunger() + dto.amount());
        pet.setHunger(newHunger);

        Pet saved = petRepository.save(pet);
        return mapToDto(saved);
    }

    @Transactional
    public void advancePetStreakIfPresent(Long coupleId, int currentStreakDays) {
        petRepository.findByCoupleId(coupleId).ifPresent(pet -> {
            pet.setStreakProgress(currentStreakDays);
            if (currentStreakDays >= 7 && "EGG".equalsIgnoreCase(pet.getStage())) {
                pet.setStage("BABY");
                pet.setIsHatched(true);
            } else if (currentStreakDays >= 21 && "BABY".equalsIgnoreCase(pet.getStage())) {
                pet.setStage("ADULT");
            }
            petRepository.save(pet);
        });
    }

    @Transactional
    public PetResponseDto advancePetStreak(Long coupleId, int currentStreakDays) {
        Pet pet = petRepository.findByCoupleId(coupleId)
                .orElseThrow(() -> new AppException("Pet not found for couple id: " + coupleId, HttpStatus.NOT_FOUND));

        pet.setStreakProgress(currentStreakDays);

        // Hatching logic: >= 7 days hatches egg into BABY
        if (currentStreakDays >= 7 && "EGG".equalsIgnoreCase(pet.getStage())) {
            pet.setStage("BABY");
            pet.setIsHatched(true);
        } else if (currentStreakDays >= 21 && "BABY".equalsIgnoreCase(pet.getStage())) {
            pet.setStage("ADULT");
        }

        Pet saved = petRepository.save(pet);
        return mapToDto(saved);
    }

    public PetResponseDto mapToDto(Pet pet) {
        return new PetResponseDto(
                pet.getId(),
                pet.getCoupleId(),
                pet.getName(),
                pet.getStage(),
                pet.getHunger(),
                pet.getStreakProgress(),
                pet.getIsHatched()
        );
    }
}
