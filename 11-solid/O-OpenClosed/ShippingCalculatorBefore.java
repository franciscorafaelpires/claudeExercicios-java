package solid.ocp;

/**
 * EXEMPLO 8: Sistema de Fretes
 * 
 * VIOLAÇÃO DO OCP: A classe ShippingCalculator precisa ser modificada
 * sempre que uma nova modalidade de frete é adicionada
 */
public class ShippingCalculatorBefore {
    
    public double calculateShipping(String shippingType, double weight, double distance) {
        // VIOLAÇÃO: Precisa modificar esta classe para adicionar novas modalidades
        if (shippingType.equals("NORMAL")) {
            return weight * distance * 0.5;
        } else if (shippingType.equals("EXPRESS")) {
            return weight * distance * 1.0;
        } else if (shippingType.equals("SAME_DAY")) {
            return weight * distance * 2.0;
        } else if (shippingType.equals("INTERNATIONAL")) {
            return weight * distance * 3.0;
        }
        // Para adicionar RETIRADA, AGENDADO, FRACIONADO, preciso modificar esta classe!
        return 0;
    }
    
    public static void main(String[] args) {
        ShippingCalculatorBefore calculator = new ShippingCalculatorBefore();
        System.out.println("Normal: R$ " + calculator.calculateShipping("NORMAL", 2.0, 100));
        System.out.println("Expresso: R$ " + calculator.calculateShipping("EXPRESS", 2.0, 100));
    }
}
