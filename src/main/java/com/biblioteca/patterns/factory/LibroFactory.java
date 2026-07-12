package com.biblioteca.patterns.factory;

import com.biblioteca.domain.Autor;
import com.biblioteca.domain.Categoria;
import com.biblioteca.domain.Libro;
import com.biblioteca.domain.MaterialBibliografico;
import org.springframework.stereotype.Component;

import java.util.Map;

@Component
public class LibroFactory implements MaterialFactory {

    @Override
    public MaterialBibliografico crear(String titulo, Autor autor, Categoria categoria, Map<String, Object> atributosExtra) {
        String isbn = (String) atributosExtra.getOrDefault("isbn", "");
        int paginas = (int) atributosExtra.getOrDefault("numeroPaginas", 0);
        return new Libro(titulo, autor, categoria, isbn, paginas);
    }

    @Override
    public String tipoSoportado() {
        return "LIBRO";
    }
}
