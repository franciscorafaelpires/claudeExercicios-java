package solid.dip;

/**
 * EXEMPLO 9: Sistema de Logging
 * 
 * VIOLAÇÃO DO DIP: A classe LoggerManager depende diretamente
 * de FileLogger e ConsoleFormatter em vez de abstrações
 */
class FileLogger {
    public void write(String message) {
        System.out.println("Escrevendo em arquivo: " + message);
    }
}

class ConsoleFormatter {
    public String format(String level, String message) {
        return "[" + level + "] " + message;
    }
}

class LoggerManager {
    private FileLogger logger;
    private ConsoleFormatter formatter;
    
    public LoggerManager() {
        // VIOLAÇÃO: Dependências criadas diretamente
        this.logger = new FileLogger();
        this.formatter = new ConsoleFormatter();
    }
    
    public void log(String level, String message) {
        String formatted = formatter.format(level, message);
        logger.write(formatted);
    }
}

public class LoggerManagerBefore {
    public static void main(String[] args) {
        LoggerManager manager = new LoggerManager();
        manager.log("INFO", "Sistema iniciado");
        manager.log("ERROR", "Erro detectado");
    }
}
