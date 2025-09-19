package com.microservice_curso.entity;

import lombok.Getter;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Getter
@Setter
@Document(value = "database_sequences")
public class TablaSecuenciaId {
    @Id
    private String id;
    private Long secuencia;
}
