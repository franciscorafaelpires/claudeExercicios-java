
import java.util.Scanner;

public class GerarAcronimo {
  public static void main(String[] args) {
      Scanner scanner = new Scanner(System.in);

      System.out.println("Digite uma frase: ");
      String frase = scanner.nextLine();

      String acronimo = gerarAcronimo(frase);

      System.out.println("\nFrase: " + frase);
      System.out.println("\nAcronimo: " + acronimo);

      scanner.close();
  }

  public static String gerarAcronimo(String texto) {
    String[] palavras = texto.trim().split("\\s+");
    StringBuilder acronimo = new StringBuilder();

    for (String palavra: palavras) {
      palavra = palavra.replaceAll("[^a-zA-Z]", "");

      if (palavra.length() > 3) {
        acronimo.append(palavra.charAt(0));
      }
    }

    return acronimo.toString().toUpperCase();
  }
}
