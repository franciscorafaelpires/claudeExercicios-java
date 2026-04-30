package solid.srp;

import java.util.ArrayList;
import java.util.List;

/**
 * EXEMPLO 6: Sistema de Conta Bancária
 * 
 * VIOLAÇÃO DO SRP: A classe BankAccount faz tudo:
 * 1. Gerencia saldo e transações
 * 2. Valida transações
 * 3. Calcula juros e taxas
 * 4. Gera extrato
 * 5. Envia alertas de segurança
 */
public class BankAccountBefore {
    
    private String accountNumber;
    private String ownerName;
    private double balance;
    private List<String> transactions;
    
    public BankAccountBefore(String accountNumber, String ownerName, double initialBalance) {
        this.accountNumber = accountNumber;
        this.ownerName = ownerName;
        this.balance = initialBalance;
        this.transactions = new ArrayList<>();
    }
    
    // Responsabilidade 1: Depositar
    public void deposit(double amount) {
        balance += amount;
        transactions.add("Depósito: R$ " + amount);
        System.out.println("Depósito de R$ " + amount + " realizado!");
    }
    
    // Responsabilidade 2: Sacar
    public boolean withdraw(double amount) {
        if (amount > balance) {
            System.out.println("Saldo insuficiente!");
            return false;
        }
        balance -= amount;
        transactions.add("Saque: R$ " + amount);
        System.out.println("Saque de R$ " + amount + " realizado!");
        return true;
    }
    
    // Responsabilidade 3: Validar transação (deveria estar em outra classe)
    public boolean validateTransaction(double amount, String type) {
        if (amount <= 0) {
            System.out.println("Valor inválido!");
            return false;
        }
        if (type.equals("WITHDRAW") && amount > balance) {
            System.out.println("Saldo insuficiente!");
            return false;
        }
        if (amount > 10000) {
            System.out.println("Transação acima do limite diário!");
            return false;
        }
        return true;
    }
    
    // Responsabilidade 4: Calcular juros (deveria estar em outra classe)
    public double calculateInterest() {
        return balance * 0.01; // 1% de juros ao mês
    }
    
    // Responsabilidade 5: Calcular taxas (deveria estar em outra classe)
    public double calculateFees() {
        if (balance < 100) {
            return 15.00; // Taxa de manutenção
        }
        return 0;
    }
    
    // Responsabilidade 6: Gerar extrato (deveria estar em outra classe)
    public void generateStatement() {
        System.out.println("=== EXTRATO BANCÁRIO ===");
        System.out.println("Conta: " + accountNumber);
        System.out.println("Titular: " + ownerName);
        System.out.println("Saldo: R$ " + balance);
        System.out.println("Juros: R$ " + calculateInterest());
        System.out.println("Taxas: R$ " + calculateFees());
        System.out.println("Transações:");
        for (String transaction : transactions) {
            System.out.println("  - " + transaction);
        }
        System.out.println("========================");
    }
    
    // Responsabilidade 7: Enviar alerta de segurança (deveria estar em outra classe)
    public void sendSecurityAlert(String message) {
        System.out.println("ALERTA DE SEGURANÇA: " + message);
        System.out.println("Enviando para titular: " + ownerName);
    }
}
