package com.PruebaTecnica.Controller;

import com.PruebaTecnica.DTO.ResponseDTO;
import com.PruebaTecnica.modelo.Estudiante;

import io.swagger.v3.oas.annotations.parameters.RequestBody;

import com.PruebaTecnica.Repositorio.EstudianteRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@CrossOrigin(origins = "http://localhost:4200")
@RestController
@RequestMapping("/api")
public class EstudianteController {

    @Autowired
    private EstudianteRepositorio repositorio;

    @GetMapping("/estudiantes")
    public ResponseDTO obtenerEstudiantes() {
        List<Estudiante> lista = repositorio.findAll();
        return new ResponseDTO(200, "Consulta realizada con éxito", lista);
    }

    @PostMapping("/estudiantes")
    public Estudiante crearEstudiante(@RequestBody Estudiante estudiante) {
        return repositorio.save(estudiante);
    }
}