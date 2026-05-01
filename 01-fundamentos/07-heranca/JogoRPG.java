/**
 * Exemplo: Jogo de RPG - Herança com cadeia de construtores
 *
 * Conceitos ensinados:
 * - Cadeia de herança (3 níveis)
 * - super() encadeado
 * - Métodos específicos por nível
 *
 * CENÁRIO: Personagens de RPG com especialização.
 * Personagem → Guerreiro / Mago → Paladino (Guerreiro + magia)
 */
public class JogoRPG {
    public static void main(String[] args) {
        System.out.println("=== JOGO DE RPG ===\n");

        // Criando personagens
        Guerreiro guerreiro = new Guerreiro("Aragorn", 100, 80, "Espada Longa");
        Mago mago = new Mago("Gandalf", 60, 150, "Cajado Arcano");
        Paladino paladino = new Paladino("Arthas", 90, 100, "Martelo Sagrado", "Luz Divina");
        Arqueiro arqueiro = new Arqueiro("Legolas", 70, 40, 50);

        // Exibindo fichas
        System.out.println("--- Fichas dos Personagens ---\n");
        Personagem[] grupo = { guerreiro, mago, paladino, arqueiro };
        for (Personagem p : grupo) {
            p.exibirFicha();
            System.out.println();
        }

        // Simulando combate
        System.out.println("--- Combate ---\n");
        for (Personagem p : grupo) {
            p.atacar();
        }

        // Habilidades especiais
        System.out.println("\n--- Habilidades Especiais ---");
        guerreiro.usarEscudo();
        mago.lancarFeitico("Bola de Fogo");
        paladino.curar();
        arqueiro.atirarFlecha();

        // Dano e cura
        System.out.println("\n--- Recebendo Dano ---");
        guerreiro.receberDano(30);
        mago.receberDano(40);

        System.out.println("\n--- Status após combate ---");
        for (Personagem p : grupo) {
            System.out.printf("  %-10s HP: %d/%d%n", p.getNome(), p.getHpAtual(), p.getHpMaximo());
        }
    }
}

// Nível 1: Classe Base
class Personagem {
    protected String nome;
    protected int hpMaximo;
    protected int hpAtual;
    protected int mana;
    protected String tipo;

    public Personagem(String nome, int hp, int mana) {
        this.nome = nome;
        this.hpMaximo = hp;
        this.hpAtual = hp;
        this.mana = mana;
        this.tipo = "Personagem";
        System.out.println("[Construtor Personagem] " + nome + " criado.");
    }

    public void atacar() {
        System.out.println("  ⚔️ " + nome + " ataca!");
    }

    public void receberDano(int dano) {
        hpAtual = Math.max(0, hpAtual - dano);
        System.out.println("  💥 " + nome + " recebeu " + dano + " de dano! HP: " + hpAtual + "/" + hpMaximo);
    }

    public void exibirFicha() {
        System.out.println("  ┌── " + tipo + " ──");
        System.out.println("  │ Nome: " + nome);
        System.out.println("  │ HP: " + hpAtual + "/" + hpMaximo);
        System.out.println("  │ Mana: " + mana);
    }

    public String getNome() { return nome; }
    public int getHpAtual() { return hpAtual; }
    public int getHpMaximo() { return hpMaximo; }
}

// Nível 2: Guerreiro
class Guerreiro extends Personagem {
    protected String arma;

    public Guerreiro(String nome, int hp, int mana, String arma) {
        super(nome, hp, mana);    // Chama construtor de Personagem
        this.arma = arma;
        this.tipo = "Guerreiro";
        System.out.println("[Construtor Guerreiro] Arma: " + arma);
    }

    @Override
    public void atacar() {
        System.out.println("  ⚔️ " + nome + " ataca com " + arma + "!");
    }

    public void usarEscudo() {
        System.out.println("  🛡️ " + nome + " levanta o escudo!");
    }

    @Override
    public void exibirFicha() {
        super.exibirFicha();
        System.out.println("  │ Arma: " + arma);
        System.out.println("  └──────────");
    }
}

// Nível 2: Mago
class Mago extends Personagem {
    private String cajado;

    public Mago(String nome, int hp, int mana, String cajado) {
        super(nome, hp, mana);
        this.cajado = cajado;
        this.tipo = "Mago";
    }

    @Override
    public void atacar() {
        System.out.println("  🔮 " + nome + " lança magia com " + cajado + "!");
    }

    public void lancarFeitico(String feitico) {
        if (mana >= 20) {
            mana -= 20;
            System.out.println("  ✨ " + nome + " lançou " + feitico + "! (Mana restante: " + mana + ")");
        } else {
            System.out.println("  ✘ Mana insuficiente!");
        }
    }

    @Override
    public void exibirFicha() {
        super.exibirFicha();
        System.out.println("  │ Cajado: " + cajado);
        System.out.println("  └──────────");
    }
}

// Nível 3: Paladino herda de Guerreiro (herança multinível)
class Paladino extends Guerreiro {
    private String magiaSagrada;

    public Paladino(String nome, int hp, int mana, String arma, String magia) {
        super(nome, hp, mana, arma);  // Chama construtor de Guerreiro → que chama Personagem
        this.magiaSagrada = magia;
        this.tipo = "Paladino";
        System.out.println("[Construtor Paladino] Magia: " + magia);
    }

    @Override
    public void atacar() {
        System.out.println("  ⚔️✨ " + nome + " ataca com " + arma + " e " + magiaSagrada + "!");
    }

    public void curar() {
        if (mana >= 30) {
            mana -= 30;
            int cura = 25;
            hpAtual = Math.min(hpMaximo, hpAtual + cura);
            System.out.println("  💚 " + nome + " se curou em " + cura + " HP!");
        } else {
            System.out.println("  ✘ Mana insuficiente para curar!");
        }
    }
}

// Nível 2: Arqueiro
class Arqueiro extends Personagem {
    private int flechas;

    public Arqueiro(String nome, int hp, int mana, int flechas) {
        super(nome, hp, mana);
        this.flechas = flechas;
        this.tipo = "Arqueiro";
    }

    @Override
    public void atacar() {
        System.out.println("  🏹 " + nome + " atira uma flecha!");
    }

    public void atirarFlecha() {
        if (flechas > 0) {
            flechas--;
            System.out.println("  🏹 " + nome + " atirou! Flechas restantes: " + flechas);
        } else {
            System.out.println("  ✘ Sem flechas!");
        }
    }
}
