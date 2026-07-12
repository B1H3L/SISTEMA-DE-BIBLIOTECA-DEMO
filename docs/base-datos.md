# Tablas de la base de datos

El esquema se genera automaticamente desde las entidades JPA
(`spring.jpa.hibernate.ddl-auto=update`), no hay scripts SQL manuales. Esta
tabla documenta lo que Hibernate crea a partir de `src/main/java/com/biblioteca/domain/`.

## Catalogos (mantenimiento independiente)

### categoria
| Columna | Tipo | Notas |
|---|---|---|
| id | bigint | PK, autoincremental |
| nombre | varchar | |

### autor
| Columna | Tipo | Notas |
|---|---|---|
| id | bigint | PK, autoincremental |
| nombre | varchar | |

### periodicidad
| Columna | Tipo | Notas |
|---|---|---|
| id | bigint | PK, autoincremental |
| nombre | varchar | Ej: Semanal, Mensual, Anual |

## Materiales (herencia JOINED)

`MaterialBibliografico` es abstracta; cada subtipo tiene su propia tabla
enlazada por `id` (estrategia `InheritanceType.JOINED`).

### material_bibliografico (tabla base)
| Columna | Tipo | Notas |
|---|---|---|
| id | bigint | PK, autoincremental |
| titulo | varchar | |
| autor_id | bigint | FK -> autor.id |
| categoria_id | bigint | FK -> categoria.id |
| portada_path | varchar | Nullable. Ruta publica de la imagen (`/archivos/portadas/...`) |
| pdf_path | varchar | Nullable. Ruta publica del PDF (`/archivos/pdfs/...`) |

### libro
| Columna | Tipo | Notas |
|---|---|---|
| id | bigint | PK, tambien FK -> material_bibliografico.id |
| isbn | varchar | |
| numero_paginas | int | |

### revista
| Columna | Tipo | Notas |
|---|---|---|
| id | bigint | PK, tambien FK -> material_bibliografico.id |
| numero_edicion | int | |
| periodicidad_id | bigint | FK -> periodicidad.id |

### ebook
| Columna | Tipo | Notas |
|---|---|---|
| id | bigint | PK, tambien FK -> material_bibliografico.id |
| formato | varchar | Ej: PDF, EPUB, MOBI |
| tamano_mb | double | |

## Inventario y prestamos

### ejemplar
| Columna | Tipo | Notas |
|---|---|---|
| id | bigint | PK, autoincremental |
| material_id | bigint | FK -> material_bibliografico.id |
| codigo_inventario | varchar | Ej: `LIB-3-1` |
| estado_tipo | varchar | Enum como texto: `DISPONIBLE`, `PRESTADO`, `RESERVADO`, `PERDIDO` |

### usuario
| Columna | Tipo | Notas |
|---|---|---|
| id | bigint | PK, autoincremental |
| nombre | varchar | |
| email | varchar | |
| telefono | varchar | Solo digitos (validado en `UsuarioService`) |
| multas_pendientes | numeric | Suma de multas sin pagar |

### prestamo
| Columna | Tipo | Notas |
|---|---|---|
| id | bigint | PK, autoincremental |
| ejemplar_id | bigint | FK -> ejemplar.id |
| usuario_id | bigint | FK -> usuario.id |
| fecha_prestamo | date | |
| fecha_vencimiento | date | Calculada al prestar: `fecha_prestamo + diasPrestamoPredeterminados()` |
| fecha_devolucion | date | Nullable. `NULL` = prestamo activo |
| monto_multa | numeric | Calculada al devolver si hubo atraso |

## Relaciones (resumen)

```
categoria 1---N material_bibliografico
autor     1---N material_bibliografico
material_bibliografico 1---1 libro | revista | ebook   (herencia JOINED)
periodicidad 1---N revista
material_bibliografico 1---N ejemplar
ejemplar  1---N prestamo
usuario   1---N prestamo
```
