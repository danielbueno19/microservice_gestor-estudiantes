package com.microservice_curso.controller;

import com.microservice_curso.entity.Curso;
import com.microservice_curso.service.ICursoService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@Controller
@RequiredArgsConstructor
@RequestMapping("/api/curso")
public class CursoController {
    private final ICursoService cursoService;

    @GetMapping("/all")
    public ResponseEntity<?> findAllCursos(){
        return  ResponseEntity.ok(cursoService.findAll());
    }

    @GetMapping("/{idCurso}")
    public ResponseEntity<?> findCursoById(@PathVariable Long idCurso){
        return ResponseEntity.ok(cursoService.findById(idCurso));
    }

    @PostMapping("/registar")
    @ResponseStatus(HttpStatus.CREATED)
    public void saveCurso(@RequestBody Curso curso){
        cursoService.save(curso);
    }

    @GetMapping("/estudiante/{idCurso}")
    public ResponseEntity<?> findEstudiantesByIdCurso(@PathVariable Long idCurso){
        return ResponseEntity.ok(cursoService.findEstudianteByIdCurso(idCurso));
    }
}
