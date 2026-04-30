/**
 * Exercício 1: Classe e Objetos - Sistema de Produto
 *
 * CONCEITOS APRENDIDOS:
 * - Como criar uma classe com atributos e métodos
 * - Como criar (instanciar) objetos com 'new'
 * - Como acessar atributos e chamar métodos
 * - Como usar métodos com parâmetros e retorno
 *
 * INSTRUÇÕES:
 * 1. Compile: javac Produto.java
 * 2. Execute: java Produto
 */

public class Produto {
    // ================================================
    // ATRIBUTOS (características do produto)
    // ================================================
    String nome;
    double preco;
    int quantidadeEmEstoque;
    String categoria;

    // ================================================
    // MÉTODO CONSTRUTOR
    // Inicializa o produto com valores padrão
    // ================================================
    public Produto() {
        this.nome = "Sem nome";
        this.preco = 0.0;
        this.quantidadeEmEstoque = 0;
        this.categoria = "Geral";
    }

    // ================================================
    // MÉTODO CONSTRUTOR COM PARÂMETROS
    // Permite criar produto já com valores iniciais
    // ================================================
    public Produto(String nome, double preco, int quantidade, String categoria) {
        this.nome = nome;
        this.preco = preco;
        this.quantidadeEmEstoque = quantidade;
        this.categoria = categoria;
    }

    // ================================================
    // MÉTODOS (comportamentos do produto)
    // ================================================

    /**
     * Adiciona quantidade ao estoque
     * @param quantidade quantos itens adicionar
     */
    public void adicionarEstoque(int quantidade) {
        if (quantidade > 0) {
            quantidadeEmEstoque += quantidade;
            System.out.println("Adicionados " + quantidade + " unidades de " + nome);
        } else {
            System.out.println("Quantidade deve ser positiva!");
        }
    }

    /**
     * Remove quantidade do estoque (se possível)
     * @param quantidade quantos itens remover
     * @return true se foi possível remover, false se não
     */
    public boolean removerEstoque(int quantidade) {
        if (quantidade <= 0) {
            System.out.println("Quantidade deve ser positiva!");
            return false;
        }

        if (quantidade > quantidadeEmEstoque) {
            System.out.println("Estoque insuficiente! Disponivel: " + quantidadeEmEstoque);
            return false;
        }

        quantidadeEmEstoque -= quantidade;
        System.out.println("Removidos " + quantidade + " unidades de " + nome);
        return true;
    }

    /**
     * Calcula o valor total em estoque deste produto
     * @return preco * quantidade
     */
    public double calcularValorTotal() {
        return preco * quantidadeEmEstoque;
    }

    /**
     * Aplica um desconto percentual no preço
     * @param percentual quanto por cento de desconto (ex: 10 para 10%)
     */
    public void aplicarDesconto(double percentual) {
        if (percentual > 0 && percentual <= 100) {
            double desconto = preco * (percentual / 100);
            preco -= desconto;
            System.out.println("Desconto de " + percentual + "% aplicado! Novo preco: R$ " + preco);
        } else {
            System.out.println("Percentual deve estar entre 1 e 100!");
        }
    }

    /**
     * Exibe todas as informações do produto
     */
    public void exibirInfo() {
        System.out.println("=== Produto: " + nome + " ===");
        System.out.println("Categoria: " + categoria);
        System.out.println("Preço: R$ " + preco);
        System.out.println("Em estoque: " + quantidadeEmEstoque + " unidades");
        System.out.println("Valor total em estoque: R$ " + calcularValorTotal());
    }
}

// ================================================
// CLASSE DE TESTE (executa o programa)
// ================================================
class TesteProduto {
    public static void main(String[] args) {
        System.out.println("=== Sistema de Produto ===\n");

        // ================================================
        // CRIANDO PRODUTOS USANDO O CONSTRUTOR COM PARÂMETROS
        // ================================================
        Produto notebook = new Produto("Dell Inspiron", 2500.00, 15, "Informática");
        Produto cafes = new Produto("Café Brasileiro", 25.90, 50, "Alimentos");
        Produto camisa = new Produto("Camisa Polo", 89.90, 0, "Vestuário");

        // ================================================
        // EXIBINDO INFORMAÇÕES DOS PRODUTOS
        // ================================================
        System.out.println("--- Estoque Inicial ---");
        notebook.exibirInfo();
        System.out.println();
        cafes.exibirInfo();
        System.out.println();
        camisa.exibirInfo();

        // ================================================
        // TESTANDO ADIÇÃO DE ESTOQUE
        // ================================================
        System.out.println("\n--- Adicionando Estoque ---");
        notebook.adicionarEstoque(10);
        cafes.adicionarEstoque(20);
        camisa.adicionarEstoque(5);

        // ================================================
        // TESTANDO REMOÇÃO DE ESTOQUE
        // ================================================
        System.out.println("\n--- Removendo Estoque ---");
        notebook.removerEstoque(5);  // Venda normal
        cafes.removerEstoque(100);  // Não tem estoque suficiente
        cafes.removerEstoque(10);   // Venda normal
        camisa.removerEstoque(1);    // Estoque era 0, agora 5

        // ================================================
        // TESTANDO DESCONTO
        // ================================================
        System.out.println("\n--- Aplicando Descontos ---");
        notebook.aplicarDesconto(10);  // 10%
        cafes.aplicarDesconto(15);      // 15%
        camisa.aplicarDesconto(50);     // 50%

        // ================================================
        // VERIFICANDO VALOR TOTAL EM ESTOQUE
        // ================================================
        System.out.println("\n--- Valor Total em Estoque ---");
        System.out.println("Notebook: R$ " + notebook.calcularValorTotal());
        System.out.println("Café: R$ " + cafes.calcularValorTotal());
        System.out.println("Camisa: R$ " + camisa.calcularValorTotal());

        // ================================================
        // VALOR TOTAL GERAL
        // ================================================
        double valorGeral = notebook.calcularValorTotal()
                          + cafes.calcularValorTotal()
                          + camisa.calcularValorTotal();
        System.out.println("\nVALOR TOTAL DO ESTOQUE: R$ " + valorGeral);
    }
}
