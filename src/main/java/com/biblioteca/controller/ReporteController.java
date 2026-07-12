package com.biblioteca.controller;

import com.biblioteca.services.ReporteService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/reportes")
public class ReporteController {

    private final ReporteService reporteService;

    public ReporteController(ReporteService reporteService) {
        this.reporteService = reporteService;
    }

    @GetMapping
    public String index(Model model) {
        model.addAttribute("prestamosPorTipo", reporteService.prestamosPorTipoMaterial());
        model.addAttribute("prestamosVencidos", reporteService.prestamosVencidos());
        model.addAttribute("totalMultas", reporteService.totalMultasGeneradas());
        model.addAttribute("totalActivos", reporteService.totalPrestamosActivos());
        return "reportes/index";
    }
}
