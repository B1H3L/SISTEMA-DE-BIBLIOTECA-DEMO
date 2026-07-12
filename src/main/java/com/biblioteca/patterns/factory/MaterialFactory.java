package com.biblioteca.patterns.factory;

import com.biblioteca.domain.Autor;
import com.biblioteca.domain.Categoria;
import com.biblioteca.domain.MaterialBibliografico;

import java.util.Map;

public interface MaterialFactory {

    MaterialBibliografico crear(String titulo, Autor autor, Categoria categoria, Map<String, Object> atributosExtra);

    String tipoSoportado();
}
