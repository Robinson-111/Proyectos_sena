// En src/main/java/com/empresa/crudmixto/entity/Tarea.java

package com.empresa.crudmixto.entity;

import org.springframework.data.mongodb.core.mapping.Document;

@Document
public class Tarea {

    private String nombre;
    private String descripcion;
    private String estado; // Por ejemplo: "Pendiente", "En progreso", "Completa"

    // Constructores, Getters y Setters
    public Tarea() {
    }

    public Tarea(String nombre, String descripcion, String estado) {
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.estado = estado;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }
}