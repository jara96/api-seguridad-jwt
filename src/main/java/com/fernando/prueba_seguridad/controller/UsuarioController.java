package com.fernando.prueba_seguridad.controller;

import com.fernando.prueba_seguridad.dto.PageResponse;
import com.fernando.prueba_seguridad.dto.UsuarioResponse;
import com.fernando.prueba_seguridad.service.UsuarioService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/admin/usuarios")
@RequiredArgsConstructor
public class UsuarioController {

    private final UsuarioService usuarioService;

    @GetMapping
    @PreAuthorize("hasRole('ADMIN')")
    public PageResponse<UsuarioResponse> listar(
            @RequestParam(required = false) String search,
            @RequestParam(required = false) String rol,
            Pageable pageable
    ) {
        return usuarioService.listarUsuarios(search, rol, pageable);
    }
}