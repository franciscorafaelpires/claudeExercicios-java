package solid.ocp;

/**
 * EXEMPLO 5: Sistema de Seguros
 * 
 * VIOLAÇÃO DO OCP: A classe InsuranceCalculator precisa ser modificada
 * sempre que um novo tipo de seguro é adicionado
 */
public class InsuranceCalculatorBefore {
    
    public double calculatePremium(String insuranceType, double baseValue) {
        // VIOLAÇÃO: Precisa modificar esta classe para adicionar novos seguros
        if (insuranceType.equals("AUTO")) {
            return baseValue * 0.05; // 5% para auto
        } else if (insuranceType.equals("LIFE")) {
            return baseValue * 0.03; // 3% para vida
        } else if (insuranceType.equals("HOUSE")) {
            return baseValue * 0.04; // 4% para residência
        } else if (insuranceType.equals("HEALTH")) {
            return baseValue * 0.06; // 6% para saúde
        }
        // Para adicionar seguro de viagem, celular, pet, preciso modificar esta classe!
        return 0;
    }
    
    public static void main(String[] args) {
        InsuranceCalculatorBefore calculator = new InsuranceCalculatorBefore();
        System.out.println("Auto: R$ " + calculator.calculatePremium("AUTO", 50000));
        System.out.println("Vida: R$ " + calculator.calculatePremium("LIFE", 100000));
    }
}
