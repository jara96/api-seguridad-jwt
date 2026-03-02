package com.fernando.prueba_seguridad.repository;

import com.fernando.prueba_seguridad.model.Curso;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CursoRepository extends JpaRepository<Curso, Long> {
}