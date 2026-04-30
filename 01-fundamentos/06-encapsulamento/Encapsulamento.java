/**
 * Encapsulamento em Java
 *
 * Conceitos ensinados:
 * - Modificadores de acesso: private, public, protected
 * - Getters e Setters
 * - Validação através de métodos
 * - Benefícios do encapsulamento
 */
public class Encapsulamento {
    public static void main(String[] args) {
        System.out.println("=== Encapsulamento em Java ===\n");

        // -------- EXEMPLO 1: CLASSE CONTA BANCÁRIA --------
        System.out.println("--- Exemplo 1: ContaBancaria ---");
        ContaBancaria conta = new ContaBancaria("João Silva", 1000.0);

        // O saldo é privado, não podemos acessar diretamente
        // conta.saldo = 1000000;  // ERRO DE COMPILAÇÃO!

        // Usamos getters para ver
        System.out.println("Titular: " + conta.getTitular());
        System.out.println("Saldo: R$ " + conta.getSaldo());

        // Modificamos através de métodos (com validação)
        conta.depositar(500.0);
        conta.depositar(-100);  // Não vai funcionar - valor negativo

        boolean ok = conta.sacar(300.0);
        System.out.println("Saque foi bem-sucedido? " + ok);
        System.out.println("Saldo atual: R$ " + conta.getSaldo());

        // -------- EXEMPLO 2: CLASSE PRODUTO --------
        System.out.println("\n--- Exemplo 2: Produto ---");
        Produto produto = new Produto();

        // Tentando definir valores inválidos
        produto.setNome("");         // Não aceita nome vazio
        produto.setPreco(-50);        // Não aceita preço negativo
        produto.setQuantidade(-5);   // Não aceita quantidade negativa

        // Definindo valores válidos
        produto.setNome("Notebook");
        produto.setPreco(2500.0);
        produto.setQuantidade(10);

        System.out.println(produto);

        // -------- EXEMPLO 3: VALIDAÇÃO NO SETTER --------
        System.out.println("\n--- Exemplo 3: Validação em setters ---");
        Funcionario func = new Funcionario();

        func.setNome("Maria");
        System.out.println("Nome: " + func.getNome());

        // E se tentarmos mudar o nome para algo vazio?
        func.setNome("");  // Não vai mudar!

        System.out.println("Nome após tentativa de alteração: " + func.getNome());

        // Também funciona para CPF
        func.setCpf("123.456.789-00");
        System.out.println("CPF: " + func.getCpf());

        func.setCpf("invalido");  // Não aceita CPF inválido
        System.out.println("CPF após tentativa: " + func.getCpf());
    }
}

/**
 * CLASSE CONTA BANCÁRIA - Exemplo de encapsulamento
 */
class ContaBancaria {
    // ATRIBUTOS PRIVADOS - Só a própria classe acessa diretamente
    private String titular;
    private double saldo;
    private int numeroConta;

    // CONSTRUTOR
    public ContaBancaria(String titular, double saldoInicial) {
        this.titular = titular;
        this.saldo = saldoInicial;
        this.numeroConta = (int) (Math.random() * 10000);
    }

    // GETTERS - Permitem LER os valores (read-only se não houver setter)
    public String getTitular() {
        return titular;
    }

    public double getSaldo() {
        return saldo;
    }

    public int getNumeroConta() {
        return numeroConta;
    }

    // MÉTODOS DE NEGÓCIO - Modificam com VALIDAÇÃO
    public void depositar(double valor) {
        if (valor > 0) {
            saldo += valor;
            System.out.println("Depósito de R$ " + valor + " realizado!");
        } else {
            System.out.println("ERRO: Valor deve ser positivo!");
        }
    }

    public boolean sacar(double valor) {
        if (valor > 0 && valor <= saldo) {
            saldo -= valor;
            System.out.println("Saque de R$ " + valor + " realizado!");
            return true;
        } else if (valor > saldo) {
            System.out.println("ERRO: Saldo insuficiente!");
            return false;
        } else {
            System.out.println("ERRO: Valor deve ser positivo!");
            return false;
        }
    }
}

/**
 * CLASSE PRODUTO - Exemplo de validação no setter
 */
class Produto {
    // Atributos privados
    private String nome;
    private double preco;
    private int quantidade;

    // Construtor padrão
    public Produto() {
        this.nome = "Sem nome";
        this.preco = 0.0;
        this.quantidade = 0;
    }

    // Setters com VALIDAÇÃO
    public void setNome(String nome) {
        if (nome != null && !nome.trim().isEmpty()) {
            this.nome = nome;
            System.out.println("Nome definido como: " + nome);
        } else {
            System.out.println("ERRO: Nome não pode ser vazio!");
        }
    }

    public void setPreco(double preco) {
        if (preco >= 0) {
            this.preco = preco;
            System.out.println("Preço definido como: R$ " + preco);
        } else {
            System.out.println("ERRO: Preço não pode ser negativo!");
        }
    }

    public void setQuantidade(int quantidade) {
        if (quantidade >= 0) {
            this.quantidade = quantidade;
            System.out.println("Quantidade definida como: " + quantidade);
        } else {
            System.out.println("ERRO: Quantidade não pode ser negativa!");
        }
    }

    // Getters
    public String getNome() { return nome; }
    public double getPreco() { return preco; }
    public int getQuantidade() { return quantidade; }

    // Método para exibir informações
    public String toString() {
        return String.format("Produto: %s | Preço: R$ %.2f | Qtd: %d",
                nome, preco, quantidade);
    }
}

/**
 * CLASSE FUNCIONÁRIO - Exemplo de validação de formato
 */
class Funcionario {
    private String nome;
    private String cpf;
    private double salario;

    // Getters
    public String getNome() { return nome; }
    public String getCpf() { return cpf; }
    public double getSalario() { return salario; }

    // Setters com validação
    public void setNome(String nome) {
        if (nome != null && !nome.trim().isEmpty()) {
            this.nome = nome;
        } else {
            System.out.println("ERRO: Nome inválido!");
        }
    }

    public void setCpf(String cpf) {
        // Validando formato básico do CPF (###.###.###-##)
        if (cpf != null && cpf.matches("\\d{3}\\.\\d{3}\\.\\d{3}-\\d{2}")) {
            this.cpf = cpf;
        } else {
            System.out.println("ERRO: CPF inválido! Use o formato ###.###.###-##");
        }
    }

    public void setSalario(double salario) {
        if (salario >= 0) {
            this.salario = salario;
        } else {
            System.out.println("ERRO: Salário não pode ser negativo!");
        }
    }
}
