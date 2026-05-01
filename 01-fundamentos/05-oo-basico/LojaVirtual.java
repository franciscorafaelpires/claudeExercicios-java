/**
 * Exemplo: Loja Virtual - Classes e Objetos
 *
 * Conceitos ensinados:
 * - Criação de múltiplas classes que colaboram entre si
 * - Atributos com tipos variados (String, double, int, boolean)
 * - Métodos com retorno e com parâmetros
 * - Composição básica: um objeto usando outro
 *
 * CENÁRIO: Uma loja virtual simples com produtos e carrinho de compras.
 */
public class LojaVirtual {
    public static void main(String[] args) {
        System.out.println("=== LOJA VIRTUAL - Classes e Objetos ===\n");

        // -------- CRIANDO PRODUTOS --------
        System.out.println("--- Criando Produtos ---");
        ProdutoLoja p1 = new ProdutoLoja("Notebook Dell", 3500.00, 5);
        ProdutoLoja p2 = new ProdutoLoja("Mouse Gamer", 150.00, 20);
        ProdutoLoja p3 = new ProdutoLoja("Teclado Mecânico", 280.00, 15);
        ProdutoLoja p4 = new ProdutoLoja("Monitor 24\"", 1200.00, 8);

        p1.exibirInfo();
        p2.exibirInfo();
        p3.exibirInfo();
        p4.exibirInfo();

        // -------- CRIANDO UM CARRINHO --------
        System.out.println("\n--- Adicionando ao Carrinho ---");
        CarrinhoCompras carrinho = new CarrinhoCompras("Francisco");

        carrinho.adicionarProduto(p1, 1);  // 1 notebook
        carrinho.adicionarProduto(p2, 2);  // 2 mouses
        carrinho.adicionarProduto(p3, 1);  // 1 teclado

        // -------- VISUALIZANDO O CARRINHO --------
        System.out.println("\n--- Resumo do Carrinho ---");
        carrinho.exibirResumo();

        // -------- APLICANDO DESCONTO --------
        System.out.println("\n--- Aplicando Desconto de 10% ---");
        carrinho.aplicarDesconto(10);
        carrinho.exibirResumo();

        // -------- VERIFICANDO ESTOQUE --------
        System.out.println("\n--- Verificando Estoque ---");
        System.out.println(p1.getNome() + " - Disponível? " + p1.temEstoque());
        System.out.println("Estoque do " + p2.getNome() + ": " + p2.getEstoque() + " unidades");
    }
}

/**
 * CLASSE PRODUTO DA LOJA
 * Representa um produto com nome, preço e estoque.
 */
class ProdutoLoja {
    // Atributos
    String nome;
    double preco;
    int estoque;

    // Construtor
    public ProdutoLoja(String nome, double preco, int estoque) {
        this.nome = nome;
        this.preco = preco;
        this.estoque = estoque;
    }

    // Métodos
    public void exibirInfo() {
        System.out.printf("  Produto: %-20s | Preço: R$ %8.2f | Estoque: %d un%n",
                nome, preco, estoque);
    }

    public boolean temEstoque() {
        return estoque > 0;
    }

    public boolean reduzirEstoque(int quantidade) {
        if (quantidade <= estoque) {
            estoque -= quantidade;
            return true;
        }
        System.out.println("ERRO: Estoque insuficiente para " + nome);
        return false;
    }

    // Getters
    public String getNome() { return nome; }
    public double getPreco() { return preco; }
    public int getEstoque() { return estoque; }
}

/**
 * CLASSE CARRINHO DE COMPRAS
 * Armazena produtos selecionados e calcula o total.
 * Demonstra como um objeto pode usar outros objetos (composição).
 */
class CarrinhoCompras {
    String nomeCliente;
    // Usamos arrays simples (máximo 10 itens para simplificar)
    ProdutoLoja[] produtos;
    int[] quantidades;
    int totalItens;
    double descontoPercent;

    // Construtor
    public CarrinhoCompras(String nomeCliente) {
        this.nomeCliente = nomeCliente;
        this.produtos = new ProdutoLoja[10];
        this.quantidades = new int[10];
        this.totalItens = 0;
        this.descontoPercent = 0;
    }

    // Adicionar produto ao carrinho
    public void adicionarProduto(ProdutoLoja produto, int quantidade) {
        if (totalItens >= 10) {
            System.out.println("Carrinho cheio!");
            return;
        }
        if (produto.reduzirEstoque(quantidade)) {
            produtos[totalItens] = produto;
            quantidades[totalItens] = quantidade;
            totalItens++;
            System.out.println("  ✔ " + quantidade + "x " + produto.getNome() + " adicionado ao carrinho.");
        }
    }

    // Calcular total
    public double calcularTotal() {
        double total = 0;
        for (int i = 0; i < totalItens; i++) {
            total += produtos[i].getPreco() * quantidades[i];
        }
        // Aplicar desconto
        total = total - (total * descontoPercent / 100);
        return total;
    }

    // Aplicar desconto
    public void aplicarDesconto(double percentual) {
        this.descontoPercent = percentual;
        System.out.println("Desconto de " + percentual + "% aplicado!");
    }

    // Exibir resumo
    public void exibirResumo() {
        System.out.println("╔══════════════════════════════════════════════╗");
        System.out.println("  Carrinho de: " + nomeCliente);
        System.out.println("╠══════════════════════════════════════════════╣");
        for (int i = 0; i < totalItens; i++) {
            double subtotal = produtos[i].getPreco() * quantidades[i];
            System.out.printf("  %dx %-20s  R$ %8.2f%n",
                    quantidades[i], produtos[i].getNome(), subtotal);
        }
        System.out.println("╠══════════════════════════════════════════════╣");
        if (descontoPercent > 0) {
            System.out.printf("  Desconto: %.0f%%%n", descontoPercent);
        }
        System.out.printf("  TOTAL: R$ %.2f%n", calcularTotal());
        System.out.println("╚══════════════════════════════════════════════╝");
    }
}
