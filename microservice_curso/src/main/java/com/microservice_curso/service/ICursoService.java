package com.microservice_curso.service;

import com.microservice_curso.entity.Curso;
import com.microservice_curso.http.response.EstudianteByCursoResponse;

import java.util.List;

public interface ICursoService {
    List<Curso> findAll();
    Curso findById(Long id);
    void save(Curso curso);

    EstudianteByCursoResponse findEstudianteByIdCurso(Long idCurso);
}
