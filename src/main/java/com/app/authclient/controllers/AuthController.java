package com.app.authclient.controllers;

import com.app.authclient.dtos.request.LoginUserDto;
import com.app.authclient.dtos.request.RegisterUserDto;
import com.app.authclient.dtos.response.AuthMeResponse;
import com.app.authclient.dtos.response.TokenResponse;
import com.app.authclient.services.AuthService;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.security.SecurityRequirements;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/register")
    @SecurityRequirements
    public ResponseEntity<TokenResponse> register(@RequestBody @Valid RegisterUserDto registerUserDto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(authService.register(registerUserDto));
    }

    @PostMapping("/login")
    @SecurityRequirements
    public ResponseEntity<TokenResponse> login(@RequestBody @Valid LoginUserDto loginUserDto) {
        return ResponseEntity.ok(authService.login(loginUserDto));
    }

    @GetMapping("/me")
    @SecurityRequirement(name = "bearerAuth")
    public ResponseEntity<AuthMeResponse> authMe(Authentication authentication) {
        return ResponseEntity.ok(authService.authMe(authentication.getName()));
    }
}
