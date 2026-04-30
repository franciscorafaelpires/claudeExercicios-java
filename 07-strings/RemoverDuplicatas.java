
import java.util.Scanner;

public class RemoverDuplicatas {
  public static void main(String[] args) {
      Scanner scanner = new Scanner(System.in);

      System.out.println("Digite um texto: ");
      String texto = scanner.nextLine();

      String semDuplicatas = removerDuplicatas(texto);
        
        System.out.println("\nOriginal: \"" + texto + "\"");
        System.out.println("Sem duplicatas: \"" + semDuplicatas + "\"");
        System.out.println("Caracteres removidos: " + (texto.length() - semDuplicatas.length()));
        
        scanner.close();
  }

  public static String removerDuplicatas(String texto) {
    if (texto.length() ==  0) {
      return texto;
    }

    StringBuilder resultado = new StringBuilder();
    char anterior = texto.charAt(0);
    resultado.append(anterior);

    for (int i = 1; i < texto.length(); i++) {
      char atual = texto.charAt(i);
      
      if (atual != anterior) {
        resultado.append(atual);
        anterior = atual;
      }
    }
    return resultado.toString();
  }
}
