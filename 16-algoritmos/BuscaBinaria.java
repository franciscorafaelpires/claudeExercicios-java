/**
 * Exercício: Busca Binária
 *
 * CONCEITOS APRENDIDOS:
 * - O que é busca binária
 * - Pré-requisito: array ordenado
 * - Como funciona: divide e conquista
 * - Complexidade O(log n) vs O(n)
 *
 * COMO FUNCIONA:
 * 1. Olhar para o meio do array
 * 2. Se é o que procuramos, ACHOU!
 * 3. Se é maior, procurar na metade esquerda
 * 4. Se é menor, procurar na metade direita
 * 5. Repetir até encontrar ou范围的 beginning > fim
 *
 * INSTRUCOES:
 * 1. Compile: javac BuscaBinaria.java
 * 2. Execute: java BuscaBinaria
 */

import java.util.Arrays;

public class BuscaBinaria {
    public static void main(String[] args) {
        int[] numeros = {2, 5, 8, 12, 16, 23, 38, 56, 72, 91};

        System.out.println("=== Busca Binária ===\n");
        System.out.println("Array ordenado: " + Arrays.toString(numeros));

        // ================================================
        // BUSCAR NUMEROS
        // ================================================
        System.out.println("\n--- Buscar Elementos ---");
        buscarElemento(numeros, 23);
        buscarElemento(numeros, 10);
        buscarElemento(numeros, 72);

        // ================================================
        // COMPARAR BUSCA LINEAR VS BINÁRIA
        // ================================================
        System.out.println("\n--- Comparação de Performance ---");
        int[] grande = new int[1000000];
        for (int i = 0; i < grande.length; i++) {
            grande[i] = i + 1;
        }

        long inicio, fim;

        inicio = System.nanoTime();
        int resultado1 = buscaLinear(grande, 500000);
        fim = System.nanoTime();
        System.out.println("Busca Linear: " + (fim - inicio) / 1000 + " microssegundos");

        inicio = System.nanoTime();
        int resultado2 = buscaBinaria(grande, 500000);
        fim = System.nanoTime();
        System.out.println("Busca Binária: " + (fim - inicio) / 1000 + " microssegundos");

        System.out.println("\nAmbos encontraram: " + resultado1 + " e " + resultado2);
    }

    public static void buscarElemento(int[] array, int alvo) {
        int resultado = buscaBinaria(array, alvo);
        if (resultado != -1) {
            System.out.println("Elemento " + alvo + " encontrado na posição [" + resultado + "]");
        } else {
            System.out.println("Elemento " + alvo + " não encontrado");
        }
    }

    public static int buscaBinaria(int[] array, int alvo) {
        int inicio = 0;
        int fim = array.length - 1;

        while (inicio <= fim) {
            int meio = (inicio + fim) / 2;
            System.out.println("  Olhando posição [" + meio + "] = " + array[meio]);

            if (array[meio] == alvo) {
                return meio;
            } else if (array[meio] < alvo) {
                inicio = meio + 1;
                System.out.println("    " + array[meio] + " < " + alvo + ", procurar à direita");
            } else {
                fim = meio - 1;
                System.out.println("    " + array[meio] + " > " + alvo + ", procurar à esquerda");
            }
        }

        return -1; // Não encontrou
    }

    public static int buscaLinear(int[] array, int alvo) {
        for (int i = 0; i < array.length; i++) {
            if (array[i] == alvo) {
                return i;
            }
        }
        return -1;
    }
}

/**
 * SAÍDA ESPERADA:
 * === Busca Binária ===
 *
 * Array ordenado: [2, 5, 8, 12, 16, 23, 38, 56, 72, 91]
 *
 * --- Buscar Elementos ---
 * Buscando 23:
 *   Olhando posição [4] = 16
 *     16 < 23, procurar à direita
 *   Olhando posição [7] = 56
 *     56 > 23, procurar à esquerda
 *   Olhando posição [5] = 23
 * Elemento 23 encontrado na posição [5]
 * Buscando 10:
 *   Olhando posição [4] = 16
 *     16 > 10, procurar à esquerda
 *   Olhando posição [1] = 5
 *     5 < 10, procurar à direita
 *   Olhando posição [2] = 8
 *     8 < 10, procurar à direita
 *   Olhando posição [3] = 12
 *     12 > 10, procurar à esquerda
 *   Fim da busca
 * Elemento 10 não encontrado
 * Buscando 72:
 *   Olhando posição [4] = 16
 *     16 < 72, procurar à direita
 *   Olhando posição [7] = 56
 *     56 < 72, procurar à direita
 *   Olhando posição [8] = 72
 * Elemento 72 encontrado na posição [8]
 *
 * --- Comparação de Performance ---
 * Busca Linear: ~50000 microssegundos
 * Busca Binária: ~5 microssegundos
 */
