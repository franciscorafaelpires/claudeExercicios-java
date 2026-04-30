package solid.srp;

import java.util.List;
import java.util.ArrayList;
import java.util.Date;

/**
 * EXEMPLO 8: Sistema de Faturamento - APLICANDO SRP
 * 
 * SOLUÇÃO: Cada classe tem uma única responsabilidade bem definida
 */

// Classe 1: Modelo de dados da fatura
class Invoice {
    private int invoiceNumber;
    private String customerName;
    private List<String> items;
    private double total;
    private Date issueDate;
    
    public Invoice(int invoiceNumber, String customerName) {
        this.invoiceNumber = invoiceNumber;
        this.customerName = customerName;
        this.items = new ArrayList<>();
        this.total = 0;
        this.issueDate = new Date();
    }
    
    public void addItem(String item, double price) {
        items.add(item + " - R$ " + price);
        total += price;
    }
    
    public int getInvoiceNumber() { return invoiceNumber; }
    public String getCustomerName() { return customerName; }
    public List<String> getItems() { return items; }
    public double getTotal() { return total; }
    public Date getIssueDate() { return issueDate; }
}

// Classe 2: Calculadora de Impostos (única responsabilidade)
class TaxCalculator {
    public double calculate(Invoice invoice) {
        return invoice.getTotal() * 0.17; // 17% de imposto
    }
}

// Classe 3: Calculadora de Descontos (única responsabilidade)
class DiscountCalculator {
    public double calculate(Invoice invoice, double discountPercent) {
        return invoice.getTotal() * (discountPercent / 100);
    }
}

// Classe 4: Calculadora de Total Final (única responsabilidade)
class FinalTotalCalculator {
    private TaxCalculator taxCalculator;
    private DiscountCalculator discountCalculator;
    
    public FinalTotalCalculator(TaxCalculator taxCalculator, DiscountCalculator discountCalculator) {
        this.taxCalculator = taxCalculator;
        this.discountCalculator = discountCalculator;
    }
    
    public double calculate(Invoice invoice, double discountPercent) {
        return invoice.getTotal() + taxCalculator.calculate(invoice) - discountCalculator.calculate(invoice, discountPercent);
    }
}

// Classe 5: Exportador PDF (única responsabilidade)
class PdfExporter {
    private FinalTotalCalculator totalCalculator;
    
    public PdfExporter(FinalTotalCalculator totalCalculator) {
        this.totalCalculator = totalCalculator;
    }
    
    public void export(Invoice invoice) {
        System.out.println("=== EXPORTANDO PARA PDF ===");
        System.out.println("Fatura #" + invoice.getInvoiceNumber());
        System.out.println("Cliente: " + invoice.getCustomerName());
        for (String item : invoice.getItems()) {
            System.out.println("  - " + item);
        }
        System.out.println("Total: R$ " + totalCalculator.calculate(invoice, 10));
        System.out.println("==========================");
    }
}

// Classe 6: Exportador CSV (única responsabilidade)
class CsvExporter {
    private FinalTotalCalculator totalCalculator;
    
    public CsvExporter(FinalTotalCalculator totalCalculator) {
        this.totalCalculator = totalCalculator;
    }
    
    public void export(Invoice invoice) {
        System.out.println("=== EXPORTANDO PARA CSV ===");
        System.out.println(invoice.getInvoiceNumber() + "," + invoice.getCustomerName() + "," + 
                          invoice.getTotal() + "," + totalCalculator.calculate(invoice, 10));
        System.out.println("==========================");
    }
}

// Classe 7: Serviço de Email (única responsabilidade)
class EmailService {
    public void sendInvoice(Invoice invoice, String email) {
        System.out.println("Enviando fatura #" + invoice.getInvoiceNumber() + " para: " + email);
        System.out.println("Assunto: Sua fatura está pronta");
    }
}

// Classe principal orquestrando tudo
public class InvoiceAfter {
    public static void main(String[] args) {
        // Criando fatura
        Invoice invoice = new Invoice(1001, "Empresa ABC Ltda");
        invoice.addItem("Consultoria", 2000.00);
        invoice.addItem("Suporte Técnico", 500.00);
        
        // Calculadores
        TaxCalculator taxCalculator = new TaxCalculator();
        DiscountCalculator discountCalculator = new DiscountCalculator();
        FinalTotalCalculator totalCalculator = new FinalTotalCalculator(taxCalculator, discountCalculator);
        
        System.out.println("Total da fatura: R$ " + totalCalculator.calculate(invoice, 10));
        
        // Exportando
        PdfExporter pdfExporter = new PdfExporter(totalCalculator);
        CsvExporter csvExporter = new CsvExporter(totalCalculator);
        pdfExporter.export(invoice);
        csvExporter.export(invoice);
        
        // Enviando por email
        EmailService emailService = new EmailService();
        emailService.sendInvoice(invoice, "financeiro@empresaabc.com.br");
        
        System.out.println("\nFatura processada com sucesso!");
    }
}
