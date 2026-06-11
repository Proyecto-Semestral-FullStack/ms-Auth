package com.auth.Auth.controller;

import com.auth.Auth.dto.LoginRequestDTO;
import com.auth.Auth.dto.LoginResponseDTO;
import com.auth.Auth.dto.TokenValidationResponseDTO;
import com.auth.Auth.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController{
    private final AuthService authService;

    @PostMapping("/login")
    public ResponseEntity<LoginResponseDTO> login(@RequestBody LoginRequestDTO dto){
        return ResponseEntity.ok(authService.login(dto));
    }

    @PostMapping("/validar")
    public ResponseEntity<TokenValidationResponseDTO> validate(@RequestHeader("Authorization") String authHeader){
        String token = authHeader.replace("Bearer ", "");
        return ResponseEntity.ok(authService.validarToken(token));
    }
}
