/**
 * Entrada e Saída em Java
 *
 * Conceitos ensinados:
 * - Scanner para ler entrada do teclado
 * - System.out para saída
 * - Leitura de diferentes tipos (String, int, double)
 * - Formatacão básica
 */
import java.util.Scanner;

public class EntradaSaida {
    public static void main(String[] args) {
        // Criando Scanner para ler do teclado
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== Leitura de Dados ===\n");

        // -------- Leitura de String --------
        System.out.print("Digite seu nome: ");
        String nome = scanner.nextLine();  // Lê uma linha inteira

        // -------- Leitura de int --------
        System.out.print("Digite sua idade: ");
        int idade = scanner.nextInt();     // Lê um inteiro

        // -------- Leitura de double --------
        System.out.print("Digite sua altura (metros): ");
        double altura = scanner.nextDouble();  // Lê um decimal

        // -------- Leitura de char --------
        System.out.print("Digite seu sexo (M/F): ");
        char sexo = scanner.next().charAt(0);  // Pega o primeiro caractere

        // -------- Exibindo os dados --------
        System.out.println("\n=== Dados Informados ===");
        System.out.printf("Nome: %s%n", nome);
        System.out.printf("Idade: %d anos%n", idade);
        System.out.printf("Altura: %.2f m%n", altura);
        System.out.printf("Sexo: %c%n", sexo);

        // -------- Calculando e exibindo --------
        System.out.println("\n=== Resultados ===");
        int anoNascimento = 2024 - idade;
        System.out.println("Você provavelmente nasceu em " + anoNascimento);

        if (altura < 1.60) {
            System.out.println("Você é mais baixo que a média.");
        } else if (altura < 1.80) {
            System.out.println("Você tem altura média.");
        } else {
            System.out.println("Você é mais alto que a média.");
        }

        // Fechando o scanner
        scanner.close();
        System.out.println("\nPrograma finalizado!");
    }
}
