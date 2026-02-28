package com.phonepe.phonepaywalletbackend.controller;

import com.phonepe.phonepaywalletbackend.dto.ApiResponse;
import com.phonepe.phonepaywalletbackend.dto.LoginRequest;
import com.phonepe.phonepaywalletbackend.dto.UserRegistrationRequest;
import com.phonepe.phonepaywalletbackend.entity.User;
import com.phonepe.phonepaywalletbackend.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
@Tag(
        name = "User Management",
        description = "APIs for user registration, login, and profile management"
)
public class UserController {

    private final UserService userService;

    @PostMapping("/register")
    public ResponseEntity<ApiResponse> registerUser(
            @Valid @RequestBody UserRegistrationRequest request
    ) {
        try {
            User user = userService.registerUser(request);
            return ResponseEntity.status(HttpStatus.CREATED)
                    .body(new ApiResponse(true, "User registered successfully", user));
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(new ApiResponse(false, e.getMessage()));
        }
    }

    @PostMapping("/login")
    public ResponseEntity<ApiResponse> login(
            @Valid @RequestBody LoginRequest request
    ) {
        try {
            User user = userService.login(request);
            return ResponseEntity.ok(
                    new ApiResponse(true, "Login successful", user)
            );
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(new ApiResponse(false, e.getMessage()));
        }
    }

    @GetMapping("/profile/{upiId}")
    public ResponseEntity<ApiResponse> getUserProfile(
            @PathVariable String upiId
    ) {
        try {
            User user = userService.getUserProfile(upiId);
            return ResponseEntity.ok(
                    new ApiResponse(true, "User profile retrieved", user)
            );
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ApiResponse(false, e.getMessage()));
        }
    }
}