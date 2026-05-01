/**
 * Exemplo: Sistema de Ordenação - Interface como estratégia
 *
 * Conceitos ensinados:
 * - Interface para definir estratégia (Strategy Pattern simplificado)
 * - Trocar algoritmo em tempo de execução
 * - Programar para a interface, não para a implementação
 *
 * CENÁRIO: Ordenar uma lista de produtos por diferentes critérios.
 */
public class OrdenacaoInterface {
    public static void main(String[] args) {
        System.out.println("=== ORDENAÇÃO COM INTERFACES ===\n");

        // Criando produtos
        ProdutoOrd[] produtos = {
            new ProdutoOrd("Notebook", 4500.0, 4.5, 120),
            new ProdutoOrd("Mouse", 89.90, 4.8, 500),
            new ProdutoOrd("Teclado", 250.0, 4.2, 300),
            new ProdutoOrd("Monitor", 1800.0, 4.6, 80),
            new ProdutoOrd("Headset", 350.0, 4.9, 200)
        };

        // Exibindo original
        System.out.println("--- Lista Original ---");
        exibir(produtos);

        // Ordenando por PREÇO (estratégia 1)
        System.out.println("\n--- Ordenado por PREÇO (menor → maior) ---");
        ordenar(produtos, new OrdenarPorPreco());
        exibir(produtos);

        // Ordenando por AVALIAÇÃO (estratégia 2)
        System.out.println("\n--- Ordenado por AVALIAÇÃO (maior → menor) ---");
        ordenar(produtos, new OrdenarPorAvaliacao());
        exibir(produtos);

        // Ordenando por VENDAS (estratégia 3)
        System.out.println("\n--- Ordenado por VENDAS (mais vendido) ---");
        ordenar(produtos, new OrdenarPorVendas());
        exibir(produtos);

        // Ordenando por NOME (estratégia 4)
        System.out.println("\n--- Ordenado por NOME (A → Z) ---");
        ordenar(produtos, new OrdenarPorNome());
        exibir(produtos);
    }

    // Método genérico que aceita QUALQUER estratégia de comparação
    static void ordenar(ProdutoOrd[] produtos, ComparadorProduto comparador) {
        // Bubble Sort simples (foco é na interface, não no algoritmo)
        for (int i = 0; i < produtos.length - 1; i++) {
            for (int j = 0; j < produtos.length - 1 - i; j++) {
                // O comparador decide a ordem!
                if (comparador.comparar(produtos[j], produtos[j + 1]) > 0) {
                    ProdutoOrd temp = produtos[j];
                    produtos[j] = produtos[j + 1];
                    produtos[j + 1] = temp;
                }
            }
        }
    }

    static void exibir(ProdutoOrd[] produtos) {
        for (int i = 0; i < produtos.length; i++) {
            System.out.printf("  %d. %-12s | R$ %8.2f | ⭐ %.1f | %d vendas%n",
                    (i + 1), produtos[i].getNome(), produtos[i].getPreco(),
                    produtos[i].getAvaliacao(), produtos[i].getVendas());
        }
    }
}

// Classe ProdutoOrd
class ProdutoOrd {
    private String nome;
    private double preco;
    private double avaliacao;
    private int vendas;

    public ProdutoOrd(String nome, double preco, double avaliacao, int vendas) {
        this.nome = nome;
        this.preco = preco;
        this.avaliacao = avaliacao;
        this.vendas = vendas;
    }

    public String getNome() { return nome; }
    public double getPreco() { return preco; }
    public double getAvaliacao() { return avaliacao; }
    public int getVendas() { return vendas; }
}

// ===== INTERFACE DE COMPARAÇÃO =====
// Define o "contrato" para qualquer critério de ordenação
interface ComparadorProduto {
    // Retorna:
    //   negativo se a vem antes de b
    //   positivo se b vem antes de a
    //   zero se iguais
    int comparar(ProdutoOrd a, ProdutoOrd b);
}

// ===== IMPLEMENTAÇÕES (ESTRATÉGIAS) =====

class OrdenarPorPreco implements ComparadorProduto {
    @Override
    public int comparar(ProdutoOrd a, ProdutoOrd b) {
        return Double.compare(a.getPreco(), b.getPreco());  // Menor preço primeiro
    }
}

class OrdenarPorAvaliacao implements ComparadorProduto {
    @Override
    public int comparar(ProdutoOrd a, ProdutoOrd b) {
        return Double.compare(b.getAvaliacao(), a.getAvaliacao());  // Maior avaliação primeiro
    }
}

class OrdenarPorVendas implements ComparadorProduto {
    @Override
    public int comparar(ProdutoOrd a, ProdutoOrd b) {
        return Integer.compare(b.getVendas(), a.getVendas());  // Mais vendido primeiro
    }
}

class OrdenarPorNome implements ComparadorProduto {
    @Override
    public int comparar(ProdutoOrd a, ProdutoOrd b) {
        return a.getNome().compareTo(b.getNome());  // Alfabética
    }
}
