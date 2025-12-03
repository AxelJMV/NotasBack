package com.example.notas.nota.repository;

import com.example.notas.nota.entity.Nota;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface INotasDAO extends JpaRepository<Nota, Long> {
    List<Nota> findByTituloContainingIgnoreCase(String titulo);
    Nota findByTituloIgnoreCase(String titulo);
    String deleteNotaByTitulo(String titulo);
}
