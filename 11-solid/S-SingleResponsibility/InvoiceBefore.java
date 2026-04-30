package solid.srp;

import java.util.List;
import java.util.ArrayList;
import java.util.Date;

/**
 * EXEMPLO 8: Sistema de Faturamento
 * 
 * VIOLAÇÃO DO SRP: A classe Invoice faz tudo:
 * 1. Gerencia dados da fatura
 * 2. Calcula totais e impostos
 * 3. Aplica descontos
 * 4. Exporta para diferentes formatos
 * 5. Envia por email
 */
public class InvoiceBefore {
    
    private int invoiceNumber;
    private String customerName;
    private List<String> items;
    private double total;
    private Date issueDate;
    
    public InvoiceBefore(int invoiceNumber, String customerName) {
        this.invoiceNumber = invoiceNumber;
        this.customerName = customerName;
        this.items = new ArrayList<>();
        this.total = 0;
        this.issueDate = new Date();
    }
    
    // Responsabilidade 1: Adicionar item
    public void addItem(String item, double price) {
        items.add(item + " - R$ " + price);
        total += price;
    }
    
    // Responsabilidade 2: Calcular impostos (deveria estar em outra classe)
    public double calculateTax() {
        return total * 0.17; // 17% de imposto
    }
    
    // Responsabilidade 3: Aplicar desconto (deveria estar em outra classe)
    public double applyDiscount(double discountPercent) {
        return total * (discountPercent / 100);
    }
    
    // Responsabilidade 4: Calcular total final (deveria estar em outra classe)
    public double calculateFinalTotal() {
        return total + calculateTax() - applyDiscount(10);
    }
    
    // Responsabilidade 5: Exportar para PDF (deveria estar em outra classe)
    public void exportToPdf() {
        System.out.println("=== EXPORTANDO PARA PDF ===");
        System.out.println("Fatura #" + invoiceNumber);
        System.out.println("Cliente: " + customerName);
        for (String item : items) {
            System.out.println("  - " + item);
        }
        System.out.println("Total: R$ " + calculateFinalTotal());
        System.out.println("==========================");
    }
    
    // Responsabilidade 6: Exportar para CSV (deveria estar em outra classe)
    public void exportToCsv() {
        System.out.println("=== EXPORTANDO PARA CSV ===");
        System.out.println(invoiceNumber + "," + customerName + "," + total + "," + calculateFinalTotal());
        System.out.println("==========================");
    }
    
    // Responsabilidade 7: Enviar por email (deveria estar em outra classe)
    public void sendByEmail(String email) {
        System.out.println("Enviando fatura #" + invoiceNumber + " para: " + email);
        System.out.println("Assunto: Sua fatura está pronta");
    }
}
