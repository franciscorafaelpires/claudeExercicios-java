
import java.util.Scanner;

public class CaixaEletronico {
  public static void main(String[] args) {
      Scanner scanner = new Scanner(System.in);

      double saldo = 2000.00;

      int opcao;

      System.out.println("====Caixa eletronico====");

      do { 
          System.out.println("\n--- Saldo atual: R$ " + String.format("%.2f", saldo) + " ---");
          System.out.println("1 - Consultar Saldo");
          System.out.println("2 - Sacar");
          System.out.println("3 - Depositar");
          System.out.println("4 - Extrato");
          System.out.println("0 - Sair");
          System.out.print("Escolha: ");

          opcao = scanner.nextInt();

          switch (opcao) {
              case 1:
                System.out.printf("Seu saldo é de: %.2f%n", saldo);
                break;
              case 2:
                System.out.println("valor para sacar");
                double saque = scanner.nextDouble();

                if (saque <= 0) {
                  System.out.println("Valor invalido para saque");
                } else if (saque > saldo) {
                  System.out.println("Saldo insuficiente");
                } else {
                  saldo -= saque;
                  System.out.printf("Saque no valor de: %.2f%n", saque);
                  System.out.printf("Novo saldo no valor de: %.2f%n", saldo);
                }
                break;
              case 3:
                System.out.println("valor para depositar");
                double deposito = scanner.nextDouble();

                if (deposito <= 0) {
                  System.out.println("Valor invalido para deposito");
                } else {
                  saldo += deposito;
                  System.out.printf("Valor depositado: %.2f%n", deposito);
                  System.out.printf("Novo saldo no valor de: %.2f%n", saldo);
                }

                break;
              case 4:
                System.out.println("\n=== EXTRATO ===");
                System.out.println("Conta: 12345-6");
                System.out.printf("Saldo: R$ %.2f%n", saldo);
                System.out.println("===============");
                break;
              case 0:
                System.out.println("Obrigado por usar nossos serviços");
                break;
              default:
                System.out.println("Opcao invalida");
          }


      } while (opcao != 0);

      scanner.close();
  }
}
