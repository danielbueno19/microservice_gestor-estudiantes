package com.microservice_curso.service.impl;

import com.microservice_curso.entity.Curso;
import com.microservice_curso.persistence.ICursoRepository;
import com.microservice_curso.service.ICursoService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CursoServiceImpl implements ICursoService {

    private final ICursoRepository cursoRepository;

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
        cursoRepository.save(curso);
    }
}
