package solid.srp;

import java.util.List;
import java.util.ArrayList;

/**
 * EXEMPLO 4: Sistema de Gerenciamento de Funcionários - APLICANDO SRP
 * 
 * SOLUÇÃO: Cada classe tem uma única responsabilidade bem definida
 */

// Classe 1: Modelo de dados do funcionário
class Employee {
    private String name;
    private String email;
    private double baseSalary;
    private String department;
    private List<String> skills;
    
    public Employee(String name, String email, double baseSalary, String department) {
        this.name = name;
        this.email = email;
        this.baseSalary = baseSalary;
        this.department = department;
        this.skills = new ArrayList<>();
    }
    
    public void addSkill(String skill) {
        skills.add(skill);
    }
    
    public String getName() { return name; }
    public String getEmail() { return email; }
    public double getBaseSalary() { return baseSalary; }
    public String getDepartment() { return department; }
    public List<String> getSkills() { return skills; }
}

// Classe 2: Calculadora de Salários (única responsabilidade)
class SalaryCalculator {
    public double calculate(Employee employee) {
        double bonus = 0;
        if (employee.getDepartment().equals("ENGINEERING")) {
            bonus = employee.getBaseSalary() * 0.20;
        } else if (employee.getDepartment().equals("SALES")) {
            bonus = employee.getBaseSalary() * 0.15;
        } else {
            bonus = employee.getBaseSalary() * 0.10;
        }
        return employee.getBaseSalary() + bonus;
    }
}

// Classe 3: Repositório de Funcionários - Banco de Dados (única responsabilidade)
class EmployeeRepository {
    public void save(Employee employee) {
        System.out.println("Conectando ao banco de dados...");
        System.out.println("INSERT INTO employees (name, email, salary, department) VALUES (...)");
        System.out.println("Funcionário " + employee.getName() + " salvo com sucesso!");
    }
}

// Classe 4: Gerador de Relatórios em PDF (única responsabilidade)
class PDFReportGenerator {
    private SalaryCalculator salaryCalculator;
    
    public PDFReportGenerator(SalaryCalculator salaryCalculator) {
        this.salaryCalculator = salaryCalculator;
    }
    
    public void generate(Employee employee) {
        System.out.println("=== GERANDO PDF ===");
        System.out.println("Nome: " + employee.getName());
        System.out.println("Email: " + employee.getEmail());
        System.out.println("Salário: R$ " + salaryCalculator.calculate(employee));
        System.out.println("Departamento: " + employee.getDepartment());
        System.out.println("Habilidades: " + String.join(", ", employee.getSkills()));
        System.out.println("===================");
    }
}

// Classe 5: Serviço de Email (única responsabilidade)
class EmailService {
    public void sendWelcomeEmail(Employee employee) {
        System.out.println("Enviando email para: " + employee.getEmail());
        System.out.println("Assunto: Bem-vindo à empresa!");
        System.out.println("Conteúdo: Olá " + employee.getName() + ", seja bem-vindo ao time!");
    }
}

// Classe principal orquestrando tudo
public class EmployeeAfter {
    public static void main(String[] args) {
        // Criando funcionário
        Employee employee = new Employee("João Silva", "joao@email.com", 5000.00, "ENGINEERING");
        employee.addSkill("Java");
        employee.addSkill("Spring Boot");
        
        // Calculando salário
        SalaryCalculator salaryCalculator = new SalaryCalculator();
        System.out.println("Salário calculado: R$ " + salaryCalculator.calculate(employee));
        
        // Salvando no banco
        EmployeeRepository repository = new EmployeeRepository();
        repository.save(employee);
        
        // Gerando relatório
        PDFReportGenerator reportGenerator = new PDFReportGenerator(salaryCalculator);
        reportGenerator.generate(employee);
        
        // Enviando email
        EmailService emailService = new EmailService();
        emailService.sendWelcomeEmail(employee);
        
        System.out.println("\nFuncionário cadastrado com sucesso!");
    }
}
