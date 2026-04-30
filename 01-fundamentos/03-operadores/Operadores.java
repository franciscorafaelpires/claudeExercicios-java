/**
 * Operadores em Java
 *
 * Conceitos ensinados:
 * - Operadores aritméticos (+, -, *, /, %)
 * - Operadores de incremento/decremento (++, --)
 * - Operadores de comparação (==, !=, <, >, <=, >=)
 * - Operadores lógicos (&&, ||, !)
 * - Operadores de atribuição (=, +=, -=, etc.)
 * - Operador ternário (?:)
 */
public class Operadores {
    public static void main(String[] args) {
        int a = 10, b = 3;

        // ========== OPERADORES ARITMÉTICOS ==========
        System.out.println("=== Operadores Aritméticos ===");
        System.out.println("a + b = " + (a + b));  // Soma
        System.out.println("a - b = " + (a - b));  // Subtração
        System.out.println("a * b = " + (a * b));  // Multiplicação
        System.out.println("a / b = " + (a / b));  // Divisão inteira
        System.out.println("a % b = " + (a % b));  // Resto da divisão

        // Divisão com decimais (casting)
        System.out.println("a / b (float) = " + ((double) a / b));

        // ========== INCREMENTO/DECREMENTO ==========
        System.out.println("\n=== Incremento/Decremento ===");
        int x = 5;
        System.out.println("x = " + x);
        System.out.println("++x = " + (++x));  // Incrementa ANTES (x vira 6, depois imprime 6)
        System.out.println("x++ = " + (x++));  // Incrementa DEPOIS (imprime 6, depois x vira 7)
        System.out.println("x após x++ = " + x);

        // ========== OPERADORES DE COMPARAÇÃO ==========
        System.out.println("\n=== Operadores de Comparação ===");
        System.out.println("a == b: " + (a == b));  // Igual
        System.out.println("a != b: " + (a != b));  // Diferente
        System.out.println("a > b: " + (a > b));    // Maior
        System.out.println("a < b: " + (a < b));    // Menor
        System.out.println("a >= b: " + (a >= b));  // Maior ou igual
        System.out.println("a <= b: " + (a <= b));  // Menor ou igual

        // ========== OPERADORES LÓGICOS ==========
        System.out.println("\n=== Operadores Lógicos ===");
        boolean verdade = true, falso = false;

        System.out.println("verdade && falso = " + (verdade && falso));  // E (AND)
        System.out.println("verdade || falso = " + (verdade || falso));  // OU (OR)
        System.out.println("!verdade = " + (!verdade));                  // NÃO (NOT)

        // Exemplo prático
        int idade = 20;
        boolean temCarteira = true;
        boolean podeDirigir = (idade >= 18) && temCarteira;
        System.out.println("\nPode dirigir? " + podeDirigir);

        // ========== OPERADORES DE ATRIBUIÇÃO ==========
        System.out.println("\n=== Operadores de Atribuição ===");
        int valor = 10;
        System.out.println("valor inicial = " + valor);

        valor += 5;    // valor = valor + 5
        System.out.println("valor += 5 = " + valor);

        valor -= 3;    // valor = valor - 3
        System.out.println("valor -= 3 = " + valor);

        valor *= 2;    // valor = valor * 2
        System.out.println("valor *= 2 = " + valor);

        valor /= 4;    // valor = valor / 4
        System.out.println("valor /= 4 = " + valor);

        // ========== OPERADOR TERNÁRIO ==========
        System.out.println("\n=== Operador Ternário ===");
        // Sintaxe: condição ? valorSeVerdadeiro : valorSeFalso
        int idade2 = 17;
        String resultado = (idade2 >= 18) ? "Maior de idade" : "Menor de idade";
        System.out.println("Idade " + idade2 + ": " + resultado);

        // Outro exemplo
        int numero = -5;
        String sinal = (numero >= 0) ? "Positivo" : "Negativo";
        System.out.println("Número " + numero + " é " + sinal);

        // Avaliando o resto
        int numero2 = 7;
        boolean ehPar = (numero2 % 2 == 0) ? true : false;
        System.out.println(numero2 + " é par? " + ehPar);
    }
}
