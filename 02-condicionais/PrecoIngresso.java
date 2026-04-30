import java.util.Scanner;

public class PrecoIngresso {
  public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);

    System.out.println("Entre com a idade: ");

    int idade = scanner.nextInt();
    double preco;
    String categoria;

    if (idade < 5) {
      preco = 0;
      categoria = "Entrada gratuita (menor de 5 anos)";
    } else if (idade <= 12) {
      preco = 15;
      categoria = "meia entrada";
    } else if (idade >= 60) {
      preco = 15;
      categoria = "meia entrada idoso";
    } else {
      preco = 30;
      categoria = "entrada inteira";
    }

    System.out.println("\n===ingresso===");
    System.out.println("categoria: " + categoria);
    System.out.printf("Valor: %.2f%n", preco);
    scanner.close();
  }
}