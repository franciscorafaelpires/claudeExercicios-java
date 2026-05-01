/**
 * Exemplo: Sistema de Mídias - Herança e reutilização de código
 *
 * Conceitos ensinados:
 * - Reutilização de código pela herança
 * - Métodos herdados vs sobrescritos
 * - super.metodo() para chamar versão do pai
 *
 * CENÁRIO: Biblioteca digital com filmes, músicas e podcasts.
 */
public class SistemaMidias {
    public static void main(String[] args) {
        System.out.println("=== BIBLIOTECA DIGITAL ===\n");

        // Criando mídias
        Filme filme = new Filme("Interestelar", 169, "Christopher Nolan", "Ficção Científica");
        MusicaMidia musica = new MusicaMidia("Bohemian Rhapsody", 6, "Queen", "Freddie Mercury");
        Podcast podcast = new Podcast("Dev sem Fronteiras", 45, "João Dev", 42);

        // Exibindo detalhes (cada um mostra diferente)
        Midia[] biblioteca = { filme, musica, podcast };

        System.out.println("--- Catálogo ---\n");
        for (Midia m : biblioteca) {
            m.exibirDetalhes();
            System.out.println();
        }

        // Reproduzindo todas
        System.out.println("--- Reproduzindo ---\n");
        for (Midia m : biblioteca) {
            m.reproduzir();
        }

        // Interações específicas
        System.out.println("\n--- Ações Específicas ---");
        filme.exibirTrailer();
        musica.adicionarFavoritos();
        podcast.pularIntro();

        // Avaliando
        System.out.println("\n--- Avaliações ---");
        filme.avaliar(5);
        musica.avaliar(4);
        podcast.avaliar(5);
        filme.avaliar(4);
        filme.avaliar(3);

        System.out.println("\n--- Médias ---");
        for (Midia m : biblioteca) {
            System.out.printf("  %-25s ⭐ %.1f (%d avaliações)%n",
                    m.getTitulo(), m.getMediaAvaliacoes(), m.getTotalAvaliacoes());
        }
    }
}

// Classe Base
class Midia {
    protected String titulo;
    protected int duracaoMinutos;
    protected int[] avaliacoes;
    protected int totalAvaliacoes;

    public Midia(String titulo, int duracaoMinutos) {
        this.titulo = titulo;
        this.duracaoMinutos = duracaoMinutos;
        this.avaliacoes = new int[100];
        this.totalAvaliacoes = 0;
    }

    public void reproduzir() {
        System.out.println("  ▶ Reproduzindo: " + titulo + " (" + duracaoMinutos + " min)");
    }

    public void exibirDetalhes() {
        System.out.println("  📀 " + titulo);
        System.out.println("     Duração: " + duracaoMinutos + " min");
    }

    public void avaliar(int nota) {
        if (nota >= 1 && nota <= 5 && totalAvaliacoes < 100) {
            avaliacoes[totalAvaliacoes] = nota;
            totalAvaliacoes++;
            System.out.println("  ⭐ " + titulo + " recebeu nota " + nota);
        }
    }

    public double getMediaAvaliacoes() {
        if (totalAvaliacoes == 0) return 0;
        double soma = 0;
        for (int i = 0; i < totalAvaliacoes; i++) soma += avaliacoes[i];
        return soma / totalAvaliacoes;
    }

    public String getTitulo() { return titulo; }
    public int getTotalAvaliacoes() { return totalAvaliacoes; }
}

// Classe Filme
class Filme extends Midia {
    private String diretor;
    private String genero;

    public Filme(String titulo, int duracao, String diretor, String genero) {
        super(titulo, duracao);
        this.diretor = diretor;
        this.genero = genero;
    }

    @Override
    public void reproduzir() {
        System.out.println("  🎬 Reproduzindo filme: " + titulo + " (Dir: " + diretor + ")");
    }

    @Override
    public void exibirDetalhes() {
        super.exibirDetalhes();  // Chama a versão do pai primeiro!
        System.out.println("     Diretor: " + diretor);
        System.out.println("     Gênero: " + genero);
    }

    public void exibirTrailer() {
        System.out.println("  🎥 Exibindo trailer de " + titulo + "...");
    }
}

// Classe Musica (renomeada para MusicaMidia para não conflitar)
class MusicaMidia extends Midia {
    private String banda;
    private String vocalista;

    public MusicaMidia(String titulo, int duracao, String banda, String vocalista) {
        super(titulo, duracao);
        this.banda = banda;
        this.vocalista = vocalista;
    }

    @Override
    public void reproduzir() {
        System.out.println("  🎵 Tocando: " + titulo + " - " + banda);
    }

    @Override
    public void exibirDetalhes() {
        super.exibirDetalhes();
        System.out.println("     Banda: " + banda);
        System.out.println("     Vocalista: " + vocalista);
    }

    public void adicionarFavoritos() {
        System.out.println("  ❤️ " + titulo + " adicionada aos favoritos!");
    }
}

// Classe Podcast
class Podcast extends Midia {
    private String apresentador;
    private int episodio;

    public Podcast(String titulo, int duracao, String apresentador, int episodio) {
        super(titulo, duracao);
        this.apresentador = apresentador;
        this.episodio = episodio;
    }

    @Override
    public void reproduzir() {
        System.out.println("  🎙️ Reproduzindo podcast: " + titulo + " - Ep. " + episodio);
    }

    @Override
    public void exibirDetalhes() {
        super.exibirDetalhes();
        System.out.println("     Apresentador: " + apresentador);
        System.out.println("     Episódio: " + episodio);
    }

    public void pularIntro() {
        System.out.println("  ⏩ Pulando intro de " + titulo + "...");
    }
}
