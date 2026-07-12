package com.biblioteca.config;

import com.biblioteca.repository.AutorRepository;
import com.biblioteca.repository.CategoriaRepository;
import com.biblioteca.repository.PeriodicidadRepository;
import com.biblioteca.domain.Autor;
import com.biblioteca.domain.Categoria;
import com.biblioteca.domain.Periodicidad;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {

    private final CategoriaRepository categoriaRepository;
    private final AutorRepository autorRepository;
    private final PeriodicidadRepository periodicidadRepository;

    public DataInitializer(CategoriaRepository categoriaRepository, AutorRepository autorRepository,
                            PeriodicidadRepository periodicidadRepository) {
        this.categoriaRepository = categoriaRepository;
        this.autorRepository = autorRepository;
        this.periodicidadRepository = periodicidadRepository;
    }

    @Override
    public void run(String... args) {
        if (categoriaRepository.count() == 0) {
            categoriaRepository.save(new Categoria("Ficcion"));
            categoriaRepository.save(new Categoria("Ciencia"));
            categoriaRepository.save(new Categoria("Historia"));
            categoriaRepository.save(new Categoria("Tecnologia"));
        }
        if (autorRepository.count() == 0) {
            autorRepository.save(new Autor("Gabriel Garcia Marquez"));
            autorRepository.save(new Autor("Isabel Allende"));
            autorRepository.save(new Autor("Mario Vargas Llosa"));
            autorRepository.save(new Autor("Julio Verne"));
        }
        if (periodicidadRepository.count() == 0) {
            periodicidadRepository.save(new Periodicidad("Semanal"));
            periodicidadRepository.save(new Periodicidad("Quincenal"));
            periodicidadRepository.save(new Periodicidad("Mensual"));
            periodicidadRepository.save(new Periodicidad("Bimestral"));
            periodicidadRepository.save(new Periodicidad("Anual"));
        }
    }
}
