/**
 * EXEMPLO 2: Percorrendo Matrizes
 * ================================
 * Diferentes formas de iterar sobre uma matriz.
 */
public class Exemplo02_PercorrerMatrizes {
    public static void main(String[] args) {
        System.out.println("=== EXEMPLO 2: Percorrendo Matrizes ===\n");

        int[][] matriz = {
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9}
        };

        // === MÉTODO 1: for aninhado tradicional ===
        System.out.println("--- For aninhado tradicional ---");
        for (int linha = 0; linha < matriz.length; linha++) {
            for (int col = 0; col < matriz[linha].length; col++) {
                System.out.print(matriz[linha][col] + " ");
            }
            System.out.println();
        }

        // === MÉTODO 2: for-each (não recomendado para matrizes) ===
        System.out.println("\n--- For-each ---");
        for (int[] linha : matriz) {
            for (int elemento : linha) {
                System.out.print(elemento + " ");
            }
            System.out.println();
        }

        // === EXEMPLO PRÁTICO: Somar todos os elementos ===
        System.out.println("\n--- Exemplo: Soma total ---");
        int soma = 0;
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                soma += matriz[i][j];
            }
        }
        System.out.println("Soma total: " + soma); // Resultado: 45

        // === EXEMPLO PRÁTICO: Somar por linha ===
        System.out.println("\n--- Exemplo: Soma por linha ---");
        for (int i = 0; i < matriz.length; i++) {
            int somaLinha = 0;
            for (int j = 0; j < matriz[i].length; j++) {
                somaLinha += matriz[i][j];
            }
            System.out.println("Linha " + i + ": " + somaLinha);
        }

        // === EXEMPLO PRÁTICO: Somar por coluna ===
        System.out.println("\n--- Exemplo: Soma por coluna ---");
        int colunas = matriz[0].length;
        for (int j = 0; j < colunas; j++) {
            int somaColuna = 0;
            for (int i = 0; i < matriz.length; i++) {
                somaColuna += matriz[i][j];
            }
            System.out.println("Coluna " + j + ": " + somaColuna);
        }

        // === EXEMPLO PRÁTICO: Maior elemento ===
        System.out.println("\n--- Exemplo: Maior elemento ---");
        int maior = matriz[0][0];
        int posLinha = 0, posCol = 0;

        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                if (matriz[i][j] > maior) {
                    maior = matriz[i][j];
                    posLinha = i;
                    posCol = j;
                }
            }
        }
        System.out.println("Maior: " + maior + " na posição [" + posLinha + "][" + posCol + "]");
    }
}

/*
 * RESUMO:
 * =======
 * Use loops aninhados: for (linha) { for (coluna) }
 * - Use .length para linhas
 * - Use matriz[0].length para colunas
 * - Para saber dimensões dinâmicas, use o primeiro elemento
 */