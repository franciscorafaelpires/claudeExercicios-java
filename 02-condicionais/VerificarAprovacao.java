
import java.util.Scanner;

public class VerificarAprovacao {
  public static void main(String[] args) {
      Scanner scanner = new Scanner(System.in);

      System.out.println("media do aluno: ");
      double media = scanner.nextDouble();

      System.out.println("faltas do aluno: ");
      int faltas = scanner.nextInt();

      System.out.println("total de aulas do aluno: ");
      int totalDeAulas = scanner.nextInt();

      double percentualPresenca = ((totalDeAulas - faltas) * 100) / totalDeAulas;

      if (media >= 7 && percentualPresenca >= 75) {
        System.out.println("APROVADO");
      } else if (media < 7 && percentualPresenca < 75) {
        System.out.println("REPROVADO por media e falta");
      } else if (media < 7) {
        System.out.println("REPROVADO por media");
      } else {
        System.out.println("REPROVADO por falta");
      }

      scanner.close();
  }
}