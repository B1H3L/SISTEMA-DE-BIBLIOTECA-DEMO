package com.biblioteca.patterns.factory;

import com.biblioteca.domain.Autor;
import com.biblioteca.domain.Categoria;
import com.biblioteca.domain.MaterialBibliografico;
import com.biblioteca.domain.Periodicidad;
import com.biblioteca.domain.Revista;
import org.springframework.stereotype.Component;

import java.util.Map;

@Component
public class RevistaFactory implements MaterialFactory {

    @Override
    public MaterialBibliografico crear(String titulo, Autor autor, Categoria categoria, Map<String, Object> atributosExtra) {
        int edicion = (int) atributosExtra.getOrDefault("numeroEdicion", 0);
        Periodicidad periodicidad = (Periodicidad) atributosExtra.get("periodicidad");
        return new Revista(titulo, autor, categoria, edicion, periodicidad);
    }

    @Override
    public String tipoSoportado() {
        return "REVISTA";
    }
}
