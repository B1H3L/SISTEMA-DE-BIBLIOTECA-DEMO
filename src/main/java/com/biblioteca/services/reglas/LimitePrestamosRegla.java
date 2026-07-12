package com.biblioteca.services.reglas;

import com.biblioteca.domain.Usuario;
import com.biblioteca.repository.PrestamoRepository;
import org.springframework.stereotype.Component;

@Component
public class LimitePrestamosRegla implements ReglaNegocio {

    private static final int MAXIMO_PRESTAMOS_ACTIVOS = 3;

    private final PrestamoRepository prestamoRepository;

    public LimitePrestamosRegla(PrestamoRepository prestamoRepository) {
        this.prestamoRepository = prestamoRepository;
    }

    @Override
    public void validar(Usuario usuario) {
        long activos = prestamoRepository.findByUsuarioIdAndFechaDevolucionIsNull(usuario.getId()).size();
        if (activos >= MAXIMO_PRESTAMOS_ACTIVOS) {
            throw new IllegalStateException(
                    "El socio " + usuario.getNombre() + " ya alcanzo el limite de " + MAXIMO_PRESTAMOS_ACTIVOS + " prestamos activos");
        }
    }

    @Override
    public String descripcion() {
        return "Maximo " + MAXIMO_PRESTAMOS_ACTIVOS + " prestamos activos";
    }
}
