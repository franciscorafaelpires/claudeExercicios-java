/**
 * Exercício: Sequência de Fibonacci
 *
 * CONCEITOS APRENDIDOS:
 * - O que é Fibonacci
 * - Implementação iterativa
 * - Implementação recursiva
 * - Comparação de performance
 *
 * SEQUÊNCIA DE FIBONACCI:
 * 0, 1, 1, 2, 3, 5, 8, 13, 21, 34, 55, 89, 144...
 *
 * FÓRMULA:
 * fib(n) = fib(n-1) + fib(n-2)
 * Começa com fib(0) = 0 e fib(1) = 1
 *
 * INSTRUCOES:
 * 1. Compile: javac Fibonacci.java
 * 2. Execute: java Fibonacci
 */

import java.util.Arrays;

public class Fibonacci {
    public static void main(String[] args) {
        System.out.println("=== Fibonacci ===\n");

        // ================================================
        // GERAR SEQUÊNCIA
        // ================================================
        System.out.println("--- Sequência de Fibonacci ---");
        System.out.print("Primeiros 15 números: ");
        for (int i = 0; i < 15; i++) {
            System.out.print(fibonacciIterativo(i) + " ");
        }
        System.out.println();

        // ================================================
        // FIBONACCI NO POSIÇÃO N
        // ================================================
        System.out.println("\n--- Fibonacci na posição n ---");
        System.out.println("fib(0) = " + fibonacciIterativo(0));
        System.out.println("fib(1) = " + fibonacciIterativo(1));
        System.out.println("fib(5) = " + fibonacciIterativo(5));
        System.out.println("fib(10) = " + fibonacciIterativo(10));
        System.out.println("fib(20) = " + fibonacciIterativo(20));
        System.out.println("fib(46) = " + fibonacciIterativo(46) + " (quase limite do int)");

        // ================================================
        // RECURSIVO VS ITERATIVO
        // ================================================
        System.out.println("\n--- Comparação: Recursivo vs Iterativo ---");

        long inicio, fim;

        // Iterativo
        inicio = System.nanoTime();
        long resultadoIterativo = fibonacciIterativo(40);
        fim = System.nanoTime();
        System.out.println("Iterativo fib(40) = " + resultadoIterativo + " em " + (fim - inicio) + " ns");

        // Recursivo (comentado porque é muito lento!)
        System.out.println("Recursivo fib(40) seria muito lento (~2 minutos)");
        System.out.println("Usando memoização seria rápido");

        // Recursivo com memoização
        System.out.println("\n--- Recursivo com Memoização ---");
        long[] memo = new long[100];
        Arrays.fill(memo, -1);

        inicio = System.nanoTime();
        long resultadoMemo = fibonacciMemoizacao(40, memo);
        fim = System.nanoTime();
        System.out.println("Memoização fib(40) = " + resultadoMemo + " em " + (fim - inicio) + " ns");

        // ================================================
        // VERIFICAR SE É FIBONACCI
        // ================================================
        System.out.println("\n--- Verificar Fibonacci ---");
        verificarFibonacci(34);
        verificarFibonacci(35);
        verificarFibonacci(55);
    }

    // ================================================
    // FIBONACCI ITERATIVO (recomendado)
    // Complexidade: O(n)
    // ================================================
    public static long fibonacciIterativo(int n) {
        if (n <= 1) {
            return n;
        }

        long fib1 = 0;
        long fib2 = 1;
        long resultado = 0;

        for (int i = 2; i <= n; i++) {
            resultado = fib1 + fib2;
            fib1 = fib2;
            fib2 = resultado;
        }

        return resultado;
    }

    // ================================================
    // FIBONACCI RECURSIVO (lento para n grandes)
    // Complexidade: O(2^n) - EXPONENCIAL!
    // ================================================
    public static long fibonacciRecursivo(int n) {
        if (n <= 1) {
            return n;
        }
        return fibonacciRecursivo(n - 1) + fibonacciRecursivo(n - 2);
    }

    // ================================================
    // FIBONACCI COM MEMOIZAÇÃO
    // Complexidade: O(n)
    // ================================================
    public static long fibonacciMemoizacao(int n, long[] memo) {
        if (n <= 1) {
            return n;
        }

        if (memo[n] != -1) {
            return memo[n];
        }

        memo[n] = fibonacciMemoizacao(n - 1, memo) + fibonacciMemoizacao(n - 2, memo);
        return memo[n];
    }

    // ================================================
    // VERIFICAR SE UM NÚMERO É FIBONACCI
    // Um número é Fibonacci se e somente se
    // (5*n² + 4) ou (5*n² - 4) for um quadrado perfeito
    // ================================================
    public static void verificarFibonacci(int numero) {
        if (ehFibonacci(numero)) {
            System.out.println(numero + " É um número Fibonacci");
        } else {
            System.out.println(numero + " NÃO é um número Fibonacci");
        }
    }

    public static boolean ehFibonacci(int n) {
        return ehQuadradoPerfeito(5 * n * n + 4) || ehQuadradoPerfeito(5 * n * n - 4);
    }

    public static boolean ehQuadradoPerfeito(long x) {
        if (x < 0) return false;
        long raiz = (long) Math.sqrt(x);
        return raiz * raiz == x;
    }
}

/**
 * SAÍDA ESPERADA:
 * === Fibonacci ===
 *
 * --- Sequência de Fibonacci ---
 * Primeiros 15 números: 0 1 1 2 3 5 8 13 21 34 55 89 144 233 377
 *
 * --- Fibonacci na posição n ---
 * fib(0) = 0
 * fib(1) = 1
 * fib(5) = 5
 * fib(10) = 55
 * fib(20) = 6765
 * fib(46) = 1836311903 (quase limite do int)
 *
 * --- Comparação: Recursivo vs Iterativo ---
 * Iterativo fib(40) = 102334155 em 1000 ns
 * Recursivo fib(40) seria muito lento (~2 minutos)
 * Usando memoização seria rápido
 *
 * --- Recursivo com Memoização ---
 * Memoização fib(40) = 102334155 em 5000 ns
 *
 * --- Verificar Fibonacci ---
 * 34 É um número Fibonacci
 * 35 NÃO é um número Fibonacci
 * 55 É um número Fibonacci
 */
