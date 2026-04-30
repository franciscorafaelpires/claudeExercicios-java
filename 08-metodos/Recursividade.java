/**
 * Exercício: Recursividade em Java
 *
 * CONCEITOS APRENDIDOS:
 * - O que é recursão
 * - Como criar métodos recursivos
 * - Caso base e caso recursivo
 * - Exemplos clássicos: fatorial, fibonacci
 * - Vantagens e desvantagens
 *
 * O QUE É RECURSÃO?
 * Recursão é quando um método chama a si mesmo.
 * É como uma matrioshka (boneca russa) - cada chamada abre outra igual.
 *
 * IMPORTANTE:
 * - Todo método recursivo precisa de um CASO BASE (para parar)
 * - Sem caso base = loop infinito = StackOverflowError!
 *
 * INSTRUCOES:
 * 1. Compile: javac Recursividade.java
 * 2. Execute: java Recursividade
 */

public class Recursividade {
    public static void main(String[] args) {
        System.out.println("=== Recursividade ===\n");

        // ================================================
        // FATORIAL
        // ================================================
        System.out.println("--- Fatorial ---");
        System.out.println("5! = " + fatorial(5));
        System.out.println("0! = " + fatorial(0));
        System.out.println("10! = " + fatorial(10));

        // ================================================
        // FIBONACCI
        // ================================================
        System.out.println("\n--- Fibonacci ---");
        System.out.print("Sequência: ");
        for (int i = 0; i <= 10; i++) {
            System.out.print(fibonacci(i) + " ");
        }
        System.out.println();

        // ================================================
        // POTÊNCIA
        // ================================================
        System.out.println("\n--- Potência ---");
        System.out.println("2^10 = " + potencia(2, 10));
        System.out.println("3^4 = " + potencia(3, 4));
        System.out.println("5^0 = " + potencia(5, 0));

        // ================================================
        // CONTAGEM REGRESSIVA
        // ================================================
        System.out.println("\n--- Contagem Regressiva ---");
        contagemRegressiva(5);

        // ================================================
        // SOMA DE ARRAY
        // ================================================
        System.out.println("\n--- Soma de Array Recursiva ---");
        int[] numeros = {1, 2, 3, 4, 5};
        System.out.println("Array: [1, 2, 3, 4, 5]");
        System.out.println("Soma: " + somarArray(numeros, 0));

        // ================================================
        // INVERTER STRING
        // ================================================
        System.out.println("\n--- Inverter String ---");
        System.out.println("'Hello' invertido: " + inverterString("Hello"));
        System.out.println("'Java' invertido: " + inverterString("Java"));

        // ================================================
        // PALÍNDROMO
        // ================================================
        System.out.println("\n--- Palíndromo ---");
        System.out.println("'radar' é palíndromo? " + ehPalindromo("radar"));
        System.out.println("'hello' é palíndromo? " + ehPalindromo("hello"));
        System.out.println("'aibofobia' é palíndromo? " + ehPalindromo("aibofobia"));
    }

    // ================================================
    // FATORIAL
    // 5! = 5 * 4 * 3 * 2 * 1 = 120
    // Caso base: 0! = 1
    // Caso recursivo: n! = n * (n-1)!
    // ================================================
    public static int fatorial(int n) {
        if (n <= 1) {  // Caso base
            return 1;
        }
        return n * fatorial(n - 1);  // Caso recursivo
    }

    // ================================================
    // FIBONACCI
    // 0, 1, 1, 2, 3, 5, 8, 13, 21, 34, 55...
    // Caso base: fib(0) = 0, fib(1) = 1
    // Caso recursivo: fib(n) = fib(n-1) + fib(n-2)
    // ================================================
    public static int fibonacci(int n) {
        if (n <= 1) {  // Caso base
            return n;
        }
        return fibonacci(n - 1) + fibonacci(n - 2);  // Caso recursivo
    }

    // ================================================
    // POTÊNCIA
    // 2^10 = 2 * 2 * 2 * 2 * 2 * 2 * 2 * 2 * 2 * 2 = 1024
    // Caso base: qualquer^0 = 1
    // Caso recursivo: a^b = a * a^(b-1)
    // ================================================
    public static int potencia(int base, int expoente) {
        if (expoente == 0) {  // Caso base
            return 1;
        }
        return base * potencia(base, expoente - 1);  // Caso recursivo
    }

    // ================================================
    // CONTAGEM REGRESSIVA
    // Caso base: quando chega a 0, para
    // Caso recursivo: imprime número e chama com n-1
    // ================================================
    public static void contagemRegressiva(int n) {
        if (n < 0) {  // Caso base
            return;
        }
        System.out.print(n + " ");
        contagemRegressiva(n - 1);  // Caso recursivo
    }

    // ================================================
    // SOMA DE ARRAY
    // Soma elementos do array a partir de um índice
    // Caso base: quando índice >= tamanho, retorna 0
    // Caso recursivo: retorna elemento + soma do resto
    // ================================================
    public static int somarArray(int[] array, int indice) {
        if (indice >= array.length) {  // Caso base
            return 0;
        }
        return array[indice] + somarArray(array, indice + 1);  // Caso recursivo
    }

    // ================================================
    // INVERTER STRING
    // Caso base: string vazia ou 1 caractere
    // Caso recursivo: último caractere + inverter resto
    // ================================================
    public static String inverterString(String str) {
        if (str.length() <= 1) {  // Caso base
            return str;
        }
        // Pega último caractere + inverte o resto
        return str.charAt(str.length() - 1) + inverterString(str.substring(0, str.length() - 1));
    }

    // ================================================
    // PALÍNDROMO
    // String que lida de trás pra frente é igual
    // Caso base: strings vazias ou 1 caractere são palíndromos
    // Caso recursivo: primeiro e último devem ser iguais + interior também
    // ================================================
    public static boolean ehPalindromo(String str) {
        if (str.length() <= 1) {  // Caso base
            return true;
        }
        if (str.charAt(0) != str.charAt(str.length() - 1)) {
            return false;
        }
        return ehPalindromo(str.substring(1, str.length() - 1));
    }
}

/**
 * SAÍDA ESPERADA:
 * === Recursividade ===
 *
 * --- Fatorial ---
 * 5! = 120
 * 0! = 1
 * 10! = 3628800
 *
 * --- Fibonacci ---
 * Sequência: 0 1 1 2 3 5 8 13 21 34 55
 *
 * --- Potência ---
 * 2^10 = 1024
 * 3^4 = 81
 * 5^0 = 1
 *
 * --- Contagem Regressiva ---
 * 5 4 3 2 1 0
 *
 * --- Soma de Array Recursiva ---
 * Array: [1, 2, 3, 4, 5]
 * Soma: 15
 *
 * --- Inverter String ---
 * 'Hello' invertido: olleH
 * 'Java' invertido: avaJ
 *
 * --- Palíndromo ---
 * 'radar' é palíndromo? true
 * 'hello' é palíndromo? false
 * 'aibofobia' é palíndromo? true
 */
