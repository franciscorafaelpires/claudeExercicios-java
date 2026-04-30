package solid.srp;

import java.util.List;
import java.util.ArrayList;

/**
 * EXEMPLO 4: Sistema de Gerenciamento de Funcionários
 * 
 * VIOLAÇÃO DO SRP: A classe EmployeeManager faz tudo:
 * 1. Gerencia dados do funcionário
 * 2. Calcula salário e benefícios
 * 3. Salva em banco de dados
 * 4. Gera relatórios em PDF
 * 5. Envia emails
 */
public class EmployeeBefore {
    
    private String name;
    private String email;
    private double baseSalary;
    private String department;
    private List<String> skills;
    
    public EmployeeBefore(String name, String email, double baseSalary, String department) {
        this.name = name;
        this.email = email;
        this.baseSalary = baseSalary;
        this.department = department;
        this.skills = new ArrayList<>();
    }
    
    // Responsabilidade 1: Adicionar habilidades
    public void addSkill(String skill) {
        skills.add(skill);
    }
    
    // Responsabilidade 2: Calcular salário com bônus (deveria estar em outra classe)
    public double calculateSalary() {
        double bonus = 0;
        if (department.equals("ENGINEERING")) {
            bonus = baseSalary * 0.20;
        } else if (department.equals("SALES")) {
            bonus = baseSalary * 0.15;
        } else {
            bonus = baseSalary * 0.10;
        }
        return baseSalary + bonus;
    }
    
    // Responsabilidade 3: Salvar no banco de dados (deveria estar em outra classe)
    public void saveToDatabase() {
        System.out.println("Conectando ao banco de dados...");
        System.out.println("INSERT INTO employees (name, email, salary, department) VALUES (...)");
        System.out.println("Funcionário " + name + " salvo com sucesso!");
    }
    
    // Responsabilidade 4: Gerar relatório em PDF (deveria estar em outra classe)
    public void generatePDFReport() {
        System.out.println("=== GERANDO PDF ===");
        System.out.println("Nome: " + name);
        System.out.println("Email: " + email);
        System.out.println("Salário: R$ " + calculateSalary());
        System.out.println("Departamento: " + department);
        System.out.println("Habilidades: " + String.join(", ", skills));
        System.out.println("===================");
    }
    
    // Responsabilidade 5: Enviar email de boas-vindas (deveria estar em outra classe)
    public void sendWelcomeEmail() {
        System.out.println("Enviando email para: " + email);
        System.out.println("Assunto: Bem-vindo à empresa!");
        System.out.println("Conteúdo: Olá " + name + ", seja bem-vindo ao time!");
    }
}
