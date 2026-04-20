package com.example.seguimientoprestamo.models;

import java.time.Instant;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class InicioFinPrestamo {
    private Instant fecha;
    private String anotaciones;
    private String estadoObjeto;

    public InicioFinPrestamo(){}

    public InicioFinPrestamo(Instant fecha, String anotaciones, String estadoObjeto) {
        this.fecha = fecha;
        this.anotaciones = anotaciones;
        this.estadoObjeto = estadoObjeto;
    }

    @Override
    public String toString(){
        return "Fecha: " + fecha + " | Anotacion: " + anotaciones + " | Estado Objeto: " + estadoObjeto
    }
}
