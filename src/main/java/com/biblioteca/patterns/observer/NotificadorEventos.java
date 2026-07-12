package com.biblioteca.patterns.observer;

import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class NotificadorEventos {

    private final List<ObservadorEventos> observadores;

    public NotificadorEventos(List<ObservadorEventos> observadores) {
        this.observadores = observadores;
    }

    public void notificar(EventoBiblioteca evento) {
        for (ObservadorEventos observador : observadores) {
            observador.actualizar(evento);
        }
    }
}
