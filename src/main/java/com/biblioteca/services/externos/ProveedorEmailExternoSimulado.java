package com.biblioteca.services.externos;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ProveedorEmailExternoSimulado {

    private static final Logger log = LoggerFactory.getLogger(ProveedorEmailExternoSimulado.class);

    public void dispatchMail(String to, String subjectLine, String body) {
        log.info("[Proveedor Email externo] Para: {} | Asunto: {} | Cuerpo: {}", to, subjectLine, body);
    }
}
