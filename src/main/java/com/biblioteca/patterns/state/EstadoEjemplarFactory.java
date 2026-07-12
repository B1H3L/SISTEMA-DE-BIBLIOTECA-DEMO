package com.biblioteca.patterns.state;

import com.biblioteca.domain.EstadoEjemplarTipo;

public final class EstadoEjemplarFactory {

    private EstadoEjemplarFactory() {
    }

    public static EstadoEjemplar crear(EstadoEjemplarTipo tipo) {
        return switch (tipo) {
            case DISPONIBLE -> new DisponibleState();
            case PRESTADO -> new PrestadoState();
            case RESERVADO -> new ReservadoState();
            case PERDIDO -> new PerdidoState();
        };
    }
}
