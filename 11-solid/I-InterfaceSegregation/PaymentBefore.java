package solid.isp;

/**
 * EXEMPLO 8: Sistema de Pagamentos
 * 
 * VIOLAÇÃO DO ISP: A interface PaymentProcessor força classes a implementarem
 * métodos que não usam (como reembolso para processadores básicos)
 */
interface PaymentProcessor {
    void processPayment(double amount);
    void refund(String transactionId);
    void cancelRecurringPayment(String subscriptionId);
    void generateReport();
}

class CreditCardProcessor implements PaymentProcessor {
    public void processPayment(double amount) {
        System.out.println("Processando cartão de crédito: R$ " + amount);
    }
    
    public void refund(String transactionId) {
        System.out.println("Reembolsando transação: " + transactionId);
    }
    
    public void cancelRecurringPayment(String subscriptionId) {
        System.out.println("Cancelando assinatura: " + subscriptionId);
    }
    
    public void generateReport() {
        System.out.println("Gerando relatório de pagamentos...");
    }
}

class PixProcessor implements PaymentProcessor {
    public void processPayment(double amount) {
        System.out.println("Processando PIX: R$ " + amount);
    }
    
    // VIOLAÇÃO: PIX não tem reembolso automático
    public void refund(String transactionId) {
        throw new UnsupportedOperationException("PIX does not support automatic refunds!");
    }
    
    // VIOLAÇÃO: PIX não tem assinatura recorrente
    public void cancelRecurringPayment(String subscriptionId) {
        throw new UnsupportedOperationException("PIX does not support recurring payments!");
    }
    
    // VIOLAÇÃO: PIX não gera relatórios
    public void generateReport() {
        throw new UnsupportedOperationException("PIX does not generate reports!");
    }
}

class BoletoProcessor implements PaymentProcessor {
    public void processPayment(double amount) {
        System.out.println("Gerando boleto: R$ " + amount);
    }
    
    // VIOLAÇÃO: Boleto não tem reembolso
    public void refund(String transactionId) {
        throw new UnsupportedOperationException("Boleto does not support refunds!");
    }
    
    // VIOLAÇÃO: Boleto não tem assinatura
    public void cancelRecurringPayment(String subscriptionId) {
        throw new UnsupportedOperationException("Boleto does not support recurring payments!");
    }
    
    // VIOLAÇÃO: Boleto não gera relatórios
    public void generateReport() {
        throw new UnsupportedOperationException("Boleto does not generate reports!");
    }
}

public class PaymentExampleBefore {
    public static void main(String[] args) {
        PaymentProcessor creditCard = new CreditCardProcessor();
        PaymentProcessor pix = new PixProcessor();
        PaymentProcessor boleto = new BoletoProcessor();
        
        creditCard.processPayment(100);
        creditCard.refund("TX123");
        
        pix.processPayment(100);
        
        // VIOLAÇÃO DO ISP: Métodos não suportados
        try {
            pix.refund("TX123");
        } catch (Exception e) {
            System.out.println("Erro: " + e.getMessage());
        }
        
        try {
            boleto.cancelRecurringPayment("SUB123");
        } catch (Exception e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }
}
