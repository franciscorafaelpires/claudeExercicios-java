import java.util.Scanner;

public class numerosImpares {
  public static void main(String[] args) {
      Scanner scanner = new Scanner(System.in);

      System.out.println("digite um numero:");
      int n = scanner.nextInt();

      System.out.println("Numeros impares de 1 ate " + n);

      for (int i = 1; i <= n; i+=2){
        System.out.print(i + " ");
      }

      // alternativa
      for (int i = 0; i <= n; i++){
        if (i % 2 != 0) {
          System.out.print(i + " ");
        }
      }
      System.out.println(""); // apenas pula linha no final
      scanner.close();
  }
}
