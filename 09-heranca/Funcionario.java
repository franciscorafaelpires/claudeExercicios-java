/**
 * Exercício 3: Herança - Sistema de Funcionários
 *
 * CONCEITOS APRENDIDOS NESTE EXERCÍCIO:
 * - Como criar uma classe base (superclasse)
 * - Como criar classes derivadas (subclasses) usando 'extends'
 * - Como usar 'super' para chamar o construtor da classe pai
 * - Como sobrescrever métodos (@Override)
 * - Como usar polimorfismo (a mesma chamada, resultados diferentes)
 *
 * O QUE É HERANÇA?
 * Herança permite criar novas classes baseadas em classes existentes.
 * A nova classe (subclasse) herda atributos e métodos da classe existente (superclasse).
 *
 * EXEMPLO DO MUNDO REAL:
 * Imagine uma empresa com diferentes tipos de funcionários:
 * - Todos têm: nome, CPF, salário
 * - Mas cada tipo calcula salário de forma diferente:
 *   - Gerente: salário base + bônus
 *   - Vendedor: salário base + comissão
 *   - Estagiário: horas trabalhadas × valor da hora
 *
 * INSTRUÇÕES:
 * 1. Compile: javac Funcionario.java
 * 2. Execute: java Funcionario
 */

public abstract class Funcionario {
    // ================================================
    // ATRIBUTOS PROTEGIDOS (protected)
    // Protected permite que subclasses acessem diretamente
    // (private seria invisível para as subclasses)
    // ================================================
    protected String nome;
    protected String cpf;
    protected double salarioBase;

    // ================================================
    // CONSTRUTOR DA SUPERCLASSE (classe pai)
    // ================================================
    public Funcionario(String nome, String cpf, double salarioBase) {
        this.nome = nome;
        this.cpf = cpf;
        this.salarioBase = salarioBase;
    }

    // ================================================
    // MÉTODO ABSTRATO - subclasses DEVEM implementar
    // Se não implementar, a subclasse também será abstrata
    // ================================================
    public abstract double calcularSalario();

    // ================================================
    // MÉTODO PARA MOSTRAR INFORMAÇÕES
    // Este método será sobrescrito pelas subclasses
    // ================================================
    public void mostrarInfo() {
        System.out.println("Nome: " + nome);
        System.out.println("CPF: " + cpf);
        System.out.println("Salário Base: R$ " + salarioBase);
    }

    // ================================================
    // GETTERS
    // ================================================
    public String getNome() { return nome; }
    public String getCpf() { return cpf; }
}

// ================================================
// SUBCLASSE: Gerente
// Gerente HERDA de Funcionario (extends)
// ================================================
class Gerente extends Funcionario {
    // ================================================
    // ATRIBUTO ESPECÍFICO DO GERENTE
    // ================================================
    private double bonusAnual;

    // ================================================
    // CONSTRUTOR DO GERENTE
    // Usa 'super' para chamar o construtor do pai (Funcionario)
    // ================================================
    public Gerente(String nome, String cpf, double salarioBase, double bonusAnual) {
        super(nome, cpf, salarioBase);  // Chama construtor do pai
        this.bonusAnual = bonusAnual;
    }

    // ================================================
    // MÉTODO PARA CALCULAR SALÁRIO DO GERENTE
    // Salário = salário base + (bônus anual / 12)
    // ================================================
    public double calcularSalario() {
        return salarioBase + (bonusAnual / 12);
    }

    // ================================================
    // SOBRESCRITA DO MÉTODO mostrarInfo()
    // O @Override garante que estamos sobrescrevendo corretamente
    // ================================================
    @Override
    public void mostrarInfo() {
        System.out.println("--- Cargo: Gerente ---");
        super.mostrarInfo();  // Chama o mostrarInfo() do pai
        System.out.println("Bônus Anual: R$ " + bonusAnual);
        System.out.println("Salário Final: R$ " + calcularSalario());
    }

    // ================================================
    // MÉTODO ESPECÍFICO DO GERENTE
    // ================================================
    public void realizarReuniao() {
        System.out.println(nome + " está realizando uma reunião de negócios!");
    }
}

// ================================================
// SUBCLASSE: Vendedor
// Vendedor também HERDA de Funcionario
// ================================================
class Vendedor extends Funcionario {
    // ================================================
    // ATRIBUTOS ESPECÍFICOS DO VENDEDOR
    // ================================================
    private double comissaoPorVenda;
    private int totalVendas;

    // ================================================
    // CONSTRUTOR DO VENDEDOR
    // ================================================
    public Vendedor(String nome, String cpf, double salarioBase,
                     double comissaoPorVenda, int totalVendas) {
        super(nome, cpf, salarioBase);
        this.comissaoPorVenda = comissaoPorVenda;
        this.totalVendas = totalVendas;
    }

