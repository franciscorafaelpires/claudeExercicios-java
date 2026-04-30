
import java.util.Scanner;

public class ContarCaracter {
  public static void main(String[] args) {
      Scanner scanner = new Scanner(System.in);

      String continuar;

      do { 
          System.out.println("Digite uma frase:");
          String frase = scanner.nextLine().toLowerCase();

          int vogais = 0;
          int consoantes = 0;
          int espacos = 0;
          int digitos = 0;
          int especiais = 0;

          for (int i = 0; i < frase.length(); i++) {
            char c = frase.charAt(i);

            if (Character.isLetter(c)) {
              if (c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u') {
                vogais++;
              } else {
                consoantes++;
              }
            } else if (Character.isDigit(c)) {
              digitos++;
            } else if (Character.isWhitespace(c)) {
              espacos++;
            } else {
              especiais++;
            }
          }

          System.out.println("\n=== Análise da Frase ===");
          System.out.println("Total de caracteres: " + frase.length());
          System.out.println("Vogais: " + vogais);
          System.out.println("Consoantes: " + consoantes);
          System.out.println("Dígitos: " + digitos);
          System.out.println("Espaços: " + espacos);
          System.out.println("Caracteres especiais: " + especiais);

          System.out.println("Deseja analisar outra frase ? (S/N)");
          continuar = scanner.nextLine().toUpperCase();
      } while (continuar.equals("S"));

    System.out.println("Programa encerrado");
    scanner.close();
  }
}
