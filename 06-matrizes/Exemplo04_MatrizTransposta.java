/**
 * EXEMPLO 4: Matriz Transposta
 * =============================
 * A transposta de uma matriz é obtida trocando linhas por colunas.
 * Se A[i][j] = B[j][i], então B é a transposta de A.
 */
public class Exemplo04_MatrizTransposta {
    public static void main(String[] args) {
        System.out.println("=== EXEMPLO 4: Matriz Transposta ===\n");

        // Matriz original 2x3
        int[][] original = {
            {1, 2, 3},
            {4, 5, 6}
        };

        System.out.println("Matriz Original (2x3):");
        imprimir(original);

        // === CALCULAR TRANSPOSTA ===
        // Dimensões: 2x3 → 3x2
        int linhas = original.length;
        int colunas = original[0].length;
        int[][] transposta = new int[colunas][linhas];

        for (int i = 0; i < linhas; i++) {
            for (int j = 0; j < colunas; j++) {
                transposta[j][i] = original[i][j];
            }
        }

        System.out.println("\nMatriz Transposta (3x2):");
        imprimir(transposta);

        // === VERIFICAR SE É TRANSPOSTA ===
        System.out.println("\n--- Verificação ---");
        System.out.println("Elemento original[0][1] = " + original[0][1] + " = transposta[1][0] = " + transposta[1][0]);

        // === EXEMPLO: MATRIZ QUADRADA ===
        System.out.println("\n--- Matriz quadrada 3x3 ---");
        int[][] quadrada = {
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9}
        };

        System.out.println("Original:");
        imprimir(quadrada);

        System.out.println("\nTransposta:");
        int[][] transpQuadrada = getTransposta(quadrada);
        imprimir(transpQuadrada);

        // === VERIFICAR SE É SIMÉTRICA ===
        System.out.println("\n--- Verificar matriz simétrica ---");
        System.out.println("A matriz original é simétrica? " + verificarSimetrica(quadrada));

        int[][] simetrica = {
            {1, 2, 3},
            {2, 5, 6},
            {3, 6, 9}
        };
        System.out.println("A matriz simetrica é simétrica? " + verificarSimetrica(simetrica));
    }

    static void imprimir(int[][] m) {
        for (int i = 0; i < m.length; i++) {
            System.out.print("[ ");
            for (int j = 0; j < m[i].length; j++) {
                System.out.print(m[i][j] + " ");
            }
            System.out.println("]");
        }
    }

    static int[][] getTransposta(int[][] m) {
        int[][] t = new int[m[0].length][m.length];
        for (int i = 0; i < m.length; i++) {
            for (int j = 0; j < m[0].length; j++) {
                t[j][i] = m[i][j];
            }
        }
        return t;
    }

    static boolean verificarSimetrica(int[][] m) {
        if (m.length != m[0].length) return false;
        int[][] t = getTransposta(m);
        for (int i = 0; i < m.length; i++) {
            for (int j = 0; j < m[0].length; j++) {
                if (m[i][j] != t[i][j]) return false;
            }
        }
        return true;
    }
}

/*
 * RESUMO:
 * =======
 * - Transposta: linha[i][j] → coluna[j][i]
 * - Matriz simétrica: M == M^T (transpose)
 * - Útil em algebra linear e jogos
 */