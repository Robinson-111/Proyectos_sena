package com.empresa.crudmixto.service;

import com.empresa.crudmixto.entity.Proyecto;
import com.empresa.crudmixto.repository.ProyectoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class ProyectoService {

    @Autowired
    private ProyectoRepository proyectoRepository;

    public List<Proyecto> findAll() {
        System.out.println("ProyectoService: Attempting to fetch all proyectos");
        List<Proyecto> proyectos = proyectoRepository.findAll();
        System.out.println("ProyectoService: Found " + proyectos.size() + " proyectos");
        return proyectos;
    }

    public Optional<Proyecto> findById(String id) {
        return proyectoRepository.findById(id);
    }

    public Proyecto save(Proyecto proyecto) {
        if (proyecto.getId() != null && proyecto.getId().isEmpty()) {
            proyecto.setId(null);
        }
        return proyectoRepository.save(proyecto);
    }

    public Proyecto update(String id, Proyecto proyectoDetalles) {
        Optional<Proyecto> optionalProyecto = proyectoRepository.findById(id);
        if (optionalProyecto.isPresent()) {
            Proyecto proyectoExistente = optionalProyecto.get();
            proyectoExistente.setNombre(proyectoDetalles.getNombre());
            proyectoExistente.setDescripcion(proyectoDetalles.getDescripcion());
            proyectoExistente.setEmpleadoId(proyectoDetalles.getEmpleadoId());
            proyectoExistente.setTareas(proyectoDetalles.getTareas());
            return proyectoRepository.save(proyectoExistente);
        }
        return null;
    }

    public void deleteById(String id) {
        proyectoRepository.deleteById(id);
    }

    public List<Proyecto> findByEmpleadoId(String empleadoId) {
        return proyectoRepository.findByEmpleadoId(empleadoId);
    }
}