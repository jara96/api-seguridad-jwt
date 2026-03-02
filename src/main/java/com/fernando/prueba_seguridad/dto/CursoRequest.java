package com.fernando.prueba_seguridad.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class CursoRequest {

    @NotBlank
    private String nombre;

    private String descripcion;

    @NotNull
    private Integer cupo;
}