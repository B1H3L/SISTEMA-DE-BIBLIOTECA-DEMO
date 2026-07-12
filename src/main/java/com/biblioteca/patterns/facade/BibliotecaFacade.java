package com.biblioteca.patterns.facade;

import com.biblioteca.domain.*;
import com.biblioteca.repository.EjemplarRepository;
import com.biblioteca.services.AutorService;
import com.biblioteca.services.CategoriaService;
import com.biblioteca.services.LibroService;
import com.biblioteca.services.PeriodicidadService;
import com.biblioteca.services.PrestamoService;
import com.biblioteca.services.ReporteService;
import com.biblioteca.services.UsuarioService;
import com.biblioteca.services.externos.DatosTarjeta;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
import java.util.Map;

@Service
public class BibliotecaFacade {

    private final LibroService libroService;
    private final UsuarioService usuarioService;
    private final PrestamoService prestamoService;
    private final ReporteService reporteService;
    private final CategoriaService categoriaService;
    private final AutorService autorService;
    private final PeriodicidadService periodicidadService;
    private final EjemplarRepository ejemplarRepository;

    public BibliotecaFacade(LibroService libroService,
                             UsuarioService usuarioService,
                             PrestamoService prestamoService,
                             ReporteService reporteService,
                             CategoriaService categoriaService,
                             AutorService autorService,
                             PeriodicidadService periodicidadService,
                             EjemplarRepository ejemplarRepository) {
        this.libroService = libroService;
        this.usuarioService = usuarioService;
        this.prestamoService = prestamoService;
        this.reporteService = reporteService;
        this.categoriaService = categoriaService;
        this.autorService = autorService;
        this.periodicidadService = periodicidadService;
        this.ejemplarRepository = ejemplarRepository;
    }

    public MaterialBibliografico registrarMaterial(String tipo, String titulo, Long autorId,
                                                     Long categoriaId, Map<String, Object> atributosExtra,
                                                     int cantidadEjemplares, MultipartFile portada, MultipartFile pdf) {
        return libroService.registrarMaterial(tipo, titulo, autorId, categoriaId, atributosExtra, cantidadEjemplares, portada, pdf);
    }

    public MaterialBibliografico editarMaterial(Long id, String titulo, Long autorId, Long categoriaId,
                                                 Map<String, Object> atributosExtra, MultipartFile portada, MultipartFile pdf) {
        return libroService.editarMaterial(id, titulo, autorId, categoriaId, atributosExtra, portada, pdf);
    }

    public void eliminarMaterial(Long id) {
        libroService.eliminarMaterial(id);
    }

    public Usuario registrarUsuario(String nombre, String email, String telefono) {
        return usuarioService.registrar(nombre, email, telefono);
    }

    public Usuario pagarMulta(Long usuarioId, DatosTarjeta tarjeta) {
        return usuarioService.pagarMulta(usuarioId, tarjeta);
    }

    public Prestamo realizarPrestamo(Long ejemplarId, Long usuarioId) {
        Ejemplar ejemplar = ejemplarRepository.findById(ejemplarId)
                .orElseThrow(() -> new IllegalArgumentException("Ejemplar no encontrado: " + ejemplarId));
        Usuario usuario = usuarioService.obtener(usuarioId);
        return prestamoService.crearPrestamo(ejemplar, usuario);
    }

    public Prestamo devolverPrestamo(Long prestamoId) {
        Prestamo prestamo = prestamoService.obtener(prestamoId);
        return prestamoService.registrarDevolucion(prestamo);
    }

    public List<MaterialBibliografico> catalogo() {
        return libroService.listarMateriales();
    }

    public List<Usuario> socios() {
        return usuarioService.listar();
    }

    public List<Prestamo> prestamosActivos() {
        return prestamoService.listarActivos();
    }

    public ReporteService reportes() {
        return reporteService;
    }

    public List<Categoria> listarCategorias() {
        return categoriaService.listar();
    }

    public Categoria registrarCategoria(String nombre) {
        return categoriaService.registrar(nombre);
    }

    public Categoria editarCategoria(Long id, String nombre) {
        return categoriaService.editar(id, nombre);
    }

    public void eliminarCategoria(Long id) {
        categoriaService.eliminar(id);
    }

    public List<Autor> listarAutores() {
        return autorService.listar();
    }

    public Autor registrarAutor(String nombre) {
        return autorService.registrar(nombre);
    }

    public Autor editarAutor(Long id, String nombre) {
        return autorService.editar(id, nombre);
    }

    public void eliminarAutor(Long id) {
        autorService.eliminar(id);
    }

    public List<Periodicidad> listarPeriodicidades() {
        return periodicidadService.listar();
    }

    public Periodicidad registrarPeriodicidad(String nombre) {
        return periodicidadService.registrar(nombre);
    }

    public Periodicidad editarPeriodicidad(Long id, String nombre) {
        return periodicidadService.editar(id, nombre);
    }

    public void eliminarPeriodicidad(Long id) {
        periodicidadService.eliminar(id);
    }
}
