package com.biblioteca.controller;

import com.biblioteca.patterns.facade.BibliotecaFacade;
import com.biblioteca.services.LibroService;
import com.biblioteca.services.UsuarioService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/prestamos")
public class PrestamoController {

    private final BibliotecaFacade facade;
    private final LibroService libroService;
    private final UsuarioService usuarioService;

    public PrestamoController(BibliotecaFacade facade, LibroService libroService, UsuarioService usuarioService) {
        this.facade = facade;
        this.libroService = libroService;
        this.usuarioService = usuarioService;
    }

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("prestamos", facade.prestamosActivos());
        model.addAttribute("materiales", libroService.listarMateriales());
        model.addAttribute("usuarios", usuarioService.listar());
        return "prestamos/list";
    }

    @GetMapping("/ejemplares/{materialId}")
    @ResponseBody
    public Object ejemplaresDisponibles(@PathVariable Long materialId) {
        return libroService.ejemplaresDisponibles(materialId);
    }

    @PostMapping
    public String crear(@RequestParam Long ejemplarId, @RequestParam Long usuarioId, RedirectAttributes redirectAttributes) {
        facade.realizarPrestamo(ejemplarId, usuarioId);
        redirectAttributes.addFlashAttribute("exito", "Prestamo registrado exitosamente. Te enviamos la confirmacion a tu correo.");
        return "redirect:/prestamos";
    }

    @PostMapping("/{id}/devolver")
    public String devolver(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        facade.devolverPrestamo(id);
        redirectAttributes.addFlashAttribute("exito", "Prestamo devuelto exitosamente.");
        return "redirect:/prestamos";
    }
}
