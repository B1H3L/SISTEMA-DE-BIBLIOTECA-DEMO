package com.biblioteca.services;

import com.biblioteca.domain.Ejemplar;
import com.biblioteca.domain.Prestamo;
import com.biblioteca.domain.Usuario;
import com.biblioteca.patterns.builder.PrestamoBuilder;
import com.biblioteca.patterns.decorator.PrestamoBaseComponent;
import com.biblioteca.patterns.decorator.PrestamoComponent;
import com.biblioteca.patterns.decorator.RecargoMultaDecorator;
import com.biblioteca.patterns.observer.EventoBiblioteca;
import com.biblioteca.patterns.observer.NotificadorEventos;
import com.biblioteca.repository.EjemplarRepository;
import com.biblioteca.repository.PrestamoRepository;
import com.biblioteca.services.reglas.ReglaNegocio;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service
public class PrestamoService {

    private final PrestamoRepository prestamoRepository;
    private final EjemplarRepository ejemplarRepository;
    private final List<ReglaNegocio> reglasNegocio;
    private final NotificadorEventos notificadorEventos;

    public PrestamoService(PrestamoRepository prestamoRepository,
                            EjemplarRepository ejemplarRepository,
                            List<ReglaNegocio> reglasNegocio,
                            NotificadorEventos notificadorEventos) {
        this.prestamoRepository = prestamoRepository;
        this.ejemplarRepository = ejemplarRepository;
        this.reglasNegocio = reglasNegocio;
        this.notificadorEventos = notificadorEventos;
    }

    @Transactional
    public Prestamo crearPrestamo(Ejemplar ejemplar, Usuario usuario) {
        reglasNegocio.forEach(regla -> regla.validar(usuario));

        Prestamo prestamo = PrestamoBuilder.nuevo()
                .paraEjemplar(ejemplar)
                .paraUsuario(usuario)
                .conFecha(LocalDate.now())
                .build();

        ejemplar.prestar();
        ejemplarRepository.save(ejemplar);
        Prestamo guardado = prestamoRepository.save(prestamo);

        notificadorEventos.notificar(new EventoBiblioteca(
                EventoBiblioteca.TipoEvento.PRESTAMO_REALIZADO,
                usuario,
                "Confirmamos el prestamo de '" + ejemplar.getMaterial().getTitulo() + "'. Fecha de prestamo: "
                        + guardado.getFechaPrestamo() + ". Fecha de vencimiento: " + guardado.getFechaVencimiento()
                        + ". Devuelvelo a tiempo para evitar multas."));

        return guardado;
    }

    @Transactional
    public Prestamo registrarDevolucion(Prestamo prestamo) {
        LocalDate hoy = LocalDate.now();
        long diasAtraso = prestamo.diasAtraso(hoy);

        PrestamoComponent calculo = new PrestamoBaseComponent();
        if (diasAtraso > 0) {
            calculo = new RecargoMultaDecorator(calculo, diasAtraso);
        }
        java.math.BigDecimal monto = calculo.calcularMontoTotal();

        prestamo.setMontoMulta(monto);
        prestamo.registrarDevolucion(hoy);
        if (monto.compareTo(java.math.BigDecimal.ZERO) > 0) {
            prestamo.getUsuario().agregarMulta(monto);
            notificadorEventos.notificar(new EventoBiblioteca(
                    EventoBiblioteca.TipoEvento.PRESTAMO_VENCIDO,
                    prestamo.getUsuario(),
                    "Se devolvio '" + prestamo.getEjemplar().getMaterial().getTitulo() + "' con " + diasAtraso + " dia(s) de atraso. Multa: S/ " + monto));
        }

        prestamo.getEjemplar().devolver();
        ejemplarRepository.save(prestamo.getEjemplar());
        return prestamoRepository.save(prestamo);
    }

    public List<Prestamo> listarActivos() {
        return prestamoRepository.findByFechaDevolucionIsNull();
    }

    public Prestamo obtener(Long id) {
        return prestamoRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Prestamo no encontrado: " + id));
    }
}
