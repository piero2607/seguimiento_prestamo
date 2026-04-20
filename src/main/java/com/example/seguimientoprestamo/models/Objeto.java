package com.example.seguimientoprestamo.models;

import lombok.Getter;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@Document("objetos")
public class Objeto {
    @Id
    private String id;
    private String nombre;
    private String referencia;
    private String descripcion;
    private String sitioGuardado;
    private boolean prestadoActual;
    private List<Estado> estados;
    private List<Prestamo> prestamos;

    public Objeto() {
        this.id = java.util.UUID.randomUUID().toString();
        this.estados = new ArrayList<>();
        this.prestamos = new ArrayList<>();
        this.prestadoActual=false;
    }


    public Objeto(String nombe, String descripcion, String sitioGuardado) {
        this.id = java.util.UUID.randomUUID().toString();
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.sitioGuardado = sitioGuardado;
        this.estados = new ArrayList<>();
        this.prestamos = new ArrayList<>();
        this.prestadoActual = false;
    }

    // Método para obtener el estado actual (el último del array)
    public Estado getEstadoActual(){
        if (estados==null || estados.isEmpty()){
            return null;
        }
        return estados.get(estados.size()-1);
    }

    // Método para obtener el préstamo activo (el que no tiene fecha de fin)
    public Prestamo getPrestamoActivo(){
        if (prestamos==null){
            return null;
        }
        for (Prestamo p:prestamos){
            if (p.isActive()){
                return p;
            }
        }
        return null;
    }

    // Método para añadir un nuevo estado (la fecha la pone el sistema)
    public void anadirEstado(String nuevoEstado){
        Estado estado=new Estado(java.time.Instant.now(),nuevoEstado);
        this.estados.add(estado);
    }

    // Método para añadir un préstamo
    public void anadirPrestamo(Prestamo prestamo){
        this.prestamos.add(prestamo);
        this.prestadoActual=true;
    }

    // Método para devolver el objeto (finalizar préstamo activo)
    public void devolver(String anotaciones,String estadoAlDevolver){
        Prestamo activo=getPrestamoActivo();
        if (activo!=null){
            InicioFinPrestamo fin=new InicioFinPrestamo(java.time.Instant.now(),anotaciones,estadoAlDevolver);
            activo.setFinPrestamo(fin);
            this.prestadoActual=false;
        }
    }

    @Override
    public String toString() {
        return "Nombre: " + nombre + " | Sitio Guardado: " + sitioGuardado +
                " | " + (prestadoActual ? "PRESTADO" : "DISPONIBLE");
    }
}
