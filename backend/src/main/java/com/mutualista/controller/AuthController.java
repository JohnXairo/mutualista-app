package com.mutualista.controller;

import com.mutualista.dto.AuthDto;
import com.mutualista.dto.DashboardDto;
import com.mutualista.service.AuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/login")
    public ResponseEntity<AuthDto.LoginResponse> login(@Valid @RequestBody AuthDto.LoginRequest request) {
        return ResponseEntity.ok(authService.login(request));
    }

    @PostMapping("/register")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> register(@Valid @RequestBody AuthDto.RegisterRequest request) {
        authService.registrar(request);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/dashboard")
    @PreAuthorize("hasAnyRole('ADMIN','ASESOR')")
    public ResponseEntity<DashboardDto> dashboard() {
        return ResponseEntity.ok(authService.getDashboard());
    }
}
