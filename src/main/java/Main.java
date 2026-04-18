package com.colecciones;

import java.util.*;

/**
 * Clase Main de pruebas.
 * Demuestra todos los métodos de NumberUtils y StringUtils con casos normales,
 * casos edge (listas vacías, valores nulos, duplicados) y resultados visibles.
 */
public class Main {

    // ════════════════════════════════════════════════════════════
    // Helpers de presentación
    // ════════════════════════════════════════════════════════════

    private static void titulo(String texto) {
        System.out.println("\n╔══════════════════════════════════════════════════════╗");
        System.out.printf( "║  %-52s║%n", texto);
        System.out.println("╚══════════════════════════════════════════════════════╝");
    }

    private static void subtitulo(String texto) {
        System.out.println("\n  ── " + texto + " ──");
    }

    private static void antes(Object valor) {
        System.out.println("  ANTES  : " + valor);
    }

    private static void despues(Object valor) {
        System.out.println("  DESPUÉS: " + valor);
    }

    private static void resultado(Object valor) {
        System.out.println("  RESULT : " + valor);
    }

    // ════════════════════════════════════════════════════════════
    // MÉTODO 1 — El Multiplicador
    // ════════════════════════════════════════════════════════════
    private static void probarMultiplicador() {
        titulo("MÉTODO 1 · El Multiplicador (NumberUtils)");

        subtitulo("Caso normal: factor 3");
        ArrayList<Integer> lista = new ArrayList<>(Arrays.asList(1, 2, 3, 4, 5));
        antes(lista);
        com.colecciones.NumberUtils.multiplicarLista(lista, 3);
        despues(lista);

        subtitulo("Caso normal: factor negativo (-1)");
        ArrayList<Integer> lista2 = new ArrayList<>(Arrays.asList(10, -5, 0, 7));
        antes(lista2);
        com.colecciones.NumberUtils.multiplicarLista(lista2, -1);
        despues(lista2);

        subtitulo("Caso edge: lista vacía");
        ArrayList<Integer> vacia = new ArrayList<>();
        antes(vacia);
        com.colecciones.NumberUtils.multiplicarLista(vacia, 5);
        despues(vacia);

        subtitulo("Caso edge: lista nula (sin excepción)");
        com.colecciones.NumberUtils.multiplicarLista(null, 5);
        System.out.println("  [OK] No se lanzó excepción con lista null.");
    }

    // ════════════════════════════════════════════════════════════
    // MÉTODO 2 — El Filtro Selectivo
    // ════════════════════════════════════════════════════════════
    private static void probarFiltroSelectivo() {
        titulo("MÉTODO 2 · El Filtro Selectivo (StringUtils)");

        subtitulo("Caso normal: eliminar 'A' y palabras < 4 letras");
        ArrayList<String> lista = new ArrayList<>(Arrays.asList(
                "Aguacate", "banana", "taco", "kiwi", "Avocado", "mango", "Al"));
        antes(lista);
        boolean tieneTaco = StringUtils.filtrarSelectivo(lista, 'A', 4);
        despues(lista);
        System.out.println("  ¿Contenía 'taco'? → " + tieneTaco);

        subtitulo("Caso normal: eliminar 'M' y palabras < 5 letras");
        ArrayList<String> lista2 = new ArrayList<>(Arrays.asList(
                "manzana", "pera", "melon", "uva", "fresa", "mora"));
        antes(lista2);
        boolean tieneTaco2 = com.colecciones.StringUtils.filtrarSelectivo(lista2, 'M', 5);
        despues(lista2);
        System.out.println("  ¿Contenía 'taco'? → " + tieneTaco2);

        subtitulo("Caso edge: lista vacía");
        ArrayList<String> vacia = new ArrayList<>();
        boolean res = com.colecciones.StringUtils.filtrarSelectivo(vacia, 'A', 3);
        System.out.println("  Resultado con lista vacía → " + res);
    }

    // ════════════════════════════════════════════════════════════
    // MÉTODO 3 — Conversor de Mayúsculas
    // ════════════════════════════════════════════════════════════
    private static void probarConversorMayusculas() {
        titulo("MÉTODO 3 · Conversor de Mayúsculas (StringUtils)");

        subtitulo("Caso normal");
        ArrayList<String> lista = new ArrayList<>(Arrays.asList("java", "streams", "lambda", "colecciones"));
        antes(lista);
        ArrayList<String> resultado = StringUtils.convertirMayusculas(lista);
        resultado(resultado);
        System.out.println("  (Lista original no modificada): " + lista);

        subtitulo("Caso edge: lista vacía");
        resultado(StringUtils.convertirMayusculas(new ArrayList<>()));

        subtitulo("Caso edge: lista nula");
        resultado(StringUtils.convertirMayusculas(null));
    }

