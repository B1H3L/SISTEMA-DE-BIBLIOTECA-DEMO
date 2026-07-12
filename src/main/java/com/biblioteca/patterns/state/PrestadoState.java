package com.biblioteca.patterns.state;

import com.biblioteca.domain.Ejemplar;
import com.biblioteca.domain.EstadoEjemplarTipo;

public class PrestadoState implements EstadoEjemplar {

    @Override
    public EstadoEjemplarTipo getTipo() {
        return EstadoEjemplarTipo.PRESTADO;
    }

    @Override
    public void prestar(Ejemplar ejemplar) {
        transicionInvalida("prestar");
    }

    @Override
    public void devolver(Ejemplar ejemplar) {
        ejemplar.cambiarEstado(EstadoEjemplarTipo.DISPONIBLE);
    }

    @Override
    public void reservar(Ejemplar ejemplar) {
        transicionInvalida("reservar");
    }

    @Override
    public void marcarPerdido(Ejemplar ejemplar) {
        ejemplar.cambiarEstado(EstadoEjemplarTipo.PERDIDO);
    }
}
