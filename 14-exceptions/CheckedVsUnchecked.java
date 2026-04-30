/**
 * Exercício: Checked vs Unchecked Exceptions
 *
 * CONCEITOS APRENDIDOS:
 * - Checked: compilador exige tratamento
 * - Unchecked: compilador não exige tratamento
 * - Quando usar cada tipo
 * - checked estende Exception
 * - unchecked estende RuntimeException
 *
 * INSTRUCOES:
 * 1. Compile: javac CheckedVsUnchecked.java
 * 2. Execute: java CheckedVsUnchecked
 */

public class CheckedVsUnchecked {
    public static void main(String[] args) {
        System.out.println("=== Checked vs Unchecked ===\n");

        // ================================================
        // UNCHECKED (RuntimeException)
        // Não exige try-catch obrigatório
        // ================================================
        System.out.println("--- Unchecked (RuntimeException) ---");
        int[] array = {1, 2, 3};

        try {
            System.out.println(array[10]); // ArrayIndexOutOfBoundsException
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Exceção capturada: " + e.getClass().getSimpleName());
        }

        // ================================================
        // CHECKED (Exception)
        // exige try-catch ou throws
        // ================================================
        System.out.println("\n--- Checked (Exception) ---");
        try {
            metodoComChecked();
        } catch (java.io.IOException e) {
            System.out.println("Exceção capturada: " + e.getMessage());
        }

        // ================================================
        // DIFERENÇA PRÁTICA
        // ================================================
        System.out.println("\n--- Resumo ---");
        System.out.println("Unchecked: Não precisa tratar (NullPointer, ArrayIndex, etc)");
        System.out.println("Checked: Precisa tratar com try-catch ou throws (IOException, SQLException)");
    }

    // Checked Exception precisa declarar no método
    public static void metodoComChecked() throws java.io.IOException {
        throw new java.io.IOException("Erro de IOException");
    }
}

/**
 * SAÍDA ESPERADA:
 * === Checked vs Unchecked ===
 *
 * --- Unchecked (RuntimeException) ---
 * Exceção capturada: ArrayIndexOutOfBoundsException
 *
 * --- Checked (Exception) ---
 * Exceção capturada: Erro de IOException
 *
 * --- Resumo ---
 * Unchecked: Não precisa tratar (NullPointer, ArrayIndex, etc)
 * Checked: Precisa tratar com try-catch ou throws (IOException, SQLException)
 */
