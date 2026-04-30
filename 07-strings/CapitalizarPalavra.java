
import java.util.Scanner;

public class CapitalizarPalavra {
  public static void main(String[] args) {
      Scanner scanner = new Scanner(System.in);

      System.out.println("Digite uma frase: ");
      String frase = scanner.nextLine().toLowerCase();

      String capitalizada = capitalizarPalavras(frase);

      System.out.println("Original: " + frase);
      System.out.println("Capitalizada: " + capitalizada);

      scanner.close();
  }

  public static String capitalizarPalavras(String texto) {
    String[] palavras = texto.split(" ");
    StringBuilder resultado = new StringBuilder();

    for (int i = 0; i < palavras.length; i++) {
      if (palavras[i].length() > 0) {
        String palavraCapitalizada = palavras[i].substring(0, 1).toUpperCase() + palavras[i].substring(1);
        resultado.append(palavraCapitalizada);
      }

      if (i < palavras.length - 1) {
        resultado.append(" ");
      }
    }

    return resultado.toString();
  }
}