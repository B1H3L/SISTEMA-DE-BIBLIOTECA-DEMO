package com.biblioteca.services.externos;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class PasarelaPagoExternaSimulada {

    private static final Logger log = LoggerFactory.getLogger(PasarelaPagoExternaSimulada.class);
    private static final String SUFIJO_TARJETA_RECHAZADA = "0002";

    public String charge(String customerRef, long amountCents, String numeroTarjeta) {
        String ultimosDigitos = numeroTarjeta.substring(numeroTarjeta.length() - 4);

        if (SUFIJO_TARJETA_RECHAZADA.equals(ultimosDigitos)) {
            log.warn("[Pasarela de pago externa] Cobro RECHAZADO a {} por {} centavos (tarjeta ****{})",
                    customerRef, amountCents, ultimosDigitos);
            return "DECLINED";
        }

        log.info("[Pasarela de pago externa] Cobro simulado a {} por {} centavos (tarjeta ****{})",
                customerRef, amountCents, ultimosDigitos);
        return "OK";
    }
}
