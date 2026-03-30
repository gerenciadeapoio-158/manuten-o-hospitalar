package com.hospital.manutencao.controller;

import com.hospital.manutencao.dto.AuthRequest;
import com.hospital.manutencao.dto.AuthResponse;
import com.hospital.manutencao.service.AuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/login")
    public AuthResponse login(@Valid @RequestBody AuthRequest request) {
        return authService.login(request);
    }
}
