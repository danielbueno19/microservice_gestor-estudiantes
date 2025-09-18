package com.microservice_curso.http.response;


import com.microservice_curso.dto.EstudianteDto;
import lombok.*;

import java.util.List;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class EstudianteByCursoResponse {
    private String nombreCurso;
    private String profesor;
    private List<EstudianteDto> estudianteDtoList;
}
