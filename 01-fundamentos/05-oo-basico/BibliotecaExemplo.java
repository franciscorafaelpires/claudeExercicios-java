package poo.basico;

/**
 * EXEMPLO 2: Sistema de Biblioteca - Classes e Objetos
 * 
 * Este exemplo demonstra:
 * - Múltiplas classes relacionadas
 * - Composição de objetos
 * - Métodos que retornam objetos
 * - Arrays de objetos
 */
public class BibliotecaExemplo {
    public static void main(String[] args) {
        System.out.println("=== Sistema de Biblioteca ===\n");

        // Criando livros
        Livro livro1 = new Livro("Java Efetivo", "Joshua Bloch", 2008, 45.90);
        Livro livro2 = new Livro("Clean Code", "Robert C. Martin", 2008, 59.90);
        Livro livro3 = new Livro("Design Patterns", "Gang of Four", 1994, 79.90);

        // Exibindo informações
        System.out.println("--- Catálogo da Biblioteca ---");
        livro1.exibirInfo();
        livro2.exibirInfo();
        livro3.exibirInfo();

        // Criando biblioteca
        Biblioteca biblioteca = new Biblioteca("Biblioteca Central", 100);

        // Adicionando livros
        biblioteca.adicionarLivro(livro1);
        biblioteca.adicionarLivro(livro2);
        biblioteca.adicionarLivro(livro3);

        // Buscando livro por título
        System.out.println("\n--- Busca por Título ---");
        Livro encontrado = biblioteca.buscarLivro("Clean Code");
        if (encontrado != null) {
            System.out.println("Livro encontrado: " + encontrado.getTitulo());
        }

        // Listando todos os livros
        System.out.println("\n--- Todos os Livros ---");
        biblioteca.listarLivros();

        // Calculando valor total do acervo
        System.out.println("\n--- Valor do Acervo ---");
        System.out.println("Valor total: R$ " + biblioteca.calcularValorAcervo());
    }
}

// ===============================
// CLASSE: Livro
// ===============================
class Livro {
    private String titulo;
    private String autor;
    private int anoPublicacao;
    private double preco;

    // Construtor
    public Livro(String titulo, String autor, int anoPublicacao, double preco) {
        this.titulo = titulo;
        this.autor = autor;
        this.anoPublicacao = anoPublicacao;
        this.preco = preco;
    }

    // Métodos de acesso (Getters)
    public String getTitulo() {
        return titulo;
    }

    public String getAutor() {
        return autor;
    }

    public int getAnoPublicacao() {
        return anoPublicacao;
    }

    public double getPreco() {
        return preco;
    }

    // Método de negócio
    public void exibirInfo() {
        System.out.println("Título: " + titulo);
        System.out.println("Autor: " + autor);
        System.out.println("Ano: " + anoPublicacao);
        System.out.println("Preço: R$ " + preco);
        System.out.println();
    }

    // Método para verificar se é antigo
    public boolean isAntigo() {
        return anoPublicacao < 2000;
    }
}

// ===============================
// CLASSE: Biblioteca
// ===============================
class Biblioteca {
    private String nome;
    private int capacidadeMaxima;
    private Livro[] acervo;
    private int quantidadeLivros;

    // Construtor
    public Biblioteca(String nome, int capacidadeMaxima) {
        this.nome = nome;
        this.capacidadeMaxima = capacidadeMaxima;
        this.acervo = new Livro[capacidadeMaxima];
        this.quantidadeLivros = 0;
    }

    // Método para adicionar livro
    public boolean adicionarLivro(Livro livro) {
        if (quantidadeLivros < capacidadeMaxima) {
            acervo[quantidadeLivros] = livro;
            quantidadeLivros++;
            System.out.println("Livro '" + livro.getTitulo() + "' adicionado!");
            return true;
        } else {
            System.out.println("Biblioteca cheia!");
            return false;
        }
    }

    // Método para buscar livro por título
    public Livro buscarLivro(String titulo) {
        for (int i = 0; i < quantidadeLivros; i++) {
            if (acervo[i].getTitulo().equalsIgnoreCase(titulo)) {
                return acervo[i];
            }
        }
        System.out.println("Livro não encontrado!");
        return null;
    }

    // Método para listar todos os livros
    public void listarLivros() {
        System.out.println("=== Acervo da " + nome + " ===");
        for (int i = 0; i < quantidadeLivros; i++) {
            System.out.println((i + 1) + ". " + acervo[i].getTitulo() + " - " + acervo[i].getAutor());
        }
    }

    // Método para calcular valor total do acervo
    public double calcularValorAcervo() {
        double total = 0;
        for (int i = 0; i < quantidadeLivros; i++) {
            total += acervo[i].getPreco();
        }
        return total;
    }

    // Método para contar livros antigos
    public int contarLivrosAntigos() {
        int count = 0;
        for (int i = 0; i < quantidadeLivros; i++) {
            if (acervo[i].isAntigo()) {
                count++;
            }
        }
        return count;
    }

    // Getters
    public String getNome() {
        return nome;
    }

    public int getQuantidadeLivros() {
        return quantidadeLivros;
    }
}
