
import java.util.Scanner;

public class VerificarMultiplo {
  public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);

    System.out.println("digite o primeiro numero: ");
    int numerador = scanner.nextInt();

    System.out.println("digite o segundo numero: ");
    int divisor = scanner.nextInt();

    if (divisor == 0) {
      System.out.println("divisor nao pode ser zero");
    } else if (numerador % divisor == 0) {
      System.out.printf("%d é multiplo de %d%n", numerador, divisor);
    } else {
      System.out.printf("%d não é multiplo de %d%n", numerador, divisor);
    }
  }
}
