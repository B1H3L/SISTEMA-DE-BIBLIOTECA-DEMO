package com.biblioteca.domain;

import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

import java.util.Map;

@Entity
public class Revista extends MaterialBibliografico {

    private int numeroEdicion;

    @ManyToOne
    @JoinColumn(name = "periodicidad_id")
    private Periodicidad periodicidad;

    public Revista() {
        super();
    }

    public Revista(String titulo, Autor autor, Categoria categoria, int numeroEdicion, Periodicidad periodicidad) {
        super(titulo, autor, categoria);
        this.numeroEdicion = numeroEdicion;
        this.periodicidad = periodicidad;
    }

    @Override
    public int diasPrestamoPredeterminados() {
        return 5;
    }

    @Override
    public String getTipo() {
        return "REVISTA";
    }

    @Override
    public void actualizarAtributosEspecificos(Map<String, Object> atributos) {
        this.numeroEdicion = (int) atributos.getOrDefault("numeroEdicion", this.numeroEdicion);
        if (atributos.get("periodicidad") instanceof Periodicidad nuevaPeriodicidad) {
            this.periodicidad = nuevaPeriodicidad;
        }
    }

    public int getNumeroEdicion() {
        return numeroEdicion;
    }

    public void setNumeroEdicion(int numeroEdicion) {
        this.numeroEdicion = numeroEdicion;
    }

    public Periodicidad getPeriodicidad() {
        return periodicidad;
    }

    public void setPeriodicidad(Periodicidad periodicidad) {
        this.periodicidad = periodicidad;
    }
}
