package com.empresa.crudmixto.entity;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import java.util.List;

@Document(collection = "proyectos")
public class Proyecto {

    @Id
    private String id;
    private String nombre;
    private String descripcion;
    private String empleadoId;
    private String estado; // Nuevo campo para el estado del proyecto
    private List<Tarea> tareas; // La lista de tareas

    // Constructores, Getters y Setters
    public Proyecto() {
    }

    // Constructor con todos los campos
    public Proyecto(String id, String nombre, String descripcion, String empleadoId, String estado, List<Tarea> tareas) {
        this.id = id;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.empleadoId = empleadoId;
        this.estado = estado;
        this.tareas = tareas;
    }

    // Getters y Setters
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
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

    public String getEmpleadoId() {
        return empleadoId;
    }

    public void setEmpleadoId(String empleadoId) {
        this.empleadoId = empleadoId;
    }
    
    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public List<Tarea> getTareas() {
        return tareas;
    }

    public void setTareas(List<Tarea> tareas) {
        this.tareas = tareas;
    }
}