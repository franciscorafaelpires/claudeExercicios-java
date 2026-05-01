/**
 * Exemplo: Perfil de Rede Social - Modificadores de acesso
 *
 * Conceitos ensinados:
 * - Diferença entre public, private e protected
 * - Campos somente-leitura (getter sem setter)
 * - Dados derivados/calculados
 *
 * CENÁRIO: Perfil de rede social com dados públicos e privados.
 */
public class PerfilRedeSocial {
    public static void main(String[] args) {
        System.out.println("=== PERFIL DE REDE SOCIAL ===\n");

        // Criando perfil
        Perfil perfil = new Perfil("francisco_dev", "Francisco Pires", "francisco@email.com");

        // Dados públicos (qualquer um pode ver)
        System.out.println("--- Dados Públicos ---");
        System.out.println("Username: " + perfil.getUsername());
        System.out.println("Nome: " + perfil.getNomeExibicao());
        System.out.println("Seguidores: " + perfil.getSeguidores());
        System.out.println("Seguindo: " + perfil.getSeguindo());

        // Dados privados (só o dono)
        System.out.println("\n--- Dados Privados ---");
        System.out.println("Email: " + perfil.getEmail());
        // perfil.email -> ERRO! É private.

        // Interações
        System.out.println("\n--- Interações ---");
        perfil.receberSeguidor();
        perfil.receberSeguidor();
        perfil.receberSeguidor();
        perfil.seguirAlguem();
        perfil.seguirAlguem();

        // Publicando posts
        perfil.publicar("Meu primeiro post! 🎉");
        perfil.publicar("Estudando Java com encapsulamento!");
        perfil.publicar("OOP é muito legal!");

        System.out.println("\n--- Perfil Atualizado ---");
        perfil.exibirPerfil();

        // Atualizando bio com validação
        System.out.println("\n--- Atualizando bio ---");
        perfil.setBio("Desenvolvedor Java | Estudante");
        System.out.println("Bio: " + perfil.getBio());

        // Bio muito longa
        perfil.setBio("x".repeat(200)); // Recusada!
    }
}

class Perfil {
    // PRIVATE: Dados sensíveis, nunca expostos diretamente
    private String email;
    private String senhaHash;

    // PRIVATE com GETTER: Dados visíveis mas não editáveis externamente
    private final String username;  // Imutável!
    private String nomeExibicao;
    private String bio;
    private int seguidores;
    private int seguindo;
    private String[] posts;
    private int totalPosts;

    public Perfil(String username, String nomeExibicao, String email) {
        this.username = username;
        this.nomeExibicao = nomeExibicao;
        this.email = email;
        this.bio = "";
        this.seguidores = 0;
        this.seguindo = 0;
        this.posts = new String[100];
        this.totalPosts = 0;
    }

    // ===== SETTERS COM VALIDAÇÃO =====

    public void setNomeExibicao(String nome) {
        if (nome != null && nome.length() >= 2 && nome.length() <= 50) {
            this.nomeExibicao = nome;
        } else {
            System.out.println("  ✘ Nome deve ter entre 2 e 50 caracteres.");
        }
    }

    public void setBio(String bio) {
        if (bio != null && bio.length() <= 150) {
            this.bio = bio;
            System.out.println("  ✔ Bio atualizada!");
        } else {
            System.out.println("  ✘ Bio deve ter no máximo 150 caracteres.");
        }
    }

    // ===== MÉTODOS DE NEGÓCIO =====

    public void receberSeguidor() {
        seguidores++;
    }

    public void seguirAlguem() {
        seguindo++;
    }

    public void publicar(String texto) {
        if (texto != null && !texto.isEmpty() && totalPosts < 100) {
            posts[totalPosts] = texto;
            totalPosts++;
            System.out.println("  📝 Post publicado: \"" + texto + "\"");
        }
    }

    public void exibirPerfil() {
        System.out.println("┌─────────────────────────────────────┐");
        System.out.println("  @" + username);
        System.out.println("  " + nomeExibicao);
        if (!bio.isEmpty()) System.out.println("  📋 " + bio);
        System.out.println("  " + seguidores + " seguidores | " + seguindo + " seguindo | " + totalPosts + " posts");
        System.out.println("├─────────────────────────────────────┤");
        int inicio = Math.max(0, totalPosts - 3);
        for (int i = inicio; i < totalPosts; i++) {
            System.out.println("  💬 " + posts[i]);
        }
        System.out.println("└─────────────────────────────────────┘");
    }

    // ===== GETTERS =====
    public String getUsername() { return username; }
    public String getNomeExibicao() { return nomeExibicao; }
    public String getEmail() { return email; }
    public String getBio() { return bio; }
    public int getSeguidores() { return seguidores; }
    public int getSeguindo() { return seguindo; }
    public int getTotalPosts() { return totalPosts; }
    // OBS: não existe getSenhaHash()! Segurança!
}
