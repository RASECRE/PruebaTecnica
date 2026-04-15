package com.PruebaTecnica.modelo;

import jakarta.persistence.*;
import lombok.Data;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

@Entity
@Table(name = "estudiantes")
@Data
public class Estudiante {

    @Id
    @Column(name = "numero_control")
    private Integer numeroControl;

    private String nombre;
    private String email;
    private String telefono;

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(columnDefinition = "jsonb")
    private Direccion direccion;
}