    // ================================================
    // MÉTODO PARA CALCULAR SALÁRIO DO VENDEDOR
    // Salário = salário base + (comissão × número de vendas)
    // ================================================
    @Override
    public double calcularSalario() {
        return salarioBase + (comissaoPorVenda * totalVendas);
    }

    // ================================================
    // SOBRESCRITA DO MÉTODO mostrarInfo()
    // ================================================
    @Override
    public void mostrarInfo() {
        System.out.println("--- Cargo: Vendedor ---");
        super.mostrarInfo();
        System.out.println("Comissão por venda: R$ " + comissaoPorVenda);
        System.out.println("Total de vendas: " + totalVendas);
        System.out.println("Salário Final: R$ " + calcularSalario());
    }

    // ================================================
    // MÉTODO ESPECÍFICO DO VENDEDOR
    // ================================================
    public void fazerVenda() {
        totalVendas++;
        System.out.println(nome + " fez uma venda! Total: " + totalVendas);
    }
}

// ================================================
// SUBCLASSE: Estagiario
// Estagiário também HERDA de Funcionario
// ================================================
class Estagiario extends Funcionario {
    // ================================================
    // ATRIBUTOS ESPECÍFICOS DO ESTAGIÁRIO
    // ================================================
    private int horasTrabalhadas;
    private double valorHora;

    // ================================================
    // CONSTRUTOR DO ESTAGIÁRIO
    // Note que estagiário não tem salário base fixo
    // ================================================
    public Estagiario(String nome, String cpf, double valorHora, int horasTrabalhadas) {
        super(nome, cpf, 0);  // Estagiário não tem salário base
        this.valorHora = valorHora;
        this.horasTrabalhadas = horasTrabalhadas;
    }

    // ================================================
    // MÉTODO PARA CALCULAR SALÁRIO DO ESTAGIÁRIO
    // Salário = horas trabalhadas × valor da hora
    // ================================================
    @Override
    public double calcularSalario() {
        return horasTrabalhadas * valorHora;
    }

    // ================================================
    // SOBRESCRITA DO MÉTODO mostrarInfo()
    // ================================================
    @Override
    public void mostrarInfo() {
        System.out.println("--- Cargo: Estagiário ---");
        super.mostrarInfo();
        System.out.println("Horas trabalhadas: " + horasTrabalhadas);
        System.out.println("Valor hora: R$ " + valorHora);
        System.out.println("Salário Final: R$ " + calcularSalario());
    }
}

// ================================================
// CLASSE DE TESTE
// ================================================
class TesteFuncionario {
    public static void main(String[] args) {
        System.out.println("=== Sistema de Funcionários ===\n");

        // ================================================
        // CRIANDO OBJETOS DE CADA TIPO
        // ================================================
        Gerente gerente = new Gerente("Ana Silva", "111.111.111-11",
                                      8000.00, 24000.00);
        Vendedor vendedor = new Vendedor("Pedro Santos", "222.222.222-22",
                                          150.00, 20, 3);
        Estagiario estagiario = new Estagiario("João Costa", "333.333.333-33",
                                              15.00, 120);

        // ================================================
        // MOSTRANDO INFORMAÇÕES INDIVIDUAIS
        // ================================================
        System.out.println("--- Informações Individuais ---");
        gerente.mostrarInfo();
        System.out.println();
        vendedor.mostrarInfo();
        System.out.println();
        estagiario.mostrarInfo();

        // ================================================
        // POLIMORFISMO EM AÇÃO!
        // Criamos um ARRAY do tipo Funcionario (classe pai)
        // Mas cada posição guarda um objeto de uma subclasse diferente
        // ================================================
        System.out.println("\n--- Polimorfismo: Calculando Salários ---");

        Funcionario[] funcionarios = new Funcionario[3];
        funcionarios[0] = gerente;       // Referência de Gerente guardada como Funcionario
        funcionarios[1] = vendedor;      // Referência de Vendedor guardada como Funcionario
        funcionarios[2] = estagiario;    // Referência de Estagiário guardada como Funcionario

        // ================================================
        // Iterate e calcula o salário de cada um
        // O Java sabe automaticamente qual implementação usar
        // Baseado no tipo REAL do objeto (não no tipo da referência)
        // ================================================
        double totalFolha = 0;

        for (int i = 0; i < funcionarios.length; i++) {
            Funcionario func = funcionarios[i];
            System.out.println("\nFuncionário " + (i + 1) + ": " + func.getNome());
            System.out.println("  -> Salário: R$ " + func.calcularSalario());
            totalFolha += func.calcularSalario();
        }

        System.out.println("\n=== TOTAL DA FOLHA: R$ " + totalFolha + " ===");

        // ================================================
        // CHAMANDO MÉTODOS ESPECÍFICOS DE CADA TIPO
        // Aqui precisamos usar cast ou chamar diretamente
        // ================================================
        System.out.println("\n--- Métodos Específicos ---");
        gerente.realizarReuniao();
        vendedor.fazerVenda();
    }
}
