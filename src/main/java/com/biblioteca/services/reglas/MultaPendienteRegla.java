package com.biblioteca.services.reglas;

import com.biblioteca.domain.Usuario;
import org.springframework.stereotype.Component;

@Component
public class MultaPendienteRegla implements ReglaNegocio {

    @Override
    public void validar(Usuario usuario) {
        if (usuario.tieneMultasPendientes()) {
            throw new IllegalStateException(
                    "El socio " + usuario.getNombre() + " tiene multas pendientes y no puede tomar nuevos prestamos");
        }
    }

    @Override
    public String descripcion() {
        return "Sin multas pendientes";
    }
}
