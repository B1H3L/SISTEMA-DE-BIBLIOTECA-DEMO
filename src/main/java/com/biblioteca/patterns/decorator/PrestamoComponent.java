package com.biblioteca.patterns.decorator;

import java.math.BigDecimal;

public interface PrestamoComponent {

    BigDecimal calcularMontoTotal();

    String descripcionDetalle();
}
