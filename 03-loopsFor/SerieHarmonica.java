
import java.util.Scanner;

public class SerieHarmonica {
  public static void main(String[] args) {
      Scanner scanner = new Scanner(System.in);

      System.out.println("Digite o numero de termos:");
      int n = scanner.nextInt();

      double soma = 0;

      for (int i = 1; i <= n; i++) {
        double termos = 1.0 / i;
        soma += termos;

        System.out.print("1/" + i);
        if (i < n) {
          System.out.print(" + ");
        }
      }

      System.out.printf("%nSoma da serie harmonica %.4f%n", soma);

      scanner.close();
  }
}
