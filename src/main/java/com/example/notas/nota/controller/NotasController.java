package com.example.notas.nota.controller;

import com.example.notas.nota.dto.NotaDTO;
import com.example.notas.nota.entity.Nota;
import com.example.notas.nota.services.NotasServiceImpl;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.sql.Timestamp;
import java.util.List;
import java.util.Optional;

@CrossOrigin(origins = "http://127.0.0.1:5500")
@RestController
@RequestMapping("/notas")
public class NotasController {
    
    //Instanciamos por medio de contructor 
    private final NotasServiceImpl notasServiceImpl;
    public NotasController(NotasServiceImpl notasServiceImpl) {
        this.notasServiceImpl = notasServiceImpl;
    }
    
    
    //Listar todas las notas
    @GetMapping( "/getNotas")
    public List<Nota> obtenerNotas() {
        return notasServiceImpl.obtenerNotas();
    }
    
    //Obtener nota buscando por titulo 
    @GetMapping("/{titulo}")
    public ResponseEntity<List<Nota>> obtenerNota(@PathVariable String titulo) {
       List<Nota> nota = notasServiceImpl.obtenerNota(titulo);
       if(nota.isEmpty()){
           return ResponseEntity.notFound().build();
       }
        return ResponseEntity.ok(nota);
    }
    
    //Crear Nota 
    @PostMapping("/crear")
    public ResponseEntity<String> crearNota(@RequestBody NotaDTO nota) {
        Nota notaNueva;
        notaNueva = notasServiceImpl.obtenerNotaTitulo(nota.getTitulo());
        if(notaNueva == null){
            notaNueva = new Nota();
            notaNueva.setTitulo(nota.getTitulo());
            notaNueva.setContenido(nota.getContenido());
            notaNueva.setFechaCreacion(new Timestamp(System.currentTimeMillis()));
            notasServiceImpl.guardarNota(notaNueva);
            return ResponseEntity.ok("Nota Creada");
        }
        return ResponseEntity.badRequest().build();
    }

    //Actualizar nota
    @PutMapping("/actualizar")
    public ResponseEntity<String> guardarNota(@RequestBody NotaDTO nota) {
        Optional<Nota> notaActualizar;
        notaActualizar = notasServiceImpl.obtenerNotaId(nota.getId());
        if (notaActualizar.isEmpty()) {
            return ResponseEntity.notFound().build();
        } else {
            Nota notaActual = notaActualizar.get();
            if (notaActual.getTitulo().equals(nota.getTitulo())) {
                notaActual.setContenido(nota.getContenido());
                notaActual.setFechaModificacion(new Timestamp(System.currentTimeMillis()));
                notasServiceImpl.actualizarNota(notaActual);
                return ResponseEntity.ok("Nota Modificada");
            } else {
                //
                 notaActualizar = Optional.ofNullable(notasServiceImpl.obtenerNotaTitulo(nota.getTitulo()));
                 if(notaActualizar.isEmpty()){
                     notaActual.setTitulo(nota.getTitulo());
                     notaActual.setContenido(nota.getContenido());
                     notaActual.setFechaModificacion(new Timestamp(System.currentTimeMillis()));
                     notasServiceImpl.actualizarNota(notaActual);
                     return ResponseEntity.ok("Nota Modificada");
                } else {
                     return ResponseEntity
                             .badRequest()           // status 400
                             .body("Ya existe una nota con el mismo titulo");
                 }
            }
        }
    }
    
        //Eliminar Nota
        @DeleteMapping("/{id}")
        public ResponseEntity<String> eliminarNota(@PathVariable Long id ){
            Optional<Nota> notaNueva;
            notaNueva = notasServiceImpl.obtenerNotaId(id);
            if(notaNueva.isEmpty()){
                return ResponseEntity.notFound().build();
            }
            notasServiceImpl.borrarNota(notaNueva.get().getId());
            return ResponseEntity.ok("Nota eliminada");
        }   
}
