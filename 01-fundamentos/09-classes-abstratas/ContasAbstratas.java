/**
 * Exemplo: Exercícios de Fixação - Quando usar abstrato?
 *
 * Conceitos ensinados:
 * - REGRA: Use classe abstrata quando a classe base NÃO faz sentido sozinha
 * - REGRA: Se todo filho DEVE implementar um comportamento → método abstrato
 * - Diferença: classe abstrata vs classe concreta
 *
 * CENÁRIO: Sistema bancário com diferentes tipos de conta.
 * "Conta" genérica não deve existir → abstrata!
 */
public class ContasAbstratas {
    public static void main(String[] args) {
        System.out.println("=== CONTAS BANCÁRIAS (ABSTRATO) ===\n");

        // Não podemos: new ContaAbstrata() → ERRO!
        // Mas podemos criar contas específicas:
        ContaAbstrata corrente = new ContaCorrente("João", 1000.0, 500.0);
        ContaAbstrata poupanca = new ContaPoupanca("Maria", 5000.0, 0.005);
        ContaAbstrata salario = new ContaSalario("Pedro", 0, 3500.0);

        // Processando todas com o mesmo código
        ContaAbstrata[] contas = { corrente, poupanca, salario };

        // Depósitos
        System.out.println("--- Depósitos ---");
        for (ContaAbstrata c : contas) {
            c.depositar(500.0);
        }

        // Saques (cada conta tem regras diferentes)
        System.out.println("\n--- Saques ---");
        corrente.sacar(1200.0);  // Usa o cheque especial
        poupanca.sacar(100.0);   // Normal
        salario.sacar(5000.0);   // Não pode ultrapassar salário

        // Rendimento mensal (cada conta calcula diferente!)
        System.out.println("\n--- Rendimento Mensal ---");
        for (ContaAbstrata c : contas) {
            double rendimento = c.calcularRendimento();
            System.out.printf("  %-12s Rendimento: R$ %8.2f%n", c.getTipoConta(), rendimento);
        }

        // Extratos
        System.out.println("\n--- Extratos ---");
        for (ContaAbstrata c : contas) {
            c.exibirExtrato();
            System.out.println();
        }
    }
}

abstract class ContaAbstrata {
    protected String titular;
    protected double saldo;

    public ContaAbstrata(String titular, double saldoInicial) {
        this.titular = titular;
        this.saldo = saldoInicial;
    }

    // CONCRETO: depositar é igual para todos
    public void depositar(double valor) {
        if (valor > 0) {
            saldo += valor;
            System.out.printf("  ✔ %s: Depósito de R$ %.2f%n", titular, valor);
        }
    }

    // ABSTRATO: cada conta tem regras de saque diferentes!
    public abstract boolean sacar(double valor);

    // ABSTRATO: cada conta calcula rendimento diferente
    public abstract double calcularRendimento();

    // ABSTRATO: cada conta tem um tipo
    public abstract String getTipoConta();

    // CONCRETO: exibir extrato é padrão
    public void exibirExtrato() {
        System.out.println("  ┌── " + getTipoConta() + " ──");
        System.out.println("  │ Titular: " + titular);
        System.out.printf("  │ Saldo: R$ %.2f%n", saldo);
        System.out.println("  └───────────────");
    }

    public double getSaldo() { return saldo; }
}

// Conta Corrente: tem cheque especial
class ContaCorrente extends ContaAbstrata {
    private double limiteChequeEspecial;

    public ContaCorrente(String titular, double saldo, double limite) {
        super(titular, saldo);
        this.limiteChequeEspecial = limite;
    }

    @Override
    public boolean sacar(double valor) {
        if (valor <= saldo + limiteChequeEspecial) {
            saldo -= valor;
            String msg = saldo < 0 ? " (usando cheque especial!)" : "";
            System.out.printf("  💰 %s: Saque de R$ %.2f%s%n", titular, valor, msg);
            return true;
        }
        System.out.println("  ✘ Saldo + limite insuficiente!");
        return false;
    }

    @Override
    public double calcularRendimento() {
        return 0;  // Corrente não rende
    }

    @Override
    public String getTipoConta() { return "C/C"; }
}

// Conta Poupança: rende mensalmente
class ContaPoupanca extends ContaAbstrata {
    private double taxaRendimento;

    public ContaPoupanca(String titular, double saldo, double taxa) {
        super(titular, saldo);
        this.taxaRendimento = taxa;
    }

    @Override
    public boolean sacar(double valor) {
        if (valor <= saldo) {
            saldo -= valor;
            System.out.printf("  💰 %s: Saque de R$ %.2f%n", titular, valor);
            return true;
        }
        System.out.println("  ✘ Saldo insuficiente!");
        return false;
    }

    @Override
    public double calcularRendimento() {
        double rendimento = saldo * taxaRendimento;
        saldo += rendimento;
        return rendimento;
    }

    @Override
    public String getTipoConta() { return "Poupança"; }
}

// Conta Salário: limite é o salário
class ContaSalario extends ContaAbstrata {
    private double salario;

    public ContaSalario(String titular, double saldo, double salario) {
        super(titular, saldo);
        this.salario = salario;
    }

    @Override
    public boolean sacar(double valor) {
        if (valor <= saldo) {
            saldo -= valor;
            System.out.printf("  💰 %s: Saque de R$ %.2f%n", titular, valor);
            return true;
        }
        System.out.println("  ✘ Saldo insuficiente na conta salário!");
        return false;
    }

    @Override
    public double calcularRendimento() {
        return 0;  // Conta salário não rende
    }

    @Override
    public String getTipoConta() { return "Salário"; }
}
