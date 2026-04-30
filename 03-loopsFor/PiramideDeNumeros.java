import java.util.Scanner;

public class PiramideDeNumeros {
  public static void main(String[] args) {
      Scanner scanner = new Scanner(System.in);

      System.out.println("Digite a altura da piramide:");
      int altura = scanner.nextInt();

      for (int i = 0; i <= altura; i++) {
        for (int j = 0; j <= i; j++) {
          System.out.print(j + " ");
        }
        System.out.println();
      }

      for (int i = 0; i <= altura; i++) {
        for (int j = 0; j <= i; j++) {
          System.out.print(i + " ");
        }
        System.out.println();
      }

      for (int i = altura; i >= 0; i--) {
        for (int j = 0; j < i; j++) {
          System.out.print(j + " ");
        }
        System.out.println();
      }
      scanner.close();
  }
}
