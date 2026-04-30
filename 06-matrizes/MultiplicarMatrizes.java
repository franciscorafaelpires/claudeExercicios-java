/**
 * Exercício: Multiplicação de Matrizes
 *
 * CONCEITOS APRENDIDOS:
 * - Como multiplicar duas matrizes
 * - Regra: colunas de A == linhas de B
 * - Resultado: [linhas de A][colunas de B]
 * - Fórmula: C[i][j] = Σ A[i][k] * B[k][j]
 *
 * INSTRUCOES:
 * 1. Compile: javac MultiplicarMatrizes.java
 * 2. Execute: java MultiplicarMatrizes
 */

public class MultiplicarMatrizes {
    public static void main(String[] args) {
        System.out.println("=== Multiplicação de Matrizes ===\n");

        // Matriz A: 2x3
        int[][] A = {
            {1, 2, 3},
            {4, 5, 6}
        };

        // Matriz B: 3x2
        int[][] B = {
            {7, 8},
            {9, 10},
            {11, 12}
        };

        System.out.println("Matriz A (2x3):");
        imprimirMatriz(A);
        System.out.println("Matriz B (3x2):");
        imprimirMatriz(B);

        // ================================================
        // MULTIPLICAÇÃO
        // ================================================
        System.out.println("\n--- Resultado A x B (2x2) ---");
        int[][] resultado = multiplicarMatrizes(A, B);
        if (resultado != null) {
            imprimirMatriz(resultado);
        }

        // ================================================
        // VERIFICAÇÃO MANUAL
        // ================================================
        System.out.println("\n--- Verificação ---");
        System.out.println("Elemento [0][0] = 1*7 + 2*9 + 3*11 = " + (1*7 + 2*9 + 3*11));
        System.out.println("Elemento [0][1] = 1*8 + 2*10 + 3*12 = " + (1*8 + 2*10 + 3*12));
        System.out.println("Elemento [1][0] = 4*7 + 5*9 + 6*11 = " + (4*7 + 5*9 + 6*11));
        System.out.println("Elemento [1][1] = 4*8 + 5*10 + 6*12 = " + (4*8 + 5*10 + 6*12));

        // ================================================
        // MATRIZES QUADRADAS
        // ================================================
        System.out.println("\n--- Multiplicação de Matrizes Quadradas ---");
        int[][] C = {{1, 2}, {3, 4}};
        int[][] D = {{5, 6}, {7, 8}};
        System.out.println("C:");
        imprimirMatriz(C);
        System.out.println("D:");
        imprimirMatriz(D);
        System.out.println("C x D:");
        imprimirMatriz(multiplicarMatrizes(C, D));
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

    public static int[][] multiplicarMatrizes(int[][] A, int[][] B) {
        int linhasA = A.length;
        int colunasA = A[0].length;
        int linhasB = B.length;
        int colunasB = B[0].length;

        // Verificar compatibilidade
        if (colunasA != linhasB) {
            System.out.println("Erro: Matrizes incompatíveis! Colunas de A deve ser igual a linhas de B");
            return null;
        }

        // Matriz resultado com dimensões linhasA x colunasB
        int[][] resultado = new int[linhasA][colunasB];

        // Multiplicação: C[i][j] = Σ A[i][k] * B[k][j]
        for (int i = 0; i < linhasA; i++) {
            for (int j = 0; j < colunasB; j++) {
                for (int k = 0; k < colunasA; k++) {
                    resultado[i][j] += A[i][k] * B[k][j];
                }
            }
        }

        return resultado;
    }
}

/**
 * SAÍDA ESPERADA:
 * === Multiplicação de Matrizes ===
 *
 * Matriz A (2x3):
 * |    1    2    3 |
 * |    4    5    6 |
 * Matriz B (3x2):
 * |    7    8 |
 * |    9   10 |
 * |   11   12 |
 *
 * --- Resultado A x B (2x2) ---
 * |   58   64 |
 * |  139  154 |
 *
 * --- Verificação ---
 * Elemento [0][0] = 1*7 + 2*9 + 3*11 = 58
 * Elemento [0][1] = 1*8 + 2*10 + 3*12 = 64
 * Elemento [1][0] = 4*7 + 5*9 + 6*11 = 139
 * Elemento [1][1] = 4*8 + 5*10 + 6*12 = 154
 *
 * --- Multiplicação de Matrizes Quadradas ---
 * C:
 * |    1    2 |
 * |    3    4 |
 * D:
 * |    5    6 |
 * |    7    8 |
 * C x D:
 * |   19   22 |
 * |   43   50 |
 */
