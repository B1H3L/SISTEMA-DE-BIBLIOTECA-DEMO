package com.biblioteca.domain;

import jakarta.persistence.Entity;

import java.util.Map;

@Entity
public class Libro extends MaterialBibliografico {

    private String isbn;
    private int numeroPaginas;

    public Libro() {
        super();
    }

    public Libro(String titulo, Autor autor, Categoria categoria, String isbn, int numeroPaginas) {
        super(titulo, autor, categoria);
        this.isbn = isbn;
        this.numeroPaginas = numeroPaginas;
    }

    @Override
    public int diasPrestamoPredeterminados() {
        return 14;
    }

    @Override
    public String getTipo() {
        return "LIBRO";
    }

    @Override
    public void actualizarAtributosEspecificos(Map<String, Object> atributos) {
        this.isbn = (String) atributos.getOrDefault("isbn", this.isbn);
        this.numeroPaginas = (int) atributos.getOrDefault("numeroPaginas", this.numeroPaginas);
    }

    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    public int getNumeroPaginas() {
        return numeroPaginas;
    }

    public void setNumeroPaginas(int numeroPaginas) {
        this.numeroPaginas = numeroPaginas;
    }
}
