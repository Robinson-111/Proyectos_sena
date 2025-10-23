package com.empresa.crudmixto.controller;

import com.empresa.crudmixto.entity.Empleado;
import com.empresa.crudmixto.service.EmpleadoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Optional;

@Controller
public class WebController {

    @Autowired
    private EmpleadoService empleadoService;

    @Autowired
    private com.empresa.crudmixto.service.ExportService exportService;

    @Autowired
    private com.empresa.crudmixto.service.ProyectoService proyectoService;

    @GetMapping("/empleados/lista")
    public String listarEmpleados(Model model) {
        model.addAttribute("empleados", empleadoService.findAll());
        return "lista_empleados";
    }

    @GetMapping("/empleados/nuevo")
    public String mostrarFormularioNuevo(Model model) {
        model.addAttribute("empleado", new Empleado());
        return "empleado_form";
    }

    @PostMapping("/empleados/guardar")
    public String guardarEmpleado(@ModelAttribute("empleado") Empleado empleado) {
        empleadoService.save(empleado);
        return "redirect:/empleados/lista";
    }

    @GetMapping("/empleados/editar/{id}")
    public String mostrarFormularioEditar(@PathVariable Long id, Model model) {
        Optional<Empleado> optionalEmpleado = empleadoService.findById(id);
        if (optionalEmpleado.isPresent()) {
            model.addAttribute("empleado", optionalEmpleado.get());
            return "empleado_form";
        } else {
            return "redirect:/empleados/lista";
        }
    }

    @PostMapping("/empleados/guardar/{id}")
    public String guardarEdicion(@PathVariable Long id, @ModelAttribute("empleado") Empleado empleado) {
        empleadoService.update(id, empleado);
        return "redirect:/empleados/lista";
    }

    @PostMapping("/empleados/eliminar/{id}")
    public String eliminarEmpleado(@PathVariable Long id) {
        empleadoService.deleteById(id);
        return "redirect:/empleados/lista";
    }

    @GetMapping("/empleados/export/excel")
    public org.springframework.http.ResponseEntity<byte[]> exportEmpleadosExcel() {
        try {
            List<Empleado> empleados = empleadoService.findAll();
            byte[] excelData = exportService.exportEmpleadosToExcel(empleados);

            org.springframework.http.HttpHeaders headers = new org.springframework.http.HttpHeaders();
            headers.setContentType(org.springframework.http.MediaType.APPLICATION_OCTET_STREAM);
            headers.setContentDispositionFormData("attachment", "empleados.xlsx");

            return new org.springframework.http.ResponseEntity<>(excelData, headers, org.springframework.http.HttpStatus.OK);
        } catch (Exception e) {
            return new org.springframework.http.ResponseEntity<>(org.springframework.http.HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @GetMapping("/empleados/export/pdf")
    public org.springframework.http.ResponseEntity<byte[]> exportEmpleadosPDF() {
        try {
            List<Empleado> empleados = empleadoService.findAll();
            byte[] pdfData = exportService.exportEmpleadosToPDF(empleados);

            org.springframework.http.HttpHeaders headers = new org.springframework.http.HttpHeaders();
            headers.setContentType(org.springframework.http.MediaType.APPLICATION_PDF);
            headers.setContentDispositionFormData("attachment", "empleados.pdf");

            return new org.springframework.http.ResponseEntity<>(pdfData, headers, org.springframework.http.HttpStatus.OK);
        } catch (Exception e) {
            return new org.springframework.http.ResponseEntity<>(org.springframework.http.HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @GetMapping("/proyectos/export/excel")
    public org.springframework.http.ResponseEntity<byte[]> exportProyectosExcel() {
        try {
            List<com.empresa.crudmixto.entity.Proyecto> proyectos = proyectoService.findAll();
            byte[] excelData = exportService.exportProyectosToExcel(proyectos);

            org.springframework.http.HttpHeaders headers = new org.springframework.http.HttpHeaders();
            headers.setContentType(org.springframework.http.MediaType.APPLICATION_OCTET_STREAM);
            headers.setContentDispositionFormData("attachment", "proyectos.xlsx");

            return new org.springframework.http.ResponseEntity<>(excelData, headers, org.springframework.http.HttpStatus.OK);
        } catch (Exception e) {
            return new org.springframework.http.ResponseEntity<>(org.springframework.http.HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @GetMapping("/proyectos/export/pdf")
    public org.springframework.http.ResponseEntity<byte[]> exportProyectosPDF() {
        try {
            List<com.empresa.crudmixto.entity.Proyecto> proyectos = proyectoService.findAll();
            byte[] pdfData = exportService.exportProyectosToPDF(proyectos);

            org.springframework.http.HttpHeaders headers = new org.springframework.http.HttpHeaders();
            headers.setContentType(org.springframework.http.MediaType.APPLICATION_PDF);
            headers.setContentDispositionFormData("attachment", "proyectos.pdf");

            return new org.springframework.http.ResponseEntity<>(pdfData, headers, org.springframework.http.HttpStatus.OK);
        } catch (Exception e) {
            return new org.springframework.http.ResponseEntity<>(org.springframework.http.HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @GetMapping("/login")
    public String login() {
        return "login";
    }

    @GetMapping("/")
    public String home() {
        return "redirect:/login";
    }
}