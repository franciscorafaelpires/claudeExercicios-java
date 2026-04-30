package solid.lsp;

/**
 * EXEMPLO 6: Sistema de Funcionários
 * 
 * VIOLAÇÃO DO LSP: A classe Intern quebra o comportamento esperado de Employee
 * quando métodos de cálculo de salário são chamados
 */
class Employee {
    protected double baseSalary;
    
    public Employee(double baseSalary) {
        this.baseSalary = baseSalary;
    }
    
    public double calculateSalary() {
        return baseSalary;
    }
    
    public void assignBonus(double bonus) {
        baseSalary += bonus;
        System.out.println("Bônus de R$ " + bonus + " atribuído!");
    }
}

class Manager extends Employee {
    public Manager(double baseSalary) {
        super(baseSalary);
    }
    
    @Override
    public double calculateSalary() {
        return baseSalary * 1.5; // 50% a mais
    }
    
    @Override
    public void assignBonus(double bonus) {
        baseSalary += bonus * 2; // Bônus em dobro para gerentes
        System.out.println("Bônus em dobro de R$ " + (bonus * 2) + " atribuído!");
    }
}

class Intern extends Employee {
    public Intern(double baseSalary) {
        super(baseSalary);
    }
    
    @Override
    public double calculateSalary() {
        return baseSalary; // Estagiário recebe o base
    }
    
    @Override
    public void assignBonus(double bonus) {
        // VIOLAÇÃO: Estagiários não podem receber bônus
        throw new UnsupportedOperationException("Interns cannot receive bonuses!");
    }
}

public class EmployeeExampleBefore {
    public static void main(String[] args) {
        Employee manager = new Manager(10000);
        Employee intern = new Intern(2000);
        
        System.out.println("Salário Gerente: R$ " + manager.calculateSalary());
        manager.assignBonus(1000);
        
        System.out.println("Salário Estagiário: R$ " + intern.calculateSalary());
        
        // VIOLAÇÃO DO LSP: Substituir Manager por Intern quebra o programa
        try {
            intern.assignBonus(1000); // Lança exceção!
        } catch (Exception e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }
}
