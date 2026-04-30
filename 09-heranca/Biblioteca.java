/**
 * Exercicio: Composicao - Sistema de Biblioteca
 *
 * CONCEITOS APRENDIDOS:
 * - O que e Composicao (TEM UM)
 * - Diferenca entre Heranca e Composicao
 * - Como criar classes que contem outras classes como atributos
 * - Relacionamentos entre objetos
 *
 * O QUE E COMPOSICAO?
 * Composicao e quando uma classe TEM (contem) objetos de outras classes.
 * E diferente de Heranca - "TEM UM" em vez de "E UM".
 *
 * EXEMPLO:
 * - Carro TEM UM Motor (composicao)
 * - Biblioteca TEM LIVROS (composicao)
 * - Livro TEM UM Autor (composicao)
 *
 * COMPOSICAO VS HERANCA:
 * - Heranca: "E UM" (Cachorro E UM Animal)
 * - Composicao: "TEM UM" (Carro TEM UM Motor)
 *
 * QUANDO USAR COMPOSICAO?
 * - Quando voce quer reutilizar codigo mas a relacao nao e "E UM"
 * - Quando a classe pai nao deve saber sobre as subclasses
 * - Quando voce quer mais flexibilidade
 *
 * INSTRUCOES:
 * 1. Compile: javac Biblioteca.java
 * 2. Execute: java Biblioteca
 */

import java.util.ArrayList;
import java.util.List;

// ================================================
// CLASSE: Autor (componente)
// Esta classe representa um autor de livros
// ================================================
class Autor {
    private String nome;
    private String nacionalidade;
    private int anoNascimento;

    public Autor(String nome, String nacionalidade, int anoNascimento) {
        this.nome = nome;
        this.nacionalidade = nacionalidade;
        this.anoNascimento = anoNascimento;
    }

    public String getNome() { return nome; }
    public String getNacionalidade() { return nacionalidade; }
    public int getAnoNascimento() { return anoNascimento; }

    public int calcularIdade() {
        return 2024 - anoNascimento;
    }

    public String toString() {
        return nome + " (" + nacionalidade + ", " + anoNascimento + ")";
    }
}

// ================================================
// CLASSE: Livro (possui um Autor)
// Composicao: Livro TEM UM Autor
// ================================================
class Livro {
    private String titulo;
    private Autor autor;  // Composicao!
    private int anoPublicacao;
    private int numPaginas;
    private boolean disponivel;

    public Livro(String titulo, Autor autor, int anoPublicacao, int numPaginas) {
        this.titulo = titulo;
        this.autor = autor;
        this.anoPublicacao = anoPublicacao;
        this.numPaginas = numPaginas;
        this.disponivel = true;
    }

    public void emprestar() {
        if (disponivel) {
            disponivel = false;
            System.out.println("Livro \"" + titulo + "\" emprestado!");
        } else {
            System.out.println("Livro ja esta emprestado!");
        }
    }

    public void devolver() {
        disponivel = true;
        System.out.println("Livro \"" + titulo + "\" devolvido!");
    }

    public boolean isDisponivel() { return disponivel; }
    public String getTitulo() { return titulo; }
    public Autor getAutor() { return autor; }
    public int getAnoPublicacao() { return anoPublicacao; }

    public boolean isClassico() {
        return (2024 - anoPublicacao) > 50;
    }

    public String toString() {
        return titulo + " | " + autor.getNome() + " | " +
            anoPublicacao + " | " + (disponivel ? "Disponivel" : "Emprestado");
    }
}

// ================================================
// CLASSE: Biblioteca (possui Livros)
// Composicao: Biblioteca TEM LIVROS
// ================================================
class Biblioteca {
    private String nome;
    private List<Livro> livros;
    private String endereco;

    public Biblioteca(String nome, String endereco) {
        this.nome = nome;
        this.endereco = endereco;
        this.livros = new ArrayList<>();
    }

    public void adicionarLivro(Livro livro) {
        livros.add(livro);
        System.out.println("Livro adicionado: \"" + livro.getTitulo() + "\"");
    }

    public void listarLivros() {
        System.out.println("\n=== " + nome + " ===");
        System.out.println("Endereco: " + endereco);
        System.out.println("Total de livros: " + livros.size());
        System.out.println("----------------------------");
        for (Livro livro : livros) {
            System.out.println(livro);
        }
    }

