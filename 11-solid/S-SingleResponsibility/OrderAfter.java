package solid.srp;

import java.util.ArrayList;
import java.util.List;

/**
 * EXEMPLO 3: Sistema de Pedidos de E-commerce - APLICANDO SRP
 * 
 * SOLUÇÃO: Cada classe tem uma única responsabilidade bem definida
 */

// Classe 1: Modelo de dados do pedido
class Order {
    private List<String> items;
    private double total;
    private String customerEmail;
    private String paymentMethod;
    
    public Order(String customerEmail, String paymentMethod) {
        this.items = new ArrayList<>();
        this.customerEmail = customerEmail;
        this.paymentMethod = paymentMethod;
        this.total = 0;
    }
    
    public void addItem(String item, double price) {
        items.add(item);
        total += price;
    }
    
    public List<String> getItems() { return items; }
    public double getTotal() { return total; }
    public String getCustomerEmail() { return customerEmail; }
    public String getPaymentMethod() { return paymentMethod; }
}

// Classe 2: Calculadora de Impostos (única responsabilidade)
class TaxCalculator {
    public double calculate(Order order) {
        return order.getTotal() * 0.18; // 18% de imposto
    }
}

// Classe 3: Calculadora de Descontos (única responsabilidade)
class DiscountCalculator {
    public double calculate(Order order) {
        if (order.getTotal() > 1000) {
            return order.getTotal() * 0.1; // 10% de desconto
        }
        return 0;
    }
}

// Classe 4: Validador de Pedidos (única responsabilidade)
class OrderValidator {
    public boolean validate(Order order) {
        if (order.getItems().isEmpty()) {
            System.out.println("Pedido vazio!");
            return false;
        }
        if (order.getCustomerEmail() == null || !order.getCustomerEmail().contains("@")) {
            System.out.println("Email inválido!");
            return false;
        }
        if (!order.getPaymentMethod().equals("CREDIT_CARD") && 
            !order.getPaymentMethod().equals("DEBIT_CARD") && 
            !order.getPaymentMethod().equals("PIX")) {
            System.out.println("Forma de pagamento inválida!");
            return false;
        }
        return true;
    }
}

// Classe 5: Processador de Pagamentos (única responsabilidade)
class PaymentProcessor {
    public boolean process(Order order) {
        System.out.println("Processando pagamento de R$ " + order.getTotal() + "...");
        System.out.println("Método: " + order.getPaymentMethod());
        // Simulação de processamento
        return true;
    }
}

// Classe 6: Gerador de Nota Fiscal (única responsabilidade)
class InvoiceGenerator {
    private TaxCalculator taxCalculator;
    private DiscountCalculator discountCalculator;
    
    public InvoiceGenerator(TaxCalculator taxCalculator, DiscountCalculator discountCalculator) {
        this.taxCalculator = taxCalculator;
        this.discountCalculator = discountCalculator;
    }
    
    public void generate(Order order) {
        System.out.println("=== NOTA FISCAL ===");
        System.out.println("Itens: " + order.getItems().size());
        for (String item : order.getItems()) {
            System.out.println("- " + item);
        }
        System.out.println("Subtotal: R$ " + order.getTotal());
        System.out.println("Impostos: R$ " + taxCalculator.calculate(order));
        System.out.println("Desconto: R$ " + discountCalculator.calculate(order));
        double finalTotal = order.getTotal() + taxCalculator.calculate(order) - discountCalculator.calculate(order);
        System.out.println("Total: R$ " + finalTotal);
        System.out.println("===================");
    }
}

// Classe 7: Serviço de Notificação (única responsabilidade)
class NotificationService {
    public void sendOrderConfirmation(Order order) {
        System.out.println("Enviando email de confirmação para: " + order.getCustomerEmail());
        System.out.println("Seu pedido foi recebido com sucesso!");
    }
}

// Classe 8: Gerenciador de Estoque (única responsabilidade)
class StockManager {
    public void update(List<String> items) {
        System.out.println("Atualizando estoque para " + items.size() + " itens...");
    }
}

// Classe principal orquestrando tudo
public class OrderAfter {
    public static void main(String[] args) {
        // Criando o pedido
        Order order = new Order("cliente@email.com", "CREDIT_CARD");
        order.addItem("Notebook", 2500.00);
        order.addItem("Mouse", 50.00);
        order.addItem("Teclado", 150.00);
        
        // Validando
        OrderValidator validator = new OrderValidator();
        if (!validator.validate(order)) {
            System.out.println("Pedido inválido!");
            return;
        }
        
        // Processando pagamento
        PaymentProcessor paymentProcessor = new PaymentProcessor();
        if (!paymentProcessor.process(order)) {
            System.out.println("Pagamento falhou!");
            return;
        }
        
        // Calculadores
        TaxCalculator taxCalculator = new TaxCalculator();
        DiscountCalculator discountCalculator = new DiscountCalculator();
        
        // Gerando nota fiscal
        InvoiceGenerator invoiceGenerator = new InvoiceGenerator(taxCalculator, discountCalculator);
        invoiceGenerator.generate(order);
        
        // Enviando notificação
        NotificationService notificationService = new NotificationService();
        notificationService.sendOrderConfirmation(order);
        
        // Atualizando estoque
        StockManager stockManager = new StockManager();
        stockManager.update(order.getItems());
        
        System.out.println("\nPedido concluído com sucesso!");
    }
}
