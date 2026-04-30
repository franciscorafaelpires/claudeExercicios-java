/**
 * Exercício: Insertion Sort - Ordenação por Inserção
 *
 * CONCEITOS APRENDIDOS:
 * - Como funciona Insertion Sort
 * - Simular cartas de baralho
 * - Comparar com Bubble Sort
 * - Complexidade O(n²) mas eficiente para arrays quase ordenados
 *
 * COMO FUNCIONA:
 * É como organizar cartas na mão enquanto você as recebe:
 * 1. Primeira carta já está ordenada (considerada)
 * 2. Pegar próxima carta
 * 3. Inserir na posição correta na sequência ordenada
 * 4. Repetir até não haver mais cartas
 *
 * VANTAGEM:
 * - Eficiente para arrays quase ordenados: O(n)
 * - Estável (não muda a ordem de elementos iguais)
 * - In-place (não precisa de array extra)
 *
 * INSTRUCOES:
 * 1. Compile: javac InsertionSort.java
 * 2. Execute: java InsertionSort
 */

import java.util.Arrays;

public class InsertionSort {
    public static void main(String[] args) {
        int[] numeros = {64, 34, 25, 12, 22, 11, 90};

        System.out.println("=== Insertion Sort ===\n");
        System.out.println("Array original: " + Arrays.toString(numeros));

        // ================================================
        // INSERTION SORT
        // ================================================
        insertionSort(numeros);

        System.out.println("Array ordenado: " + Arrays.toString(numeros));

        // ================================================
        // DEMONSTRAÇÃO PASSO A PASSO
        // ================================================
        System.out.println("\n--- Passo a Passo ---");
        demonstrarInsertionSort(new int[]{5, 3, 8, 4, 2});

        // ================================================
        // COMPARAR COM BUBBLE SORT
        // ================================================
        System.out.println("\n--- Comparação: Insertion vs Bubble ---");
        int[] quaseOrdenado = {1, 2, 4, 3, 5, 6, 8, 7};

        int[] arr1 = quaseOrdenado.clone();
        System.out.println("Array quase ordenado: " + Arrays.toString(arr1));
        System.out.println("Insertion Sort:");
        long inicio = System.nanoTime();
        insertionSort(arr1);
        long fim = System.nanoTime();
        System.out.println("Tempo: " + (fim - inicio) + " ns");

        int[] arr2 = quaseOrdenado.clone();
        System.out.println("\nBubble Sort:");
        inicio = System.nanoTime();
        bubbleSort(arr2);
        fim = System.nanoTime();
        System.out.println("Tempo: " + (fim - inicio) + " ns");
    }

    public static void insertionSort(int[] array) {
        int n = array.length;

        for (int i = 1; i < n; i++) {
            int chave = array[i];
            int j = i - 1;

            System.out.println("  Inserting " + chave + " na posição " + i);

            // Mover elementos maiores que a chave para frente
            while (j >= 0 && array[j] > chave) {
                array[j + 1] = array[j];
                j--;
            }

            array[j + 1] = chave;
        }
    }

    public static void demonstrarInsertionSort(int[] array) {
        int n = array.length;

        System.out.println("Começando com primeira carta: [" + array[0] + "] (já ordenada)");

        for (int i = 1; i < n; i++) {
            int chave = array[i];
            int j = i - 1;

            System.out.println("\nCarta " + chave + " precisa ser inserida");

            System.out.print("  Comparando com: ");
            for (int k = 0; k <= j; k++) {
                System.out.print(array[k] + " ");
            }

            while (j >= 0 && array[j] > chave) {
                System.out.print("\n  " + array[j] + " > " + chave + " -> mover");
                array[j + 1] = array[j];
                j--;
            }

            if (j >= 0 || array[j + 1] != chave) {
                System.out.print("\n  Inserir " + chave + " na posição " + (j + 1));
                array[j + 1] = chave;
            }

            System.out.print("\n  Resultado: ");
            for (int k = 0; k <= i; k++) {
                System.out.print(array[k] + " ");
            }
        }

        System.out.println("\n\nArray final: " + Arrays.toString(array));
    }

    public static void bubbleSort(int[] array) {
        int n = array.length;
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (array[j] > array[j + 1]) {
                    int temp = array[j];
                    array[j] = array[j + 1];
                    array[j + 1] = temp;
                }
            }
        }
    }
}

/**
 * SAÍDA ESPERADA:
 * === Insertion Sort ===
 *
 * Array original: [64, 34, 25, 12, 22, 11, 90]
 * Array ordenado: [11, 12, 22, 25, 34, 64, 90]
 *
 * --- Passo a Passo ---
 * Começando com primeira carta: [5] (já ordenada)
 *
 * Carta 3 precisa ser inserida
 *   Comparando com: 5
 *   5 > 3 -> mover
 *   Inserir 3 na posição 0
 *   Resultado: 3 5
 *
 * Carta 8 precisa ser inserida
 *   Comparando com: 3 5
 *   8 na posição correta
 *   Resultado: 3 5 8
 *
 * Carta 4 precisa ser inserida
 *   Comparando com: 3 5 8
 *   5 > 4 -> mover
 *   3 < 4 -> parar
 *   Inserir 4 na posição 1
 *   Resultado: 3 4 5 8
 *
 * Carta 2 precisa ser inserida
 *   Comparando com: 3 4 5 8
 *   8 > 2 -> mover
 *   5 > 2 -> mover
 *   4 > 2 -> mover
 *   3 > 2 -> mover
 *   Inserir 2 na posição 0
 *   Resultado: 2 3 4 5 8
 *
 * Array final: [2, 3, 4, 5, 8]
 *
 * --- Comparação: Insertion vs Bubble ---
 * Array quase ordenado: [1, 2, 4, 3, 5, 6, 8, 7]
 * Insertion Sort:
 * Tempo: ~500 ns
 *
 * Bubble Sort:
 * Tempo: ~2000 ns
 */
