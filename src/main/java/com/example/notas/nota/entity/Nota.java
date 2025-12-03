package com.example.notas.nota.entity;
import jakarta.persistence.*;

import java.util.Date;

@Entity
@Table(name = "Notas")
public class Nota {
    @Id
    //Generar ID usando la columna de incremento
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long Id;
    String titulo;
    String contenido;
    Date fechaCreacion;
    Date fechaModificacion;

    public Nota() {
    }
    
    public Long getId() {
        return Id;
    }
    
    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getContenido() {
        return contenido;
    }

    public void setContenido(String contenido) {
        this.contenido = contenido;
    }

    public void setFechaCreacion(Date fechaCreacion) {
        this.fechaCreacion = fechaCreacion;
    }

    public Date getFechaCreacion() {
        return fechaCreacion;
    }

    public Date getFechaModificacion() {
        return fechaModificacion;
    }

    public void setFechaModificacion(Date fechaModificacion) {
        this.fechaModificacion = fechaModificacion;
    }
}
