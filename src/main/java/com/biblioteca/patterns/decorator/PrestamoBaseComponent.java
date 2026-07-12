package com.biblioteca.patterns.decorator;

import java.math.BigDecimal;

public class PrestamoBaseComponent implements PrestamoComponent {

    @Override
    public BigDecimal calcularMontoTotal() {
        return BigDecimal.ZERO;
    }

    @Override
    public String descripcionDetalle() {
        return "Prestamo sin cargos adicionales";
    }
}
