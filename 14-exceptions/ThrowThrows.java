/**
 * Exercício: Throw e Throws
 *
 * CONCEITOS APRENDIDOS:
 * - throw: lançar uma exceção
 * - throws: declarar que um método pode lançar
 * - propagação de exceções
 * - re-lançar exceções
 *
 * INSTRUCOES:
 * 1. Compile: javac ThrowThrows.java
 * 2. Execute: java ThrowThrows
 */

public class ThrowThrows {
    public static void main(String[] args) {
        System.out.println("=== Throw e Throws ===\n");

        // ================================================
        // THROW - LANÇAR EXCEÇÃO
        // ================================================
        System.out.println("--- Throw (lançar) ---");
        try {
            throw new IllegalArgumentException("Mensagem de erro");
        } catch (IllegalArgumentException e) {
            System.out.println("Capturado: " + e.getMessage());
        }

        // ================================================
        // THROWS - DECLARAR NO MÉTODO
        // ================================================
        System.out.println("\n--- Throws (declarar) ---");
        try {
            calcularRaiz(-4);
        } catch (IllegalArgumentException e) {
            System.out.println("Erro: " + e.getMessage());
        }

        // ================================================
        // PROPAGAÇÃO
        // ================================================
        System.out.println("\n--- Propagação ---");
        try {
            metodoExterno();
        } catch (RuntimeException e) {
            System.out.println("Exceção propagada: " + e.getMessage());
        }
    }

    public static double calcularRaiz(int numero) throws IllegalArgumentException {
        if (numero < 0) {
            throw new IllegalArgumentException("Não existe raiz real de número negativo");
        }
        return Math.sqrt(numero);
    }

    public static void metodoExterno() {
        metodoInterno();
    }

    public static void metodoInterno() {
        throw new RuntimeException("Erro interno");
    }
}

/**
 * SAÍDA ESPERADA:
 * === Throw e Throws ===
 *
 * --- Throw (lançar) ---
 * Capturado: Mensagem de erro
 *
 * --- Throws (declarar) ---
 * Erro: Não existe raiz real de número negativo
 *
 * --- Propagação ---
 * Exceção propagada: Erro interno
 */
