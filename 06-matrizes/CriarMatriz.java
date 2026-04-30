/**
 * Exercício: Introdução a Matrizes em Java
 *
 * CONCEITOS APRENDIDOS:
 * - O que é uma matriz (array bidimensional)
 * - Como declarar e inicializar matrizes
 * - Como acessar e modificar elementos
 * - Como iterar sobre matrizes
 *
 * O QUE É UMA MATRIZ?
 * Uma matriz é um array de arrays.think nela como uma tabela com linhas e colunas.
 * matriz[linha][coluna]
 *
 * EXEMPLO DE MATRIZ 3x3:
 * | 1  2  3 |
 * | 4  5  6 |
 * | 7  8  9 |
 *
 * INSTRUCOES:
 * 1. Compile: javac CriarMatriz.java
 * 2. Execute: java CriarMatriz
 */

import java.util.Arrays;

public class CriarMatriz {
    public static void main(String[] args) {
        System.out.println("=== Trabalhando com Matrizes ===\n");

        // ================================================
        // DECLARAÇÃO DE MATRIZES
        // ================================================

        // Forma 1: Declarar com tamanho
        // matriz[3][4] = 3 linhas, 4 colunas
        int[][] matriz1 = new int[3][4];

        // Forma 2: Inicializar com valores
        int[][] matriz2 = {
            {1, 2, 3, 4},
            {5, 6, 7, 8},
            {9, 10, 11, 12}
        };

        // Forma 3: Matriz irregular (cada linha com tamanho diferente)
        int[][] matrizIrregular = {
            {1, 2, 3},
            {4, 5},
            {6, 7, 8, 9, 10}
        };

        // ================================================
        // ACESSANDO E MODIFICANDO ELEMENTOS
        // ================================================
        System.out.println("--- Acessando Elementos ---");

        // Acessar elemento na posição [linha][coluna]
        System.out.println("Elemento [0][0]: " + matriz2[0][0]); // 1
        System.out.println("Elemento [1][2]: " + matriz2[1][2]); // 7
        System.out.println("Elemento [2][3]: " + matriz2[2][3]); // 12

        // Modificar um elemento
        matriz2[0][0] = 100;
        System.out.println("Modificado [0][0] para 100: " + matriz2[0][0]);

        // ================================================
        // INFORMAÇÕES DA MATRIZ
        // ================================================
        System.out.println("\n--- Informações da Matriz ---");
        System.out.println("Número de linhas: " + matriz2.length);
        System.out.println("Número de colunas na linha 0: " + matriz2[0].length);
        System.out.println("Número de colunas na linha 1: " + matriz2[1].length);

        // ================================================
        // IMPRIMINDO MATRIZES
        // ================================================
        System.out.println("\n--- Imprimindo Matriz 3x4 ---");
        System.out.println("Matriz original:");
        imprimirMatriz(matriz2);

        System.out.println("\nMatriz transposta (3x4):");
        int[][] transposta = transporMatriz(matriz2);
        imprimirMatriz(transposta);

        // ================================================
        // MATRIZ IRREGULAR
        // ================================================
        System.out.println("\n--- Matriz Irregular ---");
        System.out.println("Cada linha pode ter tamanho diferente:");
        for (int i = 0; i < matrizIrregular.length; i++) {
            System.out.print("Linha " + i + ": ");
            for (int j = 0; j < matrizIrregular[i].length; j++) {
                System.out.print(matrizIrregular[i][j] + " ");
            }
            System.out.println();
        }
    }

    // Método para imprimir matriz
    public static void imprimirMatriz(int[][] matriz) {
        for (int i = 0; i < matriz.length; i++) {
            System.out.print("| ");
            for (int j = 0; j < matriz[i].length; j++) {
                System.out.printf("%4d ", matriz[i][j]);
            }
            System.out.println("|");
        }
    }

    // Método para transpor matriz (linhas становятся colunas)
    public static int[][] transporMatriz(int[][] matriz) {
        int linhas = matriz.length;
        int colunas = matriz[0].length;
        int[][] transposta = new int[colunas][linhas];

        for (int i = 0; i < linhas; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                transposta[j][i] = matriz[i][j];
            }
        }
        return transposta;
    }
}

/**
 * SAÍDA ESPERADA:
 * === Trabalhando com Matrizes ===
 *
 * --- Acessando Elementos ---
 * Elemento [0][0]: 1
 * Elemento [1][2]: 7
 * Elemento [2][3]: 12
 * Modificado [0][0] para 100: 100
 *
 * --- Informações da Matriz ---
 * Número de linhas: 3
 * Número de colunas na linha 0: 4
 * Número de colunas na linha 1: 4
 *
 * --- Imprimindo Matriz 3x4 ---
 * Matriz original:
 * |  100    2    3    4 |
 * |    5    6    7    8 |
 * |    9   10   11   12 |
 *
 * Matriz transposta (3x4):
 * |  100    5    9 |
 * |    2    6   10 |
 * |    3    7   11 |
 * |    4    8   12 |
 *
 * --- Matriz Irregular ---
 * Cada linha pode ter tamanho diferente:
 * Linha 0: 1 2 3
 * Linha 1: 4 5
 * Linha 2: 6 7 8 9 10
 */
