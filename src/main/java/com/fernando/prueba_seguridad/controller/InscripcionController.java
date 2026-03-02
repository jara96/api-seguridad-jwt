package com.fernando.prueba_seguridad.controller;

import com.fernando.prueba_seguridad.dto.InscripcionResponse;
import com.fernando.prueba_seguridad.service.InscripcionService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/inscripciones")
@RequiredArgsConstructor
public class InscripcionController {

    private final InscripcionService inscripcionService;

    @PostMapping("/{cursoId}")
    @PreAuthorize("hasRole('USER')")
    public InscripcionResponse inscribirse(@PathVariable Long cursoId) {
        return inscripcionService.inscribirse(cursoId);
    }

    @GetMapping("/mis-inscripciones")
    @PreAuthorize("hasRole('USER')")
    public List<InscripcionResponse> misInscripciones() {
        return inscripcionService.misInscripciones();
    }
}