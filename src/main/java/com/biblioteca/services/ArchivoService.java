package com.biblioteca.services;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.List;
import java.util.UUID;

@Service
public class ArchivoService {

    private static final List<String> TIPOS_IMAGEN_PERMITIDOS =
            List.of("image/jpeg", "image/png", "image/webp", "image/gif");
    private static final List<String> TIPOS_PDF_PERMITIDOS = List.of("application/pdf");

    private final Path directorioPortadas;
    private final Path directorioPdfs;

    public ArchivoService(@Value("${biblioteca.uploads.dir}") String directorioBase) {
        Path base = Paths.get(directorioBase).toAbsolutePath().normalize();
        this.directorioPortadas = base.resolve("portadas");
        this.directorioPdfs = base.resolve("pdfs");
        crearDirectorios();
    }

    private void crearDirectorios() {
        try {
            Files.createDirectories(directorioPortadas);
            Files.createDirectories(directorioPdfs);
        } catch (IOException e) {
            throw new IllegalStateException("No se pudieron crear las carpetas de almacenamiento: " + e.getMessage());
        }
    }

    public String guardarPortada(MultipartFile archivo) {
        return guardar(archivo, directorioPortadas, "portadas", TIPOS_IMAGEN_PERMITIDOS, "La portada debe ser una imagen (JPG, PNG, WEBP o GIF).");
    }

    public String guardarPdf(MultipartFile archivo) {
        return guardar(archivo, directorioPdfs, "pdfs", TIPOS_PDF_PERMITIDOS, "El archivo debe ser un PDF.");
    }

    private String guardar(MultipartFile archivo, Path directorio, String prefijoUrl, List<String> tiposPermitidos, String mensajeError) {
        if (archivo == null || archivo.isEmpty()) {
            return null;
        }
        if (!tiposPermitidos.contains(archivo.getContentType())) {
            throw new IllegalArgumentException(mensajeError);
        }
        String nombreArchivo = UUID.randomUUID() + extensionDe(archivo.getOriginalFilename());
        try {
            Files.copy(archivo.getInputStream(), directorio.resolve(nombreArchivo), StandardCopyOption.REPLACE_EXISTING);
        } catch (IOException e) {
            throw new IllegalStateException("No se pudo guardar el archivo: " + e.getMessage());
        }
        return "/archivos/" + prefijoUrl + "/" + nombreArchivo;
    }

    public void eliminarSiExiste(String rutaPublica) {
        if (rutaPublica == null || rutaPublica.isBlank()) {
            return;
        }
        Path directorio = rutaPublica.contains("/portadas/") ? directorioPortadas : directorioPdfs;
        String nombreArchivo = rutaPublica.substring(rutaPublica.lastIndexOf('/') + 1);
        try {
            Files.deleteIfExists(directorio.resolve(nombreArchivo));
        } catch (IOException ignored) {
        }
    }

    private String extensionDe(String nombreOriginal) {
        if (nombreOriginal == null || !nombreOriginal.contains(".")) {
            return "";
        }
        return nombreOriginal.substring(nombreOriginal.lastIndexOf('.'));
    }
}
