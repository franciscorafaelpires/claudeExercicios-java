package solid.ocp;

/**
 * EXEMPLO 4: Sistema de Relatórios - APLICANDO OCP
 * 
 * SOLUÇÃO: Usa polimorfismo para permitir novos formatos sem modificar a classe principal
 */

// Interface para formatos de relatório
interface ReportFormat {
    void generate(String content);
}

// Implementação PDF
class PdfReportFormat implements ReportFormat {
    public void generate(String content) {
        System.out.println("=== GERANDO RELATÓRIO PDF ===");
        System.out.println(content);
        System.out.println("Formatando como PDF...");
        System.out.println("Salvando arquivo.pdf");
    }
}

// Implementação HTML
class HtmlReportFormat implements ReportFormat {
    public void generate(String content) {
        System.out.println("=== GERANDO RELATÓRIO HTML ===");
        System.out.println("<html><body>" + content + "</body></html>");
    }
}

// Implementação TXT
class TxtReportFormat implements ReportFormat {
    public void generate(String content) {
        System.out.println("=== GERANDO RELATÓRIO TXT ===");
        System.out.println(content);
    }
}

// Implementação CSV
class CsvReportFormat implements ReportFormat {
    public void generate(String content) {
        System.out.println("=== GERANDO RELATÓRIO CSV ===");
        System.out.println(content.replace(" ", ","));
    }
}

// Nova implementação Markdown - SEM MODIFICAR O CÓDIGO EXISTENTE!
class MarkdownReportFormat implements ReportFormat {
    public void generate(String content) {
        System.out.println("=== GERANDO RELATÓRIO MARKDOWN ===");
        System.out.println("# Relatório");
        System.out.println(content);
    }
}

// Classe principal que usa os formatos
class ReportGenerator {
    public void generateReport(ReportFormat format, String content) {
        format.generate(content);
    }
}

public class ReportGeneratorAfter {
    public static void main(String[] args) {
        ReportGenerator generator = new ReportGenerator();
        
        generator.generateReport(new PdfReportFormat(), "Relatório de Vendas");
        generator.generateReport(new HtmlReportFormat(), "Relatório de Vendas");
        generator.generateReport(new MarkdownReportFormat(), "Relatório de Vendas");
        
        // Pode adicionar novos formatos sem modificar ReportGenerator!
    }
}
