package com.biblioteca.domain;

import jakarta.persistence.Entity;

import java.util.Map;

@Entity
public class EBook extends MaterialBibliografico {

    private String formato;
    private double tamanoMb;

    public EBook() {
        super();
    }

    public EBook(String titulo, Autor autor, Categoria categoria, String formato, double tamanoMb) {
        super(titulo, autor, categoria);
        this.formato = formato;
        this.tamanoMb = tamanoMb;
    }

    @Override
    public int diasPrestamoPredeterminados() {
        return 21;
    }

    @Override
    public String getTipo() {
        return "EBOOK";
    }

    @Override
    public void actualizarAtributosEspecificos(Map<String, Object> atributos) {
        this.formato = (String) atributos.getOrDefault("formato", this.formato);
        this.tamanoMb = (double) atributos.getOrDefault("tamanoMb", this.tamanoMb);
    }

    public String getFormato() {
        return formato;
    }

    public void setFormato(String formato) {
        this.formato = formato;
    }

    public double getTamanoMb() {
        return tamanoMb;
    }

    public void setTamanoMb(double tamanoMb) {
        this.tamanoMb = tamanoMb;
    }
}
