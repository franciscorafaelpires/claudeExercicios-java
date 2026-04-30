package solid.ocp;

/**
 * EXEMPLO 8: Sistema de Fretes - APLICANDO OCP
 * 
 * SOLUÇÃO: Usa polimorfismo para permitir novas modalidades sem modificar a classe principal
 */

// Interface para modalidades de frete
interface ShippingMethod {
    double calculateShipping(double weight, double distance);
}

// Frete Normal
class NormalShipping implements ShippingMethod {
    public double calculateShipping(double weight, double distance) {
        return weight * distance * 0.5;
    }
}

// Frete Expresso
class ExpressShipping implements ShippingMethod {
    public double calculateShipping(double weight, double distance) {
        return weight * distance * 1.0;
    }
}

// Frete Mesmo Dia
class SameDayShipping implements ShippingMethod {
    public double calculateShipping(double weight, double distance) {
        return weight * distance * 2.0;
    }
}

// Frete Internacional
class InternationalShipping implements ShippingMethod {
    public double calculateShipping(double weight, double distance) {
        return weight * distance * 3.0;
    }
}

// Nova modalidade Retirada - SEM MODIFICAR O CÓDIGO EXISTENTE!
class PickupShipping implements ShippingMethod {
    public double calculateShipping(double weight, double distance) {
        return 0; // Grátis para retirada
    }
}

// Classe principal que calcula fretes
class ShippingCalculator {
    public double calculateShipping(ShippingMethod method, double weight, double distance) {
        return method.calculateShipping(weight, distance);
    }
}

public class ShippingCalculatorAfter {
    public static void main(String[] args) {
        ShippingCalculator calculator = new ShippingCalculator();
        
        System.out.println("Normal: R$ " + calculator.calculateShipping(new NormalShipping(), 2.0, 100));
        System.out.println("Expresso: R$ " + calculator.calculateShipping(new ExpressShipping(), 2.0, 100));
        System.out.println("Retirada: R$ " + calculator.calculateShipping(new PickupShipping(), 2.0, 100));
        
        // Pode adicionar novas modalidades sem modificar ShippingCalculator!
    }
}
