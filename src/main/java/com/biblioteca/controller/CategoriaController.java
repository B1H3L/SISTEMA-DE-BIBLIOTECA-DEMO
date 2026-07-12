package com.biblioteca.controller;

import com.biblioteca.patterns.facade.BibliotecaFacade;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/categorias")
public class CategoriaController {

    private final BibliotecaFacade facade;

    public CategoriaController(BibliotecaFacade facade) {
        this.facade = facade;
    }

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("categorias", facade.listarCategorias());
        return "categorias/list";
    }

    @PostMapping
    public String registrar(@RequestParam String nombre, RedirectAttributes redirectAttributes) {
        facade.registrarCategoria(nombre);
        redirectAttributes.addFlashAttribute("exito", "Categoria '" + nombre + "' registrada exitosamente.");
        return "redirect:/categorias";
    }

    @PostMapping("/{id}/editar")
    public String editar(@PathVariable Long id, @RequestParam String nombre, RedirectAttributes redirectAttributes) {
        facade.editarCategoria(id, nombre);
        redirectAttributes.addFlashAttribute("exito", "Categoria actualizada exitosamente.");
        return "redirect:/categorias";
    }

    @PostMapping("/{id}/eliminar")
    public String eliminar(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        facade.eliminarCategoria(id);
        redirectAttributes.addFlashAttribute("exito", "Categoria eliminada exitosamente.");
        return "redirect:/categorias";
    }
}
