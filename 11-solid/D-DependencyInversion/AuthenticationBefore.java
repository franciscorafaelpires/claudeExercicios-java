package solid.dip;

/**
 * EXEMPLO 5: Sistema de Autenticação
 * 
 * VIOLAÇÃO DO DIP: A classe AuthenticationManager depende diretamente
 * de MySQLDatabase em vez de uma abstração
 */
class MySQLDatabase {
    public boolean validateUser(String username, String password) {
        System.out.println("Validando no MySQL...");
        System.out.println("Username: " + username);
        return true;
    }
    
    public void saveLog(String action) {
        System.out.println("Salvando log no MySQL: " + action);
    }
}

class AuthenticationManager {
    private MySQLDatabase database;
    
    public AuthenticationManager() {
        // VIOLAÇÃO: Depende diretamente de classe concreta
        this.database = new MySQLDatabase();
    }
    
    public boolean authenticate(String username, String password) {
        boolean isValid = database.validateUser(username, password);
        if (isValid) {
            database.saveLog("Login bem-sucedido: " + username);
        }
        return isValid;
    }
}

public class AuthenticationBefore {
    public static void main(String[] args) {
        AuthenticationManager auth = new AuthenticationManager();
        auth.authenticate("usuario", "senha123");
    }
}
