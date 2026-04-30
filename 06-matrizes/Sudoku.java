/**
 * Exercício: Sudoku - Validando Matriz 9x9
 *
 * CONCEITOS APRENDIDOS:
 * - Validação de Sudoku
 * - Verificar linhas, colunas e blocos 3x3
 * - Aplicação prática de matrizes
 *
 * INSTRUCOES:
 * 1. Compile: javac Sudoku.java
 * 2. Execute: java Sudoku
 */

public class Sudoku {
    public static void main(String[] args) {
        int[][] tabuleiro = {
            {5, 3, 4, 6, 7, 8, 9, 1, 2},
            {6, 7, 2, 1, 9, 5, 3, 4, 8},
            {1, 9, 8, 3, 4, 2, 5, 6, 7},
            {8, 5, 9, 7, 6, 1, 4, 2, 3},
            {4, 2, 6, 8, 5, 3, 7, 9, 1},
            {7, 1, 3, 9, 2, 4, 8, 5, 6},
            {9, 6, 1, 5, 3, 7, 2, 8, 4},
            {2, 8, 7, 4, 1, 9, 6, 3, 5},
            {3, 4, 5, 2, 8, 6, 1, 7, 9}
        };

        int[][] tabuleiroInvalido = {
            {5, 3, 4, 6, 7, 8, 9, 1, 2},
            {6, 7, 2, 1, 9, 5, 3, 4, 8},
            {1, 9, 8, 3, 4, 2, 5, 6, 7},
            {8, 5, 9, 7, 6, 1, 4, 2, 3},
            {4, 2, 6, 8, 5, 3, 7, 9, 1},
            {7, 1, 3, 9, 2, 4, 8, 5, 6},
            {9, 6, 1, 5, 3, 7, 2, 8, 4},
            {2, 8, 7, 4, 1, 9, 6, 3, 5},
            {3, 4, 5, 2, 8, 6, 1, 7, 9}
        };

        System.out.println("=== Validador de Sudoku ===\n");
        System.out.println("Tabuleiro 1 (válido):");
        imprimirTabuleiro(tabuleiro);
        System.out.println("É válido? " + validarSudoku(tabuleiro));

        // Tabuleiro inválido - modificando para teste
        tabuleiroInvalido[0][0] = 5;
        tabuleiroInvalido[1][0] = 5; // Duplicado na coluna
        System.out.println("\nTabuleiro 2 (inválido - duplicado na coluna):");
        imprimirTabuleiro(tabuleiroInvalido);
        System.out.println("É válido? " + validarSudoku(tabuleiroInvalido));
    }

    public static void imprimirTabuleiro(int[][] tabuleiro) {
        for (int i = 0; i < 9; i++) {
            if (i % 3 == 0 && i != 0) {
                System.out.println("------+------+------");
            }
            for (int j = 0; j < 9; j++) {
                if (j % 3 == 0 && j != 0) {
                    System.out.print("| ");
                }
                System.out.print(tabuleiro[i][j] + " ");
            }
            System.out.println();
        }
    }

    public static boolean validarSudoku(int[][] tabuleiro) {
        // Verificar linhas
        for (int i = 0; i < 9; i++) {
            if (!validarLinha(tabuleiro, i)) {
                return false;
            }
        }

        // Verificar colunas
        for (int j = 0; j < 9; j++) {
            if (!validarColuna(tabuleiro, j)) {
                return false;
            }
        }

        // Verificar blocos 3x3
        for (int i = 0; i < 9; i += 3) {
            for (int j = 0; j < 9; j += 3) {
                if (!validarBloco(tabuleiro, i, j)) {
                    return false;
                }
            }
        }

        return true;
    }

    public static boolean validarLinha(int[][] tabuleiro, int linha) {
        boolean[] numeros = new boolean[10];
        for (int j = 0; j < 9; j++) {
            int num = tabuleiro[linha][j];
            if (num < 1 || num > 9 || numeros[num]) {
                return false;
            }
            numeros[num] = true;
        }
        return true;
    }

    public static boolean validarColuna(int[][] tabuleiro, int coluna) {
        boolean[] numeros = new boolean[10];
        for (int i = 0; i < 9; i++) {
            int num = tabuleiro[i][coluna];
            if (num < 1 || num > 9 || numeros[num]) {
                return false;
            }
            numeros[num] = true;
        }
        return true;
    }

    public static boolean validarBloco(int[][] tabuleiro, int linhaInicio, int colunaInicio) {
        boolean[] numeros = new boolean[10];
        for (int i = linhaInicio; i < linhaInicio + 3; i++) {
            for (int j = colunaInicio; j < colunaInicio + 3; j++) {
                int num = tabuleiro[i][j];
                if (num < 1 || num > 9 || numeros[num]) {
                    return false;
                }
                numeros[num] = true;
            }
        }
        return true;
    }
}

/**
 * SAÍDA ESPERADA:
 * === Validador de Sudoku ===
 *
 * Tabuleiro 1 (válido):
 * 5 3 4 | 6 7 8 | 9 1 2
 * 6 7 2 | 1 9 5 | 3 4 8
 * 1 9 8 | 3 4 2 | 5 6 7
 * ------+------+------
 * 8 5 9 | 7 6 1 | 4 2 3
 * 4 2 6 | 8 5 3 | 7 9 1
 * 7 1 3 | 9 2 4 | 8 5 6
 * ------+------+------
 * 9 6 1 | 5 3 7 | 2 8 4
 * 2 8 7 | 4 1 9 | 6 3 5
 * 3 4 5 | 2 8 6 | 1 7 9
 * É válido? true
 *
 * Tabuleiro 2 (inválido - duplicado na coluna):
 * ...
 * É válido? false
 */
