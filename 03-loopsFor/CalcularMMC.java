import java.util.Scanner;

public class CalcularMMC {
  public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);

    System.out.println("Digite o primeiro numero");
    int num1 = scanner.nextInt();

    System.out.println("Digite o segundo numero");
    int num2 = scanner.nextInt();

    int mdc = calcularMDC(num1, num2);

    int mmc = (num1 * num2) / mdc;

    System.out.println("MDC: " + mdc);
    System.out.println("MMC: " + mmc);

    scanner.close();
  }

  public static int calcularMDC(int a, int b) {
    while (b != 0) {
      int resto = a % b;
      a = b;
      b = resto;
    }
    return a;
  }
}
