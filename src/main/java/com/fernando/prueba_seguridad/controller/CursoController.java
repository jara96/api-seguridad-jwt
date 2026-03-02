package com.fernando.prueba_seguridad.controller;

import com.fernando.prueba_seguridad.dto.CursoRequest;
import com.fernando.prueba_seguridad.dto.CursoResponse;
import com.fernando.prueba_seguridad.service.CursoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/cursos")
@RequiredArgsConstructor
public class CursoController {

    private final CursoService cursoService;

    @GetMapping
    @PreAuthorize("hasAnyRole('USER','ADMIN')")
    public List<CursoResponse> listar() {
        return cursoService.listarCursos();
    }

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public CursoResponse crear(@RequestBody @Valid CursoRequest request) {
        return cursoService.crearCurso(request);
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public CursoResponse actualizar(
            @PathVariable Long id,
            @RequestBody @Valid CursoRequest request) {
        return cursoService.actualizarCurso(id, request);
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public void eliminar(@PathVariable Long id) {
        cursoService.eliminarCurso(id);
    }
}