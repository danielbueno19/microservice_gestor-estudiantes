package com.microservice_estudiante.service.impl;

import com.microservice_estudiante.entity.Estudiante;
import com.microservice_estudiante.persistence.EstudianteRepository;
import com.microservice_estudiante.service.IEstudianteService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EstudianteServiceImpl implements IEstudianteService {

    private final EstudianteRepository estudianteRepository;

    @Override
    public List<Estudiante> findAll() {
        return (List<Estudiante>) estudianteRepository.findAll();
    }

    @Override
    public Estudiante findById(Long idEstudiante) {
        return estudianteRepository.findById(idEstudiante).orElseThrow();
    }

    @Override
    public void save(Estudiante estudiante) {
        estudianteRepository.save(estudiante);
    }

    @Override
    public List<Estudiante> findByCursoId(Long idCurso) {
        return estudianteRepository.findAllByCursoId(idCurso);
    }
}
