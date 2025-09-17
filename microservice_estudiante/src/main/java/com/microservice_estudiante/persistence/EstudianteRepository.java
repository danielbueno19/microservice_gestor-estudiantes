package com.microservice_estudiante.persistence;

import com.microservice_estudiante.entity.Estudiante;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EstudianteRepository extends CrudRepository<Estudiante, Long> {
    List<Estudiante> findAllByCursoId(Long cursoId);

    Long id(Long id);
}
