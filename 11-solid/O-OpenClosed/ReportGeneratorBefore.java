package solid.ocp;

/**
 * EXEMPLO 4: Sistema de Relatórios
 * 
 * VIOLAÇÃO DO OCP: A classe ReportGenerator precisa ser modificada
 * sempre que um novo formato de relatório é adicionado
 */
public class ReportGeneratorBefore {
    
    public void generateReport(String format, String content) {
        // VIOLAÇÃO: Precisa modificar esta classe para adicionar novos formatos
        if (format.equals("PDF")) {
            System.out.println("=== GERANDO RELATÓRIO PDF ===");
            System.out.println(content);
            System.out.println("Formatando como PDF...");
            System.out.println("Salvando arquivo.pdf");
        } else if (format.equals("HTML")) {
            System.out.println("=== GERANDO RELATÓRIO HTML ===");
            System.out.println("<html><body>" + content + "</body></html>");
        } else if (format.equals("TXT")) {
            System.out.println("=== GERANDO RELATÓRIO TXT ===");
            System.out.println(content);
        } else if (format.equals("CSV")) {
            System.out.println("=== GERANDO RELATÓRIO CSV ===");
            System.out.println(content.replace(" ", ","));
        }
        // Para adicionar Markdown, JSON, XML, preciso modificar esta classe!
    }
    
    public static void main(String[] args) {
        ReportGeneratorBefore generator = new ReportGeneratorBefore();
        generator.generateReport("PDF", "Relatório de Vendas");
        generator.generateReport("HTML", "Relatório de Vendas");
    }
}
