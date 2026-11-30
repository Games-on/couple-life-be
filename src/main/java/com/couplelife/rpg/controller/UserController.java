package com.couplelife.rpg.controller;

import com.couplelife.rpg.common.ApiResponse;
import com.couplelife.rpg.dto.user.CreateUserRequestDto;
import com.couplelife.rpg.dto.user.UserResponseDto;
import com.couplelife.rpg.service.UserService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<UserResponseDto>> getUserById(@PathVariable Long id) {
        return ResponseEntity.ok(ApiResponse.ok(userService.getUserById(id)));
    }

    @GetMapping("/couple/{coupleId}")
    public ResponseEntity<ApiResponse<List<UserResponseDto>>> getUsersByCoupleId(@PathVariable Long coupleId) {
        return ResponseEntity.ok(ApiResponse.ok(userService.getUsersByCoupleId(coupleId)));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<UserResponseDto>> createUser(@Valid @RequestBody CreateUserRequestDto dto) {
        UserResponseDto created = userService.createUser(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.ok("User created successfully", created));
    }
}
