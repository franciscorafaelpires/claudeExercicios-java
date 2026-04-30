package solid.srp;

import java.util.ArrayList;
import java.util.List;

/**
 * EXEMPLO 6: Sistema de Conta Bancária - APLICANDO SRP
 * 
 * SOLUÇÃO: Cada classe tem uma única responsabilidade bem definida
 */

// Classe 1: Modelo de dados da conta
class BankAccount {
    private String accountNumber;
    private String ownerName;
    private double balance;
    private List<String> transactions;
    
    public BankAccount(String accountNumber, String ownerName, double initialBalance) {
        this.accountNumber = accountNumber;
        this.ownerName = ownerName;
        this.balance = initialBalance;
        this.transactions = new ArrayList<>();
    }
    
    public void addTransaction(String transaction) {
        transactions.add(transaction);
    }
    
    public void setBalance(double balance) { this.balance = balance; }
    public double getBalance() { return balance; }
    public String getAccountNumber() { return accountNumber; }
    public String getOwnerName() { return ownerName; }
    public List<String> getTransactions() { return transactions; }
}

// Classe 2: Validador de Transações (única responsabilidade)
class TransactionValidator {
    public boolean validate(double amount, String type, BankAccount account) {
        if (amount <= 0) {
            System.out.println("Valor inválido!");
            return false;
        }
        if (type.equals("WITHDRAW") && amount > account.getBalance()) {
            System.out.println("Saldo insuficiente!");
            return false;
        }
        if (amount > 10000) {
            System.out.println("Transação acima do limite diário!");
            return false;
        }
        return true;
    }
}

// Classe 3: Calculadora de Juros (única responsabilidade)
class InterestCalculator {
    public double calculate(BankAccount account) {
        return account.getBalance() * 0.01; // 1% de juros ao mês
    }
}

// Classe 4: Calculadora de Taxas (única responsabilidade)
class FeeCalculator {
    public double calculate(BankAccount account) {
        if (account.getBalance() < 100) {
            return 15.00; // Taxa de manutenção
        }
        return 0;
    }
}

// Classe 5: Gerador de Extrato (única responsabilidade)
class StatementGenerator {
    private InterestCalculator interestCalculator;
    private FeeCalculator feeCalculator;
    
    public StatementGenerator(InterestCalculator interestCalculator, FeeCalculator feeCalculator) {
        this.interestCalculator = interestCalculator;
        this.feeCalculator = feeCalculator;
    }
    
    public void generate(BankAccount account) {
        System.out.println("=== EXTRATO BANCÁRIO ===");
        System.out.println("Conta: " + account.getAccountNumber());
        System.out.println("Titular: " + account.getOwnerName());
        System.out.println("Saldo: R$ " + account.getBalance());
        System.out.println("Juros: R$ " + interestCalculator.calculate(account));
        System.out.println("Taxas: R$ " + feeCalculator.calculate(account));
        System.out.println("Transações:");
        for (String transaction : account.getTransactions()) {
            System.out.println("  - " + transaction);
        }
        System.out.println("========================");
    }
}

// Classe 6: Serviço de Alerta de Segurança (única responsabilidade)
class SecurityAlertService {
    public void sendAlert(BankAccount account, String message) {
        System.out.println("ALERTA DE SEGURANÇA: " + message);
        System.out.println("Enviando para titular: " + account.getOwnerName());
    }
}

// Classe principal orquestrando tudo
public class BankAccountAfter {
    public static void main(String[] args) {
        // Criando conta
        BankAccount account = new BankAccount("12345-6", "Carlos Oliveira", 1000.00);
        
        // Validadores e calculadores
        TransactionValidator validator = new TransactionValidator();
        InterestCalculator interestCalculator = new InterestCalculator();
        FeeCalculator feeCalculator = new FeeCalculator();
        
        // Realizando depósito
        double depositAmount = 500.00;
        if (validator.validate(depositAmount, "DEPOSIT", account)) {
            account.setBalance(account.getBalance() + depositAmount);
            account.addTransaction("Depósito: R$ " + depositAmount);
            System.out.println("Depósito de R$ " + depositAmount + " realizado!");
        }
        
        // Realizando saque
        double withdrawAmount = 200.00;
        if (validator.validate(withdrawAmount, "WITHDRAW", account)) {
            account.setBalance(account.getBalance() - withdrawAmount);
            account.addTransaction("Saque: R$ " + withdrawAmount);
            System.out.println("Saque de R$ " + withdrawAmount + " realizado!");
        }
        
        // Gerando extrato
        StatementGenerator statementGenerator = new StatementGenerator(interestCalculator, feeCalculator);
        statementGenerator.generate(account);
        
        // Enviando alerta de segurança
        SecurityAlertService alertService = new SecurityAlertService();
        alertService.sendAlert(account, "Nova transação detectada");
        
        System.out.println("\nOperações bancárias concluídas!");
    }
}
