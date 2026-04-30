package solid.dip;

/**
 * EXEMPLO 7: Sistema de Relatórios - APLICANDO DIP
 * 
 * SOLUÇÃO: ReportGenerator depende de abstrações
 * (DataExporter e DataSource) em vez de implementações concretas
 */

// Abstrações
interface DataExporter {
    void export(String content);
}

interface DataSource {
    String fetchData();
}

// Implementações concretas de DataExporter
class PdfExporter implements DataExporter {
    public void export(String content) {
        System.out.println("Exportando para PDF...");
        System.out.println("Conteúdo: " + content);
    }
}

class ExcelExporter implements DataExporter {
    public void export(String content) {
        System.out.println("Exportando para Excel...");
        System.out.println("Conteúdo: " + content);
    }
}

class CsvExporter implements DataExporter {
    public void export(String content) {
        System.out.println("Exportando para CSV...");
        System.out.println("Conteúdo: " + content);
    }
}

class HtmlExporter implements DataExporter {
    public void export(String content) {
        System.out.println("Exportando para HTML...");
        System.out.println("<html><body>" + content + "</body></html>");
    }
}

// Implementações concretas de DataSource
class MySQLDataSource implements DataSource {
    public String fetchData() {
        System.out.println("Buscando dados do MySQL...");
        return "Dados do MySQL";
    }
}

class MongoDataSource implements DataSource {
    public String fetchData() {
        System.out.println("Buscando dados do MongoDB...");
        return "Dados do MongoDB";
    }
}

class ApiDataSource implements DataSource {
    public String fetchData() {
        System.out.println("Buscando dados da API...");
        return "Dados da API";
    }
}

class FileDataSource implements DataSource {
    public String fetchData() {
        System.out.println("Lendo dados do arquivo...");
        return "Dados do arquivo";
    }
}

// Classe de alto nível
class ReportGenerator {
    private DataExporter exporter;
    private DataSource dataSource;
    
    // DIP: Injeção de dependência via construtor
    public ReportGenerator(DataExporter exporter, DataSource dataSource) {
        this.exporter = exporter;
        this.dataSource = dataSource;
    }
    
    public void generateReport() {
        String data = dataSource.fetchData();
        exporter.export(data);
    }
}

public class ReportGeneratorAfter {
    public static void main(String[] args) {
        // Combinações diferentes
        ReportGenerator generator1 = new ReportGenerator(
            new PdfExporter(), 
            new MySQLDataSource()
        );
        
        ReportGenerator generator2 = new ReportGenerator(
            new ExcelExporter(), 
            new MongoDataSource()
        );
        
        ReportGenerator generator3 = new ReportGenerator(
            new CsvExporter(), 
            new ApiDataSource()
        );
        
        ReportGenerator generator4 = new ReportGenerator(
            new HtmlExporter(), 
            new FileDataSource()
        );
        
        System.out.println("=== Relatório 1 ===");
        generator1.generateReport();
        
        System.out.println("\n=== Relatório 2 ===");
        generator2.generateReport();
        
        System.out.println("\n=== Relatório 3 ===");
        generator3.generateReport();
        
        System.out.println("\n=== Relatório 4 ===");
        generator4.generateReport();
    }
}
