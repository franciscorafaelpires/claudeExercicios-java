
import java.util.Scanner;

public class CalcularFrete {
  public static void main(String[] args) {
      Scanner scanner = new Scanner(System.in);

      System.out.println("Qual o valor da compra ?");
      double valorCompra = scanner.nextDouble();

      System.out.println("\nEscolha a região:");
      System.out.println("1 - Sudeste");
      System.out.println("2 - Sul");
      System.out.println("3 - Centro-Oeste");
      System.out.println("4 - Nordeste");
      System.out.println("5 - Norte");
      System.out.print("Opção: ");

      int regiao = scanner.nextInt();

      double frete;
      String nomeRegiao;

      switch (regiao) {
          case 1:
            frete = valorCompra * 0.10;
            nomeRegiao = "Sudeste";
            break;
          case 2:
            frete = valorCompra * 0.12;
            nomeRegiao = "Sul";
            break;
          case 3:
            frete = valorCompra * 0.15;
            nomeRegiao = "Centro-Oeste";
            break;
          case 4:
            frete = valorCompra * 0.18;
            nomeRegiao = "Nordeste";
            break;
          case 5:
            frete = valorCompra * 0.20;
            nomeRegiao = "Norte";
            break;
          default:
              frete = 0;
              nomeRegiao = "Invalida";
              System.out.println("Digite uma regiao valida");
              scanner.close();
      }

      if (valorCompra >= 200) {
        frete = 0;
        System.out.println("Voce ganhou frete gratis !!");
      }

      double valorTotal = valorCompra + frete;

      System.out.println("\n=== Resumo do Pedido ===");
      System.out.println("Região: " + nomeRegiao);
      System.out.printf("Valor da compra: R$ %.2f\n", valorCompra);
      System.out.printf("Frete: R$ %.2f\n", frete);
      System.out.printf("Total: R$ %.2f\n", valorTotal);

      scanner.close();
  }
}
