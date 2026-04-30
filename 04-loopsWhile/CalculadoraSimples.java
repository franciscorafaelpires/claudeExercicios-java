
import java.util.Scanner;

public class CalculadoraSimples {
  public static void main(String[] args) {
      Scanner scanner = new Scanner(System.in);

      char continuar;

      do {
        System.out.println("Digite o primeiro numero");
        double num1 = scanner.nextDouble();

        System.out.println("Digite o segundo numero");
        double num2 = scanner.nextDouble();

        System.out.println("Operaçoes validas (+, -, *, /): ");
        char operacao = scanner.next().charAt(0);

        double resultado = 0;

        // nova sintax do switch
        switch (operacao) {
          case '+': resultado = num1 + num2; break;
          case '-': resultado = num1 - num2; break;
          case '*': resultado = num1 * num2; break;
          case '/': resultado = num1 / num2; break;
          default: System.out.println("Operacao invalida");
        }

        System.out.println("Resultado: " + resultado);

        System.out.println("Continuar? (S/N)");
        continuar = scanner.next().toUpperCase().charAt(0);
      } while (continuar == 'S');

      scanner.close();
  }
}
