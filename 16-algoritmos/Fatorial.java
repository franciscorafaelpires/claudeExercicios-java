/**
 * Exercício: Fatorial - Iterativo e Recursivo
 *
 * CONCEITOS APRENDIDOS:
 * - O que é fatorial
 * - Implementação iterativa
 * - Implementação recursiva
 * - Casos especiais (0! = 1)
 *
 * O QUE É FATORIAL?
 * n! = n × (n-1) × (n-2) × ... × 2 × 1
 * Exemplo: 5! = 5 × 4 × 3 × 2 × 1 = 120
 *
 * CASOS ESPECIAIS:
 * - 0! = 1 (por definição)
 * - 1! = 1
 * - Fatoriais negativos não existem
 *
 * INSTRUCOES:
 * 1. Compile: javac Fatorial.java
 * 2. Execute: java Fatorial
 */

public class Fatorial {
    public static void main(String[] args) {
        System.out.println("=== Fatorial ===\n");

        // ================================================
        // MOSTRAR FATORIAIS
        // ================================================
        System.out.println("--- Fatoriais de 0 a 20 ---");
        for (int i = 0; i <= 20; i++) {
            System.out.println(i + "! = " + fatorialIterativo(i));
        }

        // ================================================
        // COMPARAR MÉTODOS
        // ================================================
        System.out.println("\n--- Comparação: Iterativo vs Recursivo ---");

        // Iterativo
        long inicio = System.nanoTime();
        long resultado1 = fatorialIterativo(20);
        long fim = System.nanoTime();
        System.out.println("Iterativo 20! = " + resultado1 + " em " + (fim - inicio) + " ns");

        // Recursivo
        inicio = System.nanoTime();
        long resultado2 = fatorialRecursivo(20);
        fim = System.nanoTime();
        System.out.println("Recursivo 20! = " + resultado2 + " em " + (fim - inicio) + " ns");

        // ================================================
        // VALIDAÇÃO
        // ================================================
        System.out.println("\n--- Validação ---");
        validarFatorial(0, 1);
        validarFatorial(1, 1);
        validarFatorial(5, 120);
        validarFatorial(10, 3628800);

        // ================================================
        // USANDO BIGINTEGER PARA NÚMEROS GRANDES
        // ================================================
        System.out.println("\n--- Fatorial com BigInteger ---");
        System.out.println("100! = ");
        System.out.println(fatorialBigInteger(100));
    }

    // ================================================
    // FATORIAL ITERATIVO (recomendado para grandes n)
    // Complexidade: O(n)
    // ================================================
    public static long fatorialIterativo(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("Fatorial não existe para números negativos");
        }

        long resultado = 1;
        for (int i = 2; i <= n; i++) {
            resultado *= i;
        }
        return resultado;
    }

    // ================================================
    // FATORIAL RECURSIVO
    // Complexidade: O(n)
    // ================================================
    public static long fatorialRecursivo(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("Fatorial não existe para números negativos");
        }

        if (n <= 1) {
            return 1; // Caso base: 0! = 1 e 1! = 1
        }

        return n * fatorialRecursivo(n - 1);
    }

    // ================================================
    // FATORIAL COM BIGINTEGER (para n > 20)
    // ================================================
    public static java.math.BigInteger fatorialBigInteger(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("Fatorial não existe para números negativos");
        }

        java.math.BigInteger resultado = java.math.BigInteger.ONE;
        for (int i = 2; i <= n; i++) {
            resultado = resultado.multiply(java.math.BigInteger.valueOf(i));
        }
        return resultado;
    }

    public static void validarFatorial(int n, long esperado) {
        long resultado = fatorialIterativo(n);
        if (resultado == esperado) {
            System.out.println(n + "! = " + resultado + " ✓");
        } else {
            System.out.println(n + "! = " + resultado + " ✗ (esperado: " + esperado + ")");
        }
    }
}

/**
 * SAÍDA ESPERADA:
 * === Fatorial ===
 *
 * --- Fatoriais de 0 a 20 ---
 * 0! = 1
 * 1! = 1
 * 2! = 2
 * 3! = 6
 * 4! = 24
 * 5! = 120
 * 6! = 720
 * 7! = 5040
 * 8! = 40320
 * 9! = 362880
 * 10! = 3628800
 * 11! = 39916800
 * 12! = 479001600
 * 13! = 6227020800
 * 14! = 87178291200
 * 15! = 1307674368000
 * 16! = 20922789888000
 * 17! = 355687428096000
 * 18! = 6402373705728000
 * 19! = 121645100408832000
 * 20! = 2432902008176640000
 *
 * --- Comparação: Iterativo vs Recursivo ---
 * Iterativo 20! = 2432902008176640000 em 1000 ns
 * Recursivo 20! = 2432902008176640000 em 2000 ns
 *
 * --- Validação ---
 * 0! = 1 ✓
 * 1! = 1 ✓
 * 5! = 120 ✓
 * 10! = 3628800 ✓
 *
 * --- Fatorial com BigInteger ---
 * 100! =
 * 933262154439441526681992908141714362496626648742629172446238945521...
 */
