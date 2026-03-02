package com.fernando.prueba_seguridad.dto;

import lombok.Builder;
import lombok.Data;

import java.util.Set;

@Data
@Builder
public class UsuarioResponse {

    private Long id;
    private String nombre;
    private String email;
    private Set<String> roles;
}