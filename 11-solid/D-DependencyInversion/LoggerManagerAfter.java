package solid.dip;

/**
 * EXEMPLO 9: Sistema de Logging - APLICANDO DIP
 * 
 * SOLUÇÃO: LoggerManager depende de abstrações
 * (LogWriter e LogFormatter) em vez de implementações concretas
 */

// Abstrações
interface LogWriter {
    void write(String message);
}

interface LogFormatter {
    String format(String level, String message);
}

// Implementações concretas de LogWriter
class FileLogWriter implements LogWriter {
    public void write(String message) {
        System.out.println("Escrevendo em arquivo: " + message);
    }
}

class ConsoleLogWriter implements LogWriter {
    public void write(String message) {
        System.out.println("Console: " + message);
    }
}

class DatabaseLogWriter implements LogWriter {
    public void write(String message) {
        System.out.println("Salvando no banco: " + message);
    }
}

class EmailLogWriter implements LogWriter {
    public void write(String message) {
        System.out.println("Enviando por email: " + message);
    }
}

// Implementações concretas de LogFormatter
class SimpleLogFormatter implements LogFormatter {
    public String format(String level, String message) {
        return "[" + level + "] " + message;
    }
}

class DetailedLogFormatter implements LogFormatter {
    public String format(String level, String message) {
        java.util.Date now = new java.util.Date();
        return now + " | " + level + " | " + message;
    }
}

class JsonLogFormatter implements LogFormatter {
    public String format(String level, String message) {
        return "{\"timestamp\": \"" + System.currentTimeMillis() + 
               "\", \"level\": \"" + level + 
               "\", \"message\": \"" + message + "\"}";
    }
}

class HtmlLogFormatter implements LogFormatter {
    public String format(String level, String message) {
        return "<div class=\"" + level.toLowerCase() + "\">" + 
               "<span class=\"level\">" + level + "</span>" + 
               "<span class=\"message\">" + message + "</span>" + 
               "</div>";
    }
}

// Classe de alto nível
class LoggerManager {
    private LogWriter writer;
    private LogFormatter formatter;
    
    // DIP: Injeção de dependência via construtor
    public LoggerManager(LogWriter writer, LogFormatter formatter) {
        this.writer = writer;
        this.formatter = formatter;
    }
    
    public void log(String level, String message) {
        String formatted = formatter.format(level, message);
        writer.write(formatted);
    }
}

public class LoggerManagerAfter {
    public static void main(String[] args) {
        // Combinações diferentes
        LoggerManager consoleSimple = new LoggerManager(
            new ConsoleLogWriter(), 
            new SimpleLogFormatter()
        );
        
        LoggerManager fileDetailed = new LoggerManager(
            new FileLogWriter(), 
            new DetailedLogFormatter()
        );
        
        LoggerManager databaseJson = new LoggerManager(
            new DatabaseLogWriter(), 
            new JsonLogFormatter()
        );
        
        LoggerManager emailHtml = new LoggerManager(
            new EmailLogWriter(), 
            new HtmlLogFormatter()
        );
        
        System.out.println("=== Console + Simple ===");
        consoleSimple.log("INFO", "Sistema iniciado");
        consoleSimple.log("ERROR", "Erro detectado");
        
        System.out.println("\n=== File + Detailed ===");
        fileDetailed.log("WARN", "Atenção necessária");
        
        System.out.println("\n=== Database + JSON ===");
        databaseJson.log("INFO", "Operação concluída");
        
        System.out.println("\n=== Email + HTML ===");
        emailHtml.log("CRITICAL", "Falha crítica no sistema");
    }
}
