package com.biblioteca.repository;

import com.biblioteca.domain.Revista;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RevistaRepository extends JpaRepository<Revista, Long> {

    boolean existsByPeriodicidadId(Long periodicidadId);
}
