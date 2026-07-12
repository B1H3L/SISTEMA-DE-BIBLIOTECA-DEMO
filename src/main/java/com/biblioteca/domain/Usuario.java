package com.biblioteca.domain;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
public class Usuario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombre;
    private String email;
    private String telefono;

    private BigDecimal multasPendientes = BigDecimal.ZERO;

    public Usuario() {
    }

    public Usuario(String nombre, String email, String telefono) {
        this.nombre = nombre;
        this.email = email;
        this.telefono = telefono;
    }

    public boolean tieneMultasPendientes() {
        return multasPendientes.compareTo(BigDecimal.ZERO) > 0;
    }

    public void agregarMulta(BigDecimal monto) {
        this.multasPendientes = this.multasPendientes.add(monto);
    }

    public void pagarMultas() {
        this.multasPendientes = BigDecimal.ZERO;
    }

    public Long getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public BigDecimal getMultasPendientes() {
        return multasPendientes;
    }
}