    // ════════════════════════════════════════════════════════════
    // MÉTODO 4 — Cuadrados Únicos
    // ════════════════════════════════════════════════════════════
    private static void probarCuadradosUnicos() {
        titulo("MÉTODO 4 · Cuadrados Únicos (NumberUtils)");

        subtitulo("Caso normal: con duplicados y mezcla par/impar");
        ArrayList<Integer> lista = new ArrayList<>(Arrays.asList(1, 2, 3, 4, 2, 6, 4, 7, 8, 6));
        antes(lista);
        HashSet<Integer> resultado = NumberUtils.cuadradosUnicosPares(lista);
        resultado(resultado);

        subtitulo("Caso edge: solo impares");
        ArrayList<Integer> soloImpares = new ArrayList<>(Arrays.asList(1, 3, 5, 7));
        antes(soloImpares);
        resultado(NumberUtils.cuadradosUnicosPares(soloImpares));

        subtitulo("Caso edge: lista vacía");
        resultado(NumberUtils.cuadradosUnicosPares(new ArrayList<>()));
    }

    // ════════════════════════════════════════════════════════════
    // MÉTODO 5 — Mapa de Longitudes
    // ════════════════════════════════════════════════════════════
    private static void probarMapaLongitudes() {
        titulo("MÉTODO 5 · Mapa de Longitudes (StringUtils)");

        subtitulo("Caso normal");
        ArrayList<String> palabras = new ArrayList<>(Arrays.asList("casa", "perro", "sol", "computadora", "java"));
        antes(palabras);
        resultado(StringUtils.mapaLongitudes(palabras));

        subtitulo("Caso edge: lista vacía");
        resultado(StringUtils.mapaLongitudes(new ArrayList<>()));

        subtitulo("Caso edge: palabras duplicadas (conserva primera)");
        ArrayList<String> conDups = new ArrayList<>(Arrays.asList("hola", "hola", "mundo"));
        antes(conDups);
        resultado(StringUtils.mapaLongitudes(conDups));
    }

    // ════════════════════════════════════════════════════════════
    // MÉTODO 6 — Modificador de Inventario
    // ════════════════════════════════════════════════════════════
    private static void probarModificadorInventario() {
        titulo("MÉTODO 6 · Modificador de Inventario (StringUtils)");

        HashMap<String, Double> inventario = new HashMap<>();
        inventario.put("Laptop", 15000.00);
        inventario.put("Teclado", 850.00);
        inventario.put("Monitor", 4200.00);
        inventario.put("Mouse", 350.00);
        inventario.put("Audífonos", 1200.00);

        System.out.println("  Inventario original: " + inventario);
        StringUtils.imprimirCatalogoConDescuento(inventario);
        System.out.println("  (Inventario original sin cambios): " + inventario);

        subtitulo("Caso edge: inventario vacío");
        StringUtils.imprimirCatalogoConDescuento(new HashMap<>());
    }

    // ════════════════════════════════════════════════════════════
    // MÉTODO 7 — Contador de Frecuencias
    // ════════════════════════════════════════════════════════════
    private static void probarContadorFrecuencias() {
        titulo("MÉTODO 7 · Contador de Frecuencias (StringUtils)");

        subtitulo("Caso normal");
        ArrayList<String> palabras = new ArrayList<>(Arrays.asList(
                "gato", "perro", "gato", "pez", "perro", "gato", "loro", "pez", "perro"));
        antes(palabras);
        resultado(StringUtils.contarFrecuencias(palabras));

        subtitulo("Caso edge: lista vacía");
        resultado(StringUtils.contarFrecuencias(new ArrayList<>()));

        subtitulo("Caso edge: todos distintos");
        ArrayList<String> todos = new ArrayList<>(Arrays.asList("a", "b", "c", "d"));
        resultado(StringUtils.contarFrecuencias(todos));
    }

