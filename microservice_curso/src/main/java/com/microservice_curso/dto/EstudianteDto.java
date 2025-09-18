package com.microservice_curso.dto;

import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class EstudianteDto {
    private String nombre;
    private String apellido;
    private String email;
    private Long cursoId;
}
