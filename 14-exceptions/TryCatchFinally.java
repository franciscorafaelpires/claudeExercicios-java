/**
 * Exercício: Try-Catch e Finally
 *
 * CONCEITOS APRENDIDOS:
 * - try: bloco que pode lançar exceção
 * - catch: tratando a exceção
 * - finally: sempre executa
 * - múltiplos catch
 * - Ordem dos catch
 *
 * INSTRUCOES:
 * 1. Compile: javac TryCatchFinally.java
 * 2. Execute: java TryCatchFinally
 */

import java.util.Scanner;

public class TryCatchFinally {
    public static void main(String[] args) {
        System.out.println("=== Try-Catch-Finally ===\n");

        // ================================================
        // TRY-CATCH BÁSICO
        // ================================================
        System.out.println("--- Try-Catch Básico ---");
        try {
            int resultado = 10 / 0;
        } catch (ArithmeticException e) {
            System.out.println("Exceção capturada: " + e.getMessage());
        }

        // ================================================
        // FINALLY SEMPRE EXECUTA
        // ================================================
        System.out.println("\n--- Finally ---");
        try {
            int[] array = {1, 2, 3};
            System.out.println("Elemento: " + array[5]);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Erro: índice inválido");
        } finally {
            System.out.println("Isso SEMPRE executa!");
        }

        // ================================================
        // MÚLTIPLOS CATCH
        // ================================================
        System.out.println("\n--- Múltiplos Catch ---");
        try {
            Scanner scanner = null;
            scanner.nextInt();
        } catch (NullPointerException e) {
            System.out.println("NullPointerException");
        } catch (Exception e) {
            System.out.println("Exception genérica: " + e.getClass().getSimpleName());
        }

        // ================================================
        // TRY-WITH-RESOURCES
        // ================================================
        System.out.println("\n--- Try-with-Resources ---");
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.println("Digite seu nome: ");
            String nome = scanner.nextLine();
            System.out.println("Olá, " + nome);
        } catch (Exception e) {
            System.out.println("Erro: " + e.getMessage());
        }

        // ================================================
        // RECURSOS MÚLTIPLOS
        // ================================================
        System.out.println("\n--- Recursos Múltiplos ---");
        try (
            java.io.BufferedReader reader = new java.io.BufferedReader(
                new java.io.StringReader("Texto de exemplo")
            )
        ) {
            String linha = reader.readLine();
            System.out.println("Lido: " + linha);
        } catch (Exception e) {
            System.out.println("Erro: " + e.getMessage());
        }

        // ================================================
        // EXEMPLO PRÁTICO
        // ================================================
        System.out.println("\n--- Exemplo Prático ---");
        String resultado = dividirComTratamento(10, 2);
        System.out.println("10 / 2 = " + resultado);

        resultado = dividirComTratamento(10, 0);
        System.out.println("10 / 0 = " + resultado);
    }

    public static String dividirComTratamento(int a, int b) {
        try {
            if (b == 0) {
                throw new ArithmeticException("Divisor não pode ser zero");
            }
            return "Resultado: " + (a / b);
        } catch (ArithmeticException e) {
            return "Erro: " + e.getMessage();
        } finally {
            // Cleanup aqui
        }
    }
}

/**
 * SAÍDA ESPERADA:
 * === Try-Catch-Finally ===
 *
 * --- Try-Catch Básico ---
 * Exceção capturada: / by zero
 *
 * --- Finally ---
 * Erro: índice inválido
 * Isso SEMPRE executa!
 *
 * --- Múltiplos Catch ---
 * Exception genérica: NoSuchElementException
 *
 * --- Try-with-Resources ---
 * Digite seu nome:
 * Olá, João
 *
 * --- Exemplo Prático ---
 * 10 / 2 = Resultado: 5
 * 10 / 0 = Erro: Divisor não pode ser zero
 */
