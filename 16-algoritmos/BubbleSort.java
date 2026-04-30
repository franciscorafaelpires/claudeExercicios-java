/**
 * Exercício: Bubble Sort - Ordenação por Bolhas
 *
 * CONCEITOS APRENDIDOS:
 * - O que é ordenação
 * - Como funciona o Bubble Sort
 * - Comparar elementos adjacentes
 * - Complexidade O(n²)
 *
 * COMO FUNCIONA O BUBBLE SORT:
 * - Percorre o array várias vezes
 * - Em cada passagem, compara elementos adjacentes
 * - "Sobe" o maior elemento para o topo (como uma bolha)
 * - Repete até estar ordenado
 *
 * INSTRUCOES:
 * 1. Compile: javac BubbleSort.java
 * 2. Execute: java BubbleSort
 */

import java.util.Arrays;

public class BubbleSort {
    public static void main(String[] args) {
        int[] numeros = {64, 34, 25, 12, 22, 11, 90};

        System.out.println("=== Bubble Sort ===\n");
        System.out.println("Array original: " + Arrays.toString(numeros));

        // ================================================
        // BUBBLE SORT
        // ================================================
        bubbleSort(numeros);

        System.out.println("Array ordenado: " + Arrays.toString(numeros));

        // ================================================
        // DEMONSTRAÇÃO PASSO A PASSO
        // ================================================
        System.out.println("\n--- Passo a Passo ---");
        demonstrarBubbleSort(new int[]{5, 3, 8, 4, 2});
    }

    public static void bubbleSort(int[] array) {
        int n = array.length;
        boolean troca;

        // Percorre o array várias vezes
        for (int i = 0; i < n - 1; i++) {
            troca = false;

            // Compara elementos adjacentes
            // A cada passagem, o maior vai para o final
            for (int j = 0; j < n - i - 1; j++) {
                if (array[j] > array[j + 1]) {
                    // Troca os elementos
                    int temp = array[j];
                    array[j] = array[j + 1];
                    array[j + 1] = temp;
                    troca = true;
                }
            }

            // Se não houve troca, o array já está ordenado
            if (!troca) {
                break;
            }
        }
    }

    public static void demonstrarBubbleSort(int[] array) {
        int n = array.length;
        int passo = 1;

        for (int i = 0; i < n - 1; i++) {
            System.out.println("Passagem " + passo + ":");
            boolean troca = false;

            for (int j = 0; j < n - i - 1; j++) {
                System.out.print("  Comparando " + array[j] + " e " + array[j + 1]);
                if (array[j] > array[j + 1]) {
                    System.out.println(" -> TROCA");
                    int temp = array[j];
                    array[j] = array[j + 1];
                    array[j + 1] = temp;
                    troca = true;
                } else {
                    System.out.println(" -> OK");
                }
            }

            System.out.println("  Resultado: " + Arrays.toString(array));
            passo++;

            if (!troca) {
                System.out.println("  Nenhuma troca! Parou aqui.");
                break;
            }
        }
    }
}

/**
 * SAÍDA ESPERADA:
 * === Bubble Sort ===
 *
 * Array original: [64, 34, 25, 12, 22, 11, 90]
 * Array ordenado: [11, 12, 22, 25, 34, 64, 90]
 *
 * --- Passo a Passo ---
 * Passagem 1:
 *   Comparando 5 e 3 -> TROCA
 *   Comparando 5 e 8 -> OK
 *   Comparando 8 e 4 -> TROCA
 *   Comparando 8 e 2 -> TROCA
 *   Resultado: [3, 5, 4, 2, 8]
 * Passagem 2:
 *   Comparando 3 e 5 -> OK
 *   Comparando 5 e 4 -> TROCA
 *   Comparando 4 e 2 -> TROCA
 *   Resultado: [3, 4, 2, 5, 8]
 * Passagem 3:
 *   Comparando 3 e 4 -> OK
 *   Comparando 4 e 2 -> TROCA
 *   Resultado: [3, 2, 4, 5, 8]
 * Passagem 4:
 *   Comparando 3 e 2 -> TROCA
 *   Resultado: [2, 3, 4, 5, 8]
 *   Nenhuma troca! Parou aqui.
 */
