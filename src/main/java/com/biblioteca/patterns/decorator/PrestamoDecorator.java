package com.biblioteca.patterns.decorator;

public abstract class PrestamoDecorator implements PrestamoComponent {

    protected final PrestamoComponent componente;

    protected PrestamoDecorator(PrestamoComponent componente) {
        this.componente = componente;
    }
}
