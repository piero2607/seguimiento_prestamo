package com.example.seguimientoprestamo.models;

import org.apache.logging.log4j.CloseableThreadContext;

import java.time.Instant;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Estado {
    private String estado;
    private Instant fechaEstado;

    public Estado(){}

    public Estado(Instant fechaEstado, String estado) {
        this.fechaEstado = fechaEstado;
        this.estado = estado;
    }

    @Override
    public String toString(){
        return "Estado - " + estado + " (el " + fechaEstado + ")";
    }

}
