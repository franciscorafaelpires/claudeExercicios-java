/**
 * EXEMPLO 5: Arrays Multidimensionais
 * ====================================
 * Arrays podem ter múltiplas dimensões. O mais comum é o array 2D
 * (matriz), que pode ser visualizado como uma tabela.
 */
public class Exemplo05_ArraysMultidimensionais {
    public static void main(String[] args) {
        System.out.println("=== EXEMPLO 5: Arrays Multidimensionais ===\n");

        // === CRIANDO UM ARRAY 2D ===
        System.out.println("--- Criando matriz 3x3 ---");

        // Forma 1: new tipo[linhas][colunas]
        int[][] matriz1 = new int[3][3];

        // Atribuindo valores
        matriz1[0][0] = 1;
        matriz1[0][1] = 2;
        matriz1[0][2] = 3;
        matriz1[1][0] = 4;
        matriz1[1][1] = 5;
        matriz1[1][2] = 6;
        matriz1[2][0] = 7;
        matriz1[2][1] = 8;
        matriz1[2][2] = 9;

        // Forma 2: Inicialização direta (mais prática)
        int[][] matriz2 = {
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9}
        };

        // === VISUALIZANDO A MATRIZ ===
        System.out.println("\n--- Matriz 3x3 ---");
        for (int linha = 0; linha < 3; linha++) {
            for (int col = 0; col < 3; col++) {
                System.out.print(matriz2[linha][col] + " ");
            }
            System.out.println(); // Nova linha após cada linha da matriz
        }

        // === EXEMPLO PRÁTICO: Notas de alunos ===
        System.out.println("\n--- Exemplo prático: Notas de alunos ---");

        // 4 alunos, 3 avaliações
        String[] alunos = {"Ana", "Bruno", "Carlos", "Diana"};
        double[][] notas = {
            {8.5, 9.0, 7.8},  // Notas da Ana
            {7.0, 6.5, 8.0},  // Notas do Bruno
            {9.2, 8.8, 9.5},  // Notas do Carlos
            {7.5, 8.2, 7.0}   // Notas da Diana
        };

        // Calcular média de cada aluno
        System.out.println("Média dos alunos:");
        System.out.println("-----------------");
        for (int i = 0; i < alunos.length; i++) {
            double soma = 0;
            for (int j = 0; j < notas[i].length; j++) {
                soma += notas[i][j];
            }
            double media = soma / notas[i].length;
            System.out.printf("%s: %.2f%n", alunos[i], media);
        }

        // === ARRAY IRREGULAR (JAGGED ARRAY) ===
        System.out.println("\n--- Array irregular (jagged) ---");
        // Cada linha pode ter tamanho diferente
        int[][] arrayIrregular = new int[3][];
        arrayIrregular[0] = new int[2];  // 2 colunas
        arrayIrregular[1] = new int[3];  // 3 colunas
        arrayIrregular[2] = new int[4];  // 4 colunas

        // Preencher com valores
        arrayIrregular[0][0] = 1;
        arrayIrregular[0][1] = 2;

        arrayIrregular[1][0] = 3;
        arrayIrregular[1][1] = 4;
        arrayIrregular[1][2] = 5;

        arrayIrregular[2][0] = 6;
        arrayIrregular[2][1] = 7;
        arrayIrregular[2][2] = 8;
        arrayIrregular[2][3] = 9;

        // Percorrer array irregular
        for (int i = 0; i < arrayIrregular.length; i++) {
            System.out.print("Linha " + i + ": ");
            for (int j = 0; j < arrayIrregular[i].length; j++) {
                System.out.print(arrayIrregular[i][j] + " ");
            }
            System.out.println();
        }

        // === MATRIZ DE STRINGS ===
        System.out.println("\n--- Matriz de Strings ---");
        String[][] agenda = {
            {"Seg", "Reunião"},
            {"Ter", "Apresentação"},
            {"Qua", "Entrega projeto"},
            {"Qui", "Revisão código"},
            {"Sex", "Deploy"}
        };

        for (int i = 0; i < agenda.length; i++) {
            System.out.println(agenda[i][0] + ": " + agenda[i][1]);
        }

        // === ARRAY 3D ===
        System.out.println("\n--- Array 3D (Cubo) ---");
        int[][][] cubo = new int[2][2][2];
        cubo[0][0][0] = 1;
        cubo[0][0][1] = 2;
        cubo[0][1][0] = 3;
        cubo[0][1][1] = 4;
        cubo[1][0][0] = 5;
        cubo[1][0][1] = 6;
        cubo[1][1][0] = 7;
        cubo[1][1][1] = 8;

        System.out.println("cubo[1][1][1] = " + cubo[1][1][1]);
    }
}

/*
 * RESUMO DOS CONCEITOS APRENDIDOS:
 * ================================
 *
 * 1. Array 2D (matriz):
 *    int[][] matriz = new int[3][3];  // 3 linhas, 3 colunas
 *    - Primeiro índice = linha
 *    - Segundo índice = coluna
 *
 * 2. Visualização de matriz 3x3:
 *    ┌───┬───┬───┐
 *    │ 1 │ 2 │ 3 │  ← linha 0
 *    ├───┼───┼───┤
 *    │ 4 │ 5 │ 6 │  ← linha 1
 *    ├───┼───┼───┤
 *    │ 7 │ 8 │ 9 │  ← linha 2
 *    └───┴───┴───┘
 *     ↑   ↑   ↑
 *   col 0  1   2
 *
 * 3. Array irregular (jagged):
 *    - Cada linha pode ter tamanho diferente
 *    - Útil quando dados não são uniformes
 *
 * 4. Array multidimensional:
 *    - Pode ter quantas dimensões quiser
 *    - int[][][] array3D = new int[2][2][2]
 */