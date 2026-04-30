
import java.util.Scanner;

public class CalcPotencia {
  public static void main(String[] args) {
      Scanner scanner = new Scanner(System.in);

      System.out.println("digite um numero:");
      int base = scanner.nextInt();

      System.out.println("Escolha a potencia:");
      int expoente = scanner.nextInt();

      long resultado = 1;

      for (int i = 0; i < expoente; i++) {
        resultado *= base;
      }

      System.out.println(base + " elevado a " + expoente + " é igual a " + resultado);

      scanner.close();
  }
}
