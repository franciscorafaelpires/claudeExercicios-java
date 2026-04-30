package solid.srp;

import java.io.FileWriter;
import java.io.IOException;

/**
 * EXEMPLO 2: Sistema de Relatórios
 * 
 * VIOLAÇÃO: A classe Report faz múltiplas coisas:
 * 1. Gera o conteúdo do relatório
 * 2. Formata em diferentes formatos (PDF, HTML)
 * 3. Salva em arquivo
 * 4. Envia por email
 */
public class ReportBefore {
    
    private String title;
    private String content;
    
    public ReportBefore(String title, String content) {
        this.title = title;
        this.content = content;
    }
    
    // Responsabilidade 1: Gerar conteúdo
    public String generateContent() {
        return "=== " + title + " ===\n" + content;
    }
    
    // Responsabilidade 2: Formatador PDF (deveria estar em outra classe)
    public String formatToPDF() {
        return "[PDF FORMAT] " + generateContent();
    }
    
    // Responsabilidade 3: Formatador HTML (deveria estar em outra classe)
    public String formatToHTML() {
        return "<html><body><h1>" + title + "</h1><p>" + content + "</p></body></html>";
    }
    
    // Responsabilidade 4: Salvar em arquivo (deveria estar em outra classe)
    public void saveToFile(String filename) {
        try (FileWriter writer = new FileWriter(filename)) {
            writer.write(generateContent());
            System.out.println("Relatório salvo em: " + filename);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    
    // Responsabilidade 5: Enviar por email (deveria estar em outra classe)
    public void sendEmail(String recipient) {
        System.out.println("Enviando relatório por email para: " + recipient);
        System.out.println("Assunto: " + title);
        System.out.println("Conteúdo: " + content);
    }
    
    // Responsabilidade 6: Imprimir (deveria estar em outra classe)
    public void print() {
        System.out.println("Imprimindo relatório...");
        System.out.println(generateContent());
    }
}
