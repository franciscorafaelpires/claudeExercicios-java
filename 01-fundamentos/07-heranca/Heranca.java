/**
 * Herança em Java - Conceitos e Exemplos
 *
 * EXERCÍCIO PRÁTICO:
 * Modele um sistema de funcionários com herança:
 * - Funcionario (base)
 * - Gerente (herda de Funcionario)
 * - Vendedor (herda de Funcionario)
 * - GerenteDeProjetos (herda de Gerente)
 */
public class Heranca {
    public static void main(String[] args) {
        System.out.println("=== HERANÇA EM JAVA ===\n");

        // -------- EXEMPLO 1: Funcionário Simples --------
        System.out.println("--- Exemplo 1: Funcionario Base ---");
        Funcionario func = new Funcionario("João", 2500.0);
        func.exibirDados();
        func.trabalhar();
        func.receberPagamento();

        // -------- EXEMPLO 2: Gerente --------
        System.out.println("\n--- Exemplo 2: Gerente ---");
        Gerente gerente = new Gerente("Maria", 5000.0, "TI");
        gerente.exibirDados();       // herdado
        gerente.trabalhar();         // herdado
        gerente.gerenciar();         // específico do Gerente
        gerente.concederAumento(500);

        // -------- EXEMPLO 3: Vendedor --------
        System.out.println("\n--- Exemplo 3: Vendedor ---");
        Vendedor vendedor = new Vendedor("Pedro", 2000.0, 15000.0);
        vendedor.exibirDados();      // herdado
        vendedor.trabalhar();        // herdado (sobrescrito)
        vendedor.vender();           // específico do Vendedor
        vendedor.calcularComissao();

        // -------- EXEMPLO 4: Polimorfismo com Herança --------
        System.out.println("\n--- Exemplo 4: Polimorfismo ---");
        // ARRAY de funcionários - todos são tratados como Funcionario
        Funcionario[] equipe = new Funcionario[4];
        equipe[0] = new Funcionario("Ana", 2500.0);
        equipe[1] = new Gerente("Carlos", 5000.0, "Vendas");
        equipe[2] = new Vendedor("Lucia", 2000.0, 10000.0);
        equipe[3] = new GerenteDeProjetos("Paulo", 7000.0, "Financeiro", 3);

        // O Java sabe qual método chamar em tempo de execução!
        System.out.println("\n--- Processando toda a equipe ---");
        for (Funcionario f : equipe) {
            System.out.println("\n>>> " + f.nome + " <<<");
            f.trabalhar();  // Método pode ser diferente para cada tipo!
            // Mas temos acesso apenas aos métodos de Funcionario
        }

        // -------- EXEMPLO 5: instanceof --------
        System.out.println("\n--- Exemplo 5: instanceof ---");
        System.out.println("gerente é Gerente? " + (gerente instanceof Gerente));
        System.out.println("gerente é Funcionario? " + (gerente instanceof Funcionario));
        System.out.println("gerente é Vendedor? " + (gerente instanceof Vendedor));

        // -------- EXEMPLO 6: instanceof com casting --------
        System.out.println("\n--- Exemplo 6: Casting (downcast) ---");
        Funcionario f = new Gerente("Teste", 4000.0, "RH");

        // Verificando antes de fazer cast
        if (f instanceof Gerente) {
            Gerente g = (Gerente) f;  // Downcast: Funcionario → Gerente
            g.gerenciar();              // Agora pode chamar métodos de Gerente
        }
    }
}

// ===============================
// CLASSE BASE: Funcionario
// ===============================
class Funcionario {
    // ATRIBUTOS
    protected String nome;      // protected = acessado por subclasses
    protected double salario;
    protected String departamento;

    // CONSTRUTOR
    public Funcionario(String nome, double salario) {
        this.nome = nome;
        this.salario = salario;
        this.departamento = "Geral";
        System.out.println("Construtor de Funcionario chamado para: " + nome);
    }

    // MÉTODOS
    public void trabalhar() {
        System.out.println(nome + " está trabalhando...");
    }

    public void receberPagamento() {
        System.out.println(nome + " recebeu R$ " + salario);
    }

    public void exibirDados() {
        System.out.println("Nome: " + nome);
        System.out.println("Salário: R$ " + salario);
        System.out.println("Departamento: " + departamento);
    }

    // Getter
    public String getNome() {
        return nome;
    }
}

// ===============================
// CLASSE FILHA: Gerente
// ===============================
class Gerente extends Funcionario {
    // NOVO ATRIBUTO específico de Gerente
    private String areaSupervisionada;

    // CONSTRUTOR - usa super() para chamar o construtor do pai
    public Gerente(String nome, double salario, String areaSupervisionada) {
        super(nome, salario);  // Chama construtor da classe pai
        this.areaSupervisionada = areaSupervisionada;
        this.departamento = "Gerência";
    }

    // NOVO MÉTODO específico de Gerente
    public void gerenciar() {
        System.out.println(nome + " está gerenciando a área: " + areaSupervisionada);
    }

    // SOBRESCRITA de receberPagamento
    @Override
    public void receberPagamento() {
        System.out.println(nome + " (Gerente) recebeu R$ " + salario + " + bônus!");
    }

    // Método específico para dar aumento
    public void concederAumento(double valor) {
        salario += valor;
        System.out.println("Gerente " + nome + " recebeu aumento de R$ " + valor);
    }

    // Getter específico
    public String getAreaSupervisionada() {
        return areaSupervisionada;
    }
}

// ===============================
// CLASSE FILHA: Vendedor
// ===============================
class Vendedor extends Funcionario {
    // NOVO ATRIBUTO
    private double totalVendas;

    // CONSTRUTOR
    public Vendedor(String nome, double salario, double totalVendas) {
        super(nome, salario);
        this.totalVendas = totalVendas;
        this.departamento = "Vendas";
    }

    // NOVO MÉTODO
    public void vender() {
        System.out.println(nome + " está vendendo produtos!");
    }

    // SOBRESCRITA de trabalhar
    @Override
    public void trabalhar() {
        System.out.println(nome + " está atendendo clientes...");
    }

    // Método específico de Vendedor
    public void calcularComissao() {
        double comissao = totalVendas * 0.05;  // 5% de comissão
        System.out.println("Comissão sobre R$ " + totalVendas + ": R$ " + comissao);
    }

    // Getter
    public double getTotalVendas() {
        return totalVendas;
    }
}

// ===============================
// CLASSE FILHA DE FILHA: GerenteDeProjetos
// ===============================
class GerenteDeProjetos extends Gerente {
    // NOVO ATRIBUTO
    private int numeroProjetos;

    // CONSTRUTOR
    public GerenteDeProjetos(String nome, double salario, String area, int numProjetos) {
        super(nome, salario, area);  // Chama construtor do Gerente (pai)
        this.numeroProjetos = numProjetos;
        this.departamento = "Gerência de Projetos";
    }

    // NOVO MÉTODO
    public void gerenciarProjetos() {
        System.out.println(nome + " está gerenciando " + numeroProjetos + " projetos!");
    }

    // SOBRESCRITA
    @Override
    public void gerenciar() {
        System.out.println(nome + " está gerenciando projetos da área: " + getAreaSupervisionada());
    }

    // toString para exibir
    @Override
    public String toString() {
        return "GerenteDeProjetos: " + nome + ", Salário: R$ " + salario +
               ", Área: " + getAreaSupervisionada() + ", Projetos: " + numeroProjetos;
    }
}
