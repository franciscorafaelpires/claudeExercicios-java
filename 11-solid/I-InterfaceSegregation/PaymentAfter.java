package solid.isp;

/**
 * EXEMPLO 8: Sistema de Pagamentos - APLICANDO ISP
 * 
 * SOLUÇÃO: Separar interfaces por tipo de operação de pagamento
 */

// Interface básica de pagamento
interface Payable {
    void processPayment(double amount);
}

// Interface para reembolsos
interface Refundable {
    void refund(String transactionId);
}

// Interface para pagamentos recorrentes
interface RecurringPayment {
    void cancelRecurringPayment(String subscriptionId);
}

// Interface para relatórios
interface Reportable {
    void generateReport();
}

// Processador de Cartão de Crédito implementa todas as interfaces
class CreditCardProcessor implements Payable, Refundable, RecurringPayment, Reportable {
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

// Processador PIX implementa apenas Payable
class PixProcessor implements Payable {
    public void processPayment(double amount) {
        System.out.println("Processando PIX: R$ " + amount);
    }
}

// Processador Boleto implementa apenas Payable
class BoletoProcessor implements Payable {
    public void processPayment(double amount) {
        System.out.println("Gerando boleto: R$ " + amount);
    }
}

// Processador PayPal implementa Payable, Refundable e Reportable
class PayPalProcessor implements Payable, Refundable, Reportable {
    public void processPayment(double amount) {
        System.out.println("Processando PayPal: R$ " + amount);
    }
    
    public void refund(String transactionId) {
        System.out.println("Reembolsando PayPal: " + transactionId);
    }
    
    public void generateReport() {
        System.out.println("Gerando relatório PayPal...");
    }
}

public class PaymentExampleAfter {
    public static void main(String[] args) {
        Payable creditCard = new CreditCardProcessor();
        Payable pix = new PixProcessor();
        Payable boleto = new BoletoProcessor();
        
        creditCard.processPayment(100);
        pix.processPayment(100);
        boleto.processPayment(100);
        
        // Usa interfaces específicas quando necessário
        if (creditCard instanceof Refundable) {
            ((Refundable) creditCard).refund("TX123");
        }
        
        if (creditCard instanceof RecurringPayment) {
            ((RecurringPayment) creditCard).cancelRecurringPayment("SUB123");
        }
        
        if (creditCard instanceof Reportable) {
            ((Reportable) creditCard).generateReport();
        }
        
        // PIX e Boleto só implementam Payable
        System.out.println("PIX e Boleto: apenas processamento básico");
    }
}
