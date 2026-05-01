/**
 * Exemplo: Interface vs Classe Abstrata - Quando usar cada uma
 *
 * Conceitos ensinados:
 * - Diferenças práticas entre interface e classe abstrata
 * - Quando usar uma ou outra
 * - Combinando as duas abordagens
 *
 * CENÁRIO: Sistema de trabalhadores que demonstra os dois conceitos.
 */
public class InterfaceVsAbstrata {
    public static void main(String[] args) {
        System.out.println("=== INTERFACE vs CLASSE ABSTRATA ===\n");

        // Criando trabalhadores
        Programador prog = new Programador("João", 8000.0, "Java");
        Designer des = new Designer("Maria", 7000.0, "Figma");
        Freelancer free = new Freelancer("Pedro", "Logo Design", 2500.0);

        // Todos são Trabalhador (classe abstrata)
        System.out.println("--- Como Trabalhadores ---");
        Trabalhador[] time = { prog, des, free };
        for (Trabalhador t : time) {
            t.exibirInfo();
            System.out.println();
        }

        // Programador e Designer são Contratavel (interface)
        System.out.println("--- Benefícios (Contratavel) ---");
        ContratavelTrab[] clt = { prog, des };
        for (ContratavelTrab c : clt) {
            System.out.printf("  %-10s → Férias: R$ %.2f | 13º: R$ %.2f%n",
                    c.getNomeTrab(), c.calcularFerias(), c.calcularDecimoTerceiro());
        }

        // Freelancer é Faturavel (interface diferente)
        System.out.println("\n--- Fatura (Faturavel) ---");
        System.out.printf("  %s → Fatura: R$ %.2f%n", free.getNomeTrab(), free.emitirFatura());

        // Programador também é Certificavel
        System.out.println("\n--- Certificações ---");
        prog.adicionarCertificacao("AWS Solutions Architect");
        prog.adicionarCertificacao("Oracle Java SE 17");
        prog.listarCertificacoes();

        // Resumo
        System.out.println("\n╔══════════════════════════════════════════════════════════════╗");
        System.out.println("║           QUANDO USAR CADA UMA?                             ║");
        System.out.println("╠══════════════════════════════════════════════════════════════╣");
        System.out.println("║ CLASSE ABSTRATA:                                            ║");
        System.out.println("║  • Quando há relação \"é um\" (Programador É UM Trabalhador)  ║");
        System.out.println("║  • Quando precisa compartilhar CÓDIGO (métodos concretos)    ║");
        System.out.println("║  • Quando precisa de CONSTRUTORES                            ║");
        System.out.println("║  • Quando precisa de ATRIBUTOS de instância                  ║");
        System.out.println("╠══════════════════════════════════════════════════════════════╣");
        System.out.println("║ INTERFACE:                                                   ║");
        System.out.println("║  • Quando há relação \"pode fazer\" (Programador É Certificavel║");
        System.out.println("║  • Quando classes SEM relação compartilham capacidade         ║");
        System.out.println("║  • Quando precisa de MÚLTIPLA implementação                  ║");
        System.out.println("║  • Quando quer definir só o CONTRATO (sem código)             ║");
        System.out.println("╚══════════════════════════════════════════════════════════════╝");
    }
}

// ===== CLASSE ABSTRATA =====
// Relação: "É UM" Trabalhador
abstract class Trabalhador {
    protected String nome;
    protected double salario;

    public Trabalhador(String nome, double salario) {
        this.nome = nome;
        this.salario = salario;
    }

    // Método concreto (compartilhado)
    public void exibirInfo() {
        System.out.println("  Nome: " + nome);
        System.out.printf("  Salário: R$ %.2f%n", salario);
        System.out.println("  Tipo: " + getTipo());
    }

    public abstract String getTipo();
    public String getNomeTrab() { return nome; }
}

// ===== INTERFACES =====
// Capacidades: "PODE FAZER"

interface ContratavelTrab {
    double calcularFerias();
    double calcularDecimoTerceiro();
    String getNomeTrab();
}

interface FaturavelTrab {
    double emitirFatura();
    String getNomeTrab();
}

interface CertificavelTrab {
    void adicionarCertificacao(String cert);
    void listarCertificacoes();
}

// ===== IMPLEMENTAÇÕES =====

// Programador: É Trabalhador + Pode ser Contratado + Pode ser Certificado
class Programador extends Trabalhador implements ContratavelTrab, CertificavelTrab {
    private String linguagem;
    private String[] certificacoes;
    private int totalCerts;

    public Programador(String nome, double salario, String linguagem) {
        super(nome, salario);
        this.linguagem = linguagem;
        this.certificacoes = new String[10];
        this.totalCerts = 0;
    }

    @Override
    public String getTipo() { return "Programador (" + linguagem + ")"; }

    @Override
    public double calcularFerias() { return salario * 1.33; }

    @Override
    public double calcularDecimoTerceiro() { return salario; }

    @Override
    public void adicionarCertificacao(String cert) {
        if (totalCerts < 10) {
            certificacoes[totalCerts] = cert;
            totalCerts++;
            System.out.println("  🏅 Certificação adicionada: " + cert);
        }
    }

    @Override
    public void listarCertificacoes() {
        System.out.println("  Certificações de " + nome + ":");
        for (int i = 0; i < totalCerts; i++) {
            System.out.println("    " + (i + 1) + ". " + certificacoes[i]);
        }
    }
}

// Designer: É Trabalhador + Pode ser Contratado
class Designer extends Trabalhador implements ContratavelTrab {
    private String ferramenta;

    public Designer(String nome, double salario, String ferramenta) {
        super(nome, salario);
        this.ferramenta = ferramenta;
    }

    @Override
    public String getTipo() { return "Designer (" + ferramenta + ")"; }

    @Override
    public double calcularFerias() { return salario * 1.33; }

    @Override
    public double calcularDecimoTerceiro() { return salario; }
}

// Freelancer: É Trabalhador + Pode Faturar (mas NÃO é Contratavel!)
class Freelancer extends Trabalhador implements FaturavelTrab {
    private String projeto;
    private double valorProjeto;

    public Freelancer(String nome, String projeto, double valorProjeto) {
        super(nome, 0);  // Freelancer não tem salário fixo
        this.projeto = projeto;
        this.valorProjeto = valorProjeto;
    }

    @Override
    public String getTipo() { return "Freelancer (Projeto: " + projeto + ")"; }

    @Override
    public double emitirFatura() {
        System.out.println("  📄 Fatura emitida para projeto: " + projeto);
        return valorProjeto;
    }
}
