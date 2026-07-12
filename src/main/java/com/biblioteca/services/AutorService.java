package com.biblioteca.services;

import com.biblioteca.domain.Autor;
import com.biblioteca.repository.AutorRepository;
import com.biblioteca.repository.MaterialRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AutorService {

    private final AutorRepository autorRepository;
    private final MaterialRepository materialRepository;

    public AutorService(AutorRepository autorRepository, MaterialRepository materialRepository) {
        this.autorRepository = autorRepository;
        this.materialRepository = materialRepository;
    }

    public List<Autor> listar() {
        return autorRepository.findAll();
    }

    public Autor registrar(String nombre) {
        return autorRepository.save(new Autor(nombre));
    }

    public Autor editar(Long id, String nombre) {
        Autor autor = obtener(id);
        autor.setNombre(nombre);
        return autorRepository.save(autor);
    }

    public void eliminar(Long id) {
        Autor autor = obtener(id);
        if (materialRepository.existsByAutorId(id)) {
            throw new IllegalStateException(
                    "No se puede eliminar el autor '" + autor.getNombre() + "' porque tiene materiales asociados.");
        }
        autorRepository.delete(autor);
    }

    private Autor obtener(Long id) {
        return autorRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Autor no encontrado: " + id));
    }
}
