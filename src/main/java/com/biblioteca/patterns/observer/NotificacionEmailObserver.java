package com.biblioteca.patterns.observer;

import com.biblioteca.services.externos.EmailNotificacionAdapter;
import org.springframework.stereotype.Component;

@Component
public class NotificacionEmailObserver implements ObservadorEventos {

    private final EmailNotificacionAdapter emailService;

    public NotificacionEmailObserver(EmailNotificacionAdapter emailService) {
        this.emailService = emailService;
    }

    @Override
    public void actualizar(EventoBiblioteca evento) {
        emailService.enviar(
                evento.usuario().getEmail(),
                asuntoPara(evento.tipo()),
                evento.mensaje()
        );
    }

    private String asuntoPara(EventoBiblioteca.TipoEvento tipo) {
        return switch (tipo) {
            case RESERVA_DISPONIBLE -> "Tu reserva ya esta disponible";
            case PRESTAMO_POR_VENCER -> "Tu prestamo esta por vencer";
            case PRESTAMO_VENCIDO -> "Tienes un prestamo vencido";
            case PRESTAMO_REALIZADO -> "Confirmacion de tu prestamo";
            case MULTA_PAGADA -> "Comprobante de pago de multa";
        };
    }
}
