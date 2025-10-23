package com.empresa.crudmixto.service;

import com.empresa.crudmixto.entity.Empleado;
import com.empresa.crudmixto.repository.EmpleadoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional; // <-- Importación necesaria
import java.util.List;
import java.util.Optional;

@Service
public class EmpleadoService {

    @Autowired
    private EmpleadoRepository empleadoRepository;

    public List<Empleado> findAll() {
        System.out.println("EmpleadoService: Attempting to fetch all empleados");
        List<Empleado> empleados = empleadoRepository.findAll();
        System.out.println("EmpleadoService: Found " + empleados.size() + " empleados");
        return empleados;
    }

    public Optional<Empleado> findById(Long id) {
        return empleadoRepository.findById(id);
    }
    
    @Transactional // <-- AÑADIDO: Asegura COMMIT en MySQL
    public Empleado save(Empleado empleado) {
        return empleadoRepository.save(empleado);
    }

    @Transactional // <-- AÑADIDO: Asegura COMMIT en MySQL
    public Empleado update(Long id, Empleado empleadoDetalles) {
        Optional<Empleado> optionalEmpleado = empleadoRepository.findById(id);
        if (optionalEmpleado.isPresent()) {
            Empleado empleadoExistente = optionalEmpleado.get();
            empleadoExistente.setNombre(empleadoDetalles.getNombre());
            empleadoExistente.setCargo(empleadoDetalles.getCargo());
            empleadoExistente.setSalario(empleadoDetalles.getSalario());
            empleadoExistente.setEmail(empleadoDetalles.getEmail());
            return empleadoRepository.save(empleadoExistente);
        }
        return null;
    }

    @Transactional // <-- AÑADIDO: Asegura COMMIT en MySQL
    public void deleteById(Long id) {
        empleadoRepository.deleteById(id);
    }
}