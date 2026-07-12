package com.biblioteca.patterns.state;

import com.biblioteca.domain.Ejemplar;
import com.biblioteca.domain.EstadoEjemplarTipo;

public class PerdidoState implements EstadoEjemplar {

    @Override
    public EstadoEjemplarTipo getTipo() {
        return EstadoEjemplarTipo.PERDIDO;
    }

    @Override
    public void prestar(Ejemplar ejemplar) {
        transicionInvalida("prestar");
    }

    @Override
    public void devolver(Ejemplar ejemplar) {
        transicionInvalida("devolver");
    }

    @Override
    public void reservar(Ejemplar ejemplar) {
        transicionInvalida("reservar");
    }

    @Override
    public void marcarPerdido(Ejemplar ejemplar) {
        transicionInvalida("marcar como perdido");
    }
}
