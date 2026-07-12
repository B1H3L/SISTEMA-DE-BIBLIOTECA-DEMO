package com.biblioteca.services.externos;

import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.YearMonth;

@Service
public class PagoMultaAdapter implements PagoMultaService {

    private final PasarelaPagoExternaSimulada pasarela = new PasarelaPagoExternaSimulada();

    @Override
    public boolean pagar(Long usuarioId, BigDecimal monto, DatosTarjeta tarjeta) {
        validarTarjeta(tarjeta);
        long centavos = monto.multiply(BigDecimal.valueOf(100)).longValueExact();
        String numeroSinEspacios = tarjeta.numero().replaceAll("\\s", "");
        String resultado = pasarela.charge("usuario-" + usuarioId, centavos, numeroSinEspacios);
        return "OK".equals(resultado);
    }

    private void validarTarjeta(DatosTarjeta tarjeta) {
        String numero = tarjeta.numero() == null ? "" : tarjeta.numero().replaceAll("\\s", "");
        if (!numero.matches("[0-9]{16}")) {
            throw new IllegalArgumentException("El numero de tarjeta debe tener 16 digitos.");
        }
        if (tarjeta.cvv() == null || !tarjeta.cvv().matches("[0-9]{3,4}")) {
            throw new IllegalArgumentException("El CVV debe tener 3 o 4 digitos.");
        }
        if (tarjeta.expiracion() == null || !tarjeta.expiracion().matches("(0[1-9]|1[0-2])/[0-9]{2}")) {
            throw new IllegalArgumentException("La fecha de vencimiento debe tener el formato MM/AA.");
        }
        int mes = Integer.parseInt(tarjeta.expiracion().substring(0, 2));
        int anio = 2000 + Integer.parseInt(tarjeta.expiracion().substring(3));
        if (YearMonth.of(anio, mes).isBefore(YearMonth.now())) {
            throw new IllegalArgumentException("La tarjeta esta vencida.");
        }
    }
}
