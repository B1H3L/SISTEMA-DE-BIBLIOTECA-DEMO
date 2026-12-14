[English](README.md) · **Español**

# Sistema de Biblioteca

Java 22 + Spring Boot 4.1.0 (Maven) + PostgreSQL + Thymeleaf + Bootstrap 5 + Font Awesome.

## Como ejecutar

1. Tener PostgreSQL corriendo y crear la base de datos:
   ```sql
   CREATE DATABASE biblioteca_db;
   ```
2. Ajustar usuario/clave en `src/main/resources/application.properties` si no usas
   `postgres/1234`.
3. Ejecutar (no hace falta tener Maven instalado, el proyecto trae su propio wrapper):
   ```bash
   ./mvnw spring-boot:run       # Linux/Mac
   .\mvnw.cmd spring-boot:run   # Windows
   ```
4. Abrir `http://localhost:8081` (redirige al catalogo).

El esquema se crea automaticamente (`spring.jpa.hibernate.ddl-auto=update`) y
`DataInitializer` siembra categorias, autores y periodicidades base al primer
arranque (ver `docs/guia-configuracion.md`).

## Flujo de uso

1. **Mantenimiento** (`/categorias`, `/autores`, `/periodicidades`): cada uno
   es un CRUD completo (crear, editar, eliminar) con guard de integridad: no
   se puede borrar una categoria/autor/periodicidad que ya tiene materiales
   asociados.
2. **Catalogo** (`/libros`): registrar un `Libro`, una `Revista` y un `EBook`
   (cada uno usa una Factory distinta), con portada e, opcionalmente, un PDF
   prestable. Se ven como tarjetas con la portada subida o un icono por
   defecto.
3. **Socios** (`/usuarios`): registrar un socio (telefono validado, solo
   digitos).
4. **Prestamos** (`/prestamos`): elegir material -> se listan sus ejemplares
   disponibles -> elegir socio -> Prestar. El ejemplar pasa de `DISPONIBLE` a
   `PRESTADO` (State), y se notifica por email al socio (Observer, simulado
   en el log).
5. Intentar prestar 4 ejemplares al mismo socio: la 4ta falla por la regla
   `LimitePrestamosRegla` (reglas de negocio variables).
6. **Devolver**: si la fecha de vencimiento ya paso, se calcula la multa con
   el Decorator y se notifica (Observer -> Adapter de email/SMS, visible en
   los logs de consola).
7. **Pagar multa** (en `/usuarios`, boton "Pagar" junto al socio con multa
   pendiente): checkout simulado con datos de tarjeta (Adapter hacia una
   pasarela de pago falsa). Cualquier tarjeta funciona, excepto una terminada
   en `0002`, que simula un rechazo.
8. **Reportes** (`/reportes`): prestamos por tipo de material, vencidos y
   total de multas generadas.

## Patrones de diseno

| Categoria | Patron | Paquete / clase principal | Por que se eligio |
|---|---|---|---|
| Creacional | **Factory Method** | `patterns.factory.MaterialFactory` | Permite crear `Libro`/`Revista`/`EBook` dinamicamente; agregar un tipo nuevo es una clase nueva, no un `if/switch` en el servicio (OCP). |
| Creacional | **Builder** | `patterns.builder.PrestamoBuilder` | `Prestamo` tiene calculo de vencimiento que depende del tipo de material; el Builder aisla ese ensamblado paso a paso. |
| Estructural | **Facade** | `patterns.facade.BibliotecaFacade` | Los controllers Spring MVC hablan con una sola clase, sin conocer los servicios internos ni los patrones usados adentro. |
| Estructural | **Decorator** | `patterns.decorator.PrestamoComponent` | Los cargos de un prestamo (multa por atraso) se combinan dinamicamente sin subclases por cada combinacion. |
| Comportamiento | **State** | `patterns.state.EstadoEjemplar` | El ciclo de vida del ejemplar (`Disponible -> Prestado -> Disponible`) define que transiciones son validas sin `if` repartidos. |
| Comportamiento | **Observer** | `patterns.observer.NotificadorEventos` | Prestamos realizados, vencidos, pagos de multa, etc. notifican a N canales (email, SMS) sin acoplar los services a esos canales. |

Tambien se usa **Adapter** en `services.externos` — adapta 3 proveedores
simulados (email, SMS, pasarela de pago de multas) a las interfaces
`NotificacionExternaService` / `PagoMultaService`, para poder cambiar el
proveedor real sin tocar el resto del sistema.

### Principios GRASP

