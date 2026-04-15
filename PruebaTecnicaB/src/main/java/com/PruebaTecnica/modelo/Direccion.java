package com.PruebaTecnica.modelo;

import lombok.Data;
import java.io.Serializable;

@Data
public class Direccion implements Serializable {

    private String calle;
    private String colonia;
    private String ciudad;

}