package com.biblioteca.repository;

import com.biblioteca.domain.Ejemplar;
import com.biblioteca.domain.EstadoEjemplarTipo;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface EjemplarRepository extends JpaRepository<Ejemplar, Long> {

    List<Ejemplar> findByMaterialIdAndEstadoTipo(Long materialId, EstadoEjemplarTipo estadoTipo);

    void deleteByMaterialId(Long materialId);
}
