package com.fernando.prueba_seguridad.service;

import com.fernando.prueba_seguridad.dto.PageResponse;
import com.fernando.prueba_seguridad.dto.UsuarioResponse;
import com.fernando.prueba_seguridad.model.Usuario;
import com.fernando.prueba_seguridad.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;

    public PageResponse<UsuarioResponse> listarUsuarios(
            String search,
            String rol,
            Pageable pageable
    ) {

        Page<Usuario> page;

        boolean tieneSearch = search != null && !search.isBlank();
        boolean tieneRol = rol != null && !rol.isBlank();

        if (tieneSearch && tieneRol) {

            page = usuarioRepository
                    .findByRolesNombreAndNombreContainingIgnoreCaseOrRolesNombreAndEmailContainingIgnoreCase(
                            rol, search,
                            rol, search,
                            pageable
                    );

        } else if (tieneRol) {

            page = usuarioRepository.findByRolesNombre(rol, pageable);

        } else if (tieneSearch) {

            page = usuarioRepository
                    .findByNombreContainingIgnoreCaseOrEmailContainingIgnoreCase(
                            search, search, pageable
                    );

        } else {

            page = usuarioRepository.findAll(pageable);
        }

        var mapped = page.map(this::convertirAResponse);

        return PageResponse.<UsuarioResponse>builder()
                .content(mapped.getContent())
                .page(mapped.getNumber())
                .size(mapped.getSize())
                .totalElements(mapped.getTotalElements())
                .totalPages(mapped.getTotalPages())
                .build();
    }

    private UsuarioResponse convertirAResponse(Usuario usuario) {
        return UsuarioResponse.builder()
                .id(usuario.getId())
                .nombre(usuario.getNombre())
                .email(usuario.getEmail())
                .roles(
                        usuario.getRoles()
                                .stream()
                                .map(rol -> rol.getNombre())
                                .collect(java.util.stream.Collectors.toSet())
                )
                .build();
    }
}