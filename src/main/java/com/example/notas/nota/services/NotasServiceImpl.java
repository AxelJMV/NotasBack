package com.example.notas.nota.services;

import com.example.notas.nota.entity.Nota;
import com.example.notas.nota.repository.INotasDAO;
import com.example.notas.nota.repository.INotasService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class NotasServiceImpl implements INotasService {
    
    @Autowired
    INotasDAO notasDao;
    
    @Override
    public List<Nota> obtenerNotas() {
        return notasDao.findAll();
    }

    @Override
    public Nota guardarNota(Nota nota) {
        return notasDao.save(nota);
    }

    @Override
    public Nota actualizarNota(Nota nota) {
        return notasDao.save(nota);
    }

    @Override
    public void borrarNota(Long id) {
        notasDao.deleteById(id);
    }

    @Override
    public List<Nota> obtenerNota(String titulo) {
        return notasDao.findByTituloContainingIgnoreCase(titulo);
    }

    @Override
    public Optional<Nota> obtenerNotaId(Long id) {
        return notasDao.findById(id);
    }

    @Override
    public Nota obtenerNotaTitulo(String titulo) {
        return notasDao.findByTituloIgnoreCase(titulo);
    }

}
