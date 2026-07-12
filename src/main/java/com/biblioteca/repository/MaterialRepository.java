package com.biblioteca.repository;

import com.biblioteca.domain.MaterialBibliografico;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MaterialRepository extends JpaRepository<MaterialBibliografico, Long> {

    boolean existsByCategoriaId(Long categoriaId);

    boolean existsByAutorId(Long autorId);
}
