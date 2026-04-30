package solid.ocp;

/**
 * EXEMPLO 7: Sistema de Descontos
 * 
 * VIOLAÇÃO DO OCP: A classe DiscountCalculator precisa ser modificada
 * sempre que uma nova regra de desconto é adicionada
 */
public class DiscountCalculatorBefore {
    
    public double calculateDiscount(String discountType, double amount) {
        // VIOLAÇÃO: Precisa modificar esta classe para adicionar novos descontos
        if (discountType.equals("BLACK_FRIDAY")) {
            return amount * 0.30; // 30% de desconto
        } else if (discountType.equals("SUMMER_SALE")) {
            return amount * 0.20; // 20% de desconto
        } else if (discountType.equals("FIRST_PURCHASE")) {
            return amount * 0.15; // 15% de desconto
        } else if (discountType.equals("LOYALTY")) {
            return amount * 0.10; // 10% de desconto
        }
        // Para adicionar NATAL, ANIVERSARIO, VIP, preciso modificar esta classe!
        return 0;
    }
    
    public static void main(String[] args) {
        DiscountCalculatorBefore calculator = new DiscountCalculatorBefore();
        System.out.println("Black Friday: R$ " + calculator.calculateDiscount("BLACK_FRIDAY", 1000));
        System.out.println("Primeira Compra: R$ " + calculator.calculateDiscount("FIRST_PURCHASE", 1000));
    }
}
