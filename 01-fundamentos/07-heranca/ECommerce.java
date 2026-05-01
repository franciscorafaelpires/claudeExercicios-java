/**
 * Exemplo: E-Commerce - Herança com método template
 *
 * Conceitos ensinados:
 * - Padrão "Método Template" (simplificado)
 * - Classe base define o fluxo, subclasses personalizam passos
 * - toString() sobrescrito
 *
 * CENÁRIO: Diferentes tipos de produtos com cálculos de preço distintos.
 */
public class ECommerce {
    public static void main(String[] args) {
        System.out.println("=== E-COMMERCE ===\n");

        // Criando produtos
        ProdutoFisico fisico = new ProdutoFisico("Notebook", 4500.0, 2.5);
        ProdutoDigital digital = new ProdutoDigital("Curso Java", 199.90, 2048.0);
        ProdutoAssinatura assinatura = new ProdutoAssinatura("Netflix", 39.90, 12);

        // Processando pedido (mesmo método, comportamento diferente)
        System.out.println("--- Processando Pedidos ---\n");
        ProdutoBase[] carrinho = { fisico, digital, assinatura };

        double total = 0;
        for (ProdutoBase p : carrinho) {
            p.processarPedido();  // Mesmo método, fluxo diferente!
            total += p.getPrecoFinal();
            System.out.println();
        }

        System.out.printf("═══ TOTAL DO CARRINHO: R$ %.2f ═══%n", total);

        // Ações específicas
        System.out.println("\n--- Ações Específicas ---");
        fisico.rastrear();
        digital.baixar();
        assinatura.renovar();
    }
}

class ProdutoBase {
    protected String nome;
    protected double precoBase;

    public ProdutoBase(String nome, double precoBase) {
        this.nome = nome;
        this.precoBase = precoBase;
    }

    // "Método Template": define o fluxo geral
    // Subclasses personalizam os passos
    public void processarPedido() {
        System.out.println("  ┌── Pedido: " + nome + " ──");
        System.out.printf("  │ Preço base: R$ %.2f%n", precoBase);
        exibirDetalhesAdicionais();     // Cada subclasse implementa
        System.out.printf("  │ ✅ Preço final: R$ %.2f%n", getPrecoFinal());
        System.out.println("  └" + "─".repeat(30));
    }

    // Métodos que subclasses sobrescrevem
    protected void exibirDetalhesAdicionais() {
        // Padrão: sem detalhes adicionais
    }

    public double getPrecoFinal() {
        return precoBase;
    }

    public String getNome() { return nome; }
}

class ProdutoFisico extends ProdutoBase {
    private double pesoKg;
    private static final double FRETE_POR_KG = 15.0;

    public ProdutoFisico(String nome, double preco, double pesoKg) {
        super(nome, preco);
        this.pesoKg = pesoKg;
    }

    @Override
    protected void exibirDetalhesAdicionais() {
        System.out.printf("  │ Peso: %.1f kg%n", pesoKg);
        System.out.printf("  │ Frete: R$ %.2f%n", calcularFrete());
    }

    @Override
    public double getPrecoFinal() {
        return precoBase + calcularFrete();
    }

    private double calcularFrete() {
        return pesoKg * FRETE_POR_KG;
    }

    public void rastrear() {
        System.out.println("  📦 Rastreando " + nome + "... Em trânsito.");
    }
}

class ProdutoDigital extends ProdutoBase {
    private double tamanhoMB;

    public ProdutoDigital(String nome, double preco, double tamanhoMB) {
        super(nome, preco);
        this.tamanhoMB = tamanhoMB;
    }

    @Override
    protected void exibirDetalhesAdicionais() {
        System.out.printf("  │ Tamanho: %.0f MB%n", tamanhoMB);
        System.out.println("  │ Entrega: Download imediato");
        System.out.println("  │ Frete: GRÁTIS (digital)");
    }

    @Override
    public double getPrecoFinal() {
        return precoBase;  // Sem frete
    }

    public void baixar() {
        System.out.printf("  ⬇️ Baixando %s (%.0f MB)...%n", nome, tamanhoMB);
    }
}

class ProdutoAssinatura extends ProdutoBase {
    private int meses;

    public ProdutoAssinatura(String nome, double precoMensal, int meses) {
        super(nome, precoMensal);
        this.meses = meses;
    }

    @Override
    protected void exibirDetalhesAdicionais() {
        System.out.printf("  │ Plano: %d meses%n", meses);
        System.out.printf("  │ Mensal: R$ %.2f%n", precoBase);
        double desconto = meses >= 12 ? 0.10 : 0;
        if (desconto > 0) {
            System.out.printf("  │ Desconto anual: %.0f%%%n", desconto * 100);
        }
    }

    @Override
    public double getPrecoFinal() {
        double total = precoBase * meses;
        if (meses >= 12) total *= 0.90;  // 10% de desconto anual
        return total;
    }

    public void renovar() {
        System.out.println("  🔄 Assinatura de " + nome + " renovada por mais " + meses + " meses!");
    }
}
