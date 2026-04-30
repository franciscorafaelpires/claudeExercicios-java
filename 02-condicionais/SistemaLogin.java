
import java.util.Scanner;

public class SistemaLogin {
  public static void main(String[] args) {
      Scanner scanner = new Scanner(System.in);

      String usuario = "rafa";
      String senha = "admin123";

      int tentativas = 0;
      int maxTentativas = 3;
      boolean loginSucesso = false;

      System.out.println("===sistema de login===");

      while (tentativas < maxTentativas && !loginSucesso) {
        System.out.println("Usuario: ");
        String user = scanner.nextLine();

        System.out.println("Senha: ");
        String pass = scanner.nextLine();

        if (user.equals(usuario) && pass.equals(senha)) {
          loginSucesso = true;
          System.out.println(" login realizado com sucesso");
          System.out.println("Seja bem vindo " + user);
        } else {
          tentativas++;
          int restantes = maxTentativas - tentativas;

          if (restantes > 0) {
            System.out.println("usuario ou senha incorretos");
            System.out.println("tentativas restantes " + restantes);
          } else {
            loginSucesso = false;
            System.out.println("voce excedeu o numero de tentativas");
            System.out.println("Acesso bloqueado. tente novamente mais tarde!");
          }
        }
      }

      // if (!loginSucesso) {
      //   System.out.println("Acesso bloqueado. tente novamente mais tarde!");
      // }
      scanner.close();
  }
}
