package com.biblioteca.patterns.state;

import com.biblioteca.domain.Ejemplar;
import com.biblioteca.domain.EstadoEjemplarTipo;

public class ReservadoState implements EstadoEjemplar {

    @Override
    public EstadoEjemplarTipo getTipo() {
        return EstadoEjemplarTipo.RESERVADO;
    }

    @Override
    public void prestar(Ejemplar ejemplar) {
        ejemplar.cambiarEstado(EstadoEjemplarTipo.PRESTADO);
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
        ejemplar.cambiarEstado(EstadoEjemplarTipo.PERDIDO);
    }
}
