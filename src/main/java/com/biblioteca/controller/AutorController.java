package com.biblioteca.controller;

import com.biblioteca.patterns.facade.BibliotecaFacade;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/autores")
public class AutorController {

    private final BibliotecaFacade facade;

    public AutorController(BibliotecaFacade facade) {
        this.facade = facade;
    }

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("autores", facade.listarAutores());
        return "autores/list";
    }

    @PostMapping
    public String registrar(@RequestParam String nombre, RedirectAttributes redirectAttributes) {
        facade.registrarAutor(nombre);
        redirectAttributes.addFlashAttribute("exito", "Autor '" + nombre + "' registrado exitosamente.");
        return "redirect:/autores";
    }

    @PostMapping("/{id}/editar")
    public String editar(@PathVariable Long id, @RequestParam String nombre, RedirectAttributes redirectAttributes) {
        facade.editarAutor(id, nombre);
        redirectAttributes.addFlashAttribute("exito", "Autor actualizado exitosamente.");
        return "redirect:/autores";
    }

    @PostMapping("/{id}/eliminar")
    public String eliminar(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        facade.eliminarAutor(id);
        redirectAttributes.addFlashAttribute("exito", "Autor eliminado exitosamente.");
        return "redirect:/autores";
    }
}
