package com.biblioteca.patterns.builder;

import com.biblioteca.domain.Ejemplar;
import com.biblioteca.domain.Prestamo;
import com.biblioteca.domain.Usuario;

import java.time.LocalDate;

public class PrestamoBuilder {

    private Ejemplar ejemplar;
    private Usuario usuario;
    private LocalDate fechaPrestamo = LocalDate.now();

    public static PrestamoBuilder nuevo() {
        return new PrestamoBuilder();
    }

    public PrestamoBuilder paraEjemplar(Ejemplar ejemplar) {
        this.ejemplar = ejemplar;
        return this;
    }

    public PrestamoBuilder paraUsuario(Usuario usuario) {
        this.usuario = usuario;
        return this;
    }

    public PrestamoBuilder conFecha(LocalDate fecha) {
        this.fechaPrestamo = fecha;
        return this;
    }

    public Prestamo build() {
        if (ejemplar == null || usuario == null) {
            throw new IllegalStateException("Ejemplar y usuario son obligatorios para construir un Prestamo");
        }
        int dias = ejemplar.getMaterial().diasPrestamoPredeterminados();
        LocalDate vencimiento = fechaPrestamo.plusDays(dias);
        return new Prestamo(ejemplar, usuario, fechaPrestamo, vencimiento);
    }
}
