package solid.srp;

import java.io.FileWriter;
import java.io.IOException;

/**
 * EXEMPLO 2: Sistema de Relatórios - APLICANDO SRP
 * 
 * SOLUÇÃO: Cada classe tem uma única responsabilidade:
 * - Report: Apenas armazena os dados do relatório
 * - ReportContentGenerator: Gera o conteúdo formatado
 * - PdfFormatter / HtmlFormatter: Formatam para formatos específicos
 * - ReportRepository: Salva em arquivo
 * - EmailService: Envia por email
 * - PrinterService: Imprime relatórios
 */

// Classe 1: Modelo de dados - apenas armazena informações
class Report {
    private String title;
    private String content;
    
    public Report(String title, String content) {
        this.title = title;
        this.content = content;
    }
    
    public String getTitle() { return title; }
    public String getContent() { return content; }
}

// Classe 2: Gera o conteúdo básico do relatório
class ReportContentGenerator {
    public String generate(Report report) {
        return "=== " + report.getTitle() + " ===\n" + report.getContent();
    }
}

// Classe 3: Formatador PDF (única responsabilidade)
class PdfFormatter {
    public String format(Report report) {
        return "[PDF FORMAT] " + report.getTitle() + " - " + report.getContent();
    }
}

// Classe 4: Formatador HTML (única responsabilidade)
class HtmlFormatter {
    public String format(Report report) {
        return "<html><body><h1>" + report.getTitle() + "</h1><p>" + report.getContent() + "</p></body></html>";
    }
}

// Classe 5: Persistência em arquivo (única responsabilidade)
class ReportRepository {
    public void saveToFile(Report report, String filename) {
        try (FileWriter writer = new FileWriter(filename)) {
            writer.write(report.getTitle() + "\n" + report.getContent());
            System.out.println("Relatório salvo em: " + filename);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}

// Classe 6: Serviço de Email (única responsabilidade)
class EmailService {
    public void sendReport(Report report, String recipient) {
        System.out.println("Enviando relatório por email para: " + recipient);
        System.out.println("Assunto: " + report.getTitle());
        System.out.println("Conteúdo: " + report.getContent());
    }
}

// Classe 7: Serviço de Impressão (única responsabilidade)
class PrinterService {
    public void print(Report report) {
        System.out.println("Imprimindo relatório...");
        System.out.println("=== " + report.getTitle() + " ===");
        System.out.println(report.getContent());
    }
}

// Classe principal demonstrando o uso
public class ReportAfter {
    public static void main(String[] args) {
        // Criando o relatório
        Report report = new Report(
            "Relatório Mensal", 
            "Vendas totais: R$ 50.000,00\nNovos clientes: 120"
        );
        
        // Gerando conteúdo
        ReportContentGenerator generator = new ReportContentGenerator();
        String content = generator.generate(report);
        System.out.println(content);
        System.out.println();
        
        // Formatando para PDF
        PdfFormatter pdfFormatter = new PdfFormatter();
        String pdfContent = pdfFormatter.format(report);
        System.out.println("PDF: " + pdfContent);
        System.out.println();
        
        // Formatando para HTML
        HtmlFormatter htmlFormatter = new HtmlFormatter();
        String htmlContent = htmlFormatter.format(report);
        System.out.println("HTML: " + htmlContent);
        System.out.println();
        
        // Salvando em arquivo
        ReportRepository repository = new ReportRepository();
        repository.saveToFile(report, "relatorio.txt");
        System.out.println();
        
        // Enviando por email
        EmailService emailService = new EmailService();
        emailService.sendReport(report, "gerente@empresa.com");
        System.out.println();
        
        // Imprimindo
        PrinterService printer = new PrinterService();
        printer.print(report);
    }
}
