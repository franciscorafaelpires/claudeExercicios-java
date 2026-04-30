
import java.util.Scanner;

public class Quadrados {
  public static void main(String[] args) {
      Scanner scanner = new Scanner(System.in);

      System.out.println("Escolha o tamanho do quadrado");
      int tamanho = scanner.nextInt();

      // padrao fechado
      for (int i = 0; i < tamanho; i++) {
        for (int j = 0; j < tamanho; j++) {
          System.out.print("* ");
        }
        System.out.println();
      }
      System.out.println();
      // padrao aberto
      for (int i = 0; i < tamanho; i++) {
        for (int j = 0; j < tamanho; j++) {
          if ( i == 0 || i == tamanho - 1 || j == 0 || j == tamanho - 1) {
            System.out.print("* ");
          } else {
            System.out.print("  ");
          }
        }
        System.out.println();
      }
      scanner.close();
  }
}
