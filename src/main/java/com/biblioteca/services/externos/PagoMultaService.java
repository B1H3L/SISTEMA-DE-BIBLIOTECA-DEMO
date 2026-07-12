package com.biblioteca.services.externos;

import java.math.BigDecimal;

public interface PagoMultaService {

    boolean pagar(Long usuarioId, BigDecimal monto, DatosTarjeta tarjeta);
}
