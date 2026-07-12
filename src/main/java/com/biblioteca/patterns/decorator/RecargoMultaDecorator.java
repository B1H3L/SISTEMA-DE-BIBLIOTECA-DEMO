package com.biblioteca.patterns.decorator;

import java.math.BigDecimal;

public class RecargoMultaDecorator extends PrestamoDecorator {

    private static final BigDecimal TARIFA_POR_DIA = new BigDecimal("2.00");

    private final long diasAtraso;

    public RecargoMultaDecorator(PrestamoComponent componente, long diasAtraso) {
        super(componente);
        this.diasAtraso = diasAtraso;
    }

    @Override
    public BigDecimal calcularMontoTotal() {
        BigDecimal multa = TARIFA_POR_DIA.multiply(BigDecimal.valueOf(diasAtraso));
        return componente.calcularMontoTotal().add(multa);
    }

    @Override
    public String descripcionDetalle() {
        return componente.descripcionDetalle() + " + multa por " + diasAtraso + " dia(s) de atraso";
    }
}
