# Java Collections & Lambdas

Proyecto Java que demuestra el uso de **colecciones** (`ArrayList`, `HashSet`, `HashMap`) junto con **expresiones lambda** y la **API de Streams**. Implementa dos clases utilitarias con métodos estáticos: `NumberUtils` (para datos numéricos) y `StringUtils` (para cadenas y mapas).

---

## Descripción del proyecto

El proyecto contiene:

- **`NumberUtils`** – Operaciones sobre colecciones numéricas.
- **`StringUtils`** – Operaciones sobre colecciones de cadenas y mapas.
- **`Main`** – Clase de pruebas que ejecuta todos los métodos con casos normales y casos *edge*.

---

## Los 10 métodos

| # | Clase | Método | Descripción |
|---|-------|--------|-------------|
| 1 | `NumberUtils` | `multiplicarLista(lista, factor)` | Multiplica cada elemento de un `ArrayList<Integer>` por un factor usando `replaceAll()` + lambda. |
| 2 | `StringUtils` | `filtrarSelectivo(lista, letra, minLength)` | Elimina cadenas que inicien con cierta letra o sean más cortas que `minLength` usando `removeIf()`; detecta si alguna contiene "taco". |
| 3 | `StringUtils` | `convertirMayusculas(lista)` | Convierte una lista de palabras a mayúsculas con `Stream.map()` y retorna un nuevo `ArrayList`. |
| 4 | `NumberUtils` | `cuadradosUnicosPares(lista)` | Obtiene los cuadrados de los números pares únicos de un `ArrayList` usando `filter()`, `map()` y `Collectors.toSet()`. |
| 5 | `StringUtils` | `mapaLongitudes(palabras)` | Crea un `HashMap<String, Integer>` donde la clave es cada palabra y el valor su longitud, usando `Collectors.toMap()`. |
| 6 | `StringUtils` | `imprimirCatalogoConDescuento(inventario)` | Recorre un `HashMap<String, Double>` con `forEach()` + `BiConsumer` e imprime los precios con 10% de descuento. |
| 7 | `StringUtils` | `contarFrecuencias(palabras)` | Construye un mapa de frecuencias a partir de una lista de palabras usando `merge()` + lambda. |
| 8 | `StringUtils` | `clasificarPalabrasBajaFrecuencia(frecuencias, umbral)` | Filtra con `entrySet().stream()` las palabras cuya frecuencia es menor al umbral y las retorna en un `ArrayList`. |
| 9 | `StringUtils` | `deduplicarPalabras(frase, minLetras)` | Divide una frase, filtra palabras cortas, las convierte a minúsculas y las almacena en un `HashSet` (sin duplicados). |
| 10 | `StringUtils` | `limitarFrecuencias(frecuencias, maxN)` | Limita todas las frecuencias de un `HashMap` a un máximo de N usando `replaceAll()` + `BiFunction`. |

---

## Instrucciones de compilación y ejecución

### Requisitos
- **Java 11** o superior (probado con OpenJDK 21).
- No se requieren dependencias externas ni Maven/Gradle.



### Estructura del proyecto

```
java-collections-lambdas/
├── README.md
└── src/
    └── main/
        └── java/
            └── com/
                └── colecciones/
                    ├── NumberUtils.java   # Métodos 1 y 4
                    ├── StringUtils.java   # Métodos 2, 3, 5, 6, 7, 8, 9, 10
                    └── Main.java          # Clase de pruebas
```

---

## Ejemplo de salida

```
╔══════════════════════════════════════════════════════╗
║   JAVA COLLECTIONS & LAMBDAS — PRUEBAS COMPLETAS    ║
╚══════════════════════════════════════════════════════╝

╔══════════════════════════════════════════════════════╗
║  MÉTODO 1 · El Multiplicador (NumberUtils)           ║
╚══════════════════════════════════════════════════════╝

  ── Caso normal: factor 3 ──
  ANTES  : [1, 2, 3, 4, 5]
  DESPUÉS: [3, 6, 9, 12, 15]

  ── Caso normal: factor negativo (-1) ──
  ANTES  : [10, -5, 0, 7]
  DESPUÉS: [-10, 5, 0, -7]

  ── Caso edge: lista vacía ──
  ANTES  : []
  DESPUÉS: []

  ── Caso edge: lista nula (sin excepción) ──
  [OK] No se lanzó excepción con lista null.

...

  ── Caso normal: tope en 7 ──
  ANTES  : {kotlin=8, go=12, rust=5, python=3, java=15}
  DESPUÉS: {rust=5, python=3, java=7, kotlin=7, go=7}

╔══════════════════════════════════════════════════════╗
║   TODAS LAS PRUEBAS FINALIZARON CORRECTAMENTE ✓     ║
╚══════════════════════════════════════════════════════╝
```

---

## Conceptos clave utilizados

- `ArrayList.replaceAll()` con lambda `UnaryOperator`
- `ArrayList.removeIf()` con lambda `Predicate`
- `Stream.filter()`, `Stream.map()`, `Stream.distinct()`
- `Collectors.toList()`, `Collectors.toSet()`, `Collectors.toMap()`
- `HashMap.forEach()` con lambda `BiConsumer`
- `HashMap.merge()` con lambda `BiFunction`
- `HashMap.replaceAll()` con lambda `BiFunction`
- `Map.entrySet().stream()` para filtrar entradas
- Manejo de casos *edge*: listas/mapas vacíos y valores nulos
