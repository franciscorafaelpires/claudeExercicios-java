
import java.util.Scanner;

public class TrianguloValido {
  public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);

    System.out.println("Digite o primeiro lado do triangulo: ");
    double a = scanner.nextDouble();

    System.out.println("Digite outro lado do triangulo: ");
    double b = scanner.nextDouble();

    System.out.println("Digite o ultimo lado do triangulo: ");
    double c = scanner.nextDouble();

    if (a + b > c && a + c > b && b + c > a) {
      System.out.println("triangulo valido !!");
      if (a == b && b == c) {
        System.out.println("triangulo equilatero");
      } else if (a == b || a == c || b == c) {
        System.out.println("triangulo isosceles");
      } else {
        System.out.println("triangulo escaleno");
      }
    } else {
      System.out.println("medidas invalidas");
    }
    scanner.close();
  }
}
