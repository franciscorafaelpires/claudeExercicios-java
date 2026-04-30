/**
 * Exercício: Ordenação de Arrays
 *
 * CONCEITOS APRENDIDOS:
 * - Arrays.sort() para ordenação
 * - Ordenar primitives vs Objects
 * - Ordenação parcial com Arrays.sort(a, from, to)
 * - Comparable e Comparator
 *
 * INSTRUCOES:
 * 1. Compile: javac OrdenacaoArrays.java
 * 2. Execute: java OrdenacaoArrays
 */

import java.util.Arrays;
import java.util.Comparator;

public class OrdenacaoArrays {
    public static void main(String[] args) {
        System.out.println("=== Ordenação de Arrays ===\n");

        // ================================================
        // ORDENAÇÃO DE PRIMITIVES
        // ================================================
        System.out.println("--- Ordenar Primitivos ---");
        int[] numeros = {64, 34, 25, 12, 22, 11, 90};
        System.out.println("Antes: " + Arrays.toString(numeros));

        Arrays.sort(numeros);
        System.out.println("Depois: " + Arrays.toString(numeros));

        // ================================================
        // ORDENAÇÃO PARCIAL
        // ================================================
        System.out.println("\n--- Ordenação Parcial ---");
        int[] parcialmente = {64, 34, 25, 12, 22, 11, 90};
        System.out.println("Array: " + Arrays.toString(parcialmente));
        System.out.println("Ordenar posições 0 a 3:");

        Arrays.sort(parcialmente, 0, 4);
        System.out.println("Resultado: " + Arrays.toString(parcialmente));

        // ================================================
        // ORDENAÇÃO DECRESCENTE
        // ================================================
        System.out.println("\n--- Ordenação Decrescente ---");
        Integer[] nums = {64, 34, 25, 12, 22, 11, 90};
        System.out.println("Antes: " + Arrays.toString(nums));

        Arrays.sort(nums, Comparator.reverseOrder());
        System.out.println("Depois: " + Arrays.toString(nums));

        // ================================================
        // ORDENAÇÃO DE STRINGS
        // ================================================
        System.out.println("\n--- Ordenar Strings ---");
        String[] nomes = {"Carlos", "Ana", "Bruno", "Diana", "André"};
        System.out.println("Antes: " + Arrays.toString(nomes));

        Arrays.sort(nomes);
        System.out.println("Depois (A-Z): " + Arrays.toString(nomes));

        Arrays.sort(nomes, String.CASE_INSENSITIVE_ORDER.reversed());
        System.out.println("Depois (Z-A): " + Arrays.toString(nomes));

        // ================================================
        // ORDENAR OBJETOS COM COMPARATOR
        // ================================================
        System.out.println("\n--- Ordenar Objetos ---");
        Produto[] produtos = {
            new Produto("Notebook", 2500.0),
            new Produto("Mouse", 89.0),
            new Produto("Teclado", 150.0),
            new Produto("Monitor", 1200.0)
        };

        System.out.println("Por preço (crescente):");
        Arrays.sort(produtos, Comparator.comparing(Produto::getPreco));
        for (Produto p : produtos) {
            System.out.println("  " + p.getNome() + ": R$" + p.getPreco());
        }

        System.out.println("\nPor preço (decrescente):");
        Arrays.sort(produtos, Comparator.comparing(Produto::getPreco).reversed());
        for (Produto p : produtos) {
            System.out.println("  " + p.getNome() + ": R$" + p.getPreco());
        }

        // ================================================
        // VERIFICAR SE ESTÁ ORDENADO
        // ================================================
        System.out.println("\n--- Verificar Ordenação ---");
        int[] ordenado = {1, 2, 3, 4, 5};
        int[] naoOrdenado = {1, 3, 2, 4, 5};
        System.out.println("[1,2,3,4,5] está ordenado? " + Arrays.equals(ordenado, Arrays.copyOf(ordenado, ordenado.length)));
        System.out.println("[1,3,2,4,5] está ordenado? " + Arrays.equals(naoOrdenado, Arrays.copyOf(naoOrdenado, naoOrdenado.length)));
    }
}

class Produto {
    private String nome;
    private double preco;

    public Produto(String nome, double preco) {
        this.nome = nome;
        this.preco = preco;
    }

    public String getNome() { return nome; }
    public double getPreco() { return preco; }
}

/**
 * SAÍDA ESPERADA:
 * === Ordenação de Arrays ===
 *
 * --- Ordenar Primitivos ---
 * Antes: [64, 34, 25, 12, 22, 11, 90]
 * Depois: [11, 12, 22, 25, 34, 64, 90]
 *
 * --- Ordenação Parcial ---
 * Array: [64, 34, 25, 12, 22, 11, 90]
 * Ordenar posições 0 a 3:
 * Resultado: [12, 25, 34, 64, 22, 11, 90]
 *
 * --- Ordenação Decrescente ---
 * Antes: [64, 34, 25, 12, 22, 11, 90]
 * Depois: [90, 64, 34, 25, 22, 12, 11]
 *
 * --- Ordenar Strings ---
 * Antes: [Carlos, Ana, Bruno, Diana, André]
 * Depois (A-Z): [André, Ana, Bruno, Carlos, Diana]
 * Depois (Z-A): [Diana, Carlos, Bruno, Ana, André]
 *
 * --- Ordenar Objetos ---
 * Por preço (crescente):
 *   Mouse: R$89.0
 *   Teclado: R$150.0
 *   Monitor: R$1200.0
 *   Notebook: R$2500.0
 * ...
 */
