package com.biblioteca.services;

import com.biblioteca.domain.Periodicidad;
import com.biblioteca.repository.PeriodicidadRepository;
import com.biblioteca.repository.RevistaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PeriodicidadService {

    private final PeriodicidadRepository periodicidadRepository;
    private final RevistaRepository revistaRepository;

    public PeriodicidadService(PeriodicidadRepository periodicidadRepository, RevistaRepository revistaRepository) {
        this.periodicidadRepository = periodicidadRepository;
        this.revistaRepository = revistaRepository;
    }

    public List<Periodicidad> listar() {
        return periodicidadRepository.findAll();
    }

    public Periodicidad registrar(String nombre) {
        return periodicidadRepository.save(new Periodicidad(nombre));
    }

    public Periodicidad editar(Long id, String nombre) {
        Periodicidad periodicidad = obtener(id);
        periodicidad.setNombre(nombre);
        return periodicidadRepository.save(periodicidad);
    }

    public void eliminar(Long id) {
        Periodicidad periodicidad = obtener(id);
        if (revistaRepository.existsByPeriodicidadId(id)) {
            throw new IllegalStateException(
                    "No se puede eliminar la periodicidad '" + periodicidad.getNombre() + "' porque tiene revistas asociadas.");
        }
        periodicidadRepository.delete(periodicidad);
    }

    private Periodicidad obtener(Long id) {
        return periodicidadRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Periodicidad no encontrada: " + id));
    }
}
