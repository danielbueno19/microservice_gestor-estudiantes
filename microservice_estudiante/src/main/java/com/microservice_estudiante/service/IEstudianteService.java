package com.microservice_estudiante.service;

import com.microservice_estudiante.entity.Estudiante;

import java.util.List;

public interface IEstudianteService {
    List<Estudiante> findAll();
    Estudiante findById(Long idEstudiante);
    void save(Estudiante estudiante);
    List<Estudiante> findByCursoId(Long idCurso);
}
