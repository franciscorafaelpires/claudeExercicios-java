
import java.util.Arrays;
import java.util.Scanner;

public class ContarPalavrasUnicas {
  public static void main(String[] args) {
      Scanner scanner = new Scanner(System.in);

      System.out.println("Digite um texto: ");
      String texto = scanner.nextLine().toLowerCase();

      // Remove pontuação e divide em palavras
        String textoLimpo = texto.replaceAll("[^a-záàâãéèêíïóôõöúçñ ]", "");
        String[] palavras = textoLimpo.split("\\s+");
        System.out.println(Arrays.toString(palavras));

        int totalPalavras = palavras.length;
        int palavrasUnicas = 0;

        for (int i = 0; i < palavras.length; i++) {
          boolean ehUnica = true;

          for (int j = 0; j < palavras.length; j++) {
            if (i != j && palavras[i].equals(palavras[j])) {
              ehUnica = false;
              break;
            }
          }

          if (ehUnica && !palavras[i].isEmpty()) {
            palavrasUnicas++;
          }
        }

        System.out.println("\n=== Análise ===");
        System.out.println("Total de palavras: " + totalPalavras);
        System.out.println("Palavras únicas: " + palavrasUnicas);
        System.out.println("Palavras repetidas: " + (totalPalavras - palavrasUnicas));
        
        scanner.close();
  }
}
