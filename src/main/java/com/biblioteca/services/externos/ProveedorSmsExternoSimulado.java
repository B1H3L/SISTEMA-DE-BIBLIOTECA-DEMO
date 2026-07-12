package com.biblioteca.services.externos;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ProveedorSmsExternoSimulado {

    private static final Logger log = LoggerFactory.getLogger(ProveedorSmsExternoSimulado.class);

    public void sendSms(String numero, String texto) {
        log.info("[Proveedor SMS externo] Numero: {} | Texto: {}", numero, texto);
    }
}
