package com.aherreraz.javanews.controllers;

import com.aherreraz.javanews.models.dto.AuthRequest;
import com.aherreraz.javanews.models.dto.AuthResponse;
import com.aherreraz.javanews.models.dto.ErrorMessage;
import com.aherreraz.javanews.services.AuthService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
@Tag(name = "Auth")
public class AuthController {
    private final AuthService userService;

    @PostMapping("/register")
    @Operation(
            summary = "Register a new user",
            description = "Register new user and retrieve token",
            responses = {
                @ApiResponse(
                        responseCode = "201",
                        description = "User created",
                        content =
                                @Content(
                                        mediaType = "application/json",
                                        schema = @Schema(implementation = AuthResponse.class))),
                @ApiResponse(
                        responseCode = "409",
                        description = "User already exists",
                        content =
                                @Content(
                                        mediaType = "application/json",
                                        schema = @Schema(implementation = ErrorMessage.class)))
            })
    public ResponseEntity<AuthResponse> register(
            @Parameter(description = "New user credentials") @RequestBody AuthRequest createUserDto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(userService.register(createUserDto));
    }

    @PostMapping("login")
    @Operation(
            summary = "Login",
            description = "Retrieve token for existing user",
            responses = {
                @ApiResponse(
                        responseCode = "200",
                        description = "Successfully logged in",
                        content =
                                @Content(
                                        mediaType = "application/json",
                                        schema = @Schema(implementation = AuthResponse.class))),
                @ApiResponse(
                        responseCode = "401",
                        description = "Invalid credentials",
                        content =
                                @Content(
                                        mediaType = "application/json",
                                        schema = @Schema(implementation = ErrorMessage.class)))
            })
    public ResponseEntity<AuthResponse> login(
            @Parameter(description = "User credentials") @RequestBody AuthRequest loginDto) {
        return ResponseEntity.ok(userService.login(loginDto));
    }
}
