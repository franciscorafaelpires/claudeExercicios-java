/**
 * Exercício: List, Set e Map - Diferenças e Uso
 *
 * CONCEITOS APRENDIDOS:
 * - List: permite duplicatas, mantém ordem
 * - Set: não permite duplicatas, sem ordem garantida
 * - Map: pares chave-valor, chaves únicas
 * - Quando usar cada um
 *
 * INSTRUCOES:
 * 1. Compile: javac ColecoesDiferencas.java
 * 2. Execute: java ColecoesDiferencas
 */

import java.util.*;

public class ColecoesDiferencas {
    public static void main(String[] args) {
        System.out.println("=== List vs Set vs Map ===\n");

        // ================================================
        // LIST - permite duplicatas, mantém ordem
        // ================================================
        System.out.println("--- LIST (ArrayList) ---");
        List<String> listaNomes = new ArrayList<>();
        listaNomes.add("Ana");
        listaNomes.add("Bruno");
        listaNomes.add("Ana"); // duplicado
        listaNomes.add("Carlos");
        System.out.println("Lista: " + listaNomes);
        System.out.println("Tamanho: " + listaNomes.size());
        System.out.println("Primeiro: " + listaNomes.get(0));
        System.out.println("Contém 'Ana'? " + listaNomes.contains("Ana"));

        // ================================================
        // SET - não permite duplicatas
        // ================================================
        System.out.println("\n--- SET (HashSet) ---");
        Set<String> setNomes = new HashSet<>();
        setNomes.add("Ana");
        setNomes.add("Bruno");
        setNomes.add("Ana"); // ignorado
        setNomes.add("Carlos");
        System.out.println("Set: " + setNomes);
        System.out.println("Tamanho: " + setNomes.size()); // 3, não 4!
        System.out.println("Contém 'Ana'? " + setNomes.contains("Ana"));

        // ================================================
        // MAP - pares chave-valor
        // ================================================
        System.out.println("\n--- MAP (HashMap) ---");
        Map<String, Integer> mapIdades = new HashMap<>();
        mapIdades.put("Ana", 25);
        mapIdades.put("Bruno", 30);
        mapIdades.put("Carlos", 28);
        mapIdades.put("Ana", 26); // atualiza
        System.out.println("Map: " + mapIdades);
        System.out.println("Tamanho: " + mapIdades.size()); // 3
        System.out.println("Idade da Ana: " + mapIdades.get("Ana")); // 26
        System.out.println("Contém chave 'Bruno'? " + mapIdades.containsKey("Bruno"));
        System.out.println("Valores: " + mapIdades.values());

        // ================================================
        // COMPARAÇÃO PRÁTICA
        // ================================================
        System.out.println("\n--- Comparação Prática ---");
        System.out.println("LIST - Para quando a ordem e duplicatas importam");
        System.out.println("SET - Para coleção única sem duplicatas");
        System.out.println("MAP - Para associar chave a um valor");
    }
}

/**
 * SAÍDA ESPERADA:
 * === List vs Set vs Map ===
 *
 * --- LIST (ArrayList) ---
 * Lista: [Ana, Bruno, Ana, Carlos]
 * Tamanho: 4
 * Primeiro: Ana
 * Contém 'Ana'? true
 *
 * --- SET (HashSet) ---
 * Set: [Ana, Bruno, Carlos]
 * Tamanho: 3
 * Contém 'Ana'? true
 *
 * --- MAP (HashMap) ---
 * Map: {Ana=26, Bruno=30, Carlos=28}
 * Tamanho: 3
 * Idade da Ana: 26
 * Contém chave 'Bruno'? true
 * Valores: [26, 30, 28]
 */
