package com.empresa.crudmixto.repository;

import com.empresa.crudmixto.entity.Proyecto;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ProyectoRepository extends MongoRepository<Proyecto, String> {
    
    // Declara el método de búsqueda de proyectos por el ID del empleado
    List<Proyecto> findByEmpleadoId(String empleadoId);
}