- **Experto en Informacion**: `Prestamo.estaVencido()` / `diasAtraso()` —
  quien tiene las fechas es quien calcula el atraso. Mismo criterio en
  `CategoriaService`, `AutorService` y `PeriodicidadService`: cada uno es
  responsable de su propio alta/edicion/baja, incluida la regla que impide
  borrar si todavia hay materiales asociados.
- **Creador**: `LibroService` crea los `Ejemplar` de un material porque es
  quien tiene la informacion (el material recien guardado) para hacerlo.
- **Controlador**: `PrestamoService` (controlador de caso de uso) y los
  `*Controller` (controladores de UI) separan "que hacer" de "como se pide
  por HTTP".
- **Bajo Acoplamiento / Alta Cohesion**: cada servicio (`LibroService`,
  `UsuarioService`, `PrestamoService`, `ReporteService`) tiene un solo motivo
  de cambio; se comunican por interfaces (`ReglaNegocio`, `ObservadorEventos`,
  `MaterialFactory`, `PagoMultaService`) en vez de depender de
  implementaciones concretas.
- **Polimorfismo**: `MaterialBibliografico.diasPrestamoPredeterminados()` y
  `actualizarAtributosEspecificos()` evitan condicionales por tipo de
  material; cada `EstadoEjemplar` evita condicionales por estado.
- **Fabricacion Pura**: `ArchivoService` (guardar/borrar portadas y PDFs en
  disco) y `GlobalExceptionHandler` (centraliza el manejo de errores) no
  corresponden a ningun concepto del dominio, por eso son clases de servicio
  puras en vez de forzarlas dentro de una entidad.

### Principios SOLID

- **SRP (Responsabilidad Unica)**: `PrestamoService` orquesta el flujo, pero
  delega el calculo de cargos al Decorator, la validez de transiciones al
  State y las notificaciones al Observer. Ningun servicio mezcla persistencia
  con reglas de negocio con presentacion (ver `docs/antipatron.md`).
- **OCP (Abierto/Cerrado)**: agregar un tipo de material nuevo = una clase
  `MaterialFactory` nueva; agregar una regla de negocio nueva = una clase
  `ReglaNegocio` nueva; agregar un canal de notificacion = una clase
  `ObservadorEventos` nueva. En los tres casos, cero lineas modificadas en
  `PrestamoService` porque Spring inyecta la lista completa de implementaciones.
- **DIP (Inversion de Dependencias)**: `PrestamoService` depende de
  `List<ReglaNegocio>` y `NotificadorEventos` depende de
  `List<ObservadorEventos>` (abstracciones), nunca de las clases concretas
  (`LimitePrestamosRegla`, `NotificacionEmailObserver`, etc.). Lo mismo entre
  `UsuarioService` y `PagoMultaService` (nunca conoce `PasarelaPagoExternaSimulada`
  directamente).

### Antipatron evitado

**God Object**, detallado con codigo "antes/despues" en
[`docs/antipatron.md`](docs/antipatron.md).

## Estructura del proyecto

```
src/main/java/com/biblioteca/
├── domain/                   # Entidades JPA (incluye Autor, Periodicidad)
├── patterns/
│   ├── factory/               # Factory Method
│   ├── builder/                # Builder
│   ├── state/                  # State
│   ├── observer/               # Observer
│   ├── decorator/              # Decorator
│   └── facade/                  # Facade
├── services/
│   ├── reglas/                  # Reglas de negocio variables
│   ├── externos/                # Adapter (email, SMS, pasarela de pago)
│   └── ArchivoService.java      # Guarda/borra portadas y PDFs en disco
├── repository/                # Spring Data JPA
├── controller/                # Spring MVC + Thymeleaf
└── config/                    # DataInitializer, WebConfig (sirve /archivos/**)
docs/
├── antipatron.md              # God Object: antes y despues
├── diagrama-uml.mmd           # Diagrama de clases (Mermaid)
├── guia-configuracion.md      # Donde tocar cada regla de negocio/valor
└── base-datos.md              # Tablas, columnas y relaciones
```

## Diagrama UML

El diagrama de clases completo esta en
[`docs/diagrama-uml.mmd`](docs/diagrama-uml.mmd) (formato Mermaid). Para
verlo/exportarlo como imagen:

- Pegalo en https://mermaid.live (boton "Export" para PNG/SVG), o
- Instala la extension "Markdown Preview Mermaid Support" en VS Code, o
- GitHub lo renderiza automaticamente si lo pegas dentro de un bloque
  ```mermaid en un `.md`.
