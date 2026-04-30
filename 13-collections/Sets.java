/**
 * Exercício: Set - HashSet e TreeSet
 *
 * CONCEITOS APRENDIDOS:
 * - HashSet: sem ordem, mais rápido
 * - TreeSet: ordenado, mais lento
 * - LinkedHashSet: mantém ordem de inserção
 * - Operações de conjuntos: union, intersection
 *
 * INSTRUCOES:
 * 1. Compile: javac Sets.java
 * 2. Execute: java Sets
 */

import java.util.*;

public class Sets {
    public static void main(String[] args) {
        System.out.println("=== Trabalhando com Sets ===\n");

        // ================================================
        // HASHSET
        // ================================================
        System.out.println("--- HashSet ---");
        Set<String> hashSet = new HashSet<>();
        hashSet.add("Maçã");
        hashSet.add("Banana");
        hashSet.add("Uva");
        hashSet.add("Maçã"); // duplicado ignorado

        System.out.println("HashSet: " + hashSet);
        System.out.println("Tamanho: " + hashSet.size()); // 3

        // ================================================
        // TREESET (ordenado)
        // ================================================
        System.out.println("\n--- TreeSet ---");
        Set<String> treeSet = new TreeSet<>();
        treeSet.add("Maçã");
        treeSet.add("Banana");
        treeSet.add("Uva");
        treeSet.add("Maçã");

        System.out.println("TreeSet: " + treeSet);
        System.out.println("Primeiro: " + treeSet.first());
        System.out.println("Último: " + treeSet.last());

        // ================================================
        // LINKEDHASHSET (ordem de inserção)
        // ================================================
        System.out.println("\n--- LinkedHashSet ---");
        Set<String> linkedSet = new LinkedHashSet<>();
        linkedSet.add("Maçã");
        linkedSet.add("Banana");
        linkedSet.add("Uva");
        linkedSet.add("Maçã");

        System.out.println("LinkedHashSet: " + linkedSet);

        // ================================================
        // OPERAÇÕES DE CONJUNTOS
        // ================================================
        System.out.println("\n--- Operações de Conjuntos ---");
        Set<Integer> setA = new HashSet<>(Arrays.asList(1, 2, 3, 4, 5));
        Set<Integer> setB = new HashSet<>(Arrays.asList(4, 5, 6, 7, 8));

        System.out.println("A: " + setA);
        System.out.println("B: " + setB);

        // União
        Set<Integer> union = new HashSet<>(setA);
        union.addAll(setB);
        System.out.println("União (A ∪ B): " + union);

        // Interseção
        Set<Integer> intersection = new HashSet<>(setA);
        intersection.retainAll(setB);
        System.out.println("Interseção (A ∩ B): " + intersection);

        // Diferença
        Set<Integer> difference = new HashSet<>(setA);
        difference.removeAll(setB);
        System.out.println("Diferença (A - B): " + difference);

        // ================================================
        // CONTÉM SUBSET
        // ================================================
        System.out.println("\n--- Verificações ---");
        Set<Integer> subset = new HashSet<>(Arrays.asList(1, 2));
        System.out.println("A contém {1, 2}? " + setA.containsAll(subset));
        System.out.println("A contém {1, 6}? " + setA.containsAll(Arrays.asList(1, 6)));
    }
}

/**
 * SAÍDA ESPERADA:
 * === Trabalhando com Sets ===
 *
 * --- HashSet ---
 * HashSet: [Uva, Maçã, Banana]
 * Tamanho: 3
 *
 * --- TreeSet ---
 * TreeSet: [Banana, Maçã, Uva]
 * Primeiro: Banana
 * Último: Uva
 *
 * --- LinkedHashSet ---
 * LinkedHashSet: [Maçã, Banana, Uva]
 *
 * --- Operações de Conjuntos ---
 * A: [1, 2, 3, 4, 5]
 * B: [4, 5, 6, 7, 8]
 * União (A ∪ B): [1, 2, 3, 4, 5, 6, 7, 8]
 * Interseção (A ∩ B): [4, 5]
 * Diferença (A - B): [1, 2, 3]
 *
 * --- Verificações ---
 * A contém {1, 2}? true
 * A contém {1, 6}? false
 */
