package com.fernando.prueba_seguridad.service;

import com.fernando.prueba_seguridad.dto.InscripcionResponse;
import com.fernando.prueba_seguridad.exception.BadRequestException;
import com.fernando.prueba_seguridad.exception.ResourceNotFoundException;
import com.fernando.prueba_seguridad.model.Curso;
import com.fernando.prueba_seguridad.model.Inscripcion;
import com.fernando.prueba_seguridad.model.Usuario;
import com.fernando.prueba_seguridad.repository.CursoRepository;
import com.fernando.prueba_seguridad.repository.InscripcionRepository;
import com.fernando.prueba_seguridad.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class InscripcionService {

    private final InscripcionRepository inscripcionRepository;
    private final UsuarioRepository usuarioRepository;
    private final CursoRepository cursoRepository;
    @Transactional
    public InscripcionResponse inscribirse(Long cursoId) {

        String email = SecurityContextHolder
                .getContext()
                .getAuthentication()
                .getName();

        Usuario usuario = usuarioRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("Usuario no encontrado"));

        Curso curso = cursoRepository.findById(cursoId)
                .orElseThrow(() -> new ResourceNotFoundException("Curso no encontrado"));

        // ❌ Validar si ya está inscripto
        if (inscripcionRepository.existsByUsuarioAndCurso(usuario, curso)) {
            throw new BadRequestException("Ya estás inscripto en este curso");
        }

        // ❌ Validar cupo disponible
        long cantidadInscritos = inscripcionRepository.countByCurso(curso);

        if (cantidadInscritos >= curso.getCupo()) {
            throw new BadRequestException("No hay cupo disponible");
        }

        Inscripcion inscripcion = Inscripcion.builder()
                .usuario(usuario)
                .curso(curso)
                .fecha(LocalDate.now())
                .build();

        Inscripcion guardada = inscripcionRepository.save(inscripcion);

        return InscripcionResponse.builder()
                .id(guardada.getId())
                .curso(curso.getNombre())
                .fecha(guardada.getFecha())
                .build();
    }

    public List<InscripcionResponse> misInscripciones() {

        String email = SecurityContextHolder
                .getContext()
                .getAuthentication()
                .getName();

        Usuario usuario = usuarioRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("Usuario no encontrado"));

        return inscripcionRepository.findByUsuario(usuario)
                .stream()
                .map(ins -> InscripcionResponse.builder()
                        .id(ins.getId())
                        .curso(ins.getCurso().getNombre())
                        .fecha(ins.getFecha())
                        .build())
                .toList();
    }
}