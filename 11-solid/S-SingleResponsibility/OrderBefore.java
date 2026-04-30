package solid.srp;

import java.util.ArrayList;
import java.util.List;

/**
 * EXEMPLO 3: Sistema de Pedidos de E-commerce
 * 
 * VIOLAÇÃO: A classe Order faz tudo:
 * 1. Gerencia dados do pedido
 * 2. Calcula totais e impostos
 * 3. Valida regras de negócio
 * 4. Processa pagamento
 * 5. Gera nota fiscal
 * 6. Envia notificações
 */
public class OrderBefore {
    
    private List<String> items;
    private double total;
    private String customerEmail;
    private String paymentMethod;
    
    public OrderBefore(String customerEmail, String paymentMethod) {
        this.items = new ArrayList<>();
        this.customerEmail = customerEmail;
        this.paymentMethod = paymentMethod;
        this.total = 0;
    }
    
    // Responsabilidade 1: Adicionar itens
    public void addItem(String item, double price) {
        items.add(item);
        total += price;
    }
    
    // Responsabilidade 2: Calcular impostos (deveria estar em outra classe)
    public double calculateTax() {
        return total * 0.18; // 18% de imposto
    }
    
    // Responsabilidade 3: Calcular desconto (deveria estar em outra classe)
    public double calculateDiscount() {
        if (total > 1000) {
            return total * 0.1; // 10% de desconto
        }
        return 0;
    }
    
    // Responsabilidade 4: Validar pedido (deveria estar em outra classe)
    public boolean validate() {
        if (items.isEmpty()) {
            System.out.println("Pedido vazio!");
            return false;
        }
        if (customerEmail == null || !customerEmail.contains("@")) {
            System.out.println("Email inválido!");
            return false;
        }
        if (!paymentMethod.equals("CREDIT_CARD") && 
            !paymentMethod.equals("DEBIT_CARD") && 
            !paymentMethod.equals("PIX")) {
            System.out.println("Forma de pagamento inválida!");
            return false;
        }
        return true;
    }
    
    // Responsabilidade 5: Processar pagamento (deveria estar em outra classe)
    public boolean processPayment() {
        System.out.println("Processando pagamento de R$ " + total + "...");
        System.out.println("Método: " + paymentMethod);
        // Simulação de processamento
        return true;
    }
    
    // Responsabilidade 6: Gerar nota fiscal (deveria estar em outra classe)
    public void generateInvoice() {
        System.out.println("=== NOTA FISCAL ===");
        System.out.println("Itens: " + items.size());
        for (String item : items) {
            System.out.println("- " + item);
        }
        System.out.println("Subtotal: R$ " + total);
        System.out.println("Impostos: R$ " + calculateTax());
        System.out.println("Desconto: R$ " + calculateDiscount());
        System.out.println("Total: R$ " + (total + calculateTax() - calculateDiscount()));
        System.out.println("===================");
    }
    
    // Responsabilidade 7: Enviar confirmação por email (deveria estar em outra classe)
    public void sendConfirmationEmail() {
        System.out.println("Enviando email de confirmação para: " + customerEmail);
        System.out.println("Seu pedido foi recebido com sucesso!");
    }
    
    // Responsabilidade 8: Atualizar estoque (deveria estar em outra classe)
    public void updateStock() {
        System.out.println("Atualizando estoque para " + items.size() + " itens...");
    }
}
