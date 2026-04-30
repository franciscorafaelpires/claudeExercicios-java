package solid.ocp;

/**
 * EXEMPLO 5: Sistema de Seguros - APLICANDO OCP
 * 
 * SOLUÇÃO: Usa polimorfismo para permitir novos tipos de seguro sem modificar a classe principal
 */

// Interface para calculadora de seguros
interface Insurance {
    double calculatePremium(double baseValue);
}

// Seguro Auto
class AutoInsurance implements Insurance {
    public double calculatePremium(double baseValue) {
        return baseValue * 0.05; // 5% para auto
    }
}

// Seguro Vida
class LifeInsurance implements Insurance {
    public double calculatePremium(double baseValue) {
        return baseValue * 0.03; // 3% para vida
    }
}

// Seguro Residência
class HouseInsurance implements Insurance {
    public double calculatePremium(double baseValue) {
        return baseValue * 0.04; // 4% para residência
    }
}

// Seguro Saúde
class HealthInsurance implements Insurance {
    public double calculatePremium(double baseValue) {
        return baseValue * 0.06; // 6% para saúde
    }
}

// Novo seguro de Viagem - SEM MODIFICAR O CÓDIGO EXISTENTE!
class TravelInsurance implements Insurance {
    public double calculatePremium(double baseValue) {
        return baseValue * 0.02; // 2% para viagem
    }
}

// Classe principal que calcula prêmios
class InsuranceCalculator {
    public double calculatePremium(Insurance insurance, double baseValue) {
        return insurance.calculatePremium(baseValue);
    }
}

public class InsuranceCalculatorAfter {
    public static void main(String[] args) {
        InsuranceCalculator calculator = new InsuranceCalculator();
        
        System.out.println("Auto: R$ " + calculator.calculatePremium(new AutoInsurance(), 50000));
        System.out.println("Vida: R$ " + calculator.calculatePremium(new LifeInsurance(), 100000));
        System.out.println("Viagem: R$ " + calculator.calculatePremium(new TravelInsurance(), 5000));
        
        // Pode adicionar novos seguros sem modificar InsuranceCalculator!
    }
}
