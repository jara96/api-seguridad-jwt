package com.fernando.prueba_seguridad.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class CursoResponse {

    private Long id;
    private String nombre;
    private String descripcion;
    private Integer cupo;
}