import java.util.ArrayList;
import java.util.List;

/**
 * Exercicio 4: Interfaces - Sistema de Pagamentos
 *
 * CONCEITOS APRENDIDOS NESTE EXERCICIO:
 * - O que e uma interface e por que usar
 * - Como implementar uma interface com 'implements'
 * - Diferenca entre classe abstrata e interface
 * - Como uma classe pode implementar multiplas interfaces
 * - Como usar polimorfismo com interfaces
 *
 * INSTRUCOES:
 * 1. Compile: javac SistemaPagamento.java
 * 2. Execute: java SistemaPagamento
 */

// ================================================
// INTERFACE: Define o contrato para todos os pagamentos
// ================================================
interface Pagamento {
    // ================================================
    // METODOS ABSTRATOS (obrigatorios)
    // ================================================
    void processar(double valor);
    boolean validar();

    // ================================================
    // METODO DEFAULT (JDK 8+)
    // ================================================
    default String getTipo() {
        return "Pagamento generico";
    }

    default double getValor() {
        return 0;
    }

    // ================================================
    // METODO ESTATICO (JDK 8+)
    // ================================================
    static void exibirInfo() {
        System.out.println("Sistema de Pagamentos - ContratoPadrao");
    }
}

// ================================================
// INTERFACE ADICIONAL: Para pagamentos estornaveis
// ================================================
interface Estornavel {
    void estornar();
    boolean isEstornado();
}

// ================================================
// CLASSE: Pagamento com Cartao de Credito
// ================================================
class PagamentoCartao implements Pagamento, Estornavel {
    private String numeroCartao;
    private double valor;
    private boolean estornado = false;

    public PagamentoCartao(String numeroCartao, double valor) {
        this.numeroCartao = "****" + numeroCartao.substring(numeroCartao.length() - 4);
        this.valor = valor;
    }

    public double getValor() { return valor; }

    @Override
    public void processar(double valor) {
        this.valor = valor;
        System.out.println("Processando pagamento de R$ " + valor + " no cartao " + numeroCartao);
    }

    @Override
    public boolean validar() {
        return valor > 0 && valor <= 10000;
    }

    @Override
    public String getTipo() {
        return "Cartao de Credito";
    }

    @Override
    public void estornar() {
        this.estornado = true;
        System.out.println("Estorno de R$ " + valor + " processado no cartao!");
    }

    @Override
    public boolean isEstornado() {
        return estornado;
    }
}

// ================================================
// CLASSE: Pagamento via Pix
// ================================================
class PagamentoPix implements Pagamento {
    private String chavePix;
    private double valor;

    public PagamentoPix(String chavePix, double valor) {
        this.chavePix = chavePix;
        this.valor = valor;
    }

    public double getValor() { return valor; }

    @Override
    public void processar(double valor) {
        this.valor = valor;
        System.out.println("Processando pagamento de R$ " + valor + " via Pix");
        System.out.println("Chave Pix: " + chavePix);
    }

    @Override
    public boolean validar() {
        return valor >= 1.0;
    }

    @Override
    public String getTipo() {
        return "Pix - Transferencia Imediata";
    }
}

// ================================================
// CLASSE: Pagamento via Boleto
// ================================================
class PagamentoBoleto implements Pagamento {
    private String codigoBarras;
    private double valor;
    private boolean pago = false;

    public PagamentoBoleto(String codigoBarras, double valor) {
        this.codigoBarras = codigoBarras;
        this.valor = valor;
    }

    public double getValor() { return valor; }

    @Override
    public void processar(double valor) {
        this.valor = valor;
        this.pago = true;
        System.out.println("Processando pagamento de R$ " + valor + " via Boleto");
        System.out.println("Codigo de barras: " + codigoBarras);
    }

    @Override
    public boolean validar() {
        return codigoBarras.length() == 47;
    }

    @Override
    public String getTipo() {
        return "Boleto Bancario";
    }

    public boolean isPago() {
        return pago;
    }
}

// ================================================
// CLASSE: Processador de Pagamentos
// ================================================
class ProcessadorPagamentos {

    public static void processar(Pagamento pagamento, double valor) {
        System.out.println("\n--- Processando Pagamento ---");
        System.out.println("Tipo: " + pagamento.getTipo());
        System.out.println("Valor: R$ " + valor);

        if (pagamento.validar()) {
            pagamento.processar(valor);
            System.out.println("Pagamento realizado com sucesso!");
        } else {
            System.out.println("Falha na validacao do pagamento!");
        }
    }

    public static void processarComEstorno(Pagamento pagamento, double valor) {
        processar(pagamento, valor);

        if (pagamento instanceof Estornavel) {
            System.out.println("Este pagamento pode ser ESTORNADO!");
        } else {
            System.out.println("Este pagamento NAO pode ser estornado.");
        }
    }

    public static double calcularTotal(List<Pagamento> pagamentos) {
        double total = 0;
        for (Pagamento p : pagamentos) {
            if (p instanceof PagamentoCartao) {
                // Cartao tem taxa de 2%
                total += ((PagamentoCartao) p).getValor() * 0.02;
            }
        }
        return total;
    }
}

// ================================================
// CLASSE DE TESTE
// ================================================
class TesteSistemaPagamento {
    public static void main(String[] args) {
        System.out.println("=== Sistema de Pagamentos ===\n");

        // ================================================
        // CRIANDO DIFERENTES TIPOS DE PAGAMENTO
        // ================================================
        PagamentoCartao cartao = new PagamentoCartao("1234567890123456", 150.00);
        PagamentoPix pix = new PagamentoPix("email@empresa.com.br", 75.50);
        PagamentoBoleto boleto = new PagamentoBoleto(
            "12345678901234567890123456789012345678901234567", 200.00);

        // ================================================
        // PROCESSANDO CADA TIPO DE PAGAMENTO
        // ================================================
        ProcessadorPagamentos.processarComEstorno(cartao, 150.00);
        ProcessadorPagamentos.processarComEstorno(pix, 75.50);
        ProcessadorPagamentos.processarComEstorno(boleto, 200.00);

        // ================================================
        // POLIMORFISMO: Array de Pagamento
        // ================================================
        System.out.println("\n--- Processando Multiplos Pagamentos ---");

        Pagamento[] pagamentos = new Pagamento[3];
        pagamentos[0] = cartao;
        pagamentos[1] = pix;
        pagamentos[2] = boleto;

        double totalGeral = 0;
        for (Pagamento p : pagamentos) {
            System.out.println("Processando: " + p.getTipo());
            totalGeral += p.getValor();
        }

        System.out.println("\nTOTAL GERAL: R$ " + totalGeral);

        // ================================================
        // VERIFICANDO ESTORNABILIDADE
        // ================================================
        System.out.println("\n--- Verificando Estornos ---");
        for (Pagamento p : pagamentos) {
            if (p instanceof Estornavel) {
                Estornavel e = (Estornavel) p;
                System.out.println(p.getTipo() + ": pode ser estornado? " + !e.isEstornado());
            } else {
                System.out.println(p.getTipo() + ": NAO e estornavel");
            }
        }

        // ================================================
        // ESTORNANDO O CARTAO
        // ================================================
        System.out.println("\n--- Estornando Cartao ---");
        cartao.estornar();
        System.out.println("Cartao estornado? " + cartao.isEstornado());

        // ================================================
        // USANDO METODO ESTATICO DA INTERFACE
        // ================================================
        System.out.println();
        Pagamento.exibirInfo();
    }
}
