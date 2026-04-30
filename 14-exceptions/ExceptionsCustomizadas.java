/**
 * Exercício: Exceptions Customizadas
 *
 * CONCEITOS APRENDIDOS:
 * - Criar exceções próprias
 * - herdar de Exception (checked) ou RuntimeException (unchecked)
 * - Lançar exceções com throw
 * - Encadear exceções
 *
 * INSTRUCOES:
 * 1. Compile: javac ExceptionsCustomizadas.java
 * 2. Execute: java ExceptionsCustomizadas
 */

public class ExceptionsCustomizadas {
    public static void main(String[] args) {
        System.out.println("=== Exceptions Customizadas ===\n");

        // ================================================
        // VALIDAÇÃO SIMPLES
        // ================================================
        System.out.println("--- Validação de Idade ---");
        try {
            validarIdade(15);
        } catch (IdadeInvalidaException e) {
            System.out.println("Erro: " + e.getMessage());
        }

        try {
            validarIdade(25);
            System.out.println("Idade válida!");
        } catch (IdadeInvalidaException e) {
            System.out.println("Erro: " + e.getMessage());
        }

        // ================================================
        // VALIDAÇÃO DE CPF
        // ================================================
        System.out.println("\n--- Validação de CPF ---");
        try {
            validarCPF("12345678901");
            System.out.println("CPF válido!");
        } catch (CPFInvalidoException e) {
            System.out.println("Erro: " + e.getMessage());
        }

        try {
            validarCPF("abc");
        } catch (CPFInvalidoException e) {
            System.out.println("Erro: " + e.getMessage());
        }

        // ================================================
        // CAUSAS ENCADEADAS
        // ================================================
        System.out.println("\n--- Exceções Encadeadas ---");
        try {
            metodoNivel1();
        } catch (RuntimeException e) {
            System.out.println("Exceção original: " + e.getCause());
            System.out.println("Mensagem: " + e.getMessage());
        }
    }

    public static void validarIdade(int idade) throws IdadeInvalidaException {
        if (idade < 0 || idade > 150) {
            throw new IdadeInvalidaException("Idade inválida: " + idade);
        }
        if (idade < 18) {
            throw new IdadeInvalidaException("Deve ter pelo menos 18 anos");
        }
    }

    public static void validarCPF(String cpf) throws CPFInvalidoException {
        if (cpf == null || cpf.length() != 11) {
            throw new CPFInvalidoException("CPF deve ter 11 dígitos");
        }
        for (char c : cpf.toCharArray()) {
            if (!Character.isDigit(c)) {
                throw new CPFInvalidoException("CPF deve conter apenas números");
            }
        }
    }

    public static void metodoNivel1() {
        try {
            metodoNivel2();
        } catch (NullPointerException e) {
            throw new RuntimeException("Erro no nível 1", e);
        }
    }

    public static void metodoNivel2() {
        throw new NullPointerException("Origem do erro");
    }
}

// ================================================
// EXCEÇÃO CUSTOMIZADA (CHECKED)
// ================================================
class IdadeInvalidaException extends Exception {
    public IdadeInvalidaException(String mensagem) {
        super(mensagem);
    }
}

// ================================================
// EXCEÇÃO CUSTOMIZADA (UNCHECKED)
// ================================================
class CPFInvalidoException extends RuntimeException {
    public CPFInvalidoException(String mensagem) {
        super(mensagem);
    }
}

/**
 * SAÍDA ESPERADA:
 * === Exceptions Customizadas ===
 *
 * --- Validação de Idade ---
 * Erro: Deve ter pelo menos 18 anos
 * Idade válida!
 *
 * --- Validação de CPF ---
 * Erro: CPF deve ter 11 dígitos
 *
 * --- Exceções Encadeadas ---
 * Exceção original: java.lang.NullPointerException: Origem do erro
 * Mensagem: Erro no nível 1
 */
