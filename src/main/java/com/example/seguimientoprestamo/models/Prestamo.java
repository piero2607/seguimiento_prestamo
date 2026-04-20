package com.example.seguimientoprestamo.models;

import lombok.Getter;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Getter
@Setter
@Document("prestamos")
public class Prestamo {
    @Id private String id;
    private boolean esDeAva;
    private String entidadAjena;
    private InicioFinPrestamo inicioPrestamo;
    private InicioFinPrestamo finPrestamo;

    public Prestamo(){
        this.id=java.util.UUID.randomUUID().toString();
    }

    public Prestamo(String entidadAjena, boolean esDeAva, InicioFinPrestamo inicioPrestamo) {
        this.id=java.util.UUID.randomUUID().toString();
        this.entidadAjena = entidadAjena;
        this.esDeAva = esDeAva;
        this.inicioPrestamo = inicioPrestamo;
        this.finPrestamo=null;
    }

    public boolean isActive(){
        return finPrestamo==null;
    }
}
