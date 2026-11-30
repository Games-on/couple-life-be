package com.couplelife.rpg.service;

import com.couplelife.rpg.common.AppException;
import com.couplelife.rpg.dto.economy.GoldBalanceResponseDto;
import com.couplelife.rpg.dto.economy.GoldTransferRequestDto;
import com.couplelife.rpg.model.entity.Couple;
import com.couplelife.rpg.model.entity.User;
import com.couplelife.rpg.repository.CoupleRepository;
import com.couplelife.rpg.repository.UserRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class EconomyService {

    private final CoupleRepository coupleRepository;
    private final UserRepository userRepository;

    public EconomyService(CoupleRepository coupleRepository, UserRepository userRepository) {
        this.coupleRepository = coupleRepository;
        this.userRepository = userRepository;
    }

    @Transactional
    public GoldBalanceResponseDto depositToCoupleFund(Long coupleId, GoldTransferRequestDto dto) {
        if (dto.amount() <= 0) {
            throw new AppException("Transfer amount must be greater than zero", HttpStatus.BAD_REQUEST);
        }

        User user = userRepository.findByIdForUpdate(dto.userId())
                .orElseThrow(() -> new AppException("User not found with id: " + dto.userId(), HttpStatus.NOT_FOUND));

        if (!user.getCouple().getId().equals(coupleId)) {
            throw new AppException("User does not belong to this couple", HttpStatus.FORBIDDEN);
        }

        if (user.getPersonalGold() < dto.amount()) {
            throw new AppException("Insufficient personal gold. Required: " + dto.amount() + ", Available: " + user.getPersonalGold(), HttpStatus.BAD_REQUEST);
        }

        Couple couple = coupleRepository.findByIdForUpdate(coupleId)
                .orElseThrow(() -> new AppException("Couple not found with id: " + coupleId, HttpStatus.NOT_FOUND));

        user.setPersonalGold(user.getPersonalGold() - dto.amount());
        couple.setCoupleGold(couple.getCoupleGold() + dto.amount());

        userRepository.save(user);
        coupleRepository.save(couple);

        return new GoldBalanceResponseDto(couple.getId(), couple.getCoupleGold(), user.getId(), user.getPersonalGold());
    }

    @Transactional(readOnly = true)
    public GoldBalanceResponseDto getBalance(Long coupleId, Long userId) {
        Couple couple = coupleRepository.findById(coupleId)
                .orElseThrow(() -> new AppException("Couple not found: " + coupleId, HttpStatus.NOT_FOUND));

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new AppException("User not found: " + userId, HttpStatus.NOT_FOUND));

        return new GoldBalanceResponseDto(couple.getId(), couple.getCoupleGold(), user.getId(), user.getPersonalGold());
    }
}
