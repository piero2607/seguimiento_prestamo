package com.example.seguimientoprestamo.controllers;

import com.example.seguimientoprestamo.models.Objeto;
import com.example.seguimientoprestamo.models.Prestamo;
import com.example.seguimientoprestamo.repositories.ObjetoRepository;
import com.example.seguimientoprestamo.services.ObjetoService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/objeto")
public class ObjetoController {

    private final ObjetoRepository objetoRepository;
    private final ObjetoService objetoService;

    public ObjetoController(ObjetoRepository objetoRepository,ObjetoService objetoService){
        this.objetoRepository=objetoRepository;
        this.objetoService=objetoService;
    }

    // Listar todos los objetos
    @GetMapping("/all")
    public List<Objeto> listarObjetos(){
        return objetoService.listar();
    }

    // Crear un nuevo objeto
    @PostMapping("/add")
    public Objeto anadirObjeto(@RequestBody Objeto objeto){
        return objetoService.saveObjeto(objeto);
    }

    // Modificar un objeto por nombre
    @PatchMapping("/modify")
    public ResponseEntity<?> modificarObjeto(@RequestParam("nombre") String nombreBusqueda,@RequestBody Objeto cambios ){
        return objetoRepository.findAll().stream().filter(o -> o.getNombre().equalsIgnoreCase(nombreBusqueda)).findFirst().map(objetoExistente -> {
            if (cambios.getNombre()!=null){
                objetoExistente.setNombre(cambios.getNombre());
            }
            if (cambios.getReferencia()!=null){
                objetoExistente.setReferencia(cambios.getReferencia());
            }
            if (cambios.getDescripcion()!=null){
                objetoExistente.setDescripcion(cambios.getDescripcion());
            }
            if(cambios.getSitioGuardado()!=null){
                objetoExistente.setSitioGuardado(cambios.getSitioGuardado());
            }
            objetoRepository.save(objetoExistente);
            return ResponseEntity.ok("Objeto actualizado correctamente");
        } ).orElse(ResponseEntity.status(404).body("No se encontro el objeto: " + nombreBusqueda));
    }

    // Eliminar un objeto por nombre
    @DeleteMapping("/delete")
    public ResponseEntity<String> eliminarPorNombre(@RequestParam("nombre") String nombre){
        List<Objeto> objetos=objetoRepository.findAll().stream().filter(o -> o.getNombre().equalsIgnoreCase(nombre)).toList();
        if (objetos.isEmpty()){
            return ResponseEntity.status(404).body("No se encontarron objetos con el nombre: " +nombre);
        }
        objetoRepository.deleteAll(objetos);
        return ResponseEntity.ok("Se elimino el objeto: " +nombre);
    }

    // Buscar objeto por nombre
    @GetMapping("/buscar")
    public ResponseEntity<?> buscarPorNombre(@RequestParam("nombre") String nombre){
        List<Objeto> objetos=objetoService.buscarPorNombre(nombre);
        if (objetos.isEmpty()){
            return ResponseEntity.status(404).body("No se encontraron objetos con el nombre: " +nombre);
        }
       return ResponseEntity.ok(objetos);
    }

    // Listar objetos prestados
    @GetMapping("/prestados")
    public List<Objeto> listarPrestados(){
        return objetoService.listarPrestados();
    }

    // Listar objetos disponibles
    @GetMapping("/disponibles")
    public List<Objeto> listarDisponibles(){
        return objetoService.listarDisponibles();
    }

    // Añadir estado a un objeto
    @PatchMapping("/estado")
    public ResponseEntity<?> anadirEstado(@RequestParam("nombre") String nombre,@RequestParam("estado") String nuevoEstado){
        List<Objeto> objetos=objetoRepository.findAll().stream().filter(o -> o.getNombre().equalsIgnoreCase(nombre)).toList();
        if (objetos.isEmpty()){
            return ResponseEntity.status(404).body("No se encontro el objeto: " + nombre);
        }
        Objeto objeto=objetos.get(0);
        Objeto actualizado=objetoService.anadirEstado(objeto.getId(),nuevoEstado);
        return ResponseEntity.ok(actualizado);
    }

    // Prestar un objeto
    @PostMapping("/prestar")
    public ResponseEntity<?> prestarObjeto(@RequestParam("nombre") String nombre,@RequestBody Prestamo prestamo){
        List<Objeto> objetos=objetoRepository.findAll().stream().filter(o -> o.getNombre().equalsIgnoreCase(nombre)).toList();
        if (objetos.isEmpty()){
            return ResponseEntity.status(404).body("No se encontro el objeto: " +nombre);
        }
        Objeto objeto=objetos.get(0);
        if (objeto.isPrestadoActual()){
            return ResponseEntity.status(404).body("El objeto ya esta prestado");
        }
        Objeto actualizado=objetoService.prestarObjeto(objeto.getId(), prestamo);
        return ResponseEntity.ok(actualizado);
    }

    // Devolver un objeto
    @PutMapping("/devolver")
    public ResponseEntity<?> devolverObjeto(@RequestParam("nombre") String nombre,@RequestParam("anotaciones") String anotaciones){
        List<Objeto> objetos=objetoRepository.findAll().stream().filter(o -> o.getNombre().equalsIgnoreCase(nombre)).toList();
        if (objetos.isEmpty()){
            return ResponseEntity.status(404).body("No se encontro el objeto: " + nombre);
        }
        Objeto objeto=objetos.get(0);
        if (!objeto.isPrestadoActual()){
            return ResponseEntity.status(404).body("El objeto no está prestado");
        }
        Objeto actualizado=objetoService.devolverObjeto(objeto.getId(), anotaciones);
        return ResponseEntity.ok(actualizado);
    }

}
