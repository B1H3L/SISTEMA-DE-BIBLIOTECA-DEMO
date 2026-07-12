# Guia de configuracion: donde tocar cada cosa

Referencia rapida de los valores y reglas de negocio que estan "hardcodeados"
en el codigo, para poder ubicarlos y cambiarlos sin tener que rastrear todo
el proyecto.

## Multas y prestamos

| Que | Valor actual | Donde cambiarlo |
|---|---|---|
| Tarifa de mora por dia de atraso | S/ 2.00 / dia | `RecargoMultaDecorator.TARIFA_POR_DIA` en `src/main/java/com/biblioteca/patterns/decorator/RecargoMultaDecorator.java` |
| Dias de prestamo de un Libro | 14 dias | `Libro.diasPrestamoPredeterminados()` en `src/main/java/com/biblioteca/domain/Libro.java` |
| Dias de prestamo de una Revista | 5 dias | `Revista.diasPrestamoPredeterminados()` en `src/main/java/com/biblioteca/domain/Revista.java` |
| Dias de prestamo de un EBook | 21 dias | `EBook.diasPrestamoPredeterminados()` en `src/main/java/com/biblioteca/domain/EBook.java` |
| Maximo de prestamos activos por socio | 3 | `LimitePrestamosRegla.MAXIMO_PRESTAMOS_ACTIVOS` en `src/main/java/com/biblioteca/services/reglas/LimitePrestamosRegla.java` |
| Bloqueo por multa pendiente | Cualquier multa > 0 bloquea nuevos prestamos | `MultaPendienteRegla` en `src/main/java/com/biblioteca/services/reglas/MultaPendienteRegla.java` |

Para agregar una regla de negocio nueva (por ejemplo, "no prestar si el socio
es menor de edad"): crear una clase nueva que implemente `ReglaNegocio`
(paquete `services.reglas`), anotarla con `@Component`. Spring la inyecta
automaticamente en `PrestamoService` sin tocar ninguna otra clase.

## Pago de multas (checkout simulado)

| Que | Valor actual | Donde cambiarlo |
|---|---|---|
| Tarjeta que simula un rechazo | Cualquier numero terminado en `0002` | `PasarelaPagoExternaSimulada.SUFIJO_TARJETA_RECHAZADA` en `src/main/java/com/biblioteca/services/externos/PasarelaPagoExternaSimulada.java` |
| Validacion de formato de tarjeta (16 digitos, CVV, vencimiento) | — | `PagoMultaAdapter.validarTarjeta()` en `src/main/java/com/biblioteca/services/externos/PagoMultaAdapter.java` |

El pago nunca llega a un banco real: `PasarelaPagoExternaSimulada` solo
registra el intento en el log de la consola (`log.info` / `log.warn`) y
responde `OK` o `DECLINED`. Para conectar una pasarela real (Culqi, Stripe,
etc.) el punto de reemplazo es esa clase: cambiarla por un cliente HTTP real
manteniendo la misma firma `charge(...)`, sin tocar `PagoMultaAdapter` ni
`UsuarioService`.

## Archivos subidos (portadas y PDFs)

| Que | Valor actual | Donde cambiarlo |
|---|---|---|
| Carpeta donde se guardan los archivos | `./uploads` (subcarpetas `portadas/` y `pdfs/`) | `biblioteca.uploads.dir` en `src/main/resources/application.properties` |
| Tamano maximo de archivo | 25 MB | `spring.servlet.multipart.max-file-size` y `max-request-size` en `application.properties` |
| Formatos de imagen permitidos para portada | JPG, PNG, WEBP, GIF | `ArchivoService.TIPOS_IMAGEN_PERMITIDOS` en `src/main/java/com/biblioteca/services/ArchivoService.java` |
| Formato permitido para el PDF prestable | Solo `application/pdf` | `ArchivoService.TIPOS_PDF_PERMITIDOS` en la misma clase |

## Notificaciones (email / SMS)

Todo lo relacionado a notificaciones esta simulado: no sale ningun correo ni
SMS real, solo se registra en el log de la consola con el formato
`[Proveedor Email externo] ...` / `[Proveedor SMS externo] ...`.

| Que | Donde |
|---|---|
| Eventos que disparan notificacion | `EventoBiblioteca.TipoEvento` en `src/main/java/com/biblioteca/patterns/observer/EventoBiblioteca.java` (`PRESTAMO_REALIZADO`, `PRESTAMO_VENCIDO`, `PRESTAMO_POR_VENCER`, `RESERVA_DISPONIBLE`, `MULTA_PAGADA`) |
| Texto del correo por evento | `NotificacionEmailObserver.asuntoPara()` (asunto) y el `mensaje` que arma cada service al llamar a `notificadorEventos.notificar(...)` |
| Que canal recibe cada evento | Cualquier clase que implemente `ObservadorEventos` recibe todos los eventos; `NotificacionSmsObserver` filtra y solo actua en `PRESTAMO_VENCIDO` |
| Conectar un proveedor real (Gmail, SendGrid, etc.) | Reemplazar la implementacion de `ProveedorEmailExternoSimulado` (paquete `services.externos`) por un cliente real, sin tocar `NotificacionEmailObserver` ni `EmailNotificacionAdapter` |

Para agregar un canal de notificacion nuevo (ej. push notifications): crear
una clase que implemente `ObservadorEventos`, anotarla `@Component`. Spring la
suma automaticamente a `NotificadorEventos` sin modificar nada mas.

## Datos sembrados al arrancar

`DataInitializer` (`src/main/java/com/biblioteca/config/DataInitializer.java`)
crea, solo si las tablas estan vacias:

- 4 categorias: Ficcion, Ciencia, Historia, Tecnologia.
- 4 autores: Gabriel Garcia Marquez, Isabel Allende, Mario Vargas Llosa, Julio Verne.
- 5 periodicidades: Semanal, Quincenal, Mensual, Bimestral, Anual.

## Conexion a base de datos y servidor

| Que | Valor actual | Donde cambiarlo |
|---|---|---|
| URL / usuario / clave de PostgreSQL | `localhost:5432/biblioteca_db`, `postgres/1234` | `spring.datasource.*` en `application.properties` |
| Puerto de la aplicacion | 8081 | `server.port` en `application.properties` |
| Creacion/actualizacion automatica del esquema | `spring.jpa.hibernate.ddl-auto=update` (nunca borra columnas viejas) | `application.properties` |

## Estados de un ejemplar

`EstadoEjemplarTipo` (`src/main/java/com/biblioteca/domain/EstadoEjemplarTipo.java`)
define 4 estados: `DISPONIBLE`, `PRESTADO`, `RESERVADO`, `PERDIDO`. Las
transiciones validas viven en `patterns.state.*`. Actualmente solo
`DISPONIBLE` y `PRESTADO` son alcanzables desde la aplicacion (prestar /
devolver); `RESERVADO` y `PERDIDO` quedaron sin un flujo de UI que los
dispare tras limpiar el codigo muerto, pero las clases del patron State
siguen completas por si se agrega esa funcionalidad mas adelante.
