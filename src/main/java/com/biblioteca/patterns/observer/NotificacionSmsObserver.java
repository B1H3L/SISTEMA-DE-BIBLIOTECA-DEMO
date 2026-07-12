package com.biblioteca.patterns.observer;

import com.biblioteca.services.externos.SmsNotificacionAdapter;
import org.springframework.stereotype.Component;

@Component
public class NotificacionSmsObserver implements ObservadorEventos {

    private final SmsNotificacionAdapter smsService;

    public NotificacionSmsObserver(SmsNotificacionAdapter smsService) {
        this.smsService = smsService;
    }

    @Override
    public void actualizar(EventoBiblioteca evento) {
        if (evento.tipo() == EventoBiblioteca.TipoEvento.PRESTAMO_VENCIDO) {
            smsService.enviar(evento.usuario().getTelefono(), null, evento.mensaje());
        }
    }
}
