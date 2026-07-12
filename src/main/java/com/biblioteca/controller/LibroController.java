package com.biblioteca.controller;

import com.biblioteca.domain.MaterialBibliografico;
import com.biblioteca.patterns.facade.BibliotecaFacade;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.HashMap;
import java.util.Map;

@Controller
@RequestMapping("/libros")
public class LibroController {

    private final BibliotecaFacade facade;

    public LibroController(BibliotecaFacade facade) {
        this.facade = facade;
    }

    @GetMapping
    public String catalogo(Model model) {
        model.addAttribute("materiales", facade.catalogo());
        model.addAttribute("categorias", facade.listarCategorias());
        model.addAttribute("autores", facade.listarAutores());
        model.addAttribute("periodicidades", facade.listarPeriodicidades());
        return "libros/list";
    }

    @PostMapping
    public String registrar(@RequestParam String tipo,
                             @RequestParam String titulo,
                             @RequestParam Long autorId,
                             @RequestParam Long categoriaId,
                             @RequestParam(defaultValue = "1") int cantidadEjemplares,
                             @RequestParam(required = false) MultipartFile portada,
                             @RequestParam(required = false) MultipartFile pdf,
                             @RequestParam Map<String, String> parametrosCrudos,
                             RedirectAttributes redirectAttributes) {
        Map<String, Object> atributosExtra = extraerAtributosExtra(tipo, parametrosCrudos);
        MaterialBibliografico material = facade.registrarMaterial(tipo, titulo, autorId, categoriaId, atributosExtra, cantidadEjemplares, portada, pdf);
        redirectAttributes.addFlashAttribute("exito", "Material '" + material.getTitulo() + "' registrado exitosamente.");
        return "redirect:/libros";
    }

    @PostMapping("/{id}/editar")
    public String editar(@PathVariable Long id,
                          @RequestParam String tipo,
                          @RequestParam String titulo,
                          @RequestParam Long autorId,
                          @RequestParam Long categoriaId,
                          @RequestParam(required = false) MultipartFile portada,
                          @RequestParam(required = false) MultipartFile pdf,
                          @RequestParam Map<String, String> parametrosCrudos,
                          RedirectAttributes redirectAttributes) {
        Map<String, Object> atributosExtra = extraerAtributosExtra(tipo, parametrosCrudos);
        MaterialBibliografico material = facade.editarMaterial(id, titulo, autorId, categoriaId, atributosExtra, portada, pdf);
        redirectAttributes.addFlashAttribute("exito", "Material '" + material.getTitulo() + "' actualizado exitosamente.");
        return "redirect:/libros";
    }

    @PostMapping("/{id}/eliminar")
    public String eliminar(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        facade.eliminarMaterial(id);
        redirectAttributes.addFlashAttribute("exito", "Material eliminado exitosamente.");
        return "redirect:/libros";
    }

    private Map<String, Object> extraerAtributosExtra(String tipo, Map<String, String> parametros) {
        Map<String, Object> atributos = new HashMap<>();
        switch (tipo.toUpperCase()) {
            case "LIBRO" -> {
                atributos.put("isbn", parametros.getOrDefault("isbn", ""));
                atributos.put("numeroPaginas", parseIntSeguro(parametros.get("numeroPaginas")));
            }
            case "REVISTA" -> {
                atributos.put("numeroEdicion", parseIntSeguro(parametros.get("numeroEdicion")));
                atributos.put("periodicidadId", parseLongSeguro(parametros.get("periodicidadId")));
            }
            case "EBOOK" -> {
                atributos.put("formato", parametros.getOrDefault("formato", "PDF"));
                atributos.put("tamanoMb", parseDoubleSeguro(parametros.get("tamanoMb")));
            }
            default -> throw new IllegalArgumentException("Tipo de material no soportado: " + tipo);
        }
        return atributos;
    }

    private int parseIntSeguro(String valor) {
        try {
            return Integer.parseInt(valor);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("El valor '" + valor + "' no es un numero entero valido.");
        }
    }

    private double parseDoubleSeguro(String valor) {
        try {
            return Double.parseDouble(valor);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("El valor '" + valor + "' no es un numero valido.");
        }
    }

    private Long parseLongSeguro(String valor) {
        try {
            return Long.parseLong(valor);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Debes seleccionar una periodicidad valida.");
        }
    }
}
