package com.biblioteca.services.externos;

import org.springframework.stereotype.Service;

@Service
public class SmsNotificacionAdapter implements NotificacionExternaService {

    private final ProveedorSmsExternoSimulado proveedor = new ProveedorSmsExternoSimulado();

    @Override
    public void enviar(String destinatario, String asunto, String mensaje) {
        proveedor.sendSms(destinatario, mensaje);
    }
}
