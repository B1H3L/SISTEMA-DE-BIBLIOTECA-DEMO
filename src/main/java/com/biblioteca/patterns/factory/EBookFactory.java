package com.biblioteca.patterns.factory;

import com.biblioteca.domain.Autor;
import com.biblioteca.domain.Categoria;
import com.biblioteca.domain.EBook;
import com.biblioteca.domain.MaterialBibliografico;
import org.springframework.stereotype.Component;

import java.util.Map;

@Component
public class EBookFactory implements MaterialFactory {

    @Override
    public MaterialBibliografico crear(String titulo, Autor autor, Categoria categoria, Map<String, Object> atributosExtra) {
        String formato = (String) atributosExtra.getOrDefault("formato", "PDF");
        double tamano = atributosExtra.containsKey("tamanoMb") ? (double) atributosExtra.get("tamanoMb") : 0.0;
        return new EBook(titulo, autor, categoria, formato, tamano);
    }

    @Override
    public String tipoSoportado() {
        return "EBOOK";
    }
}
