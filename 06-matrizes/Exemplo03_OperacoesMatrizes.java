/**
 * EXEMPLO 3: Operações com Matrizes
 * ==================================
 * Operaciones básicas: soma, subtração, multiplicação escalar,
 * e verificação de igualdade entre matrizes.
 */
public class Exemplo03_OperacoesMatrizes {
    public static void main(String[] args) {
        System.out.println("=== EXEMPLO 3: Operações com Matrizes ===\n");

        int[][] A = {
            {1, 2, 3},
            {4, 5, 6}
        };

        int[][] B = {
            {7, 8, 9},
            {10, 11, 12}
        };

        // === SOMA DE MATRIZES ===
        System.out.println("--- Soma de matrizes (A + B) ---");
        int[][] C = new int[2][3];
        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 3; j++) {
                C[i][j] = A[i][j] + B[i][j];
            }
        }
        imprimirMatriz(C);
        // Resultado: {{8,10,12}, {14,16,18}}

        // === SUBTRAÇÃO DE MATRIZES ===
        System.out.println("\n--- Subtração (B - A) ---");
        int[][] D = new int[2][3];
        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 3; j++) {
                D[i][j] = B[i][j] - A[i][j];
            }
        }
        imprimirMatriz(D);
        // Resultado: {{6,6,6}, {6,6,6}}

        // === MULTIPLICAÇÃO POR ESCALAR ===
        System.out.println("\n--- Multiplicação por escalar (A * 2) ---");
        int[][] E = new int[2][3];
        int escalar = 2;
        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 3; j++) {
                E[i][j] = A[i][j] * escalar;
            }
        }
        imprimirMatriz(E);
        // Resultado: {{2,4,6}, {8,10,12}}

        // === MATRIZ IDENTIDADE 3x3 ===
        System.out.println("\n--- Matriz Identidade 3x3 ---");
        int[][] identidade = new int[3][3];
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (i == j) {
                    identidade[i][j] = 1;
                } else {
                    identidade[i][j] = 0;
                }
            }
        }
        imprimirMatriz(identidade);

        // === VERIFICAR IGUALDADE ===
        System.out.println("\n--- Verificar igualdade ---");
        int[][] m1 = {{1, 2}, {3, 4}};
        int[][] m2 = {{1, 2}, {3, 4}};
        int[][] m3 = {{1, 2}, {3, 5}};

        System.out.println("m1 equals m2: " + verificarIgualdade(m1, m2)); // true
        System.out.println("m1 equals m3: " + verificarIgualdade(m1, m3)); // false
    }

    static void imprimirMatriz(int[][] matriz) {
        for (int i = 0; i < matriz.length; i++) {
            System.out.print("[ ");
            for (int j = 0; j < matriz[i].length; j++) {
                System.out.print(matriz[i][j]);
                if (j < matriz[i].length - 1) System.out.print(", ");
            }
            System.out.println(" ]");
        }
    }

    static boolean verificarIgualdade(int[][] m1, int[][] m2) {
        if (m1.length != m2.length) return false;
        if (m1[0].length != m2[0].length) return false;

        for (int i = 0; i < m1.length; i++) {
            for (int j = 0; j < m1[i].length; j++) {
                if (m1[i][j] != m2[i][j]) return false;
            }
        }
        return true;
    }
}

/*
 * RESUMO:
 * =======
 * Para operar matrizes:
 * 1. Certifique-se que têm as mesmas dimensões
 * 2. Use loops aninhados para processar cada elemento
 * 3. Use índices correspondentes para cada matriz
 */