    // ════════════════════════════════════════════════════════════
    // MÉTODO 8 — Clasificador de Palabras
    // ════════════════════════════════════════════════════════════
    private static void probarClasificadorPalabras() {
        titulo("MÉTODO 8 · Clasificador de Palabras (StringUtils)");

        HashMap<String, Integer> frecuencias = new HashMap<>();
        frecuencias.put("java", 10);
        frecuencias.put("python", 3);
        frecuencias.put("kotlin", 1);
        frecuencias.put("rust", 7);
        frecuencias.put("go", 2);

        subtitulo("Caso normal: frecuencia < 5");
        System.out.println("  Mapa: " + frecuencias);
        resultado("Palabras con frecuencia < 5: " +
                StringUtils.clasificarPalabrasBajaFrecuencia(frecuencias, 5));

        subtitulo("Caso edge: umbral 0 (ninguna palabra cumple)");
        resultado(StringUtils.clasificarPalabrasBajaFrecuencia(frecuencias, 0));

        subtitulo("Caso edge: umbral muy alto (todas las palabras)");
        resultado(StringUtils.clasificarPalabrasBajaFrecuencia(frecuencias, 100));

        subtitulo("Caso edge: mapa vacío");
        resultado(StringUtils.clasificarPalabrasBajaFrecuencia(new HashMap<>(), 5));
    }

    // ════════════════════════════════════════════════════════════
    // MÉTODO 9 — Deduplicación de Palabras
    // ════════════════════════════════════════════════════════════
    private static void probarDeduplicacion() {
        titulo("MÉTODO 9 · Deduplicación de Palabras (StringUtils)");

        subtitulo("Caso normal: frase con repeticiones, minLetras=4");
        String frase = "el gato y el perro y el pez y el gato son animales animales";
        System.out.println("  Frase  : \"" + frase + "\"");
        System.out.println("  minLetras = 4");
        resultado(StringUtils.deduplicarPalabras(frase, 4));

        subtitulo("Caso edge: frase vacía");
        resultado(StringUtils.deduplicarPalabras("", 3));

        subtitulo("Caso edge: todas las palabras son muy cortas");
        resultado(StringUtils.deduplicarPalabras("a bb ccc", 5));

        subtitulo("Caso edge: frase nula");
        resultado(StringUtils.deduplicarPalabras(null, 3));
    }

    // ════════════════════════════════════════════════════════════
    // MÉTODO 10 — El Tope de Frecuencias
    // ════════════════════════════════════════════════════════════
    private static void probarTopeFrecuencias() {
        titulo("MÉTODO 10 · El Tope de Frecuencias (StringUtils)");

        HashMap<String, Integer> frecuencias = new HashMap<>();
        frecuencias.put("java", 15);
        frecuencias.put("python", 3);
        frecuencias.put("kotlin", 8);
        frecuencias.put("rust", 5);
        frecuencias.put("go", 12);

        subtitulo("Caso normal: tope en 7");
        antes(new HashMap<>(frecuencias));
        StringUtils.limitarFrecuencias(frecuencias, 7);
        despues(frecuencias);

        subtitulo("Caso edge: tope en 0 (todo queda en 0)");
        HashMap<String, Integer> map2 = new HashMap<>(Map.of("a", 5, "b", 3, "c", 1));
        antes(map2);
        StringUtils.limitarFrecuencias(map2, 0);
        despues(map2);

        subtitulo("Caso edge: mapa vacío");
        StringUtils.limitarFrecuencias(new HashMap<>(), 10);
        System.out.println("  [OK] No se lanzó excepción con mapa vacío.");

        subtitulo("Caso edge: mapa nulo");
        StringUtils.limitarFrecuencias(null, 10);
        System.out.println("  [OK] No se lanzó excepción con mapa null.");
    }

    // ════════════════════════════════════════════════════════════
    // PUNTO DE ENTRADA
    // ════════════════════════════════════════════════════════════
    public static void main(String[] args) {
        System.out.println("╔══════════════════════════════════════════════════════╗");
        System.out.println("║   JAVA COLLECTIONS & LAMBDAS — PRUEBAS COMPLETAS    ║");
        System.out.println("╚══════════════════════════════════════════════════════╝");

        probarMultiplicador();
        probarFiltroSelectivo();
        probarConversorMayusculas();
        probarCuadradosUnicos();
        probarMapaLongitudes();
        probarModificadorInventario();
        probarContadorFrecuencias();
        probarClasificadorPalabras();
        probarDeduplicacion();
        probarTopeFrecuencias();

        System.out.println("\n╔══════════════════════════════════════════════════════╗");
        System.out.println("║   TODAS LAS PRUEBAS FINALIZARON CORRECTAMENTE ✓     ║");
        System.out.println("╚══════════════════════════════════════════════════════╝\n");
    }
}
