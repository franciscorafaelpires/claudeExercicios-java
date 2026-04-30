package solid.dip;

/**
 * EXEMPLO 5: Sistema de Autenticação - APLICANDO DIP
 * 
 * SOLUÇÃO: AuthenticationManager depende de abstrações
 * (Database e Logger) em vez de implementações concretas
 */

// Abstrações
interface Database {
    boolean validateUser(String username, String password);
}

interface Logger {
    void log(String message);
}

// Implementações concretas de Database
class MySQLDatabase implements Database {
    public boolean validateUser(String username, String password) {
        System.out.println("Validando no MySQL...");
        System.out.println("Username: " + username);
        return true;
    }
}

class MongoDB implements Database {
    public boolean validateUser(String username, String password) {
        System.out.println("Validando no MongoDB...");
        System.out.println("Username: " + username);
        return true;
    }
}

class PostgreSQLDatabase implements Database {
    public boolean validateUser(String username, String password) {
        System.out.println("Validando no PostgreSQL...");
        System.out.println("Username: " + username);
        return true;
    }
}

// Implementações concretas de Logger
class FileLogger implements Logger {
    public void log(String message) {
        System.out.println("Salvando em arquivo: " + message);
    }
}

class DatabaseLogger implements Logger {
    public void log(String message) {
        System.out.println("Salvando no banco: " + message);
    }
}

class ConsoleLogger implements Logger {
    public void log(String message) {
        System.out.println("Console log: " + message);
    }
}

// Classe de alto nível
class AuthenticationManager {
    private Database database;
    private Logger logger;
    
    // DIP: Injeção de dependência via construtor
    public AuthenticationManager(Database database, Logger logger) {
        this.database = database;
        this.logger = logger;
    }
    
    public boolean authenticate(String username, String password) {
        boolean isValid = database.validateUser(username, password);
        if (isValid) {
            logger.log("Login bem-sucedido: " + username);
        } else {
            logger.log("Login falhou: " + username);
        }
        return isValid;
    }
}

public class AuthenticationAfter {
    public static void main(String[] args) {
        // Pode combinar diferentes implementações
        AuthenticationManager auth1 = new AuthenticationManager(
            new MySQLDatabase(), 
            new FileLogger()
        );
        
        AuthenticationManager auth2 = new AuthenticationManager(
            new MongoDB(), 
            new ConsoleLogger()
        );
        
        AuthenticationManager auth3 = new AuthenticationManager(
            new PostgreSQLDatabase(), 
            new DatabaseLogger()
        );
        
        auth1.authenticate("usuario1", "senha123");
        auth2.authenticate("usuario2", "senha456");
    }
}
