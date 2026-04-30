/**
 * Exercício: Jogo da Velha com Matrizes
 *
 * CONCEITOS APRENDIDOS:
 * - Aplicar matrizes em projeto prático
 * - Lógica de jogo
 * - Verificar vitória
 * - Tabuleiro 3x3
 *
 * INSTRUCOES:
 * 1. Compile: javac JogoVelha.java
 * 2. Execute: java JogoVelha
 */

import java.util.Scanner;

public class JogoVelha {
    private String[][] tabuleiro;
    private String jogadorAtual;

    public JogoVelha() {
        tabuleiro = new String[3][3];
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                tabuleiro[i][j] = " ";
            }
        }
        jogadorAtual = "X";
    }

    public void jogar() {
        Scanner scanner = new Scanner(System.in);
        boolean jogoAtivo = true;
        int jogadas = 0;

        while (jogoAtivo) {
            System.out.println("\n=== Jogo da Velha ===");
            imprimirTabuleiro();

            System.out.print("Jogador " + jogadorAtual + " - Digite linha (0-2): ");
            int linha = scanner.nextInt();
            System.out.print("Digite coluna (0-2): ");
            int coluna = scanner.nextInt();

            if (linha < 0 || linha > 2 || coluna < 0 || coluna > 2) {
                System.out.println("Coordenadas inválidas!");
                continue;
            }

            if (!tabuleiro[linha][coluna].equals(" ")) {
                System.out.println("Posição já ocupada!");
                continue;
            }

            tabuleiro[linha][coluna] = jogadorAtual;
            jogadas++;

            if (verificarVitoria()) {
                System.out.println("\n*** Jogador " + jogadorAtual + " venceu! ***");
                imprimirTabuleiro();
                jogoAtivo = false;
            } else if (jogadas == 9) {
                System.out.println("\n*** Empate! ***");
                imprimirTabuleiro();
                jogoAtivo = false;
            } else {
                jogadorAtual = jogadorAtual.equals("X") ? "O" : "X";
            }
        }
        scanner.close();
    }

    public void imprimirTabuleiro() {
        System.out.println();
        System.out.println("  0   1   2");
        for (int i = 0; i < 3; i++) {
            System.out.print(i + " ");
            for (int j = 0; j < 3; j++) {
                System.out.print("[" + tabuleiro[i][j] + "]");
                if (j < 2) System.out.print(" ");
            }
            System.out.println();
        }
    }

    public boolean verificarVitoria() {
        // Verificar linhas
        for (int i = 0; i < 3; i++) {
            if (tabuleiro[i][0].equals(jogadorAtual) &&
                tabuleiro[i][1].equals(jogadorAtual) &&
                tabuleiro[i][2].equals(jogadorAtual)) {
                return true;
            }
        }

        // Verificar colunas
        for (int j = 0; j < 3; j++) {
            if (tabuleiro[0][j].equals(jogadorAtual) &&
                tabuleiro[1][j].equals(jogadorAtual) &&
                tabuleiro[2][j].equals(jogadorAtual)) {
                return true;
            }
        }

        // Verificar diagonais
        if (tabuleiro[0][0].equals(jogadorAtual) &&
            tabuleiro[1][1].equals(jogadorAtual) &&
            tabuleiro[2][2].equals(jogadorAtual)) {
            return true;
        }

        if (tabuleiro[0][2].equals(jogadorAtual) &&
            tabuleiro[1][1].equals(jogadorAtual) &&
            tabuleiro[2][0].equals(jogadorAtual)) {
            return true;
        }

        return false;
    }

    public static void main(String[] args) {
        JogoVelha jogo = new JogoVelha();
        jogo.jogar();
    }
}

/**
 * SAÍDA ESPERADA:
 * === Jogo da Velha ===
 *
 *   0   1   2
 * 0 [ ] [ ] [ ]
 * 1 [ ] [ ] [ ]
 * 2 [ ] [ ] [ ]
 *
 * Jogador X - Digite linha (0-2): 1
 * Digite coluna (0-2): 1
 *
 * === Jogo da Velha ===
 *   0   1   2
 * 0 [ ] [ ] [ ]
 * 1 [ ] [X] [ ]
 * 2 [ ] [ ] [ ]
 * ...
 */
