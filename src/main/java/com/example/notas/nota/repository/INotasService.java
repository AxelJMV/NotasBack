package com.example.notas.nota.repository;

import com.example.notas.nota.entity.Nota;

import java.util.List;
import java.util.Optional;

public interface INotasService {
    //Listar todas las notas
    List<Nota> obtenerNotas();
    //Crear Nota
    Nota guardarNota(Nota nota);
    //Actualizar Nota
    Nota actualizarNota(Nota nota);
    //Borrar Nota
    void borrarNota(Long id);
    //Obtener Notas buscando por titulo
    List<Nota> obtenerNota(String titulo);
    //obtener Nota por id
    Optional<Nota> obtenerNotaId(Long id);
    //obtener Nota por titulo
    Nota obtenerNotaTitulo(String titulo);

}
