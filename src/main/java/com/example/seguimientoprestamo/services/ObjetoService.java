package com.example.seguimientoprestamo.services;

import com.example.seguimientoprestamo.models.Estado;
import com.example.seguimientoprestamo.models.Objeto;
import com.example.seguimientoprestamo.models.Prestamo;
import com.example.seguimientoprestamo.repositories.ObjetoRepository;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;

@Service
public class ObjetoService {
    private final ObjetoRepository objetoRepository;

    public ObjetoService(ObjetoRepository objetoRepository) {
        this.objetoRepository = objetoRepository;
    }

    //listar todos los objetos
    public List<Objeto> listar(){
        List<Objeto> objetos= objetoRepository.findAll();
        if (objetos.isEmpty()){
            System.out.println("Sin datos en la BBDD. (Objetos)");
        }
        return objetos;
    }

    // Guardar un objeto nuevo
    public Objeto saveObjeto(Objeto objeto){
        return objetoRepository.save(objeto);
    }

    // Buscar un objeto por ID
    public Objeto buscarPorId(String id){
        return objetoRepository.findById(id).orElse(null);
    }

    // Eliminar un objeto por ID
    public void eliminarObjeto(String id){
        objetoRepository.deleteById(id);
    }

    // Buscar objetos por nombre
    public List<Objeto> buscarPorNombre(String nombre){
        return objetoRepository.findByNombreContainingIgnoreCase(nombre);
    }

    // Buscar objetos prestados actualmente
    public List<Objeto> listarPrestados(){
        return objetoRepository.findByPrestadoActualTrue();
    }

    // Buscar objetos disponibles
    public List<Objeto> listarDisponibles(){
        return objetoRepository.findByPrestadoActualFalse();
    }

    //añadir estado a un objeto
    public Objeto anadirEstado(String id,String nuevoEstado){
        Objeto objeto=objetoRepository.findById(id).orElse(null);
        if (objeto!=null){
            objeto.anadirEstado(nuevoEstado);
            return objetoRepository.save(objeto);
        }
        return null;
    }

    // Prestar un objeto
    public Objeto prestarObjeto(String id, Prestamo prestamo){
        Objeto objeto=objetoRepository.findById(id).orElse(null);
        if (objeto!=null && !objeto.isPrestadoActual()){
            Estado estadoActual=objeto.getEstadoActual();
            if (estadoActual!=null){
                prestamo.getInicioPrestamo().setEstadoObjeto(estadoActual.getEstado());
            }
            prestamo.getInicioPrestamo().setFecha(Instant.now());
            objeto.anadirPrestamo(prestamo);
            return objetoRepository.save(objeto);
        }
        return null;
    }

    // Devolver un objeto
    public Objeto devolverObjeto(String id,String anotaciones){
        Objeto objeto=objetoRepository.findById(id).orElse(null);
        if (objeto!=null && objeto.isPrestadoActual()){
            String estadoActual=objeto.getEstadoActual().getEstado();
            objeto.devolver(anotaciones,estadoActual);
            return objetoRepository.save(objeto);

        }
        return null;
    }

}
