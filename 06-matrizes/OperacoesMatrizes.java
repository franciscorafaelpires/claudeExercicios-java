/**
 * Exercício: Operações com Matrizes
 *
 * CONCEITOS APRENDIDOS:
 * - Soma de matrizes
 * - Multiplicação de matriz por escalar
 * - Multiplicação de matrizes
 * - Diagonal principal e secundária
 * - Matriz identidade
 *
 * INSTRUCOES:
 * 1. Compile: javac OperacoesMatrizes.java
 * 2. Execute: java OperacoesMatrizes
 */

import java.util.Arrays;

public class OperacoesMatrizes {
    public static void main(String[] args) {
        System.out.println("=== Operações com Matrizes ===\n");

        int[][] A = {
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9}
        };

        int[][] B = {
            {9, 8, 7},
            {6, 5, 4},
            {3, 2, 1}
        };

        // ================================================
        // SOMA DE MATRIZES
        // ================================================
        System.out.println("--- Soma de Matrizes ---");
        System.out.println("A + B:");
        int[][] soma = somarMatrizes(A, B);
        imprimirMatriz(soma);

        // ================================================
        // MULTIPLICAÇÃO POR ESCALAR
        // ================================================
        System.out.println("\n--- Multiplicação por Escalar ---");
        System.out.println("A * 3:");
        int[][] multiplicada = multiplicarPorEscalar(A, 3);
        imprimirMatriz(multiplicada);

        // ================================================
        // DIAGONAL PRINCIPAL
        // ================================================
        System.out.println("\n--- Diagonal Principal ---");
        System.out.println("A:");
        imprimirMatriz(A);
        System.out.println("Diagonal principal: " + Arrays.toString(diagonalPrincipal(A)));

        // ================================================
        // DIAGONAL SECUNDÁRIA
        // ================================================
        System.out.println("\n--- Diagonal Secundária ---");
        System.out.println("Diagonal secundária: " + Arrays.toString(diagonalSecundaria(A)));

        // ================================================
        // MATRIZ IDENTIDADE
        // ================================================
        System.out.println("\n--- Matriz Identidade ---");
        int[][] identidade = matrizIdentidade(4);
        imprimirMatriz(identidade);

        // ================================================
        // SOMAR ELEMENTOS
        // ================================================
        System.out.println("\n--- Soma de Elementos ---");
        System.out.println("Soma dos elementos de A: " + somarElementos(A));
        System.out.println("Soma diagonal principal: " + somarDiagonal(A));

        // ================================================
        // VERIFICAR SE É QUADRADA
        // ================================================
        System.out.println("\n--- Verificações ---");
        System.out.println("A é quadrada? " + ehQuadrada(A));
        int[][] retangular = {{1, 2, 3}, {4, 5, 6}};
        System.out.println("Matrix 2x3 é quadrada? " + ehQuadrada(retangular));
    }

    public static void imprimirMatriz(int[][] matriz) {
        for (int i = 0; i < matriz.length; i++) {
            System.out.print("| ");
            for (int j = 0; j < matriz[i].length; j++) {
                System.out.printf("%3d ", matriz[i][j]);
            }
            System.out.println("|");
        }
    }

    public static int[][] somarMatrizes(int[][] a, int[][] b) {
        int linhas = a.length;
        int colunas = a[0].length;
        int[][] resultado = new int[linhas][colunas];

        for (int i = 0; i < linhas; i++) {
            for (int j = 0; j < colunas; j++) {
                resultado[i][j] = a[i][j] + b[i][j];
            }
        }
        return resultado;
    }

    public static int[][] multiplicarPorEscalar(int[][] matriz, int escalar) {
        int linhas = matriz.length;
        int colunas = matriz[0].length;
        int[][] resultado = new int[linhas][colunas];

        for (int i = 0; i < linhas; i++) {
            for (int j = 0; j < colunas; j++) {
                resultado[i][j] = matriz[i][j] * escalar;
            }
        }
        return resultado;
    }

    public static int[] diagonalPrincipal(int[][] matriz) {
        int tamanho = Math.min(matriz.length, matriz[0].length);
        int[] diagonal = new int[tamanho];
        for (int i = 0; i < tamanho; i++) {
            diagonal[i] = matriz[i][i];
        }
        return diagonal;
    }

    public static int[] diagonalSecundaria(int[][] matriz) {
        int tamanho = Math.min(matriz.length, matriz[0].length);
        int[] diagonal = new int[tamanho];
        for (int i = 0; i < tamanho; i++) {
            diagonal[i] = matriz[i][matriz.length - 1 - i];
        }
        return diagonal;
    }

    public static int[][] matrizIdentidade(int tamanho) {
        int[][] identidade = new int[tamanho][tamanho];
        for (int i = 0; i < tamanho; i++) {
            identidade[i][i] = 1;
        }
        return identidade;
    }

    public static int somarElementos(int[][] matriz) {
        int soma = 0;
        for (int[] linha : matriz) {
            for (int elemento : linha) {
                soma += elemento;
            }
        }
        return soma;
    }

    public static int somarDiagonal(int[][] matriz) {
        int soma = 0;
        for (int i = 0; i < matriz.length; i++) {
            soma += matriz[i][i];
        }
        return soma;
    }

    public static boolean ehQuadrada(int[][] matriz) {
        for (int[] linha : matriz) {
            if (linha.length != matriz.length) {
                return false;
            }
        }
        return true;
    }
}

/**
 * SAÍDA ESPERADA:
 * === Operações com Matrizes ===
 *
 * --- Soma de Matrizes ---
 * A + B:
 * |  10  10  10 |
 * |  10  10  10 |
 * |  10  10  10 |
 *
 * --- Multiplicação por Escalar ---
 * A * 3:
 * |   3   6   9 |
 * |  12  15  18 |
 * |  21  24  27 |
 *
 * --- Diagonal Principal ---
 * A:
 * |   1   2   3 |
 * |   4   5   6 |
 * |   7   8   9 |
 * Diagonal principal: [1, 5, 9]
 *
 * --- Diagonal Secundária ---
 * Diagonal secundária: [3, 5, 7]
 *
 * --- Matriz Identidade ---
 * |   1   0   0   0 |
 * |   0   1   0   0 |
 * |   0   0   1   0 |
 * |   0   0   0   1 |
 *
 * --- Soma de Elementos ---
 * Soma dos elementos de A: 45
 * Soma diagonal principal: 15
 *
 * --- Verificações ---
 * A é quadrada? true
 * Matrix 2x3 é quadrada? false
 */
