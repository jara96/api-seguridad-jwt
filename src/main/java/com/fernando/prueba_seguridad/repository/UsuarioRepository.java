package com.fernando.prueba_seguridad.repository;

import com.fernando.prueba_seguridad.model.Usuario;
import org.springframework.data.domain.Page;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.data.domain.Pageable;

import java.util.Optional;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {

    Optional<Usuario> findByEmail(String email);

    boolean existsByEmail(String email);


    @Query("""
       SELECT u FROM Usuario u
       WHERE LOWER(u.nombre) LIKE LOWER(CONCAT('%', :search, '%'))
          OR LOWER(u.email) LIKE LOWER(CONCAT('%', :search, '%'))
       """)
    Page<Usuario> buscar(@Param("search") String search, Pageable pageable);


    Page<Usuario> findByRolesNombre(String nombre, Pageable pageable);

    Page<Usuario> findByNombreContainingIgnoreCaseOrEmailContainingIgnoreCase(
            String nombre,
            String email,
            Pageable pageable
    );

    Page<Usuario> findByRolesNombreAndNombreContainingIgnoreCaseOrRolesNombreAndEmailContainingIgnoreCase(
            String rol1,
            String nombre,
            String rol2,
            String email,
            Pageable pageable
    );
}