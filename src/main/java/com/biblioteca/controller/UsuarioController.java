package com.biblioteca.controller;

import com.biblioteca.patterns.facade.BibliotecaFacade;
import com.biblioteca.services.externos.DatosTarjeta;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/usuarios")
public class UsuarioController {

    private final BibliotecaFacade facade;

    public UsuarioController(BibliotecaFacade facade) {
        this.facade = facade;
    }

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("usuarios", facade.socios());
        return "usuarios/list";
    }

    @PostMapping
    public String registrar(@RequestParam String nombre,
                             @RequestParam String email,
                             @RequestParam String telefono,
                             RedirectAttributes redirectAttributes) {
        facade.registrarUsuario(nombre, email, telefono);
        redirectAttributes.addFlashAttribute("exito", "Socio '" + nombre + "' registrado exitosamente.");
        return "redirect:/usuarios";
    }

    @PostMapping("/{id}/pagar-multa")
    public String pagarMulta(@PathVariable Long id,
                              @RequestParam String numeroTarjeta,
                              @RequestParam String nombreTarjeta,
                              @RequestParam String expiracion,
                              @RequestParam String cvv,
                              RedirectAttributes redirectAttributes) {
        DatosTarjeta tarjeta = new DatosTarjeta(numeroTarjeta, nombreTarjeta, expiracion, cvv);
        facade.pagarMulta(id, tarjeta);
        redirectAttributes.addFlashAttribute("exito", "Multa pagada exitosamente. Te enviamos el comprobante a tu correo.");
        return "redirect:/usuarios";
    }
}
