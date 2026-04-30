
import java.util.Scanner;

public class ValidacaoSenhas {
  public static void main(String[] args) {
      Scanner scanner = new Scanner(System.in);

      String senha = "java";
      int tentativas = 0;
      int maxTentativas = 3;
      boolean senhaCorreta = false;

      while (tentativas < maxTentativas && !senhaCorreta) {
        System.out.println("Digite sua senha");
        String pass = scanner.nextLine();
        tentativas++;

        if (pass.equals(senha)) {
          senhaCorreta = true;
          System.out.println("Bem vindo ao sistema!");
        } else {
          int restantes = maxTentativas - tentativas;

          if (restantes > 0) {
            System.out.println("Senha incorreta, tente novamente");
            System.out.println("Tentativas restantes: " + restantes);
            if (tentativas == 2) {
              System.out.println("Ultima tentativa");
            }
          } else {
            System.out.println("Acesso bloqueado");
            System.out.println("Entre em contato com o suporte ao cliente");
          }
        }
        System.out.println();
      }
      scanner.close();
  }
}
