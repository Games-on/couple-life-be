package com.couplelife.rpg.service;

import com.couplelife.rpg.common.AppException;
import com.couplelife.rpg.dto.couple.CoupleResponseDto;
import com.couplelife.rpg.dto.couple.CreateCoupleRequestDto;
import com.couplelife.rpg.model.entity.Couple;
import com.couplelife.rpg.repository.CoupleRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class CoupleService {

    private final CoupleRepository coupleRepository;

    public CoupleService(CoupleRepository coupleRepository) {
        this.coupleRepository = coupleRepository;
    }

    @Transactional(readOnly = true)
    public CoupleResponseDto getCoupleById(Long id) {
        Couple couple = coupleRepository.findById(id)
                .orElseThrow(() -> new AppException("Couple not found with id: " + id, HttpStatus.NOT_FOUND));
        return mapToDto(couple);
    }

    @Transactional(readOnly = true)
    public CoupleResponseDto getCoupleByRoomName(String roomName) {
        Couple couple = coupleRepository.findByRoomName(roomName)
                .orElseThrow(() -> new AppException("Couple room not found: " + roomName, HttpStatus.NOT_FOUND));
        return mapToDto(couple);
    }

    @Transactional
    public CoupleResponseDto createCouple(CreateCoupleRequestDto dto) {
        if (coupleRepository.findByRoomName(dto.roomName()).isPresent()) {
            throw new AppException("Room name already exists: " + dto.roomName(), HttpStatus.CONFLICT);
        }
        Couple couple = new Couple();
        couple.setRoomName(dto.roomName());
        couple.setCoupleGold(0L);
        couple.setHouseLevel(1);
        couple.setStreakDays(0);

        Couple saved = coupleRepository.save(couple);
        return mapToDto(saved);
    }

    public CoupleResponseDto mapToDto(Couple couple) {
        return new CoupleResponseDto(
                couple.getId(),
                couple.getRoomName(),
                couple.getCoupleGold(),
                couple.getHouseLevel(),
                couple.getActiveHouseItemId(),
                couple.getActiveCarId(),
                couple.getStreakDays()
        );
    }
}
