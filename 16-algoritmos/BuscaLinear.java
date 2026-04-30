/**
 * Exercício: Busca Linear (Linear Search)
 *
 * CONCEITOS APRENDIDOS:
 * - O que é busca linear
 * - Como funciona: verifica cada elemento
 * - Complexidade O(n)
 * - Quando usar
 *
 * COMO FUNCIONA:
 * 1. Começar do primeiro elemento
 * 2. Verificar se é o que procuramos
 * 3. Se não, ir para o próximo
 * 4. Repetir até encontrar ou chegar ao fim
 *
 * QUANDO USAR:
 * - Arrays pequenos
 * - Arrays não ordenados
 * - Busca única (não repetida)
 *
 * INSTRUCOES:
 * 1. Compile: javac BuscaLinear.java
 * 2. Execute: java BuscaLinear
 */

import java.util.Scanner;

public class BuscaLinear {
    public static void main(String[] args) {
        int[] numeros = {25, 12, 3, 87, 45, 92, 17, 54, 8, 33};
        int[] ordenados = {3, 8, 12, 17, 25, 33, 45, 54, 87, 92};

        System.out.println("=== Busca Linear ===\n");

        // ================================================
        // BUSCAR EM ARRAY NÃO ORDENADO
        // ================================================
        System.out.println("--- Array Não Ordenado ---");
        System.out.println("Array: [25, 12, 3, 87, 45, 92, 17, 54, 8, 33]");

        buscar(numeros, 87);
        buscar(numeros, 50);
        buscar(numeros, 33);

        // ================================================
        // BUSCAR EM ARRAY ORDENADO
        // ================================================
        System.out.println("\n--- Array Ordenado ---");
        System.out.println("Array: [3, 8, 12, 17, 25, 33, 45, 54, 87, 92]");

        buscar(ordenados, 25);
        buscar(ordenados, 50);
        buscar(ordenados, 87);

        // ================================================
        // ENCONTRAR MÁXIMO E MÍNIMO
        // ================================================
        System.out.println("\n--- Encontrar Máximo e Mínimo ---");
        System.out.println("Máximo: " + encontrarMaximo(numeros));
        System.out.println("Mínimo: " + encontrarMinimo(numeros));

        // ================================================
        // CONTAR OCORRÊNCIAS
        // ================================================
        System.out.println("\n--- Contar Ocorrências ---");
        int[] comDuplicados = {5, 3, 8, 5, 2, 5, 9, 5, 1};
        System.out.println("Array: [5, 3, 8, 5, 2, 5, 9, 5, 1]");
        System.out.println("Número 5 aparece " + contarOcorrencias(comDuplicados, 5) + " vezes");
        System.out.println("Número 8 aparece " + contarOcorrencias(comDuplicados, 8) + " vezes");

        // ================================================
        // BUSCAR TODAS AS POSIÇÕES
        // ================================================
        System.out.println("\n--- Todas as Posições do 5 ---");
        int[] posicoes = encontrarTodasPosicoes(comDuplicados, 5);
        System.out.print("Posições: ");
        for (int p : posicoes) {
            System.out.print(p + " ");
        }
        System.out.println();
    }

    // ================================================
    // BUSCA LINEAR BÁSICA
    // Retorna a posição do elemento ou -1 se não encontrar
    // ================================================
    public static int buscar(int[] array, int alvo) {
        for (int i = 0; i < array.length; i++) {
            System.out.println("Verificando posição [" + i + "]: " + array[i]);
            if (array[i] == alvo) {
                System.out.println("  → ENCONTRADO em [" + i + "]!\n");
                return i;
            }
        }
        System.out.println("  → NÃO ENCONTRADO\n");
        return -1;
    }

    // ================================================
    // ENCONTRAR MÁXIMO
    // ================================================
    public static int encontrarMaximo(int[] array) {
        int max = array[0];
        for (int i = 1; i < array.length; i++) {
            if (array[i] > max) {
                max = array[i];
            }
        }
        return max;
    }

    // ================================================
    // ENCONTRAR MÍNIMO
    // ================================================
    public static int encontrarMinimo(int[] array) {
        int min = array[0];
        for (int i = 1; i < array.length; i++) {
            if (array[i] < min) {
                min = array[i];
            }
        }
        return min;
    }

    // ================================================
    // CONTAR OCORRÊNCIAS
    // ================================================
    public static int contarOcorrencias(int[] array, int valor) {
        int count = 0;
        for (int elemento : array) {
            if (elemento == valor) {
                count++;
            }
        }
        return count;
    }

    // ================================================
    // ENCONTRAR TODAS AS POSIÇÕES
    // ================================================
    public static int[] encontrarTodasPosicoes(int[] array, int valor) {
        // Primeiro, contar quantas ocorrências
        int count = 0;
        for (int elemento : array) {
            if (elemento == valor) {
                count++;
            }
        }

        // Criar array com as posições
        int[] posicoes = new int[count];
        int index = 0;
        for (int i = 0; i < array.length; i++) {
            if (array[i] == valor) {
                posicoes[index++] = i;
            }
        }

        return posicoes;
    }
}

/**
 * SAÍDA ESPERADA:
 * === Busca Linear ===
 *
 * --- Array Não Ordenado ---
 * Array: [25, 12, 3, 87, 45, 92, 17, 54, 8, 33]
 * Verificando posição [0]: 25
 * Verificando posição [1]: 12
 * Verificando posição [2]: 3
 * Verificando posição [3]: 87
 *   → ENCONTRADO em [3]!
 *
 * Verificando posição [0]: 25
 * Verificando posição [1]: 12
 * ...
 * Verificando posição [4]: 50
 *   → NÃO ENCONTRADO
 *
 * --- Array Ordenado ---
 * Array: [3, 8, 12, 17, 25, 33, 45, 54, 87, 92]
 * Verificando posição [0]: 3
 * Verificando posição [1]: 8
 * ...
 * Verificando posição [4]: 25
 *   → ENCONTRADO em [4]!
 *
 * --- Encontrar Máximo e Mínimo ---
 * Máximo: 92
 * Mínimo: 3
 *
 * --- Contar Ocorrências ---
 * Array: [5, 3, 8, 5, 2, 5, 9, 5, 1]
 * Número 5 aparece 4 vezes
 * Número 8 aparece 1 vez
 *
 * --- Todas as Posições do 5 ---
 * Posições: 0 3 5 7
 */
