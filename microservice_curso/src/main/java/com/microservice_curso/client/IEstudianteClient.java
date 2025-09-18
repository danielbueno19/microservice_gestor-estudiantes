package com.microservice_curso.client;

import com.microservice_curso.dto.EstudianteDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@FeignClient(name = "microservicio-estudiante", url = "localhost:8090/api/estudiante")
public interface IEstudianteClient {

    @GetMapping("/curso/{idCurso}")
    List<EstudianteDto> findAllEstudiantesByCurso(@PathVariable Long idCurso);
}
