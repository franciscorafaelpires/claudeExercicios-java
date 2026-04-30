
import java.util.Scanner;

public class SubStringSemRepeticao {
  public static void main(String[] args) {
      Scanner scanner = new Scanner(System.in);

      System.out.println("Digite um texto: ");
      String texto = scanner.nextLine();

      String resultado = subStringSemRepeticao(texto);

      System.out.println("\n=== Resultado ===");
      System.out.println("String original: " + texto);
      System.out.println("Substring mais longa: " + resultado);
      System.out.println("Comprimento: " + resultado.length());

      scanner.close();
  }

  public static String subStringSemRepeticao(String s) {
    int n = s.length();
    int maxLength = 0;
    String maxSubString = "";

    for (int i = 0; i < n; i++) {
      StringBuilder atual = new StringBuilder();

      for (int j = i; j < n; j++) {
        char c = s.charAt(j);

        if (atual.toString().indexOf(c) != -1) {
          break;
        }
        atual.append(c);
      }
      if (atual.length() > maxLength) {
        maxLength = atual.length();
        maxSubString = atual.toString();
      }
    }

    return maxSubString;
  }
}
