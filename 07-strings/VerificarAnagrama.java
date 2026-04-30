
import java.util.Arrays;
import java.util.Scanner;

public class VerificarAnagrama {
  public static void main(String[] args) {
      Scanner scanner = new Scanner(System.in);

      System.out.println("Digite a primeira palavra: ");
      String palavra1 = scanner.nextLine().toLowerCase().replaceAll("\\s+", "");

      System.out.println("Digite outra palavra: ");
      String palavra2 = scanner.nextLine().toLowerCase().replaceAll("\\s+", "");

      boolean ehAnagrama = verificarAnagrama(palavra1, palavra2);

      System.out.println("=".repeat(5) + "Resultado" + "=".repeat(5));
      System.out.println(palavra1 + " e " + palavra2);

      if (ehAnagrama) {
        System.out.println("São anagramas!");
        System.out.println("possuem letras iguais em ordens diferentes");
      } else {
        System.out.println("Não são anagramas!");
      }

      scanner.close();

  }

  public static boolean verificarAnagrama(String s1, String s2) {

    if (s1.length() != s2.length()) {
      return false;
    }

    char[] arr1 = s1.toCharArray();
    char[] arr2 = s2.toCharArray();

    Arrays.sort(arr1);
    Arrays.sort(arr2);

    return Arrays.equals(arr1, arr2);
  }
}
