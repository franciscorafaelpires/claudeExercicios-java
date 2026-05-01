/**
 * Exemplo: Playlist de Música - Arrays de objetos e métodos utilitários
 *
 * Conceitos ensinados:
 * - Arrays de objetos (lista de músicas)
 * - Métodos que buscam, filtram e ordenam
 * - Enum simples (simulado com constantes String)
 * - toString() personalizado
 *
 * CENÁRIO: Uma playlist de músicas com funcionalidades de busca e ordenação.
 */
public class PlaylistMusica {
    public static void main(String[] args) {
        System.out.println("=== PLAYLIST DE MÚSICAS ===\n");

        // Criando músicas
        Musica m1 = new Musica("Bohemian Rhapsody", "Queen", 354, "Rock");
        Musica m2 = new Musica("Billie Jean", "Michael Jackson", 294, "Pop");
        Musica m3 = new Musica("Smells Like Teen Spirit", "Nirvana", 301, "Rock");
        Musica m4 = new Musica("Imagine", "John Lennon", 183, "Pop");
        Musica m5 = new Musica("Hotel California", "Eagles", 391, "Rock");

        // Criando playlist
        Playlist playlist = new Playlist("Clássicos");
        playlist.adicionar(m1);
        playlist.adicionar(m2);
        playlist.adicionar(m3);
        playlist.adicionar(m4);
        playlist.adicionar(m5);

        // Exibindo
        System.out.println("--- Playlist Completa ---");
        playlist.exibir();

        // Buscando
        System.out.println("\n--- Buscando por gênero: Rock ---");
        playlist.buscarPorGenero("Rock");

        // Duração total
        System.out.println("\n--- Duração total ---");
        System.out.println("Total: " + playlist.duracaoTotalFormatada());

        // Música mais longa
        System.out.println("\n--- Música mais longa ---");
        Musica maisLonga = playlist.musicaMaisLonga();
        if (maisLonga != null) {
            System.out.println(maisLonga);
        }
    }
}

class Musica {
    private String titulo;
    private String artista;
    private int duracaoSegundos;
    private String genero;

    public Musica(String titulo, String artista, int duracaoSegundos, String genero) {
        this.titulo = titulo;
        this.artista = artista;
        this.duracaoSegundos = duracaoSegundos;
        this.genero = genero;
    }

    public String getDuracaoFormatada() {
        int min = duracaoSegundos / 60;
        int seg = duracaoSegundos % 60;
        return String.format("%d:%02d", min, seg);
    }

    public String getTitulo() { return titulo; }
    public String getArtista() { return artista; }
    public int getDuracaoSegundos() { return duracaoSegundos; }
    public String getGenero() { return genero; }

    public String toString() {
        return String.format("🎵 %-25s | %-20s | %s | %s",
                titulo, artista, getDuracaoFormatada(), genero);
    }
}

class Playlist {
    private String nome;
    private Musica[] musicas;
    private int total;

    public Playlist(String nome) {
        this.nome = nome;
        this.musicas = new Musica[50];
        this.total = 0;
    }

    public void adicionar(Musica m) {
        if (total < 50) {
            musicas[total] = m;
            total++;
        }
    }

    public void exibir() {
        System.out.println("🎧 Playlist: " + nome + " (" + total + " músicas)");
        System.out.println("─".repeat(80));
        for (int i = 0; i < total; i++) {
            System.out.println((i + 1) + ". " + musicas[i]);
        }
    }

    public void buscarPorGenero(String genero) {
        for (int i = 0; i < total; i++) {
            if (musicas[i].getGenero().equalsIgnoreCase(genero)) {
                System.out.println("  " + musicas[i]);
            }
        }
    }

    public Musica musicaMaisLonga() {
        if (total == 0) return null;
        Musica maior = musicas[0];
        for (int i = 1; i < total; i++) {
            if (musicas[i].getDuracaoSegundos() > maior.getDuracaoSegundos()) {
                maior = musicas[i];
            }
        }
        return maior;
    }

    public String duracaoTotalFormatada() {
        int totalSeg = 0;
        for (int i = 0; i < total; i++) {
            totalSeg += musicas[i].getDuracaoSegundos();
        }
        int h = totalSeg / 3600;
        int m = (totalSeg % 3600) / 60;
        int s = totalSeg % 60;
        return String.format("%dh %dmin %ds", h, m, s);
    }
}
