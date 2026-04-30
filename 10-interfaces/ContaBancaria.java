/**
 * Exercício 2: Encapsulamento - Conta Bancária
 *
 * CONCEITOS APRENDIDOS:
 * - Como proteger dados com modificador 'private'
 * - Como criar métodos 'getters' para ler dados
 * - Como criar métodos de negócio com validações
 * - Como usar o modificador 'this' para evitar ambiguidade
 *
 * INSTRUÇÕES:
 * 1. Compile: javac ContaBancaria.java
 * 2. Execute: java ContaBancaria
 */

public class ContaBancaria {
    // ================================================
    // ATRIBUTOS PRIVADOS (encapsulamento!)
    // private = só esta classe pode acessar diretamente
    // ================================================
    private String numeroConta;
    private String titular;
    private double saldo;
    private double limiteCredito;

    // ================================================
    // CONSTRUTOR
    // ================================================
    public ContaBancaria(String numeroConta, String titular, double saldoInicial) {
        this.numeroConta = numeroConta;
        this.titular = titular;
        this.saldo = saldoInicial;
        this.limiteCredito = 500.00;  // Limite padrão
    }

    // ================================================
    // GETTERS (métodos para LER dados privados)
    // ================================================
    public String getNumeroConta() {
        return numeroConta;
    }

    public String getTitular() {
        return titular;
    }

    public double getSaldo() {
        return saldo;
    }

    public double getLimiteCredito() {
        return limiteCredito;
    }

    // ================================================
    // MÉTODOS DE NEGÓCIO (modificam dados com validação)
    // ================================================

    /**
     * Deposita dinheiro na conta
     * @param valor quantia a depositar
     */
    public void depositar(double valor) {
        if (valor <= 0) {
            System.out.println("ERRO: Valor de depósito deve ser positivo!");
            return;
        }
        saldo += valor;
        System.out.println("Depósito de R$ " + valor + " realizado com sucesso!");
        System.out.println("Novo saldo: R$ " + saldo);
    }

    /**
     * Saca dinheiro da conta (respeitando saldo + limite)
     * @param valor quantia a sacar
     * @return true se saque foi bem-sucedido
     */
    public boolean sacar(double valor) {
        if (valor <= 0) {
            System.out.println("ERRO: Valor de saque deve ser positivo!");
            return false;
        }

        double disponible = saldo + limiteCredito;
        if (valor > disponible) {
            System.out.println("ERRO: Saldo insuficiente!");
            System.out.println("Disponível: R$ " + disponible + " (saldo + limite)");
            return false;
        }

        saldo -= valor;
        System.out.println("Saque de R$ " + valor + " realizado com sucesso!");
        System.out.println("Novo saldo: R$ " + saldo);
        return true;
    }

    /**
     * Transfere dinheiro para outra conta
     * @param destino conta que vai receber
     * @param valor quantia a transferir
     * @return true se transferência foi bem-sucedida
     */
    public boolean transferir(ContaBancaria destino, double valor) {
        if (destino == null) {
            System.out.println("ERRO: Conta destino inválida!");
            return false;
        }

        if (valor <= 0) {
            System.out.println("ERRO: Valor de transferência deve ser positivo!");
            return false;
        }

        if (valor > saldo + limiteCredito) {
            System.out.println("ERRO: Saldo insuficiente para transferência!");
            return false;
        }

        // Remove do origem e adiciona no destino
        saldo -= valor;
        destino.saldo += valor;

        System.out.println("Transferência de R$ " + valor + " para " + destino.titular);
        System.out.println("  -> Conta destino: " + destino.numeroConta);
        return true;
    }

    /**
     * Consulta o saldo disponível
     */
    public void consultarSaldo() {
        System.out.println("=== Conta: " + numeroConta + " ===");
        System.out.println("Titular: " + titular);
        System.out.println("Saldo: R$ " + saldo);
        System.out.println("Limite de crédito: R$ " + limiteCredito);
        System.out.println("TOTAL DISPONÍVEL: R$ " + (saldo + limiteCredito));
    }

    /**
     * Usa parte do limite de crédito
     * @param valor quanto do limite usar
     */
    public void usarLimiteCredito(double valor) {
        if (valor <= 0) {
            System.out.println("Valor deve ser positivo!");
            return;
        }

        if (valor > limiteCredito) {
            System.out.println("Valor excede o limite de crédito disponível!");
            return;
        }

        saldo -= valor;  // Usa o limite como "saldo negativo"
        System.out.println("Usando R$ " + valor + " do limite de crédito.");
    }
}

// ================================================
// CLASSE DE TESTE
// ================================================
class TesteContaBancaria {
    public static void main(String[] args) {
        System.out.println("=== Sistema Bancário ===\n");

        // ================================================
        // CRIANDO CONTAS
        // ================================================
        ContaBancaria contaMaria = new ContaBancaria("12345-6", "Maria da Silva", 1000.00);
        ContaBancaria contaJoao = new ContaBancaria("98765-4", "João Santos", 500.00);

        // ================================================
        // CONSULTANDO SALDO INICIAL
        // ================================================
        System.out.println("--- Saldos Iniciais ---");
        contaMaria.consultarSaldo();
        System.out.println();
        contaJoao.consultarSaldo();

        // ================================================
        // TESTANDO DEPÓSITO
        // ================================================
        System.out.println("\n--- Operações ---");
        contaMaria.depositar(200.00);

        // ================================================
        // TESTANDO SAQUE
        // ================================================
        contaMaria.sacar(300.00);
        contaMaria.sacar(5000.00);  // Saldo insuficiente

        // ================================================
        // TESTANDO TRANSFERÊNCIA
        // ================================================
        System.out.println("\n--- Transferência ---");
        contaMaria.transferir(contaJoao, 400.00);

        // ================================================
        // VERIFICANDO SALDOS FINAIS
        // ================================================
        System.out.println("\n--- Saldos Finais ---");
        contaMaria.consultarSaldo();
        System.out.println();
        contaJoao.consultarSaldo();

        // ================================================
        // TESTANDO VALIDAÇÕES
        // ================================================
        System.out.println("\n--- Tentativas Inválidas ---");
        contaMaria.depositar(-50.00);  // Valor negativo
        contaJoao.sacar(-100.00);       // Valor negativo
    }
}
