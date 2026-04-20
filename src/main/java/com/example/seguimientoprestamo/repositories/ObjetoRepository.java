package com.example.seguimientoprestamo.repositories;

import com.example.seguimientoprestamo.models.Objeto;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;
import org.springframework.stereotype.Repository;

import java.util.List;

@RepositoryRestResource(collectionResourceRel = "objetos" , path = "objetos")
public interface ObjetoRepository extends MongoRepository<Objeto,String> {
    // Buscar objetos por nombre (ignorando mayúsculas/minúsculas)
    List<Objeto> findByNombreContainingIgnoreCase(String nombre);

    // Buscar objetos que están prestados actualmente
    List<Objeto>findByPrestadoActualTrue();

    // Buscar objetos que NO están prestados (disponibles)
    List<Objeto>findByPrestadoActualFalse();
}