    public void listarDisponiveis() {
        System.out.println("\n=== Livros Disponiveis ===");
        for (Livro livro : livros) {
            if (livro.isDisponivel()) {
                System.out.println(livro.getTitulo() + " - " + livro.getAutor());
            }
        }
    }

    public void listarClassicos() {
        System.out.println("\n=== Livros Classicos ===");
        for (Livro livro : livros) {
            if (livro.isClassico()) {
                System.out.println(livro.getTitulo() + " (" + livro.getAnoPublicacao() + ")");
            }
        }
    }

    public void buscarPorAutor(String nomeAutor) {
        System.out.println("\n=== Livros de " + nomeAutor + " ===");
        for (Livro livro : livros) {
            if (livro.getAutor().getNome().toLowerCase().contains(nomeAutor.toLowerCase())) {
                System.out.println(livro.getTitulo() + " (" + livro.getAnoPublicacao() + ")");
            }
        }
    }

    public int getTotalLivros() {
        return livros.size();
    }

    public int getTotalDisponiveis() {
        int count = 0;
        for (Livro livro : livros) {
            if (livro.isDisponivel()) count++;
        }
        return count;
    }
}

// ================================================
// CLASSE DE TESTE
// ================================================
class TesteBiblioteca {
    public static void main(String[] args) {
        System.out.println("=== Sistema de Biblioteca ===\n");

        // ================================================
        // CRIANDO AUTORES
        // ================================================
        System.out.println("--- Criando Autores ---");
        Autor machado = new Autor("Machado de Assis", "Brasileira", 1839);
        Autor rowling = new Autor("J.K. Rowling", "Britanica", 1965);
        Autor tolkien = new Autor("J.R.R. Tolkien", "Britanico", 1892);
        Autor martins = new Autor("Rita Martins", "Brasileira", 1970);

        System.out.println("Autores criados:");
        System.out.println("  - " + machado);
        System.out.println("  - " + rowling);
        System.out.println("  - " + tolkien);

        // ================================================
        // CRIANDO LIVROS (que contem autores)
        // ================================================
        System.out.println("\n--- Criando Livros ---");
        Livro domCasmurro = new Livro("Dom Casmurro", machado, 1899, 256);
        Livro harryPotter = new Livro("Harry Potter e a Pedra Filosofal", rowling, 1997, 320);
        Livro senhorAneis = new Livro("O Senhor dos Aneis", tolkien, 1954, 1178);
        Livro hobbit = new Livro("O Hobbit", tolkien, 1937, 310);
        Livro poemos = new Livro("Poemas de Amor", martins, 2010, 80);

        // ================================================
        // CRIANDO BIBLIOTECA (que contem livros)
        // ================================================
        Biblioteca biblioteca = new Biblioteca(
            "Biblioteca Central de Sao Paulo",
            "Rua Example, 123 - Centro"
        );

        // Adicionando livros
        biblioteca.adicionarLivro(domCasmurro);
        biblioteca.adicionarLivro(harryPotter);
        biblioteca.adicionarLivro(senhorAneis);
        biblioteca.adicionarLivro(hobbit);
        biblioteca.adicionarLivro(poemos);

        // ================================================
        // USANDO O SISTEMA
        // ================================================
        biblioteca.listarLivros();

        // Emprestando livros
        System.out.println("\n--- Emprestando Livros ---");
        harryPotter.emprestar();
        senhorAneis.emprestar();
        domCasmurro.emprestar();

        // Listando disponiveis
        biblioteca.listarDisponiveis();

        // Listando classicos
        biblioteca.listarClassicos();

        // Buscando por autor
        biblioteca.buscarPorAutor("Tolkien");

        // Devolvendo livro
        System.out.println("\n--- Devolvendo Livro ---");
        harryPotter.devolver();

        biblioteca.listarDisponiveis();

        // ================================================
        // ESTATISTICAS
        // ================================================
        System.out.println("\n=== Estatisticas ===");
        System.out.println("Total de livros: " + biblioteca.getTotalLivros());
        System.out.println("Livros disponiveis: " + biblioteca.getTotalDisponiveis());
        System.out.println("Livros emprestados: " +
            (biblioteca.getTotalLivros() - biblioteca.getTotalDisponiveis()));
    }
}
