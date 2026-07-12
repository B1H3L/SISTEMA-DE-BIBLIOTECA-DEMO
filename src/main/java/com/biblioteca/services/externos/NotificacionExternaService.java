package com.biblioteca.services.externos;

public interface NotificacionExternaService {

    void enviar(String destinatario, String asunto, String mensaje);
}
