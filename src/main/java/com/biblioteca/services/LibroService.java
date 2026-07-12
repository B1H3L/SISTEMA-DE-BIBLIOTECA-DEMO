package com.biblioteca.services;

import com.biblioteca.domain.Autor;
import com.biblioteca.domain.Categoria;
import com.biblioteca.domain.Ejemplar;
import com.biblioteca.domain.MaterialBibliografico;
import com.biblioteca.domain.Periodicidad;
import com.biblioteca.patterns.factory.MaterialFactory;
import com.biblioteca.patterns.factory.MaterialFactoryProvider;
import com.biblioteca.repository.AutorRepository;
import com.biblioteca.repository.CategoriaRepository;
import com.biblioteca.repository.EjemplarRepository;
import com.biblioteca.repository.MaterialRepository;
import com.biblioteca.repository.PeriodicidadRepository;
import com.biblioteca.repository.PrestamoRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
import java.util.Map;

@Service
public class LibroService {

    private final MaterialFactoryProvider factoryProvider;
    private final MaterialRepository materialRepository;
    private final EjemplarRepository ejemplarRepository;
    private final CategoriaRepository categoriaRepository;
    private final AutorRepository autorRepository;
    private final PeriodicidadRepository periodicidadRepository;
    private final PrestamoRepository prestamoRepository;
    private final ArchivoService archivoService;

    public LibroService(MaterialFactoryProvider factoryProvider,
                         MaterialRepository materialRepository,
                         EjemplarRepository ejemplarRepository,
                         CategoriaRepository categoriaRepository,
                         AutorRepository autorRepository,
                         PeriodicidadRepository periodicidadRepository,
                         PrestamoRepository prestamoRepository,
                         ArchivoService archivoService) {
        this.factoryProvider = factoryProvider;
        this.materialRepository = materialRepository;
        this.ejemplarRepository = ejemplarRepository;
        this.categoriaRepository = categoriaRepository;
        this.autorRepository = autorRepository;
        this.periodicidadRepository = periodicidadRepository;
        this.prestamoRepository = prestamoRepository;
        this.archivoService = archivoService;
    }

    @Transactional
    public MaterialBibliografico registrarMaterial(String tipo, String titulo, Long autorId,
                                                     Long categoriaId, Map<String, Object> atributosExtra,
                                                     int cantidadEjemplares, MultipartFile portada, MultipartFile pdf) {
        Categoria categoria = categoriaRepository.findById(categoriaId)
                .orElseThrow(() -> new IllegalArgumentException("Categoria no encontrada: " + categoriaId));
        Autor autor = autorRepository.findById(autorId)
                .orElseThrow(() -> new IllegalArgumentException("Autor no encontrado: " + autorId));
        resolverPeriodicidad(tipo, atributosExtra);

        MaterialFactory factory = factoryProvider.obtener(tipo);
        MaterialBibliografico material = factory.crear(titulo, autor, categoria, atributosExtra);
        material.setPortadaPath(archivoService.guardarPortada(portada));
        material.setPdfPath(archivoService.guardarPdf(pdf));
        material = materialRepository.save(material);

        for (int i = 1; i <= cantidadEjemplares; i++) {
            String codigo = tipo.substring(0, 3).toUpperCase() + "-" + material.getId() + "-" + i;
            ejemplarRepository.save(new Ejemplar(material, codigo));
        }
        return material;
    }

    @Transactional
    public MaterialBibliografico editarMaterial(Long id, String titulo, Long autorId, Long categoriaId,
                                                 Map<String, Object> atributosExtra,
                                                 MultipartFile portada, MultipartFile pdf) {
        MaterialBibliografico material = obtenerMaterial(id);
        Categoria categoria = categoriaRepository.findById(categoriaId)
                .orElseThrow(() -> new IllegalArgumentException("Categoria no encontrada: " + categoriaId));
        Autor autor = autorRepository.findById(autorId)
                .orElseThrow(() -> new IllegalArgumentException("Autor no encontrado: " + autorId));
        resolverPeriodicidad(material.getTipo(), atributosExtra);

        material.setTitulo(titulo);
        material.setAutor(autor);
        material.setCategoria(categoria);
        material.actualizarAtributosEspecificos(atributosExtra);

        if (portada != null && !portada.isEmpty()) {
            archivoService.eliminarSiExiste(material.getPortadaPath());
            material.setPortadaPath(archivoService.guardarPortada(portada));
        }
        if (pdf != null && !pdf.isEmpty()) {
            archivoService.eliminarSiExiste(material.getPdfPath());
            material.setPdfPath(archivoService.guardarPdf(pdf));
        }
        return materialRepository.save(material);
    }

    @Transactional
    public void eliminarMaterial(Long id) {
        MaterialBibliografico material = obtenerMaterial(id);
        if (prestamoRepository.existsByEjemplarMaterialId(id)) {
            throw new IllegalStateException(
                    "No se puede eliminar '" + material.getTitulo() + "' porque tiene prestamos asociados.");
        }
        archivoService.eliminarSiExiste(material.getPortadaPath());
        archivoService.eliminarSiExiste(material.getPdfPath());
        ejemplarRepository.deleteByMaterialId(id);
        materialRepository.delete(material);
    }

    public List<MaterialBibliografico> listarMateriales() {
        return materialRepository.findAll();
    }

    public List<Ejemplar> ejemplaresDisponibles(Long materialId) {
        return ejemplarRepository.findByMaterialIdAndEstadoTipo(materialId, com.biblioteca.domain.EstadoEjemplarTipo.DISPONIBLE);
    }

    private MaterialBibliografico obtenerMaterial(Long id) {
        return materialRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Material no encontrado: " + id));
    }

    private void resolverPeriodicidad(String tipo, Map<String, Object> atributosExtra) {
        if (!"REVISTA".equalsIgnoreCase(tipo)) {
            return;
        }
        Long periodicidadId = (Long) atributosExtra.get("periodicidadId");
        Periodicidad periodicidad = periodicidadRepository.findById(periodicidadId)
                .orElseThrow(() -> new IllegalArgumentException("Periodicidad no encontrada: " + periodicidadId));
        atributosExtra.put("periodicidad", periodicidad);
    }
}
