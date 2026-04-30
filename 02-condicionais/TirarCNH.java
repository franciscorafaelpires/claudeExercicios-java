
import java.util.Scanner;

public class TirarCNH {
  public static void main(String[] args) {
      Scanner scanner = new Scanner(System.in);

      System.out.println("Tem mais de 18 anos ? ");
      int idade = scanner.nextInt();

      System.out.println("Tem documentos ? (S/N) ");
      char temDocs = scanner.next().toUpperCase().charAt(0);

      System.out.println("Sabe escrever ? (S/N)");
      char sabeEscrever = scanner.next().toUpperCase().charAt(0);

      System.out.println("Tem problemas de saude impeditivos ? (S/N)");
      char impeditivos = scanner.next().toUpperCase().charAt(0);

      boolean elegivel = true;
      String motivo = "";

      if (idade < 18) {
        elegivel = false;
        motivo = "menor de idade";
      } else if (temDocs == 'N') {
        elegivel = false;
        motivo = "nao possui documentos";
      } else if (sabeEscrever == 'N') {
        elegivel = false;
        motivo = "nao sabe escrever";
      } else if (impeditivos == 'S') {
        elegivel = false;
        motivo = "possui impedimentos de saude";
      }

      if (elegivel) {
          System.out.println("✓ Você ESTÁ ELEGÍVEL para tirar CNH!");
          System.out.println("Próximos passos:");
          System.out.println("1. Fazer curso em autoescola");
          System.out.println("2. Realizar exames médicos");
          System.out.println("3. Fazer prova teórica");
          System.out.println("4. Fazer aulas práticas");
          System.out.println("5. Fazer prova prática");
      } else {
        System.out.println("nao elegivel para tirar CNH");
        System.out.println("pelo motivo " + motivo);
      }

      scanner.close();
  }
}
