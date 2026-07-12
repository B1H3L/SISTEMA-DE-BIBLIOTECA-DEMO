package com.biblioteca.repository;

import com.biblioteca.domain.Prestamo;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PrestamoRepository extends JpaRepository<Prestamo, Long> {

    List<Prestamo> findByUsuarioIdAndFechaDevolucionIsNull(Long usuarioId);

    List<Prestamo> findByFechaDevolucionIsNull();

    boolean existsByEjemplarMaterialId(Long materialId);
}
