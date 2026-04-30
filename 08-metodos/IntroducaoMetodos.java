/**
 * Exercício: Introdução a Métodos em Java
 *
 * CONCEITOS APRENDIDOS:
 * - O que é um método
 * - Como criar e chamar métodos
 * - Parâmetros e retorno
 * - Diferentes tipos de métodos
 *
 * O QUE É UM MÉTODO?
 * Um método é um bloco de código que executa uma tarefa específica.
 * Pode ser chamado (invocado) várias vezes.
 * Funciona como uma função em outras linguagens.
 *
 * ESTRUTURA:
 * modificador tipoRetorno nomeMetodo(parametros) {
 *     // código
 *     return valor;
 * }
 *
 * INSTRUCOES:
 * 1. Compile: javac IntroducaoMetodos.java
 * 2. Execute: java IntroducaoMetodos
 */

public class IntroducaoMetodos {
    public static void main(String[] args) {
        System.out.println("=== Introdução a Métodos ===\n");

        // ================================================
        // CHAMANDO MÉTODOS
        // ================================================

        // Chamando método sem parâmetro e sem retorno
        saudar();

        // Chamando método com parâmetro
        int resultado = somar(5, 3);
        System.out.println("Soma de 5 + 3 = " + resultado);

        // Método com múltiplos parâmetros
        int maior = encontrarMaior(10, 25, 15);
        System.out.println("Maior de (10, 25, 15) = " + maior);

        // ================================================
        // MÉTODOS COM DIFERENTES TIPOS DE RETORNO
        // ================================================
        System.out.println("\n--- Diferentes Tipos de Retorno ---");

        // Retorna boolean
        if (ehPar(10)) {
            System.out.println("10 é par");
        }

        // Retorna String
        String saudacao = gerarSaudacao("João", 25);
        System.out.println(saudacao);

        // Retorna array
        int[] numeros = {1, 2, 3, 4, 5};
        double media = calcularMedia(numeros);
        System.out.printf("Média dos números: %.2f%n", media);

        // ================================================
        // MÉTODOS VOID (sem retorno)
        // ================================================
        System.out.println("\n--- Métodos Void ---");
        imprimirMensagem("Olá, mundo!");
        System.out.println("Mensagem impressa acima.");

        // ================================================
        // CHAMADAS EM CADEIA
        // ================================================
        System.out.println("\n--- Chamadas em Cadeia ---");
        int soma = somar(somar(1, 2), somar(3, 4));
        System.out.println("(1+2) + (3+4) = " + soma);
    }

    // ================================================
    // MÉTODO SEM PARÂMETRO E SEM RETORNO
    // ================================================
    public static void saudar() {
        System.out.println("Olá! Seja bem-vindo!");
    }

    // ================================================
    // MÉTODO COM PARÂMETROS E RETORNO
    // ================================================
    public static int somar(int a, int b) {
        return a + b;
    }

    // ================================================
    // MÉTODO COM MÚLTIPLOS PARÂMETROS
    // ================================================
    public static int encontrarMaior(int a, int b, int c) {
        int maior = a;
        if (b > maior) maior = b;
        if (c > maior) maior = c;
        return maior;
    }

    // ================================================
    // MÉTODO COM RETORNO BOOLEAN
    // ================================================
    public static boolean ehPar(int numero) {
        return numero % 2 == 0;
    }

    // ================================================
    // MÉTODO COM RETORNO STRING
    // ================================================
    public static String gerarSaudacao(String nome, int idade) {
        return "Olá, " + nome + "! Você tem " + idade + " anos.";
    }

    // ================================================
    // MÉTODO COM PARÂMETRO ARRAY
    // ================================================
    public static double calcularMedia(int[] numeros) {
        int soma = 0;
        for (int numero : numeros) {
            soma += numero;
        }
        return (double) soma / numeros.length;
    }

    // ================================================
    // MÉTODO VOID COM PARÂMETRO
    // ================================================
    public static void imprimirMensagem(String mensagem) {
        System.out.println("[MENSAGEM] " + mensagem);
    }
}

/**
 * SAÍDA ESPERADA:
 * === Introdução a Métodos ===
 *
 * Olá! Seja bem-vindo!
 * Soma de 5 + 3 = 8
 * Maior de (10, 25, 15) = 25
 *
 * --- Diferentes Tipos de Retorno ---
 * 10 é par
 * Olá, João! Você tem 25 anos.
 * Média dos números: 3.00
 *
 * --- Métodos Void ---
 * [MENSAGEM] Olá, mundo!
 * Mensagem impressa acima.
 *
 * --- Chamadas em Cadeia ---
 * (1+2) + (3+4) = 10
 */
