package com.microservice_curso.entity;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Document(value = "curso")
public class Curso {

    @Id
    private Long id;
    private String nombre;
    private String profesor;
}
