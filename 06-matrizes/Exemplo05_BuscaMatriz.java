/**
 * EXEMPLO 5: Busca em Matrizes
 * =============================
 * Diferentes técnicas de busca: encontrar elemento,
 * encontrar posição, buscar em linha/coluna específica.
 */
public class Exemplo05_BuscaMatriz {
    public static void main(String[] args) {
        System.out.println("=== EXEMPLO 5: Busca em Matrizes ===\n");

        int[][] matriz = {
            {10, 25, 30},
            {45, 15, 60},
            {70, 85, 90}
        };

        // === BUSCAR ELEMENTO ===
        System.out.println("--- Buscar elemento 15 ---");
        int alvo = 15;
        boolean encontrado = false;
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                if (matriz[i][j] == alvo) {
                    System.out.println("Encontrado na posição [" + i + "][" + j + "]");
                    encontrado = true;
                    break;
                }
            }
            if (encontrado) break;
        }
        if (!encontrado) System.out.println("Não encontrado");

        // === ENCONTRAR MAIOR E MENOR ===
        System.out.println("\n--- Maior e menor elemento ---");
        int maior = matriz[0][0];
        int menor = matriz[0][0];
        int posMaiorL = 0, posMaiorC = 0;
        int posMenorL = 0, posMenorC = 0;

        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                if (matriz[i][j] > maior) {
                    maior = matriz[i][j];
                    posMaiorL = i;
                    posMaiorC = j;
                }
                if (matriz[i][j] < menor) {
                    menor = matriz[i][j];
                    posMenorL = i;
                    posMenorC = j;
                }
            }
        }
        System.out.println("Maior: " + maior + " na [" + posMaiorL + "][" + posMaiorC + "]");
        System.out.println("Menor: " + menor + " na [" + posMenorL + "][" + posMenorC + "]");

        // === BUSCAR EM LINHA ESPECÍFICA ===
        System.out.println("\n--- Buscar maior na linha 1 ---");
        int linhaBusca = 1;
        int maiorLinha = matriz[linhaBusca][0];
        int colMaior = 0;
        for (int j = 1; j < matriz[linhaBusca].length; j++) {
            if (matriz[linhaBusca][j] > maiorLinha) {
                maiorLinha = matriz[linhaBusca][j];
                colMaior = j;
            }
        }
        System.out.println("Maior na linha " + linhaBusca + ": " + maiorLinha + " na coluna " + colMaior);

        // === BUSCAR POR CONDIÇÃO ===
        System.out.println("\n--- Elementos maiores que 50 ---");
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                if (matriz[i][j] > 50) {
                    System.out.println("[" + i + "][" + j + "] = " + matriz[i][j]);
                }
            }
        }

        // === DIAGONAL PRINCIPAL ===
        System.out.println("\n--- Diagonal principal ---");
        if (matriz.length == matriz[0].length) {
            for (int i = 0; i < matriz.length; i++) {
                System.out.println("matriz[" + i + "][" + i + "] = " + matriz[i][i]);
            }
        }
    }
}

/*
 * RESUMO:
 * =======
 * - Use loops aninhados para buscar
 * - Você pode buscar por valor, posição, ou condição
 * - Para diagonal: matriz[i][i]
 */