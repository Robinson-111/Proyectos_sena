package com.empresa.crudmixto.controller;

import com.empresa.crudmixto.entity.Proyecto;
import com.empresa.crudmixto.service.ProyectoService;
import com.empresa.crudmixto.service.EmpleadoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Optional;

@Controller
@RequestMapping("/proyectos")
public class ProyectoWebController {

    @Autowired
    private ProyectoService proyectoService;

    @Autowired
    private EmpleadoService empleadoService;

    @GetMapping("/lista")
    public String listarProyectos(Model model) {
        model.addAttribute("proyectos", proyectoService.findAll());
        return "lista_proyectos";
    }

    @GetMapping("/nuevo")
    public String mostrarFormularioNuevo(Model model) {
        model.addAttribute("proyecto", new Proyecto());
        model.addAttribute("empleados", empleadoService.findAll());
        return "proyecto_form";
    }

    @PostMapping("/guardar")
    public String guardarProyecto(@ModelAttribute("proyecto") Proyecto proyecto) {
        if (proyecto.getId() == null || proyecto.getId().isEmpty()) {
            proyectoService.save(proyecto);
        } else {
            proyectoService.update(proyecto.getId(), proyecto);
        }
        return "redirect:/proyectos/lista";
    }

    @GetMapping("/editar/{id}")
    public String mostrarFormularioEditar(@PathVariable String id, Model model) {
        Optional<Proyecto> optionalProyecto = proyectoService.findById(id);
        if (optionalProyecto.isPresent()) {
            model.addAttribute("proyecto", optionalProyecto.get());
            model.addAttribute("empleados", empleadoService.findAll());
            return "proyecto_form";
        } else {
            return "redirect:/proyectos/lista";
        }
    }

    @PostMapping("/eliminar/{id}")
    public String eliminarProyecto(@PathVariable String id) {
        proyectoService.deleteById(id);
        return "redirect:/proyectos/lista";
    }

    @GetMapping("/empleado/{empleadoId}")
    public String listarProyectosPorEmpleado(@PathVariable String empleadoId, Model model) {
        List<Proyecto> proyectosDelEmpleado = proyectoService.findByEmpleadoId(empleadoId);
        model.addAttribute("proyectos", proyectosDelEmpleado);
        return "lista_proyectos_por_empleado";
    }
}