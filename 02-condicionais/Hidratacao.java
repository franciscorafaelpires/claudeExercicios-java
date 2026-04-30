
import java.util.Scanner;

public class Hidratacao {
  public static void main(String[] args) {
      Scanner scanner = new Scanner(System.in);

      System.out.println("Digite se peso, (Kg)");
      double peso = scanner.nextDouble();
      
      System.out.println("Você pratica exercícios ? (S/N)");
      char praticaExercicio = scanner.next().toUpperCase().charAt(0);

      System.out.println("Qual a temperatura ambiente ? (°C)");
      double temperatura = scanner.nextDouble();

      double aguaBase = peso * 35;

      if (praticaExercicio == 'S') {
        aguaBase += 500;
      }

      if (temperatura > 30) {
        aguaBase += 300;
      } else if (temperatura > 25) {
        aguaBase += 150;
      }

      double litros = aguaBase / 1000;

      System.out.println("===Recomendacoes de hidratacao===");
      System.out.printf("beba aproximadamente %.2f litros de agua por dia\n", litros);
      System.out.printf("%.0f ml%n", aguaBase);

      scanner.close();

  }
}
