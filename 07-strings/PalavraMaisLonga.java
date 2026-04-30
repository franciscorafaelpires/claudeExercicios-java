import java.util.Scanner;

public class PalavraMaisLonga {
  public static void main(String[] args) {
      Scanner scanner = new Scanner(System.in);

      System.out.println("Digite uma frase:");
      String frase = scanner.nextLine();

      String[] palavras = frase.split("\\s+");

      String maisLonga = null;
      String maisCurta = null;

      for (String palavra : palavras) {

        palavra = palavra.replaceAll("[^a-zA-Záàâãéèêíïóôõöúçñ]", "");

        if (palavra.isEmpty()) {
          continue;
        }

        if (maisLonga == null) {
          maisLonga = palavra;
          maisCurta = palavra;
          continue;
        }

        if (palavra.length() > maisLonga.length()) {
          maisLonga = palavra;
        }

        if (palavra.length() < maisCurta.length()) {
          maisCurta = palavra;
        }
      }

      if (maisLonga == null) {
        System.out.println("\nNenhuma palavra válida encontrada!");
      } else {
        System.out.println("\n=== Resultado ===");
        System.out.println("Palavra mais longa: " + maisLonga + " (" + maisLonga.length() + " letras)");
        System.out.println("Palavra mais curta: " + maisCurta + " (" + maisCurta.length() + " letras)");
      }

      scanner.close();
  }
}
