package com.fernando.prueba_seguridad.service;

import com.fernando.prueba_seguridad.model.Rol;
import com.fernando.prueba_seguridad.repository.RolRepository;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class RolInitializer {

    private final RolRepository rolRepository;

    @PostConstruct
    public void init() {

        if (rolRepository.findByNombre("ROLE_ADMIN").isEmpty()) {
            rolRepository.save(Rol.builder()
                    .nombre("ROLE_ADMIN")
                    .build());
        }

        if (rolRepository.findByNombre("ROLE_USER").isEmpty()) {
            rolRepository.save(Rol.builder().nombre("ROLE_USER").build());
        }
    }
}