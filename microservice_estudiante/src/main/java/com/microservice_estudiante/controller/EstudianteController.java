package com.microservice_estudiante.controller;

import com.microservice_estudiante.entity.Estudiante;
import com.microservice_estudiante.service.IEstudianteService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/estudiante")
public class EstudianteController {
    private final IEstudianteService estudianteService;

    @PostMapping("/registrar")
    @ResponseStatus(HttpStatus.CREATED)
    public void saveEstudiante(@RequestBody Estudiante estudiante){
        estudianteService.save(estudiante);
    }

    @GetMapping("/all")
    public ResponseEntity<?> findAllEstudiantes(){
        return ResponseEntity.ok(estudianteService.findAll());
    }

    @GetMapping("/{idEstudiante}")
    public ResponseEntity<?> findEstudianteById(@PathVariable Long idEstudiante){
        return ResponseEntity.ok(estudianteService.findById(idEstudiante));
    }

    @GetMapping("/curso/{idCurso}")
    public ResponseEntity<?> findEstudiantesByIdCurso(@PathVariable Long idCurso){
        return ResponseEntity.ok(estudianteService.findByCursoId(idCurso));
    }
}
