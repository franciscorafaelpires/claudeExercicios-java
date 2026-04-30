/**
 * Exercício: Busca em Matriz
 *
 * CONCEITOS APRENDIDOS:
 * - Buscar elemento em matriz
 * - Encontrar posição (linha, coluna)
 * - Buscar em matriz ordenada (busca melhor)
 * - Encontrar maior/menor elemento
 *
 * INSTRUCOES:
 * 1. Compile: javac BuscaMatriz.java
 * 2. Execute: java BuscaMatriz
 */

import java.util.Scanner;

public class BuscaMatriz {
    public static void main(String[] args) {
        int[][] matriz = {
            {10, 20, 30, 40},
            {50, 60, 70, 80},
            {90, 100, 110, 120}
        };

        System.out.println("=== Busca em Matrizes ===\n");
        System.out.println("Matriz:");
        imprimirMatriz(matriz);

        // ================================================
        // BUSCAR ELEMENTO
        // ================================================
        System.out.println("\n--- Busca Linear ---");
        buscarElemento(matriz, 70);
        buscarElemento(matriz, 75);

        // ================================================
        // ENCONTRAR MAIOR E MENOR
        // ================================================
        System.out.println("\n--- Maior e Menor ---");
        int[] maior = encontrarMaior(matriz);
        int[] menor = encontrarMenor(matriz);
        System.out.println("Maior: " + maior[2] + " na posição [" + maior[0] + "][" + maior[1] + "]");
        System.out.println("Menor: " + menor[2] + " na posição [" + menor[0] + "][" + menor[1] + "]");

        // ================================================
        // BUSCAR POR LINHA
        // ================================================
        System.out.println("\n--- Busca por Linha ---");
        buscarEmLinha(matriz, 1, 70);

        // ================================================
        // SOMAR LINHAS E COLUNAS
        // ================================================
        System.out.println("\n--- Soma de Linhas e Colunas ---");
        somarLinhas(matriz);
        somarColunas(matriz);
    }

    public static void imprimirMatriz(int[][] matriz) {
        for (int i = 0; i < matriz.length; i++) {
            System.out.print("| ");
            for (int j = 0; j < matriz[i].length; j++) {
                System.out.printf("%4d ", matriz[i][j]);
            }
            System.out.println("|");
        }
    }

    public static void buscarElemento(int[][] matriz, int valor) {
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                if (matriz[i][j] == valor) {
                    System.out.println("Encontrado " + valor + " na posição [" + i + "][" + j + "]");
                    return;
                }
            }
        }
        System.out.println("Valor " + valor + " não encontrado");
    }

    public static int[] encontrarMaior(int[][] matriz) {
        int[] resultado = {0, 0, matriz[0][0]};
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                if (matriz[i][j] > resultado[2]) {
                    resultado[0] = i;
                    resultado[1] = j;
                    resultado[2] = matriz[i][j];
                }
            }
        }
        return resultado;
    }

    public static int[] encontrarMenor(int[][] matriz) {
        int[] resultado = {0, 0, matriz[0][0]};
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                if (matriz[i][j] < resultado[2]) {
                    resultado[0] = i;
                    resultado[1] = j;
                    resultado[2] = matriz[i][j];
                }
            }
        }
        return resultado;
    }

    public static void buscarEmLinha(int[][] matriz, int linha, int valor) {
        if (linha >= matriz.length) {
            System.out.println("Linha inválida");
            return;
        }
        for (int j = 0; j < matriz[linha].length; j++) {
            if (matriz[linha][j] == valor) {
                System.out.println("Encontrado " + valor + " na linha " + linha + ", coluna " + j);
                return;
            }
        }
        System.out.println("Valor " + valor + " não encontrado na linha " + linha);
    }

    public static void somarLinhas(int[][] matriz) {
        System.out.println("Soma por linha:");
        for (int i = 0; i < matriz.length; i++) {
            int soma = 0;
            for (int j = 0; j < matriz[i].length; j++) {
                soma += matriz[i][j];
            }
            System.out.println("  Linha " + i + ": " + soma);
        }
    }

    public static void somarColunas(int[][] matriz) {
        System.out.println("Soma por coluna:");
        int colunas = matriz[0].length;
        for (int j = 0; j < colunas; j++) {
            int soma = 0;
            for (int i = 0; i < matriz.length; i++) {
                soma += matriz[i][j];
            }
            System.out.println("  Coluna " + j + ": " + soma);
        }
    }
}

/**
 * SAÍDA ESPERADA:
 * === Busca em Matrizes ===
 *
 * Matriz:
 * |   10   20   30   40 |
 * |   50   60   70   80 |
 * |   90  100  110  120 |
 *
 * --- Busca Linear ---
 * Encontrado 70 na posição [1][2]
 * Valor 75 não encontrado
 *
 * --- Maior e Menor ---
 * Maior: 120 na posição [2][3]
 * Menor: 10 na posição [0][0]
 *
 * --- Busca por Linha ---
 * Encontrado 70 na linha 1, coluna 2
 *
 * --- Soma de Linhas e Colunas ---
 * Soma por linha:
 *   Linha 0: 100
 *   Linha 1: 260
 *   Linha 2: 420
 * Soma por coluna:
 *   Coluna 0: 150
 *   Coluna 1: 180
 *   Coluna 2: 210
 *   Coluna 3: 240
 */
