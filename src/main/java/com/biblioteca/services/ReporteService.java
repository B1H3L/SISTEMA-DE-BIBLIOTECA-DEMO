package com.biblioteca.services;

import com.biblioteca.domain.Prestamo;
import com.biblioteca.repository.PrestamoRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class ReporteService {

    private final PrestamoRepository prestamoRepository;

    public ReporteService(PrestamoRepository prestamoRepository) {
        this.prestamoRepository = prestamoRepository;
    }

    public Map<String, Long> prestamosPorTipoMaterial() {
        return prestamoRepository.findAll().stream()
                .collect(Collectors.groupingBy(
                        p -> p.getEjemplar().getMaterial().getTipo(),
                        Collectors.counting()));
    }

    public List<Prestamo> prestamosVencidos() {
        LocalDate hoy = LocalDate.now();
        return prestamoRepository.findByFechaDevolucionIsNull().stream()
                .filter(p -> p.estaVencido(hoy))
                .toList();
    }

    public BigDecimal totalMultasGeneradas() {
        return prestamoRepository.findAll().stream()
                .map(Prestamo::getMontoMulta)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    public long totalPrestamosActivos() {
        return prestamoRepository.findByFechaDevolucionIsNull().size();
    }
}
