package solid.ocp;

/**
 * EXEMPLO 7: Sistema de Descontos - APLICANDO OCP
 * 
 * SOLUÇÃO: Usa polimorfismo para permitir novas regras de desconto sem modificar a classe principal
 */

// Interface para regras de desconto
interface DiscountRule {
    double calculateDiscount(double amount);
}

// Desconto Black Friday
class BlackFridayDiscount implements DiscountRule {
    public double calculateDiscount(double amount) {
        return amount * 0.30; // 30% de desconto
    }
}

// Desconto Primeira Compra
class FirstPurchaseDiscount implements DiscountRule {
    public double calculateDiscount(double amount) {
        return amount * 0.15; // 15% de desconto
    }
}

// Desconto Verão
class SummerSaleDiscount implements DiscountRule {
    public double calculateDiscount(double amount) {
        return amount * 0.20; // 20% de desconto
    }
}

// Desconto Fidelidade
class LoyaltyDiscount implements DiscountRule {
    public double calculateDiscount(double amount) {
        return amount * 0.10; // 10% de desconto
    }
}

// Novo desconto de Aniversário - SEM MODIFICAR O CÓDIGO EXISTENTE!
class BirthdayDiscount implements DiscountRule {
    public double calculateDiscount(double amount) {
        return amount * 0.25; // 25% de desconto
    }
}

// Classe principal que calcula descontos
class DiscountCalculator {
    public double calculateDiscount(DiscountRule rule, double amount) {
        return rule.calculateDiscount(amount);
    }
}

public class DiscountCalculatorAfter {
    public static void main(String[] args) {
        DiscountCalculator calculator = new DiscountCalculator();
        
        System.out.println("Black Friday: R$ " + calculator.calculateDiscount(new BlackFridayDiscount(), 1000));
        System.out.println("Primeira Compra: R$ " + calculator.calculateDiscount(new FirstPurchaseDiscount(), 1000));
        System.out.println("Aniversário: R$ " + calculator.calculateDiscount(new BirthdayDiscount(), 1000));
        
        // Pode adicionar novas regras sem modificar DiscountCalculator!
    }
}
