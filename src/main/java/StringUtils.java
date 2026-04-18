package com.colecciones;

import java.util.*;
import java.util.stream.*;

/**
 * Clase utilitaria para operaciones con colecciones de cadenas y mapas.
 * Contiene únicamente métodos estáticos.
 */
public class StringUtils {

    // ─────────────────────────────────────────────────────────────
    // Método 2: El Filtro Selectivo (ArrayList)
    // ─────────────────────────────────────────────────────────────

    /**
     * Elimina de un ArrayList<String> todas las cadenas que:
     *   - Comiencen con la letra indicada (sin distinguir mayúsculas/minúsculas), O
     *   - Tengan una longitud menor a minLength.
     * Además informa si alguna cadena contiene la palabra "taco".
     *
     * @param lista     Lista de cadenas a filtrar in-place.
     * @param letra     Carácter inicial que provoca eliminación.
     * @param minLength Longitud mínima; cadenas más cortas son eliminadas.
     * @return true si alguna cadena en la lista ORIGINAL contiene "taco".
     */
    public static boolean filtrarSelectivo(ArrayList<String> lista, char letra, int minLength) {
        if (lista == null || lista.isEmpty()) return false;

        boolean tieneTaco = lista.stream()
                .anyMatch(s -> s != null && s.toLowerCase().contains("taco"));

        lista.removeIf(s -> s == null
                || Character.toLowerCase(s.charAt(0)) == Character.toLowerCase(letra)
                || s.length() < minLength);

        return tieneTaco;
    }

    // ─────────────────────────────────────────────────────────────
    // Método 3: Conversor de Mayúsculas (ArrayList)
    // ─────────────────────────────────────────────────────────────

    /**
     * Convierte una lista de palabras a mayúsculas usando Stream y map(),
     * y recolecta los resultados en un nuevo ArrayList.
     *
     * @param lista Lista de cadenas original (no se modifica).
     * @return Nuevo ArrayList con todas las cadenas en mayúsculas.
     */
    public static ArrayList<String> convertirMayusculas(ArrayList<String> lista) {
        if (lista == null || lista.isEmpty()) return new ArrayList<>();
        return lista.stream()
                .map(s -> s == null ? null : s.toUpperCase())
                .collect(Collectors.toCollection(ArrayList::new));
    }

    // ─────────────────────────────────────────────────────────────
    // Método 5: Mapa de Longitudes (HashMap)
    // ─────────────────────────────────────────────────────────────

    /**
     * Dado un ArrayList<String>, crea un HashMap<String, Integer> donde la
     * clave es cada palabra y el valor es su longitud.
     * Usa Collectors.toMap(); en caso de claves duplicadas conserva la primera.
     *
     * @param palabras Lista de palabras.
     * @return Mapa palabra → longitud.
     */
    public static HashMap<String, Integer> mapaLongitudes(ArrayList<String> palabras) {
        if (palabras == null || palabras.isEmpty()) return new HashMap<>();
        return palabras.stream()
                .filter(Objects::nonNull)
                .collect(Collectors.toMap(
                        s -> s,
                        String::length,
                        (existente, nuevo) -> existente,
                        HashMap::new
                ));
    }

    // ─────────────────────────────────────────────────────────────
    // Método 6: Modificador de Inventario (HashMap)
    // ─────────────────────────────────────────────────────────────

    /**
     * Imprime un catálogo aplicando un descuento del 10% a cada precio,
     * usando forEach() con una lambda BiConsumer.
     * El mapa original NO se modifica.
     *
     * @param inventario HashMap<String, Double> con producto → precio original.
     */
    public static void imprimirCatalogoConDescuento(HashMap<String, Double> inventario) {
        if (inventario == null || inventario.isEmpty()) {
            System.out.println("  (Inventario vacío)");
            return;
        }
        System.out.println("  ┌─────────────────────────────────────────────┐");
        System.out.println("  │          CATÁLOGO CON 10% DE DESCUENTO      │");
        System.out.println("  ├──────────────────────┬──────────┬────────────┤");
        System.out.printf("  │ %-20s │ %-8s │ %-10s │%n", "Producto", "Original", "Precio");
        System.out.println("  ├──────────────────────┼──────────┼────────────┤");
        inventario.forEach((producto, precio) ->
                System.out.printf("  │ %-20s │ $%-7.2f │ $%-9.2f │%n",
                        producto, precio, precio * 0.90));
        System.out.println("  └──────────────────────┴──────────┴────────────┘");
    }

