/**
 * Exercício 16: Tratamento de Exceções
 * 
 * Objetivo: Praticar tratamento de exceções em Java.
 * 
 * Conceitos ensinados:
 * - try-catch-finally
 * - multiple catch
 * - throws e throw
 * - Exceções personalizadas
 * - Try-with-resources
 */

import java.util.*;

public class CalculadoraNotas {
    
    public static double calcularMedia(double nota1, double nota2) {
        // Lançar exceção se notas forem inválidas
        if (nota1 < 0 || nota1 > 10) {
            throw new IllegalArgumentException("Nota 1 deve estar entre 0 e 10. Valor: " + nota1);
        }
        if (nota2 < 0 || nota2 > 10) {
            throw new IllegalArgumentException("Nota 2 deve estar entre 0 e 10. Valor: " + nota2);
        }
        return (nota1 + nota2) / 2;
    }
    
    public static String verificarAprovacao(double media) {
        if (media >= 7.0) {
            return "Aprovado";
        } else if (media >= 5.0) {
            return "Recuperação";
        } else {
            return "Reprovado";
        }
    }
    
    public static double dividir(double a, double b) throws ArithmeticException {
        if (b == 0) {
            throw new ArithmeticException("Divisor não pode ser zero");
        }
        return a / b;
    }
}

class ValidacaoException extends Exception {
    public ValidacaoException(String mensagem) {
        super(mensagem);
    }
}

class ValidarCPF {
    public static boolean validar(String cpf) throws ValidacaoException {
        if (cpf == null || cpf.length() != 11) {
            throw new ValidacaoException("CPF deve ter 11 dígitos");
        }
        
        // Verificar se todos os dígitos são números
        for (char c : cpf.toCharArray()) {
            if (!Character.isDigit(c)) {
                throw new ValidacaoException("CPF deve conter apenas números");
            }
        }
        
        return true;
    }
}

class LeitorDados {
    public static int lerInteiroPositivo(Scanner scanner) {
        try {
            System.out.print("Digite um número inteiro positivo: ");
            String entrada = scanner.nextLine();
            int numero = Integer.parseInt(entrada);
            
            if (numero <= 0) {
                throw new IllegalArgumentException("Número deve ser positivo");
            }
            
            return numero;
        } catch (NumberFormatException e) {
            System.out.println("Erro: Entrada inválida. Não é um número inteiro.");
            return -1;
        } catch (IllegalArgumentException e) {
            System.out.println("Erro: " + e.getMessage());
            return -1;
        }
    }
    
    public static double dividirComTratamento(double a, double b) {
        try {
            if (b == 0) {
                throw new ArithmeticException("Divisão por zero não é permitida");
            }
            return a / b;
        } catch (ArithmeticException e) {
            System.out.println("Exceção capturada: " + e.getMessage());
            return Double.NaN;  // Retorna "Not a Number"
        } finally {
            System.out.println("Bloco finally executado sempre");
        }
    }
    
    public static void demonstrarMultiplosCatch() {
        try {
            int[] numeros = {1, 2, 3};
            System.out.println(numeros[10]);  // ArrayIndexOutOfBoundsException
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Erro: Índice do array fora do intervalo");
        } catch (Exception e) {
            System.out.println("Erro genérico: " + e.getMessage());
        }
    }
    
    public static void demonstrarTryWithResources() {
        // try-with-resources fecha automaticamente
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Digite seu nome: ");
            String nome = scanner.nextLine();
            System.out.println("Olá, " + nome + "!");
        } // Scanner é fechado automaticamente aqui
    }
}

class TesteExcecoes {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("=== Teste de Exceções ===\n");
        
        // Teste 1: Calcular média com validação
        System.out.println("--- Teste 1: Calculadora de Médias ---");
        try {
            double media = CalculadoraNotas.calcularMedia(8.5, 7.0);
            System.out.println("Média: " + media);
            System.out.println("Situação: " + CalculadoraNotas.verificarAprovacao(media));
        } catch (IllegalArgumentException e) {
            System.out.println("Erro: " + e.getMessage());
        }
        
        // Teste com nota inválida
        try {
            double media = CalculadoraNotas.calcularMedia(15.0, 7.0);
        } catch (IllegalArgumentException e) {
            System.out.println("Erro capturado: " + e.getMessage());
        }
        
        // Teste 2: Validar CPF
        System.out.println("\n--- Teste 2: Validar CPF ---");
        try {
            ValidarCPF.validar("12345678901");
            System.out.println("CPF válido");
        } catch (ValidacaoException e) {
            System.out.println("Erro: " + e.getMessage());
        }
        
        // CPF inválido
        try {
            ValidarCPF.validar("abc");
        } catch (ValidacaoException e) {
            System.out.println("Erro: " + e.getMessage());
        }
        
        // Teste 3: Try-catch-finally
        System.out.println("\n--- Teste 3: Divisão com tratamento ---");
        System.out.println("10 / 2 = " + LeitorDados.dividirComTratamento(10, 2));
        System.out.println("10 / 0 = " + LeitorDados.dividirComTratamento(10, 0));
        
        // Teste 4: Múltiplos catch
        System.out.println("\n--- Teste 4: Múltiplos Catch ---");
        LeitorDados.demonstrarMultiplosCatch();
        
        // Teste 5: Try-with-resources
        System.out.println("\n--- Teste 5: Try-with-Resources ---");
        LeitorDados.demonstrarTryWithResources();
        
        scanner.close();
        System.out.println("\nPrograma finalizado com sucesso!");
    }
}