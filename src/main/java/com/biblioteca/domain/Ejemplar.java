package com.biblioteca.domain;

import com.biblioteca.patterns.state.EstadoEjemplar;
import com.biblioteca.patterns.state.EstadoEjemplarFactory;
import jakarta.persistence.*;

@Entity
public class Ejemplar {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "material_id")
    private MaterialBibliografico material;

    private String codigoInventario;

    @Enumerated(EnumType.STRING)
    private EstadoEjemplarTipo estadoTipo = EstadoEjemplarTipo.DISPONIBLE;

    @Transient
    private EstadoEjemplar estado;

    public Ejemplar() {
    }

    public Ejemplar(MaterialBibliografico material, String codigoInventario) {
        this.material = material;
        this.codigoInventario = codigoInventario;
        this.estadoTipo = EstadoEjemplarTipo.DISPONIBLE;
    }

    private EstadoEjemplar estado() {
        if (estado == null || estado.getTipo() != estadoTipo) {
            estado = EstadoEjemplarFactory.crear(estadoTipo);
        }
        return estado;
    }

    public void prestar() {
        estado().prestar(this);
    }

    public void devolver() {
        estado().devolver(this);
    }

    public void cambiarEstado(EstadoEjemplarTipo nuevoEstado) {
        this.estadoTipo = nuevoEstado;
        this.estado = null;
    }

    public Long getId() {
        return id;
    }

    public MaterialBibliografico getMaterial() {
        return material;
    }

    public void setMaterial(MaterialBibliografico material) {
        this.material = material;
    }

    public String getCodigoInventario() {
        return codigoInventario;
    }

    public void setCodigoInventario(String codigoInventario) {
        this.codigoInventario = codigoInventario;
    }

    public EstadoEjemplarTipo getEstadoTipo() {
        return estadoTipo;
    }
}