    // ─────────────────────────────────────────────────────────────
    // Método 7: Contador de Frecuencias (HashMap)
    // ─────────────────────────────────────────────────────────────

    /**
     * Construye un mapa de frecuencias a partir de un ArrayList<String> con
     * repeticiones, usando merge() con una lambda.
     *
     * @param palabras Lista de palabras (puede tener repeticiones).
     * @return HashMap<String, Integer> con palabra → cantidad de apariciones.
     */
    public static HashMap<String, Integer> contarFrecuencias(ArrayList<String> palabras) {
        HashMap<String, Integer> frecuencias = new HashMap<>();
        if (palabras == null || palabras.isEmpty()) return frecuencias;
        palabras.stream()
                .filter(Objects::nonNull)
                .forEach(p -> frecuencias.merge(p, 1, Integer::sum));
        return frecuencias;
    }

    // ─────────────────────────────────────────────────────────────
    // Método 8: Clasificador de Palabras (HashMap)
    // ─────────────────────────────────────────────────────────────

    /**
     * Dado un HashMap<String, Integer> de palabras y sus frecuencias,
     * filtra las palabras cuya frecuencia es MENOR que el umbral dado
     * y las retorna en un ArrayList.
     *
     * @param frecuencias Mapa palabra → frecuencia.
     * @param umbral      Frecuencia mínima exclusiva (se excluyen las mayores o iguales).
     * @return ArrayList con las palabras de frecuencia menor al umbral.
     */
    public static ArrayList<String> clasificarPalabrasBajaFrecuencia(
            HashMap<String, Integer> frecuencias, int umbral) {
        if (frecuencias == null || frecuencias.isEmpty()) return new ArrayList<>();
        return frecuencias.entrySet().stream()
                .filter(e -> e.getValue() < umbral)
                .map(Map.Entry::getKey)
                .collect(Collectors.toCollection(ArrayList::new));
    }

    // ─────────────────────────────────────────────────────────────
    // Método 9: Deduplicación de Palabras (HashSet)
    // ─────────────────────────────────────────────────────────────

    /**
     * Toma una frase, la divide en palabras, filtra las de longitud menor a
     * minLetras, las convierte a minúsculas y las almacena en un HashSet
     * para garantizar unicidad.
     *
     * @param frase     Cadena con una o más palabras separadas por espacios.
     * @param minLetras Longitud mínima de las palabras a conservar.
     * @return HashSet<String> con las palabras únicas filtradas en minúsculas.
     */
    public static HashSet<String> deduplicarPalabras(String frase, int minLetras) {
        if (frase == null || frase.isBlank()) return new HashSet<>();
        return Arrays.stream(frase.trim().split("\\s+"))
                .filter(p -> p.length() >= minLetras)
                .map(String::toLowerCase)
                .collect(Collectors.toCollection(HashSet::new));
    }

    // ─────────────────────────────────────────────────────────────
    // Método 10: El Tope de Frecuencias (HashMap)
    // ─────────────────────────────────────────────────────────────

    /**
     * Limita todas las frecuencias de un HashMap<String, Integer> a un máximo
     * de N usando replaceAll() con una lambda BiFunction.
     * Modifica el mapa in-place.
     *
     * @param frecuencias Mapa palabra → frecuencia a modificar.
     * @param maxN        Valor máximo permitido para cualquier frecuencia.
     */
    public static void limitarFrecuencias(HashMap<String, Integer> frecuencias, int maxN) {
        if (frecuencias == null || frecuencias.isEmpty()) return;
        frecuencias.replaceAll((palabra, freq) -> Math.min(freq, maxN));
    }
}
