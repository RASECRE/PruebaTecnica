package com.PruebaTecnica.DTO;

import com.PruebaTecnica.modelo.Estudiante;
import lombok.Data;
import java.util.List;

@Data
public class ResponseDTO {

    private int status_code;
    private String status_message;
    private List<Estudiante> estudiantes;

    public ResponseDTO(int status_code, String status_message, List<Estudiante> estudiantes) {
        this.status_code = status_code;
        this.status_message = status_message;
        this.estudiantes = estudiantes;
    }

    public ResponseDTO() {
    }
}