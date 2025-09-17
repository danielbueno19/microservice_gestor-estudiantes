package com.microservice_curso.persistence;

import com.microservice_curso.entity.Curso;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ICursoRepository extends MongoRepository<Curso, Long> {

}
