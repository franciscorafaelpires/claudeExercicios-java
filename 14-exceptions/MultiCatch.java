/**
 * Exercício: Multi-Catch
 *
 * CONCEITOS APRENDIDOS:
 * - Capturar múltiplas exceções em um bloco
 * - Desde Java 7+
 * - Exceções Mutualmente Exclusivas
 * - Sintaxe: catch (Excecao1 | Excecao2 e)
 *
 * INSTRUCOES:
 * 1. Compile: javac MultiCatch.java
 * 2. Execute: java MultiCatch
 */

public class MultiCatch {
    public static void main(String[] args) {
        System.out.println("=== Multi-Catch ===\n");

        // ================================================
        // CATCH COM MÚLTIPLAS EXCEÇÕES
        // ================================================
        System.out.println("--- Capturar Múltiplas Exceções ---");

        // Exemplo 1: NullPointerException
        try {
            String s = null;
            s.length();
        } catch (NullPointerException | ArithmeticException e) {
            System.out.println("Erro: " + e.getClass().getSimpleName());
        }

        // Exemplo 2: ArrayIndexOutOfBoundsException
        try {
            int[] array = {1, 2, 3};
            System.out.println(array[10]);
        } catch (NullPointerException | ArrayIndexOutOfBoundsException e) {
            System.out.println("Erro: " + e.getClass().getSimpleName());
        }

        // ================================================
        // TRATAMENTO ESPECÍFICO
        // ================================================
        System.out.println("\n--- Tratamento Específico ---");
        try {
            int resultado = 10 / 0;
        } catch (ArithmeticException e) {
            System.out.println("Não pode dividir por zero");
        } catch (Exception e) {
            System.out.println("Erro genérico: " + e.getClass().getSimpleName());
        }

        // ================================================
        // EXCEÇÕES MUTUAMENTE EXCLUSIVAS
        // ================================================
        System.out.println("\n--- Mutuamente Exclusivas ---");
        String input = "abc";

        try {
            if (input.equals("abc")) {
                throw new IllegalArgumentException("Input inválido");
            } else {
                throw new NumberFormatException("Número inválido");
            }
        } catch (IllegalArgumentException | NumberFormatException e) {
            System.out.println("Erro de validação: " + e.getMessage());
        }
    }
}

/**
 * SAÍDA ESPERADA:
 * === Multi-Catch ===
 *
 * --- Capturar Múltiplas Exceções ---
 * Erro: NullPointerException
 * Erro: ArrayIndexOutOfBoundsException
 *
 * --- Tratamento Específico ---
 * Não pode dividir por zero
 *
 * --- Mutuamente Exclusivas ---
 * Erro de validação: Input inválido
 */
