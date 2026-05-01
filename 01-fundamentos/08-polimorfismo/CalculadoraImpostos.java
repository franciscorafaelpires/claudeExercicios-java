/**
 * Exemplo: Calculadora de Impostos - Polimorfismo prático
 *
 * Conceitos ensinados:
 * - Polimorfismo resolve problemas reais de negócio
 * - Cada tipo calcula imposto de forma diferente
 * - Código cliente (main) não precisa conhecer os detalhes
 *
 * CENÁRIO: Diferentes tipos de contribuintes pagam impostos diferente.
 */
public class CalculadoraImpostos {
    public static void main(String[] args) {
        System.out.println("=== CALCULADORA DE IMPOSTOS ===\n");

        // Criando contribuintes
        Contribuinte[] contribuintes = {
            new PessoaFisicaContrib("João Silva", 5000.0),
            new PessoaFisicaContrib("Maria Souza", 12000.0),
            new PessoaJuridicaContrib("TechCorp LTDA", 150000.0, false),
            new PessoaJuridicaContrib("Padaria do Zé ME", 30000.0, true),
            new MEI("Ana Artesanatos", 6500.0)
        };

        // Processando TODOS com o mesmo código (polimorfismo!)
        System.out.println("--- Cálculo de Impostos ---\n");
        double totalImpostos = 0;

        for (Contribuinte c : contribuintes) {
            System.out.println("┌─────────────────────────────────┐");
            System.out.println("  " + c.getNome());
            System.out.printf("  Renda: R$ %,.2f%n", c.getRendaBruta());
            System.out.printf("  Imposto: R$ %,.2f%n", c.calcularImposto());
            System.out.printf("  Alíquota efetiva: %.1f%%%n", c.getAliquotaEfetiva() * 100);
            System.out.println("└─────────────────────────────────┘");
            totalImpostos += c.calcularImposto();
        }

        System.out.printf("%n══ Total arrecadado: R$ %,.2f ══%n", totalImpostos);
    }
}

// Classe base
class Contribuinte {
    protected String nome;
    protected double rendaBruta;

    public Contribuinte(String nome, double rendaBruta) {
        this.nome = nome;
        this.rendaBruta = rendaBruta;
    }

    public double calcularImposto() {
        return 0;
    }

    public double getAliquotaEfetiva() {
        if (rendaBruta == 0) return 0;
        return calcularImposto() / rendaBruta;
    }

    public String getNome() { return nome; }
    public double getRendaBruta() { return rendaBruta; }
}

// Pessoa Física: tabela progressiva simplificada
class PessoaFisicaContrib extends Contribuinte {
    public PessoaFisicaContrib(String nome, double renda) {
        super(nome, renda);
    }

    @Override
    public double calcularImposto() {
        if (rendaBruta <= 2259.20) return 0;
        if (rendaBruta <= 2826.65) return rendaBruta * 0.075;
        if (rendaBruta <= 3751.05) return rendaBruta * 0.15;
        if (rendaBruta <= 4664.68) return rendaBruta * 0.225;
        return rendaBruta * 0.275;
    }
}

// Pessoa Jurídica: lucro presumido
class PessoaJuridicaContrib extends Contribuinte {
    private boolean simplesNacional;

    public PessoaJuridicaContrib(String nome, double faturamento, boolean simples) {
        super(nome, faturamento);
        this.simplesNacional = simples;
    }

    @Override
    public double calcularImposto() {
        if (simplesNacional) {
            return rendaBruta * 0.06;  // Simples: 6%
        }
        return rendaBruta * 0.15;  // Lucro presumido: 15%
    }
}

// MEI: valor fixo
class MEI extends Contribuinte {
    private static final double IMPOSTO_FIXO = 71.60;

    public MEI(String nome, double faturamento) {
        super(nome, faturamento);
    }

    @Override
    public double calcularImposto() {
        return IMPOSTO_FIXO;  // MEI paga valor fixo
    }
}
