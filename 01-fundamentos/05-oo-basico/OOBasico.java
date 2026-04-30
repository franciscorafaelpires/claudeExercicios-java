/**
 * Conceitos Básicos de Orientação a Objetos
 *
 * Este arquivo demonstra os conceitos fundamentais de POO:
 * - O que é uma Classe
 * - O que é um Objeto
 * - Atributos (características)
 * - Métodos (comportamentos)
 * - Construtores
 */
public class OOBasico {
    public static void main(String[] args) {
        System.out.println("=== Conceitos de Orientação a Objetos ===\n");

        // -------- CRIANDO OBJETOS (INSTANCIANDO A CLASSE) --------
        System.out.println("--- Criando Objetos ---");

        // new Pessoa() chama o construtor
        Pessoa pessoa1 = new Pessoa("João", 30);
        Pessoa pessoa2 = new Pessoa("Maria", 25);

        // Chamando métodos (comportamentos)
        pessoa1.apresentar();
        pessoa2.apresentar();

        // -------- ACESSANDO ATRIBUTOS --------
        System.out.println("\n--- Acessando Atributos ---");
        System.out.println("Nome da pessoa1: " + pessoa1.nome);   // Acesso direto (não recomendado)
        System.out.println("Idade da pessoa1: " + pessoa1.idade);  // Acesso direto (não recomendado)

        // -------- CHAMANDO MÉTODOS --------
        System.out.println("\n--- Chamando Métodos ---");
        pessoa1.fazerAniversario();
        System.out.println("Após fazer aniversário: " + pessoa1.idade + " anos");

        pessoa2.fazerAniversario();
        pessoa2.fazerAniversario();
        System.out.println("Após 2 aniversários: " + pessoa2.idade + " anos");

        // -------- USANDO CONSTRUTOR PADÃO -------
        System.out.println("\n--- Construtor com Valores Padrão ---");
        Pessoa pessoa3 = new Pessoa();
        pessoa3.apresentar();  // Usa os valores padrão

        // -------- DEMONSTRANDO ENCAPSULAMENTO --------
        System.out.println("\n--- Demonstração de Encapsulamento ---");
        ContaBancaria conta = new ContaBancaria("João Silva", 1000.0);

        // Usando getters para ler (acesso controlado)
        System.out.println("Titular: " + conta.getTitular());
        System.out.println("Saldo: R$ " + conta.getSaldo());

        // Usando métodos para modificar (validação garantida)
        conta.depositar(500.0);
        System.out.println("Saldo após depósito: R$ " + conta.getSaldo());

        boolean saqueOk = conta.sacar(200.0);
        System.out.println("Saque de R$ 200 foi OK? " + saqueOk);
        System.out.println("Saldo atual: R$ " + conta.getSaldo());

        // Tentando sacar mais do que tem
        boolean saqueNok = conta.sacar(2000.0);
        System.out.println("Saque de R$ 2000 foi OK? " + saqueNok);
    }
}

/**
 * DEFINIÇÃO DA CLASSE PESSOA
 * Uma classe é um "molde" para criar objetos.
 * Ela define:
 * - Atributos (características): o que o objeto TEM
 * - Métodos (comportamentos): o que o objeto FAZ
 */
class Pessoa {
    // ===== ATRIBUTOS =====
    // São variáveis que pertencem à classe
    String nome;
    int idade;

    // ===== CONSTRUTORES =====
    // Construtor com parâmetros
    public Pessoa(String nome, int idade) {
        this.nome = nome;
        this.idade = idade;
    }

    // Construtor padrão (sem parâmetros) - valores padrão
    public Pessoa() {
        this.nome = "Desconhecido";
        this.idade = 0;
    }

    // ===== MÉTODOS =====
    // Comportamento: apresentar-se
    public void apresentar() {
        System.out.println("Olá, meu nome é " + nome + " e tenho " + idade + " anos.");
    }

    // Comportamento: fazer aniversário (incrementa idade)
    public void fazerAniversario() {
        idade++;
        System.out.println(nome + " fez aniversário! Agora tem " + idade + " anos.");
    }
}

/**
 * CLASSE CONTA BANCÁRIA - Demonstra Encapsulamento
 */
class ContaBancaria {
    // Atributos privados (são珍贵的 - Encapsulamento!)
    private String titular;
    private double saldo;

    // Construtor
    public ContaBancaria(String titular, double saldoInicial) {
        this.titular = titular;
        this.saldo = saldoInicial;
    }

    // ===== GETTERS =====
    // Métodos para ACESSAR atributos privados
    public String getTitular() {
        return titular;
    }

    public double getSaldo() {
        return saldo;
    }

    // ===== MÉTODOS DE NEGÓCIO =====
    // Depositar dinheiro (com validação)
    public void depositar(double valor) {
        if (valor > 0) {
            saldo += valor;
            System.out.println("Depósito de R$ " + valor + " realizado com sucesso!");
        } else {
            System.out.println("ERRO: Valor de depósito deve ser positivo!");
        }
    }

    // Sacar dinheiro (com validação)
    public boolean sacar(double valor) {
        if (valor > 0 && valor <= saldo) {
            saldo -= valor;
            System.out.println("Saque de R$ " + valor + " realizado com sucesso!");
            return true;
        } else if (valor > saldo) {
            System.out.println("ERRO: Saldo insuficiente!");
            return false;
        } else {
            System.out.println("ERRO: Valor de saque deve ser positivo!");
            return false;
        }
    }
}
