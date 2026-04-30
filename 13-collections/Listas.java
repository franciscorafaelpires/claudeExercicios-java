/**
 * Exercício: List - ArrayList e LinkedList
 *
 * CONCEITOS APRENDIDOS:
 * - ArrayList: acesso rápido, inserção lenta no meio
 * - LinkedList: inserção rápida, acesso lento
 * - Métodos principais: add, get, remove, set
 * - Iterar sobre listas
 *
 * INSTRUCOES:
 * 1. Compile: javac Listas.java
 * 2. Execute: java Listas
 */

import java.util.*;

public class Listas {
    public static void main(String[] args) {
        System.out.println("=== Trabalhando com Listas ===\n");

        // ================================================
        // ARRAYLIST
        // ================================================
        System.out.println("--- ArrayList ---");
        List<String> arrayList = new ArrayList<>();
        arrayList.add("Uva");
        arrayList.add("Maçã");
        arrayList.add("Banana");
        System.out.println("ArrayList: " + arrayList);

        arrayList.add(1, "Laranja"); // inserir no meio
        System.out.println("Após inserir Laranja na posição 1: " + arrayList);

        System.out.println("Elemento na posição 2: " + arrayList.get(2));

        arrayList.set(2, "Manga"); // substituir
        System.out.println("Após substituir posição 2: " + arrayList);

        arrayList.remove(1); // remover por índice
        System.out.println("Após remover posição 1: " + arrayList);

        arrayList.remove("Maçã"); // remover por valor
        System.out.println("Após remover 'Maçã': " + arrayList);

        // ================================================
        // LINKEDLIST
        // ================================================
        System.out.println("\n--- LinkedList ---");
        List<Integer> linkedList = new LinkedList<>();
        linkedList.add(10);
        linkedList.add(20);
        linkedList.add(30);
        System.out.println("LinkedList: " + linkedList);

        // ================================================
        // ITERAÇÃO
        // ================================================
        System.out.println("\n--- Iteração ---");
        List<String> fruits = Arrays.asList("Maçã", "Banana", "Uva", "Laranja");

        System.out.println("For-each:");
        for (String f : fruits) {
            System.out.print(f + " ");
        }

        System.out.println("\n\nFor i:");
        for (int i = 0; i < fruits.size(); i++) {
            System.out.println(i + ": " + fruits.get(i));
        }

        System.out.println("\nIterator:");
        Iterator<String> it = fruits.iterator();
        while (it.hasNext()) {
            String f = it.next();
            System.out.print(f + " ");
        }

        System.out.println("\n\nStreams:");
        fruits.stream()
            .filter(f -> f.startsWith("B"))
            .forEach(System.out::println);

        // ================================================
        // OPERAÇÕES ÚTEIS
        // ================================================
        System.out.println("\n--- Operações Úteis ---");
        List<Integer> nums = new ArrayList<>(Arrays.asList(1, 2, 3, 4, 5));
        System.out.println("Lista: " + nums);
        System.out.println("size(): " + nums.size());
        System.out.println("isEmpty(): " + nums.isEmpty());
        System.out.println("contains(3): " + nums.contains(3));
        System.out.println("indexOf(4): " + nums.indexOf(4));

        Collections.reverse(nums);
        System.out.println("Reversed: " + nums);

        Collections.shuffle(nums);
        System.out.println("Shuffled: " + nums);
    }
}

/**
 * SAÍDA ESPERADA:
 * === Trabalhando com Listas ===
 *
 * --- ArrayList ---
 * ArrayList: [Uva, Maçã, Banana]
 * Após inserir Laranja na posição 1: [Uva, Laranja, Maçã, Banana]
 * Elemento na posição 2: Maçã
 * Após substituir posição 2: [Uva, Laranja, Manga, Banana]
 * Após remover posição 1: [Uva, Manga, Banana]
 * Após remover 'Maçã': [Uva, Manga, Banana]
 *
 * --- LinkedList ---
 * LinkedList: [10, 20, 30]
 *
 * --- Iteração ---
 * For-each: Maçã Banana Uva Laranja
 *
 * For i:
 * 0: Maçã
 * 1: Banana
 * 2: Uva
 * 3: Laranja
 *
 * Streams:
 * Banana
 *
 * --- Operações Úteis ---
 * Lista: [1, 2, 3, 4, 5]
 * size(): 5
 * isEmpty(): false
 * contains(3): true
 * indexOf(4): 3
 * Reversed: [5, 4, 3, 2, 1]
 * Shuffled: [3, 1, 5, 2, 4]
 */
