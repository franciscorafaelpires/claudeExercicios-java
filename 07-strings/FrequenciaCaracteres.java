
import java.util.Scanner;

public class FrequenciaCaracteres {
  public static void main(String[] args) {
      Scanner scanner = new Scanner(System.in);

      System.out.println("Digite um texto: ");
      String texto = scanner.nextLine().toLowerCase();

      String textoLimpo = texto.replaceAll("[^a-z]", "");

      System.out.println("=".repeat(5) + "Frequencia de caracteres" + "=".repeat(5));

      int[] frequencia = new int[26];

      for (int i = 0; i < textoLimpo.length(); i++) {
        char c = textoLimpo.charAt(i);
        int indice = c - 'a';
        frequencia[indice]++;
      }

      for (int i = 0; i < 26; i++) {
        if (frequencia[i] > 0) {
          char letra = (char) ('a' + i);
          double percentual = (frequencia[i] * 100) / textoLimpo.length();
          System.out.printf("%c: %d vezes (%.1f%%) ", letra, frequencia[i], percentual);
          
          for (int j = 0; j < frequencia[i]; j++) {
            System.out.print("█");
          }
          System.out.println();
        }
      }

      System.out.println("\nTotal de caracteres analisados: " + textoLimpo.length());
      scanner.close();
  }
}
