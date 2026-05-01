/**
 * Exemplo: Máquina de Vending - Encapsulamento com máquina de estados
 *
 * Conceitos ensinados:
 * - Estado interno controlado por métodos (nunca por acesso direto)
 * - Métodos que só funcionam em determinados estados
 * - Encapsulamento como garantia de fluxo correto
 *
 * CENÁRIO: Máquina de refrigerante que segue um fluxo:
 *   1. Inserir moedas → 2. Selecionar produto → 3. Receber produto + troco
 */
public class MaquinaVending {
    public static void main(String[] args) {
        System.out.println("=== MÁQUINA DE VENDING ===\n");

        Vending maquina = new Vending();
        maquina.exibirProdutos();

        // Fluxo correto: inserir → selecionar → receber
        System.out.println("\n--- Comprando um refrigerante ---");
        maquina.inserirMoeda(2.00);
        maquina.inserirMoeda(1.50);
        System.out.printf("Crédito atual: R$ %.2f%n", maquina.getCredito());

        maquina.selecionarProduto(1);  // Coca-Cola R$ 3.50
        // Troco é devolvido automaticamente!

        // Tentando selecionar sem inserir moeda
        System.out.println("\n--- Tentando comprar sem crédito ---");
        maquina.selecionarProduto(2);  // Não tem crédito!

        // Comprando outro com crédito exato
        System.out.println("\n--- Comprando com valor exato ---");
        maquina.inserirMoeda(5.00);
        maquina.selecionarProduto(3);  // Água R$ 2.00 → Troco R$ 3.00

        // Cancelando operação (pedir dinheiro de volta)
        System.out.println("\n--- Cancelando operação ---");
        maquina.inserirMoeda(3.00);
        System.out.printf("Crédito: R$ %.2f%n", maquina.getCredito());
        maquina.cancelar();  // Devolve as moedas

        // Exibindo estoque atualizado
        System.out.println("\n--- Estoque após compras ---");
        maquina.exibirProdutos();
    }
}

class Vending {
    private String[] nomes;
    private double[] precos;
    private int[] estoques;
    private int totalProdutos;
    private double credito;

    public Vending() {
        this.nomes = new String[10];
        this.precos = new double[10];
        this.estoques = new int[10];
        this.credito = 0;
        this.totalProdutos = 0;

        // Produtos iniciais
        cadastrar("Coca-Cola", 3.50, 10);
        cadastrar("Guaraná", 3.00, 8);
        cadastrar("Água", 2.00, 15);
        cadastrar("Suco", 4.50, 5);
        cadastrar("Energético", 7.00, 3);
    }

    private void cadastrar(String nome, double preco, int estoque) {
        nomes[totalProdutos] = nome;
        precos[totalProdutos] = preco;
        estoques[totalProdutos] = estoque;
        totalProdutos++;
    }

    // Inserir moeda (acumula crédito)
    public void inserirMoeda(double valor) {
        if (valor <= 0) {
            System.out.println("  ✘ Valor inválido!");
            return;
        }
        credito += valor;
        System.out.printf("  💰 R$ %.2f inserido. Crédito total: R$ %.2f%n", valor, credito);
    }

    // Selecionar produto (só funciona se houver crédito suficiente)
    public boolean selecionarProduto(int numero) {
        int idx = numero - 1;
        if (idx < 0 || idx >= totalProdutos) {
            System.out.println("  ✘ Produto não encontrado!");
            return false;
        }
        if (estoques[idx] <= 0) {
            System.out.println("  ✘ " + nomes[idx] + " esgotado!");
            return false;
        }
        if (credito < precos[idx]) {
            System.out.printf("  ✘ Crédito insuficiente! Necessário: R$ %.2f | Seu crédito: R$ %.2f%n",
                    precos[idx], credito);
            return false;
        }

        // Sucesso!
        double troco = credito - precos[idx];
        estoques[idx]--;
        credito = 0;

        System.out.println("  ╔═══════════════════════════════╗");
        System.out.println("  ║  🥤 " + nomes[idx] + " dispensado!");
        System.out.printf("  ║  💵 Pago: R$ %.2f%n", precos[idx]);
        if (troco > 0) {
            System.out.printf("  ║  🪙 Troco: R$ %.2f%n", troco);
        }
        System.out.println("  ╚═══════════════════════════════╝");
        return true;
    }

    // Cancelar e devolver moedas
    public void cancelar() {
        if (credito > 0) {
            System.out.printf("  🔄 Devolvendo R$ %.2f%n", credito);
            credito = 0;
        } else {
            System.out.println("  ℹ Nenhum crédito para devolver.");
        }
    }

    // Exibir produtos disponíveis
    public void exibirProdutos() {
        System.out.println("┌────┬──────────────┬──────────┬──────────┐");
        System.out.println("│ Nº │ Produto      │ Preço    │ Estoque  │");
        System.out.println("├────┼──────────────┼──────────┼──────────┤");
        for (int i = 0; i < totalProdutos; i++) {
            System.out.printf("│ %2d │ %-12s │ R$ %5.2f │ %3d un   │%n",
                    (i + 1), nomes[i], precos[i], estoques[i]);
        }
        System.out.println("└────┴──────────────┴──────────┴──────────┘");
    }

    // Getter do crédito (somente leitura)
    public double getCredito() { return credito; }
}
