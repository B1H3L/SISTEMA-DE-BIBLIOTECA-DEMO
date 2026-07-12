package com.biblioteca.services;

import com.biblioteca.domain.Categoria;
import com.biblioteca.repository.CategoriaRepository;
import com.biblioteca.repository.MaterialRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoriaService {

    private final CategoriaRepository categoriaRepository;
    private final MaterialRepository materialRepository;

    public CategoriaService(CategoriaRepository categoriaRepository, MaterialRepository materialRepository) {
        this.categoriaRepository = categoriaRepository;
        this.materialRepository = materialRepository;
    }

    public List<Categoria> listar() {
        return categoriaRepository.findAll();
    }

    public Categoria registrar(String nombre) {
        return categoriaRepository.save(new Categoria(nombre));
    }

    public Categoria editar(Long id, String nombre) {
        Categoria categoria = obtener(id);
        categoria.setNombre(nombre);
        return categoriaRepository.save(categoria);
    }

    public void eliminar(Long id) {
        Categoria categoria = obtener(id);
        if (materialRepository.existsByCategoriaId(id)) {
            throw new IllegalStateException(
                    "No se puede eliminar la categoria '" + categoria.getNombre() + "' porque tiene materiales asociados.");
        }
        categoriaRepository.delete(categoria);
    }

    private Categoria obtener(Long id) {
        return categoriaRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Categoria no encontrada: " + id));
    }
}
