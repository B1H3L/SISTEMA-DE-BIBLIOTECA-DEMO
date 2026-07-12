package com.biblioteca.patterns.factory;

import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Component
public class MaterialFactoryProvider {

    private final Map<String, MaterialFactory> factories;

    public MaterialFactoryProvider(List<MaterialFactory> factoriesDisponibles) {
        this.factories = factoriesDisponibles.stream()
                .collect(Collectors.toMap(MaterialFactory::tipoSoportado, f -> f));
    }

    public MaterialFactory obtener(String tipo) {
        MaterialFactory factory = factories.get(tipo.toUpperCase());
        if (factory == null) {
            throw new IllegalArgumentException("Tipo de material no soportado: " + tipo);
        }
        return factory;
    }
}
