/**
 * Exemplo: Sistema de Pagamentos - Classe abstrata com template method
 *
 * Conceitos ensinados:
 * - Classe abstrata como "esqueleto" de um algoritmo
 * - Template Method: a classe base define o fluxo, subclasses preenchem
 * - Métodos abstratos + concretos trabalhando juntos
 *
 * CENÁRIO: Diferentes formas de pagamento com fluxo padrão.
 */
public class SistemaPagamentos {
    public static void main(String[] args) {
        System.out.println("=== SISTEMA DE PAGAMENTOS ===\n");

        // Criando formas de pagamento
        FormaPagamento cartao = new PagamentoCartao("1234-5678-9012-3456", 3);
        FormaPagamento pix = new PagamentoPix("francisco@email.com");
        FormaPagamento boleto = new PagamentoBoleto();

        // Todas seguem o MESMO fluxo (definido na classe abstrata)
        double valor = 250.00;

        System.out.println("--- Pagando R$ " + valor + " com Cartão ---");
        cartao.processarPagamento(valor);

        System.out.println("\n--- Pagando R$ " + valor + " com PIX ---");
        pix.processarPagamento(valor);

        System.out.println("\n--- Pagando R$ " + valor + " com Boleto ---");
        boleto.processarPagamento(valor);

        // Cada um tem taxa diferente
        System.out.println("\n--- Comparação de Taxas ---");
        FormaPagamento[] formas = { cartao, pix, boleto };
        for (FormaPagamento f : formas) {
            System.out.printf("  %-20s Taxa: R$ %6.2f  Total: R$ %6.2f%n",
                    f.getNomeForma(), f.calcularTaxa(valor), valor + f.calcularTaxa(valor));
        }
    }
}

/**
 * CLASSE ABSTRATA: FormaPagamento
 * Define o FLUXO padrão de um pagamento (Template Method)
 */
abstract class FormaPagamento {

    // TEMPLATE METHOD: define o fluxo, subclasses personalizam partes
    public final void processarPagamento(double valor) {
        System.out.println("  1. Validando dados...");
        if (!validarDados()) {
            System.out.println("  ✘ Dados inválidos! Pagamento cancelado.");
            return;
        }
        System.out.println("  ✔ Dados válidos!");

        System.out.println("  2. Calculando taxa...");
        double taxa = calcularTaxa(valor);
        System.out.printf("  ✔ Taxa: R$ %.2f%n", taxa);

        System.out.println("  3. Processando...");
        efetuarPagamento(valor + taxa);   // Cada subclasse faz diferente

        System.out.println("  4. Gerando comprovante...");
        gerarComprovante(valor, taxa);     // Cada subclasse faz diferente

        System.out.println("  ✅ Pagamento concluído!");
    }

    // Métodos ABSTRATOS: cada forma de pagamento implementa
    protected abstract boolean validarDados();
    protected abstract double calcularTaxa(double valor);
    protected abstract void efetuarPagamento(double valorTotal);
    protected abstract void gerarComprovante(double valor, double taxa);
    public abstract String getNomeForma();
}

// ===== IMPLEMENTAÇÕES =====

class PagamentoCartao extends FormaPagamento {
    private String numeroCartao;
    private int parcelas;

    public PagamentoCartao(String numero, int parcelas) {
        this.numeroCartao = numero;
        this.parcelas = parcelas;
    }

    @Override
    protected boolean validarDados() {
        return numeroCartao != null && numeroCartao.length() >= 16;
    }

    @Override
    protected double calcularTaxa(double valor) {
        return parcelas > 1 ? valor * 0.02 * parcelas : 0;  // 2% por parcela
    }

    @Override
    protected void efetuarPagamento(double valorTotal) {
        System.out.printf("  💳 Cartão ****%s debitado em %dx de R$ %.2f%n",
                numeroCartao.substring(numeroCartao.length() - 4),
                parcelas, valorTotal / parcelas);
    }

    @Override
    protected void gerarComprovante(double valor, double taxa) {
        System.out.println("  📄 Comprovante de cartão emitido.");
    }

    @Override
    public String getNomeForma() { return "Cartão de Crédito"; }
}

class PagamentoPix extends FormaPagamento {
    private String chavePix;

    public PagamentoPix(String chave) {
        this.chavePix = chave;
    }

    @Override
    protected boolean validarDados() {
        return chavePix != null && !chavePix.isEmpty();
    }

    @Override
    protected double calcularTaxa(double valor) {
        return 0;  // PIX não tem taxa!
    }

    @Override
    protected void efetuarPagamento(double valorTotal) {
        System.out.printf("  ⚡ PIX enviado para %s: R$ %.2f (instantâneo!)%n",
                chavePix, valorTotal);
    }

    @Override
    protected void gerarComprovante(double valor, double taxa) {
        System.out.println("  📄 Comprovante PIX com hash gerado.");
    }

    @Override
    public String getNomeForma() { return "PIX"; }
}

class PagamentoBoleto extends FormaPagamento {

    @Override
    protected boolean validarDados() {
        return true;  // Boleto sempre pode ser gerado
    }

    @Override
    protected double calcularTaxa(double valor) {
        return 3.50;  // Taxa fixa de emissão
    }

    @Override
    protected void efetuarPagamento(double valorTotal) {
        System.out.printf("  📋 Boleto gerado: R$ %.2f (vencimento em 3 dias)%n", valorTotal);
    }

    @Override
    protected void gerarComprovante(double valor, double taxa) {
        System.out.println("  📄 Código de barras: 23793.38128 60000.000005 00000.000401 1 84700000" +
                String.format("%06.0f", (valor + taxa) * 100));
    }

    @Override
    public String getNomeForma() { return "Boleto Bancário"; }
}
