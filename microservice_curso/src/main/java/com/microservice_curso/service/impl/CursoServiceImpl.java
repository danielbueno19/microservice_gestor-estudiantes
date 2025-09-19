package com.microservice_curso.service.impl;

import com.microservice_curso.client.IEstudianteClient;
import com.microservice_curso.dto.EstudianteDto;
import com.microservice_curso.entity.Curso;
import com.microservice_curso.http.response.EstudianteByCursoResponse;
import com.microservice_curso.persistence.ICursoRepository;
import com.microservice_curso.service.GeneradorSecuenciaIdService;
import com.microservice_curso.service.ICursoService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CursoServiceImpl implements ICursoService {

    private final ICursoRepository cursoRepository;
    private final IEstudianteClient estudianteClient;
    private final GeneradorSecuenciaIdService generarSecuenciaId;

    @Override
    public List<Curso> findAll() {
        return cursoRepository.findAll();
    }

    @Override
    public Curso findById(Long id) {
        return cursoRepository.findById(id).orElseThrow();
    }

    @Override
    public void save(Curso curso) {
        curso.setId(generarSecuenciaId.generarSecuenciaId("estudiantes_sequence"));
        cursoRepository.save(curso);
    }

    @Override
    public EstudianteByCursoResponse findEstudianteByIdCurso(Long idCurso) {

        Curso curso = cursoRepository.findById(idCurso).orElse(new Curso());
        List<EstudianteDto> lsEstudiantes = estudianteClient.findAllEstudiantesByCurso(idCurso);

        return EstudianteByCursoResponse.builder()
                .nombreCurso(curso.getNombre())
                .profesor(curso.getProfesor())
                .estudianteDtoList(lsEstudiantes)
                .build();
    }
}
