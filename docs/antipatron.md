# Antipatron corregido: God Object

## Antes (version inicial, incorrecta)

En un primer diseno, toda la logica de la biblioteca vivia en una sola clase:

```java
public class GestorBiblioteca {

    private List<Object> libros = new ArrayList<>();
    private List<Object> usuarios = new ArrayList<>();
    private List<Object> prestamos = new ArrayList<>();

    public void registrarLibro(String tipo, String titulo, String autor) {
        // crea el objeto segun el tipo con un switch gigante
        // valida datos, calcula dias de prestamo, guarda en la lista...
    }

    public void prestarLibro(String usuario, String libro) {
        // busca el usuario, busca el libro, valida multas,
        // valida limite de prestamos, calcula fecha de vencimiento,
        // cambia el estado del libro, envia el email de confirmacion,
        // guarda todo en listas en memoria...
    }

    public void devolverLibro(String libro) {
        // calcula multa, actualiza estado, envia notificacion,
        // genera reporte de vencidos, todo en el mismo metodo...
    }

    public void generarReporte() {
        // recorre todas las listas y arma el reporte
    }

    // ... 20 metodos mas mezclando persistencia, notificaciones,
    // reglas de negocio y presentacion en la misma clase.
}
```

### Problemas

- **Baja cohesion**: una sola clase mezcla persistencia, reglas de negocio,
  notificaciones y calculo de reportes.
- **Alto acoplamiento**: cualquier cambio (por ejemplo, agregar un nuevo tipo
  de material) obliga a modificar el switch gigante dentro de `GestorBiblioteca`.
- **Imposible de testear** de forma aislada: no se puede probar la regla de
  multas sin instanciar toda la clase con sus 20 responsabilidades.
- Viola el Principio de Responsabilidad Unica (SRP) y el GRASP de Alta Cohesion.

## Despues (correccion aplicada en este proyecto)

La responsabilidad se separo en clases con un solo motivo de cambio cada una:

| Responsabilidad | Clase |
|---|---|
| Decidir que subclase de material crear | `patterns.factory.MaterialFactory` (+ implementaciones) |
| Construir un `Prestamo` paso a paso | `patterns.builder.PrestamoBuilder` |
| Saber que transiciones de estado son validas | `patterns.state.EstadoEjemplar` (+ implementaciones) |
| Notificar eventos a distintos canales | `patterns.observer.NotificadorEventos` + observadores |
| Calcular cargos/multas de forma componible | `patterns.decorator.PrestamoComponent` (+ decorators) |
| Validar reglas de negocio variables | `services.reglas.ReglaNegocio` (+ implementaciones) |
| Orquestar el flujo de prestamo/devolucion | `services.PrestamoService` |
| Persistencia | `repository.*` (Spring Data JPA) |
| Exponer una API simple al controller | `patterns.facade.BibliotecaFacade` |

`BibliotecaFacade` sigue ofreciendo un punto de entrada simple (como lo
pretendia `GestorBiblioteca`), pero **delega** en las clases anteriores en
vez de implementar el trabajo ella misma. Esto es justamente la diferencia
entre Facade (patron valido, agrupa sin absorber logica) y God Object
(antipatron, que absorbe toda la logica).
