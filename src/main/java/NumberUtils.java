package com.colecciones;

import java.util.*;
import java.util.stream.*;

/**
 * Clase utilitaria para operaciones con colecciones numéricas.
 * Contiene únicamente métodos estáticos.
 */
public class NumberUtils {

    // ─────────────────────────────────────────────────────────────
    // Método 1: El Multiplicador (ArrayList)
    // ─────────────────────────────────────────────────────────────

    /**
     * Multiplica cada elemento de un ArrayList<Integer> por un factor dado,
     * utilizando replaceAll() con una expresión lambda.
     *
     * @param lista  Lista de enteros a modificar in-place.
     * @param factor Factor por el cual se multiplica cada elemento.
     */
    public static void multiplicarLista(ArrayList<Integer> lista, int factor) {
        if (lista == null || lista.isEmpty()) return;
        lista.replaceAll(n -> n * factor);
    }

    // ─────────────────────────────────────────────────────────────
    // Método 4: Cuadrados Únicos (HashSet)
    // ─────────────────────────────────────────────────────────────

    /**
     * Dado un ArrayList<Integer> con posibles duplicados, devuelve un HashSet
     * con los cuadrados de los números pares únicos de la lista.
     * Usa filter(), map() y Collectors.toSet().
     *
     * @param lista Lista de enteros (puede contener duplicados).
     * @return HashSet con los cuadrados de los números pares únicos.
     */
    public static HashSet<Integer> cuadradosUnicosPares(ArrayList<Integer> lista) {
        if (lista == null || lista.isEmpty()) return new HashSet<>();
        return lista.stream()
                .distinct()
                .filter(n -> n % 2 == 0)
                .map(n -> n * n)
                .collect(Collectors.toCollection(HashSet::new));
    }
}
