package poo.basico;

/**
 * EXEMPLO 3: Sistema de Jogo RPG - Classes e Objetos
 * 
 * Este exemplo demonstra:
 * - Classes com múltiplos métodos
 * - Interação entre objetos
 * - Métodos que modificam estado
 * - Referências entre objetos
 */
public class JogoRPGExemplo {
    public static void main(String[] args) {
        System.out.println("=== Sistema de Jogo RPG ===\n");

        // Criando personagens
        Personagem guerreiro = new Personagem("Thor", "Guerreiro", 100, 25, 15);
        Personagem mago = new Personagem("Merlin", "Mago", 80, 35, 10);
        Personagem arqueiro = new Personagem("Legolas", "Arqueiro", 90, 20, 20);

        // Exibindo status inicial
        System.out.println("--- Status dos Personagens ---");
        guerreiro.exibirStatus();
        mago.exibirStatus();
        arqueiro.exibirStatus();

        // Simulando batalha
        System.out.println("\n--- Batalha: Guerreiro vs Mago ---");
        guerreiro.atacar(mago);
        mago.atacar(guerreiro);
        guerreiro.usarPocao();
        mago.atacar(guerreiro);

        // Verificando status após batalha
        System.out.println("\n--- Status Após Batalha ---");
        guerreiro.exibirStatus();
        mago.exibirStatus();

        // Verificando se personagem está vivo
        System.out.println("\n--- Verificação de Vida ---");
        System.out.println(guerreiro.getNome() + " está vivo? " + guerreiro.isVivo());
        System.out.println(mago.getNome() + " está vivo? " + mago.isVivo());

        // Criando party
        System.out.println("\n--- Criando Party ---");
        Party party = new Party("Aventureros do Norte");
        party.adicionarPersonagem(guerreiro);
        party.adicionarPersonagem(mago);
        party.adicionarPersonagem(arqueiro);

        party.listarMembros();
        System.out.println("Poder total da party: " + party.calcularPoderTotal());
    }
}

// ===============================
// CLASSE: Personagem
// ===============================
class Personagem {
    private String nome;
    private String classe;
    private int vida;
    private int ataque;
    private int defesa;
    private int nivel;

    // Construtor
    public Personagem(String nome, String classe, int vida, int ataque, int defesa) {
        this.nome = nome;
        this.classe = classe;
        this.vida = vida;
        this.ataque = ataque;
        this.defesa = defesa;
        this.nivel = 1;
    }

    // Método de ataque
    public void atacar(Personagem alvo) {
        if (isVivo()) {
            int danoRecebido = calcularDano(alvo);
            alvo.receberDano(danoRecebido);
            System.out.println(nome + " atacou " + alvo.nome + " causando " + danoRecebido + " de dano!");
        } else {
            System.out.println(nome + " não pode atacar (morto)!");
        }
    }

    // Método para calcular dano
    private int calcularDano(Personagem alvo) {
        int dano = ataque - alvo.defesa / 2;
        if (dano < 1) {
            dano = 1; // Dano mínimo
        }
        return dano;
    }

    // Método para receber dano
    public void receberDano(int dano) {
        vida -= dano;
        if (vida <= 0) {
            vida = 0;
            System.out.println(nome + " foi derrotado!");
        }
    }

    // Método para usar poção
    public void usarPocao() {
        int cura = 20;
        vida += cura;
        System.out.println(nome + " usou poção e recuperou " + cura + " de vida!");
    }

    // Método para subir de nível
    public void subirNivel() {
        nivel++;
        ataque += 5;
        defesa += 3;
        vida += 10;
        System.out.println(nome + " subiu para o nível " + nivel + "!");
    }

    // Método para verificar se está vivo
    public boolean isVivo() {
        return vida > 0;
    }

    // Método para exibir status
    public void exibirStatus() {
        System.out.println("\n=== " + nome + " ===");
        System.out.println("Classe: " + classe);
        System.out.println("Nível: " + nivel);
        System.out.println("Vida: " + vida);
        System.out.println("Ataque: " + ataque);
        System.out.println("Defesa: " + defesa);
    }

    // Getters
    public String getNome() {
        return nome;
    }

    public int getVida() {
        return vida;
    }

    public int getNivel() {
        return nivel;
    }
}

// ===============================
// CLASSE: Party
// ===============================
class Party {
    private String nome;
    private Personagem[] membros;
    private int quantidadeMembros;

    // Construtor
    public Party(String nome) {
        this.nome = nome;
        this.membros = new Personagem[10]; // Máximo 10 membros
        this.quantidadeMembros = 0;
    }

    // Método para adicionar personagem
    public boolean adicionarPersonagem(Personagem personagem) {
        if (quantidadeMembros < membros.length) {
            membros[quantidadeMembros] = personagem;
            quantidadeMembros++;
            System.out.println(personagem.getNome() + " entrou na party!");
            return true;
        } else {
            System.out.println("Party cheia!");
            return false;
        }
    }

    // Método para listar membros
    public void listarMembros() {
        System.out.println("\n=== Party: " + nome + " ===");
        for (int i = 0; i < quantidadeMembros; i++) {
            System.out.println((i + 1) + ". " + membros[i].getNome() + 
                             " (Nível " + membros[i].getNivel() + ")");
        }
    }

    // Método para calcular poder total
    public int calcularPoderTotal() {
        int poderTotal = 0;
        for (int i = 0; i < quantidadeMembros; i++) {
            if (membros[i].isVivo()) {
                poderTotal += membros[i].getVida() + membros[i].getNivel() * 10;
            }
        }
        return poderTotal;
    }

    // Método para curar todos os membros
    public void curarTodos() {
        for (int i = 0; i < quantidadeMembros; i++) {
            if (membros[i].isVivo()) {
                membros[i].usarPocao();
            }
        }
    }
}
