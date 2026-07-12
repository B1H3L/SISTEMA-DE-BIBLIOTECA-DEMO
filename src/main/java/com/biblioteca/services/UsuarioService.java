package com.biblioteca.services;

import com.biblioteca.domain.Usuario;
import com.biblioteca.patterns.observer.EventoBiblioteca;
import com.biblioteca.patterns.observer.NotificadorEventos;
import com.biblioteca.repository.UsuarioRepository;
import com.biblioteca.services.externos.DatosTarjeta;
import com.biblioteca.services.externos.PagoMultaService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Service
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;
    private final PagoMultaService pagoMultaService;
    private final NotificadorEventos notificadorEventos;

    public UsuarioService(UsuarioRepository usuarioRepository, PagoMultaService pagoMultaService,
                           NotificadorEventos notificadorEventos) {
        this.usuarioRepository = usuarioRepository;
        this.pagoMultaService = pagoMultaService;
        this.notificadorEventos = notificadorEventos;
    }

    public Usuario registrar(String nombre, String email, String telefono) {
        if (!telefono.matches("[0-9]+")) {
            throw new IllegalArgumentException("El telefono solo debe contener numeros.");
        }
        return usuarioRepository.save(new Usuario(nombre, email, telefono));
    }

    public List<Usuario> listar() {
        return usuarioRepository.findAll();
    }

    public Usuario obtener(Long id) {
        return usuarioRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Usuario no encontrado: " + id));
    }

    @Transactional
    public Usuario pagarMulta(Long id, DatosTarjeta tarjeta) {
        Usuario usuario = obtener(id);
        if (!usuario.tieneMultasPendientes()) {
            throw new IllegalStateException("El socio no tiene multas pendientes.");
        }
        BigDecimal montoPagado = usuario.getMultasPendientes();
        boolean pagoExitoso = pagoMultaService.pagar(id, montoPagado, tarjeta);
        if (!pagoExitoso) {
            throw new IllegalStateException("El pago fue rechazado por la pasarela. Verifica los datos de la tarjeta.");
        }
        usuario.pagarMultas();
        Usuario guardado = usuarioRepository.save(usuario);

        notificadorEventos.notificar(new EventoBiblioteca(
                EventoBiblioteca.TipoEvento.MULTA_PAGADA,
                guardado,
                "Hemos recibido tu pago de S/ " + montoPagado + " por concepto de multa, con fecha "
                        + LocalDate.now() + ". Gracias por regularizar tu cuenta con la Biblioteca."));

        return guardado;
    }
}
