/**
 * EXEMPLO 1: Criação e Manipulação de Matrizes
 * ==============================================
 * Este exemplo ensina como criar matrizes em Java
 * e acessar seus elementos.
 */
public class Exemplo01_CriacaoMatrizes {
    public static void main(String[] args) {
        System.out.println("=== EXEMPLO 1: Criação de Matrizes ===\n");

        // === CRIAÇÃO BÁSICA ===
        System.out.println("--- Criação básica ---");

        // Criar matriz 2x3 (2 linhas, 3 colunas)
        int[][] matriz1 = new int[2][3];

        // Atribuir valores
        matriz1[0][0] = 10;
        matriz1[0][1] = 20;
        matriz1[0][2] = 30;
        matriz1[1][0] = 40;
        matriz1[1][1] = 50;
        matriz1[1][2] = 60;

        System.out.println("matriz1[0][0] = " + matriz1[0][0]);
        System.out.println("matriz1[1][2] = " + matriz1[1][2]);

        // === CRIAÇÃO COM INICIALIZAÇÃO DIRETA ===
        System.out.println("\n--- Criação com inicialização direta ---");

        int[][] matriz2 = {
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9}
        };

        System.out.println("Matriz 3x3:");
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print(matriz2[i][j] + " ");
            }
            System.out.println();
        }

        // === ACESSANDO PROPRIEDADES ===
        System.out.println("\n--- Propriedades da matriz ---");
        System.out.println("Número de linhas: " + matriz2.length);
        System.out.println("Número de colunas: " + matriz2[0].length);

        // === MATRIZ DE STRINGS ===
        System.out.println("\n--- Matriz de Strings ---");
        String[][] nomes = {
            {"Ana", "Maria", "João"},
            {"Carlos", "Pedro", "Lucas"}
        };

        System.out.println("nomes[0][1] = " + nomes[0][1]);
        System.out.println("nomes[1][0] = " + nomes[1][0]);

        // === MATRIZ DE DOUBLE (notas) ===
        System.out.println("\n--- Matriz de Notas ---");
        double[][] notas = {
            {8.5, 7.0, 9.2},
            {6.8, 8.0, 7.5}
        };

        // Primeiro aluno, segunda nota
        System.out.println("Aluno 1, Nota 2: " + notas[0][1]);

        // === MATRIZ BOOLEAN ===
        System.out.println("\n--- Matriz de Presença ---");
        boolean[][] presenca = {
            {true, false, true},
            {true, true, false}
        };

        if (presenca[0][1]) {
            System.out.println("Aluno 1 estava presente na aula 2");
        }

        // === IMPRIMIR MATRIZ FORMATADA ===
        System.out.println("\n--- Impressão formatada ---");
        int[][] teste = {
            {10, 20, 30},
            {40, 50, 60}
        };

        System.out.println("┌───┬───┬───┐");
        for (int i = 0; i < teste.length; i++) {
            System.out.print("│ ");
            for (int j = 0; j < teste[i].length; j++) {
                System.out.printf("%2d │ ", teste[i][j]);
            }
            System.out.println();
            if (i < teste.length - 1) {
                System.out.println("├───┼───┼───┤");
            }
        }
        System.out.println("└───┴───┴───┘");
    }
}

/*
 * RESUMO:
 * =======
 * - int[][] nome = new int[linhas][colunas]
 * - Acesso: matriz[linha][coluna]
 * - Inicialização: {{1,2}, {3,4}}
 * - .length → número de linhas
 * - matriz[0].length → número de colunas
 */