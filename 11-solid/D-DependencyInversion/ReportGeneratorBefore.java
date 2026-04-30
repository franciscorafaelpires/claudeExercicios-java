package solid.dip;

/**
 * EXEMPLO 7: Sistema de Relatórios
 * 
 * VIOLAÇÃO DO DIP: A classe ReportGenerator depende diretamente
 * de PdfExporter e MySQLDataSource em vez de abstrações
 */
class PdfExporter {
    public void export(String content) {
        System.out.println("Exportando para PDF...");
        System.out.println("Conteúdo: " + content);
    }
}

class MySQLDataSource {
    public String fetchData() {
        System.out.println("Buscando dados do MySQL...");
        return "Dados do relatório";
    }
}

class ReportGenerator {
    private PdfExporter exporter;
    private MySQLDataSource dataSource;
    
    public ReportGenerator() {
        // VIOLAÇÃO: Dependências criadas diretamente
        this.exporter = new PdfExporter();
        this.dataSource = new MySQLDataSource();
    }
    
    public void generateReport() {
        String data = dataSource.fetchData();
        exporter.export(data);
    }
}

public class ReportGeneratorBefore {
    public static void main(String[] args) {
        ReportGenerator generator = new ReportGenerator();
        generator.generateReport();
    }
}
