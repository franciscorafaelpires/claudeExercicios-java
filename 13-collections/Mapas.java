/**
 * Exercício: Map - HashMap e TreeMap
 *
 * CONCEITOS APRENDIDOS:
 * - HashMap: sem ordem garantida, mais rápido
 * - TreeMap: ordenado por chave, mais lento
 * - put, get, containsKey, remove
 * - Iterar sobre mapas
 *
 * INSTRUCOES:
 * 1. Compile: javac Mapas.java
 * 2. Execute: java Mapas
 */

import java.util.*;

public class Mapas {
    public static void main(String[] args) {
        System.out.println("=== Trabalhando com Maps ===\n");

        // ================================================
        // HASHMAP
        // ================================================
        System.out.println("--- HashMap ---");
        Map<String, Integer> hashMap = new HashMap<>();
        hashMap.put("SP", 12000000);
        hashMap.put("RJ", 17000000);
        hashMap.put("MG", 21000000);
        hashMap.put("BA", 15000000);

        System.out.println("HashMap: " + hashMap);
        System.out.println("Capacidade: " + hashMap.size());
        System.out.println("População SP: " + hashMap.get("SP"));
        System.out.println("Contém 'RJ'? " + hashMap.containsKey("RJ"));

        hashMap.remove("BA");
        System.out.println("Após remover BA: " + hashMap);

        // ================================================
        // TREEMAP (ordenado)
        // ================================================
        System.out.println("\n--- TreeMap ---");
        Map<String, Integer> treeMap = new TreeMap<>();
        treeMap.put("SP", 12000000);
        treeMap.put("RJ", 17000000);
        treeMap.put("MG", 21000000);
        treeMap.put("BA", 15000000);

        System.out.println("TreeMap: " + treeMap);
        System.out.println("Primeira chave: " + treeMap.firstKey());
        System.out.println("Última chave: " + treeMap.lastKey());

        // ================================================
        // ITERAR SOBRE MAP
        // ================================================
        System.out.println("\n--- Iteração ---");
        Map<String, Double> produtos = new HashMap<>();
        produtos.put("Notebook", 2500.0);
        produtos.put("Mouse", 89.0);
        produtos.put("Teclado", 150.0);
        produtos.put("Monitor", 1200.0);

        System.out.println("entrySet():");
        for (Map.Entry<String, Double> entry : produtos.entrySet()) {
            System.out.println("  " + entry.getKey() + ": R$" + entry.getValue());
        }

        System.out.println("\nkeySet():");
        for (String key : produtos.keySet()) {
            System.out.println("  " + key);
        }

        System.out.println("\nvalues():");
        for (Double value : produtos.values()) {
            System.out.println("  R$" + value);
        }

        // ================================================
        // COMPUTE E MERGE
        // ================================================
        System.out.println("\n--- Compute e Merge ---");
        Map<String, Integer> estoque = new HashMap<>();
        estoque.put("Camisa", 10);
        estoque.put("Calça", 5);

        estoque.compute("Camisa", (k, v) -> v == null ? 1 : v + 5);
        System.out.println("Após compute: " + estoque);

        estoque.merge("Calça", 3, Integer::sum);
        System.out.println("Após merge: " + estoque);
    }
}

/**
 * SAÍDA ESPERADA:
 * === Trabalhando com Maps ===
 *
 * --- HashMap ---
 * HashMap: {SP=12000000, RJ=17000000, MG=21000000, BA=15000000}
 * Capacidade: 4
 * População SP: 12000000
 * Contém 'RJ'? true
 * Após remover BA: {SP=12000000, RJ=17000000, MG=21000000}
 *
 * --- TreeMap ---
 * TreeMap: {BA=15000000, MG=21000000, RJ=17000000, SP=12000000}
 * Primeira chave: BA
 * Última chave: SP
 *
 * --- Iteração ---
 * entrySet():
 *   Notebook: R$2500.0
 *   Mouse: R$89.0
 *   Teclado: R$150.0
 *   Monitor: R$1200.0
 *
 * --- Compute e Merge ---
 * Após compute: {Camisa=15, Calça=5}
 * Após merge: {Camisa=15, Calça=8}
 */
