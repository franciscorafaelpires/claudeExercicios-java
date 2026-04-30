import java.util.Scanner;

public class MenuInterativo {
  public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);

    int opcao;

    do { 
        System.out.println("\n╔════════════════════════════╗");
          System.out.println("║    MENU PRINCIPAL          ║");
          System.out.println("╠════════════════════════════╣");
          System.out.println("║ 1 - Calculadora            ║");
          System.out.println("║ 2 - Conversor de Unidades  ║");
          System.out.println("║ 3 - Jogo de Adivinhação    ║");
          System.out.println("║ 4 - Sobre o Sistema        ║");
          System.out.println("║ 0 - Sair                   ║");
          System.out.println("╚════════════════════════════╝");
            System.out.print("Escolha uma opção: ");

        opcao = scanner.nextInt();

        switch (opcao) {
          case 1: 
            System.out.println("Você escolheu Calculadora");
            break;
          case 2:
            System.out.println("Você escolheu Conversor de unidade");
            break;
          case 3:
            System.out.println("Você escolheu jogo de adivinhação");
            break;
          case 4:
            System.out.println("Sobre o sistema");
            break;
          case 0:
            System.out.println("Volte sempre !!");
            break;
          default:
            System.out.println("opcao invalida!");
        }

        // opcao moderna para o switch 
        // switch (opcao) {
        //   case 1 -> System.out.println("Você escolheu Calculadora");
        //   case 2 -> System.out.println("Você escolheu Conversor de unidade");
        //   case 3 -> System.out.println("Você escolheu jogo de adivinhação");
        //   case 4 -> System.out.println("Sobre o sistema");
        //   case 0 -> System.out.println("Volte sempre !!");
        //   default -> System.out.println("opcao invalida!");
        // }

        if (opcao != 0) {
          System.out.println("Pressione enter para continuar");
          scanner.nextLine();
          scanner.nextLine();
        }

    } while (opcao != 0);

    scanner.close();
  }
}