package com.biblioteca.controller;

import com.biblioteca.patterns.facade.BibliotecaFacade;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/periodicidades")
public class PeriodicidadController {

    private final BibliotecaFacade facade;

    public PeriodicidadController(BibliotecaFacade facade) {
        this.facade = facade;
    }

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("periodicidades", facade.listarPeriodicidades());
        return "periodicidades/list";
    }

    @PostMapping
    public String registrar(@RequestParam String nombre, RedirectAttributes redirectAttributes) {
        facade.registrarPeriodicidad(nombre);
        redirectAttributes.addFlashAttribute("exito", "Periodicidad '" + nombre + "' registrada exitosamente.");
        return "redirect:/periodicidades";
    }

    @PostMapping("/{id}/editar")
    public String editar(@PathVariable Long id, @RequestParam String nombre, RedirectAttributes redirectAttributes) {
        facade.editarPeriodicidad(id, nombre);
        redirectAttributes.addFlashAttribute("exito", "Periodicidad actualizada exitosamente.");
        return "redirect:/periodicidades";
    }

    @PostMapping("/{id}/eliminar")
    public String eliminar(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        facade.eliminarPeriodicidad(id);
        redirectAttributes.addFlashAttribute("exito", "Periodicidad eliminada exitosamente.");
        return "redirect:/periodicidades";
    }
}
