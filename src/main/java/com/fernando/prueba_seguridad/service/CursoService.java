package com.fernando.prueba_seguridad.service;

import com.fernando.prueba_seguridad.dto.CursoRequest;
import com.fernando.prueba_seguridad.dto.CursoResponse;
import com.fernando.prueba_seguridad.model.Curso;
import com.fernando.prueba_seguridad.repository.CursoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CursoService {

    private final CursoRepository cursoRepository;

    public CursoResponse crearCurso(CursoRequest request) {

        Curso curso = Curso.builder()
                .nombre(request.getNombre())
                .descripcion(request.getDescripcion())
                .cupo(request.getCupo())
                .build();

        Curso guardado = cursoRepository.save(curso);

        return mapToResponse(guardado);
    }



    public List<CursoResponse> listarCursos() {

        return cursoRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }



    public CursoResponse actualizarCurso(Long id, CursoRequest request) {

        Curso curso = cursoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Curso no encontrado"));

        curso.setNombre(request.getNombre());
        curso.setDescripcion(request.getDescripcion());
        curso.setCupo(request.getCupo());

        return mapToResponse(cursoRepository.save(curso));
    }




    public void eliminarCurso(Long id) {

        if (!cursoRepository.existsById(id)) {
            throw new RuntimeException("Curso no encontrado");
        }

        cursoRepository.deleteById(id);
    }





    private CursoResponse mapToResponse(Curso curso) {
        return CursoResponse.builder()
                .id(curso.getId())
                .nombre(curso.getNombre())
                .descripcion(curso.getDescripcion())
                .cupo(curso.getCupo())
                .build();
    }
}