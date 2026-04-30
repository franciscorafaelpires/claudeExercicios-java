
import java.util.Scanner;

public class CalcularMDC {
  public static void main(String[] args) {
      Scanner scanner = new Scanner(System.in);

      System.out.println("Digite um numero:");
      int num1 = scanner.nextInt();

      System.out.println("Digite mais um numero:");
      int num2 = scanner.nextInt();

      int menor = Math.min(num1, num2);
      int mdc = 1;

      for ( int i = 1; i <= menor; i++) {
        if (num1 % i == 0 && num2 % i == 0) {
          mdc = i;
        }
      }
      
      System.out.println("O mdc de " +  num1 + " e " + num2 + " é " + mdc);

      scanner.close();
  }
}
