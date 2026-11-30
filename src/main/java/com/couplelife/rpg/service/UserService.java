package com.couplelife.rpg.service;

import com.couplelife.rpg.common.AppException;
import com.couplelife.rpg.dto.user.CreateUserRequestDto;
import com.couplelife.rpg.dto.user.UserResponseDto;
import com.couplelife.rpg.model.entity.Couple;
import com.couplelife.rpg.model.entity.User;
import com.couplelife.rpg.repository.CoupleRepository;
import com.couplelife.rpg.repository.UserRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final CoupleRepository coupleRepository;

    public UserService(UserRepository userRepository, CoupleRepository coupleRepository) {
        this.userRepository = userRepository;
        this.coupleRepository = coupleRepository;
    }

    @Transactional(readOnly = true)
    public UserResponseDto getUserById(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new AppException("User not found with id: " + id, HttpStatus.NOT_FOUND));
        return mapToDto(user);
    }

    @Transactional(readOnly = true)
    public UserResponseDto getUserByUsername(String username) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new AppException("User not found with username: " + username, HttpStatus.NOT_FOUND));
        return mapToDto(user);
    }

    @Transactional(readOnly = true)
    public List<UserResponseDto> getUsersByCoupleId(Long coupleId) {
        return userRepository.findByCoupleId(coupleId).stream()
                .map(this::mapToDto)
                .toList();
    }

    @Transactional
    public UserResponseDto createUser(CreateUserRequestDto dto) {
        if (userRepository.findByUsername(dto.username()).isPresent()) {
            throw new AppException("Username already taken: " + dto.username(), HttpStatus.CONFLICT);
        }
        Couple couple = coupleRepository.findById(dto.coupleId())
                .orElseThrow(() -> new AppException("Couple not found with id: " + dto.coupleId(), HttpStatus.NOT_FOUND));

        List<User> existing = userRepository.findByCoupleId(dto.coupleId());
        if (existing.size() >= 2) {
            throw new AppException("This couple already has maximum 2 players registered", HttpStatus.BAD_REQUEST);
        }

        User user = new User();
        user.setUsername(dto.username());
        user.setCouple(couple);
        user.setPersonalGold(0L);
        user.setLevel(1);
        user.setStrExp(0L);
        user.setIntExp(0L);
        user.setWeaExp(0L);
        user.setChaExp(0L);

        User saved = userRepository.save(user);
        return mapToDto(saved);
    }

    public UserResponseDto mapToDto(User user) {
        return new UserResponseDto(
                user.getId(),
                user.getCouple().getId(),
                user.getUsername(),
                user.getPersonalGold(),
                user.getLevel(),
                user.getStrExp(),
                user.getIntExp(),
                user.getWeaExp(),
                user.getChaExp(),
                user.getEquippedOutfitId()
        );
    }
}
