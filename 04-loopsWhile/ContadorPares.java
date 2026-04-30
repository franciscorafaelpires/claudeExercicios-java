
import java.util.Scanner;

public class ContadorPares {
  public static void main(String[] args) {
      Scanner scanner = new Scanner(System.in);

      System.out.println("Digite um numero:");
      int limite = scanner.nextInt();

      int contador = 0;
      int numero = 1;

      while (numero <= limite) {
        if (numero % 2 == 0) {
          contador++;
        }
        numero++;
      }

      System.out.println("quantidade de numeros pares: " + contador);
      scanner.close();
  }
}
