package com.biblioteca.services.externos;

import org.springframework.stereotype.Service;

@Service
public class EmailNotificacionAdapter implements NotificacionExternaService {

    private final ProveedorEmailExternoSimulado proveedor = new ProveedorEmailExternoSimulado();

    @Override
    public void enviar(String destinatario, String asunto, String mensaje) {
        proveedor.dispatchMail(destinatario, asunto, mensaje);
    }
}
