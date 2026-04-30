package solid.lsp;

/**
 * EXEMPLO 6: Sistema de Funcionários - APLICANDO LSP
 * 
 * SOLUÇÃO: Separar funcionários que podem receber bônus dos que não podem
 */

// Interface básica para funcionários
interface Employee {
    double calculateSalary();
}

// Interface para funcionários que podem receber bônus
interface BonusEligible {
    void assignBonus(double bonus);
}

// Funcionário base
abstract class BaseEmployee implements Employee {
    protected double baseSalary;
    protected String name;
    
    public BaseEmployee(String name, double baseSalary) {
        this.name = name;
        this.baseSalary = baseSalary;
    }
    
    public String getName() {
        return name;
    }
}

// Gerente pode receber bônus
class Manager extends BaseEmployee implements BonusEligible {
    public Manager(String name, double baseSalary) {
        super(name, baseSalary);
    }
    
    public double calculateSalary() {
        return baseSalary * 1.5; // 50% a mais
    }
    
    public void assignBonus(double bonus) {
        baseSalary += bonus * 2; // Bônus em dobro
        System.out.println("Gerente " + name + ": Bônus em dobro de R$ " + (bonus * 2) + " atribuído!");
    }
}

// Desenvolvedor pode receber bônus
class Developer extends BaseEmployee implements BonusEligible {
    public Developer(String name, double baseSalary) {
        super(name, baseSalary);
    }
    
    public double calculateSalary() {
        return baseSalary * 1.2; // 20% a mais
    }
    
    public void assignBonus(double bonus) {
        baseSalary += bonus;
        System.out.println("Dev " + name + ": Bônus de R$ " + bonus + " atribuído!");
    }
}

// Estagiário NÃO pode receber bônus
class Intern extends BaseEmployee {
    public Intern(String name, double baseSalary) {
        super(name, baseSalary);
    }
    
    public double calculateSalary() {
        return baseSalary; // Recebe o base
    }
}

public class EmployeeExampleAfter {
    public static void main(String[] args) {
        BaseEmployee manager = new Manager("Carlos", 10000);
        BaseEmployee developer = new Developer("Ana", 8000);
        BaseEmployee intern = new Intern("João", 2000);
        
        System.out.println(manager.getName() + ": R$ " + manager.calculateSalary());
        System.out.println(developer.getName() + ": R$ " + developer.calculateSalary());
        System.out.println(intern.getName() + ": R$ " + intern.calculateSalary());
        
        // Usa interface específica para bônus
        if (manager instanceof BonusEligible) {
            ((BonusEligible) manager).assignBonus(1000);
        }
        
        if (developer instanceof BonusEligible) {
            ((BonusEligible) developer).assignBonus(500);
        }
        
        // Intern não implementa BonusEligible, então não tem assignBonus()
        System.out.println(intern.getName() + " não elegível para bônus");
    }
}
