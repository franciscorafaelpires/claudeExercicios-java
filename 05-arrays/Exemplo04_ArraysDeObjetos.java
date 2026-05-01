/**
 * EXEMPLO 4: Arrays de Objetos
 * =============================
 * Arrays podem armazenar não apenas tipos primitivos,
 * mas também objetos complexos. Este exemplo mostra como.
 */
public class Exemplo04_ArraysDeObjetos {
    public static void main(String[] args) {
        System.out.println("=== EXEMPLO 4: Arrays de Objetos ===\n");

        // === CRIANDO ARRAY DE OBJETOS ===
        System.out.println("--- Criando array de objetos ---");

        // Cria array com 3 posições (todas iniciam como null)
        Produto[] produtos = new Produto[3];

        // Instancia cada objeto e atribui ao array
        produtos[0] = new Produto("Notebook", 2500.00, 10);
        produtos[1] = new Produto("Mouse", 49.90, 50);
        produtos[2] = new Produto("Teclado", 150.00, 30);

        // === ACESSANDO PROPRIEDADES DOS OBJETOS ===
        System.out.println("\n--- Acessando propriedades ---");
        System.out.println("Primeiro produto: " + produtos[0].getNome());
        System.out.println("Preço: R$ " + produtos[0].getPreco());
        System.out.println("Estoque: " + produtos[0].getEstoque());

        // === PERCORRENDO O ARRAY DE OBJETOS ===
        System.out.println("\n--- Lista de produtos ---");
        System.out.println("----------------------------------------");
        System.out.printf("%-15s | %10s | %8s%n", "Nome", "Preço", "Estoque");
        System.out.println("----------------------------------------");

        for (int i = 0; i < produtos.length; i++) {
            Produto p = produtos[i];
            System.out.printf("%-15s | R$%9.2f | %8d%n",
                p.getNome(), p.getPreco(), p.getEstoque());
        }

        // === USANDO FOR-EACH COM OBJETOS ===
        System.out.println("\n--- Usando for-each ---");
        for (Produto produto : produtos) {
            produto.apresentar();
            System.out.println();
        }

        // === BUSCANDO UM OBJETO ===
        System.out.println("--- Buscando produto específico ---");
        String busca = "Mouse";
        for (Produto p : produtos) {
            if (p.getNome().equals(busca)) {
                System.out.println("Encontrado: " + p.getNome() + " - R$ " + p.getPreco());
            }
        }

        // === ARRAY DE CARROS ===
        System.out.println("\n--- Array de Carros ---");
        Carro[] garage = new Carro[2];
        garage[0] = new Carro("Ford", "Fiesta", 2020);
        garage[1] = new Carro("Honda", "Civic", 2022);

        for (Carro carro : garage) {
            System.out.println(carro);
        }
    }
}

// === CLASSE PRODUTO ===
class Produto {
    private String nome;
    private double preco;
    private int estoque;

    public Produto(String nome, double preco, int estoque) {
        this.nome = nome;
        this.preco = preco;
        this.estoque = estoque;
    }

    public String getNome() {
        return nome;
    }

    public double getPreco() {
        return preco;
    }

    public int getEstoque() {
        return estoque;
    }

    public void apresentar() {
        System.out.println("Produto: " + nome);
        System.out.println("Preço: R$ " + preco);
        System.out.println("Estoque disponível: " + estoque);
    }
}

// === CLASSE CARRO ===
class Carro {
    private String marca;
    private String modelo;
    private int ano;

    public Carro(String marca, String modelo, int ano) {
        this.marca = marca;
        this.modelo = modelo;
        this.ano = ano;
    }

    @Override
    public String toString() {
        return "Carro: " + marca + " " + modelo + " (" + ano + ")";
    }
}

/*
 * RESUMO DOS CONCEITOS APRENDIDOS:
 * ================================
 *
 * 1. Arrays de objetos vs arrays de primitivos:
 *    - Primitivos: int[] nums = {1, 2, 3}
 *    - Objetos: Produto[] prods = new Produto[3]
 *
 * 2. Inicialização:
 *    - Arrays de objetos começam com TODOS os elementos como null
 *    - Você deve criar cada objeto explicitamente
 *
 * 3. Acesso:
 *    - Use getters: produtos[0].getNome()
 *    - Chame métodos: produtos[0].apresentar()
 *
 * 4. Representação visual:
 *    ┌─────────┬─────────┬─────────┐
 *    │ null    │ null    │ null    │  ← Após criar array
 *    └─────────┴─────────┴─────────┘
 *
 *    ┌────────────┬────────────┬────────────┐
 *    │ Produto@1  │ Produto@2  │ Produto@3  │  ← Após atribuir objetos
 *    └────────────┴────────────┴────────────┘
 */