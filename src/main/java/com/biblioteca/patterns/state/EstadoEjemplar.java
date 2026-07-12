package com.biblioteca.patterns.state;

import com.biblioteca.domain.Ejemplar;
import com.biblioteca.domain.EstadoEjemplarTipo;

public interface EstadoEjemplar {

    EstadoEjemplarTipo getTipo();

    void prestar(Ejemplar ejemplar);

    void devolver(Ejemplar ejemplar);

    void reservar(Ejemplar ejemplar);

    void marcarPerdido(Ejemplar ejemplar);

    default void transicionInvalida(String accion) {
        throw new IllegalStateException("No se puede " + accion + " un ejemplar en estado " + getTipo());
    }
}
