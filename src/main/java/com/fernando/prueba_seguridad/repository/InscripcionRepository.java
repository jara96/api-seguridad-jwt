package com.fernando.prueba_seguridad.repository;

import com.fernando.prueba_seguridad.model.Curso;
import com.fernando.prueba_seguridad.model.Inscripcion;
import com.fernando.prueba_seguridad.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface InscripcionRepository extends JpaRepository<Inscripcion, Long> {

    List<Inscripcion> findByUsuario(Usuario usuario);
    long countByCurso(Curso curso);
    boolean existsByUsuarioAndCurso(Usuario usuario, Curso curso);
}