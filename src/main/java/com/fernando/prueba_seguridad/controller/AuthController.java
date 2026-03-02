package com.fernando.prueba_seguridad.controller;

import com.fernando.prueba_seguridad.dto.AdminCreateUserRequest;
import com.fernando.prueba_seguridad.dto.LoginRequest;
import com.fernando.prueba_seguridad.service.AuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/admin/crear-usuario")
    @PreAuthorize("hasRole('ADMIN')")
    public String crearUsuarioPorAdmin(
            @RequestBody @Valid AdminCreateUserRequest request) {
        return authService.crearUsuarioPorAdmin(request);
    }

    @PostMapping("/login")
    public String login(@RequestBody @Valid LoginRequest request) {
        return authService.login(request);
    }
}