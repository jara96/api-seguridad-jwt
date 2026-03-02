package com.fernando.prueba_seguridad.dto;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDate;

@Data
@Builder
public class InscripcionResponse {

    private Long id;
    private String curso;
    private LocalDate fecha;
}