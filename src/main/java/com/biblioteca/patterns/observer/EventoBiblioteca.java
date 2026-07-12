package com.biblioteca.patterns.observer;

import com.biblioteca.domain.Usuario;

public record EventoBiblioteca(TipoEvento tipo, Usuario usuario, String mensaje) {

    public enum TipoEvento {
        RESERVA_DISPONIBLE,
        PRESTAMO_POR_VENCER,
        PRESTAMO_VENCIDO,
        PRESTAMO_REALIZADO,
        MULTA_PAGADA
    }
}
