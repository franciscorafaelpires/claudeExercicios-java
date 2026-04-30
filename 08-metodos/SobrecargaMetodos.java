/**
 * Exercício: Sobrecarga de Métodos
 *
 * CONCEITOS APRENDIDOS:
 * - O que é sobrecarga (overloading)
 * - Como ter múltiplos métodos com o mesmo nome
 * - Diferentes assinaturas de métodos
 * - Regras para sobrecarga
 *
 * O QUE É SOBRECARGA?
 * Sobrecarga permite ter múltiplos métodos com o mesmo nome,
 * mas com parâmetros diferentes (tipo, quantidade ou ordem).
 *
 * O compilador Java decide qual método chamar baseado nos argumentos.
 *
 * REGRAS:
 * - Mesmo nome
 * - Parâmetros diferentes (tipo, quantidade ou ordem)
 * - NÃO importa o tipo de retorno!
 *
 * INSTRUCOES:
 * 1. Compile: javac SobrecargaMetodos.java
 * 2. Execute: java SobrecargaMetodos
 */

public class SobrecargaMetodos {
    public static void main(String[] args) {
        System.out.println("=== Sobrecarga de Métodos ===\n");

        Calculadora calc = new Calculadora();

        // ================================================
        // SOBRECARGA POR NÚMERO DE PARÂMETROS
        // ================================================
        System.out.println("--- Sobrecarga por Quantidade ---");
        System.out.println("Soma 2 números: " + calc.somar(5, 3));
        System.out.println("Soma 3 números: " + calc.somar(5, 3, 2));
        System.out.println("Soma 4 números: " + calc.somar(5, 3, 2, 1));

        // ================================================
        // SOBRECARGA POR TIPO DE PARÂMETROS
        // ================================================
        System.out.println("\n--- Sobrecarga por Tipo ---");
        System.out.println("Soma inteiros: " + calc.somar(10, 20));
        System.out.println("Soma doubles: " + calc.somar(10.5, 20.3));
        System.out.println("Soma strings: " + calc.somar("Olá ", "Mundo"));

        // ================================================
        // SOBRECARGA NA ORDEM DOS PARÂMETROS
        // ================================================
        System.out.println("\n--- Sobrecarga por Ordem ---");
        System.out.println("int + double: " + calc.calcular(10, 5.5));
        System.out.println("double + int: " + calc.calcular(5.5, 10));

        // ================================================
        // IMPRIMIR COM DIFERENTES TIPOS
        // ================================================
        System.out.println("\n--- Imprimir Diferentes Tipos ---");
        calc.imprimir(42);
        calc.imprimir("Texto");
        calc.imprimir(3.14);
        calc.imprimir(true);
    }
}

class Calculadora {
    // ================================================
    // SOBRECARGA: MESMO NOME, PARÂMETROS DIFERENTES
    // ================================================

    // Somar 2 inteiros
    public int somar(int a, int b) {
        System.out.println("  -> somar(int, int)");
        return a + b;
    }

    // Somar 3 inteiros
    public int somar(int a, int b, int c) {
        System.out.println("  -> somar(int, int, int)");
        return a + b + c;
    }

    // Somar 4 inteiros
    public int somar(int a, int b, int c, int d) {
        System.out.println("  -> somar(int, int, int, int)");
        return a + b + c + d;
    }

    // Somar doubles
    public double somar(double a, double b) {
        System.out.println("  -> somar(double, double)");
        return a + b;
    }

    // Concatenar strings
    public String somar(String a, String b) {
        System.out.println("  -> somar(String, String)");
        return a + b;
    }

    // Calcular com int primeiro
    public double calcular(int a, double b) {
        System.out.println("  -> calcular(int, double)");
        return a + b;
    }

    // Calcular com double primeiro
    public double calcular(double a, int b) {
        System.out.println("  -> calcular(double, int)");
        return a + b;
    }

    // Imprimir inteiros
    public void imprimir(int valor) {
        System.out.println("Inteiro: " + valor);
    }

    // Imprimir strings
    public void imprimir(String valor) {
        System.out.println("String: " + valor);
    }

    // Imprimir doubles
    public void imprimir(double valor) {
        System.out.println("Double: " + valor);
    }

    // Imprimir booleanos
    public void imprimir(boolean valor) {
        System.out.println("Boolean: " + valor);
    }
}

/**
 * SAÍDA ESPERADA:
 * === Sobrecarga de Métodos ===
 *
 * --- Sobrecarga por Quantidade ---
 * Soma 2 números: 8
 *   -> somar(int, int, int)
 * Soma 3 números: 10
 *   -> somar(int, int, int, int)
 * Soma 4 números: 11
 *
 * --- Sobrecarga por Tipo ---
 *   -> somar(int, int)
 * Soma inteiros: 30
 *   -> somar(double, double)
 * Soma doubles: 30.8
 *   -> somar(String, String)
 * Soma strings: Olá Mundo
 *
 * --- Sobrecarga por Ordem ---
 *   -> calcular(int, double)
 * int + double: 15.5
 *   -> calcular(double, int)
 * double + int: 15.5
 *
 * --- Imprimir Diferentes Tipos ---
 * Inteiro: 42
 * String: Texto
 * Double: 3.14
 * Boolean: true
 */
