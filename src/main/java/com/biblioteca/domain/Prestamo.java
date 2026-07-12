package com.biblioteca.domain;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
public class Prestamo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "ejemplar_id")
    private Ejemplar ejemplar;

    @ManyToOne
    @JoinColumn(name = "usuario_id")
    private Usuario usuario;

    private LocalDate fechaPrestamo;
    private LocalDate fechaVencimiento;
    private LocalDate fechaDevolucion;

    private BigDecimal montoMulta = BigDecimal.ZERO;

    public Prestamo() {
    }

    public Prestamo(Ejemplar ejemplar, Usuario usuario, LocalDate fechaPrestamo, LocalDate fechaVencimiento) {
        this.ejemplar = ejemplar;
        this.usuario = usuario;
        this.fechaPrestamo = fechaPrestamo;
        this.fechaVencimiento = fechaVencimiento;
    }

    public boolean estaVencido(LocalDate hoy) {
        return fechaDevolucion == null && hoy.isAfter(fechaVencimiento);
    }

    public long diasAtraso(LocalDate hoy) {
        if (!estaVencido(hoy)) {
            return 0;
        }
        return java.time.temporal.ChronoUnit.DAYS.between(fechaVencimiento, hoy);
    }

    public void registrarDevolucion(LocalDate fecha) {
        this.fechaDevolucion = fecha;
    }

    public Long getId() {
        return id;
    }

    public Ejemplar getEjemplar() {
        return ejemplar;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public LocalDate getFechaPrestamo() {
        return fechaPrestamo;
    }

    public LocalDate getFechaVencimiento() {
        return fechaVencimiento;
    }

    public void setFechaVencimiento(LocalDate fechaVencimiento) {
        this.fechaVencimiento = fechaVencimiento;
    }

    public LocalDate getFechaDevolucion() {
        return fechaDevolucion;
    }

    public BigDecimal getMontoMulta() {
        return montoMulta;
    }

    public void setMontoMulta(BigDecimal montoMulta) {
        this.montoMulta = montoMulta;
    }
}
