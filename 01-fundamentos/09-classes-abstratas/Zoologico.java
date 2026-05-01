/**
 * Exemplo: Animais do Zoológico - Abstrato vs Concreto
 *
 * Conceitos ensinados:
 * - Quando usar classe abstrata (quando "a classe base não faz sentido sozinha")
 * - Métodos abstratos OBRIGATÓRIOS vs concretos OPCIONAIS
 * - Hierarquia com vários níveis de abstração
 *
 * CENÁRIO: Zoológico com diferentes espécies de animais.
 */
public class Zoologico {
    public static void main(String[] args) {
        System.out.println("=== ZOOLÓGICO ===\n");

        // Criando animais
        AnimalZoo[] animais = {
            new Leao("Simba", 5, 180.0),
            new Pinguim("Pingu", 3, true),
            new Papagaio("Louro", 10, new String[]{"Olá!", "Quer biscoito?", "Louro bonito!"}),
            new Cobra("Kaa", 7, true),
            new Leao("Nala", 4, 150.0)
        };

        // Todas as ações polimórficas
        System.out.println("--- Animais do Zoo ---\n");
        for (AnimalZoo a : animais) {
            System.out.println("  🏷️ " + a.getNome() + " (" + a.getEspecie() + ")");
            a.comer();        // Abstrato: cada animal come diferente
            a.emitirSom();    // Abstrato: cada animal faz som diferente
            a.dormir();       // CONCRETO: todos dormem igual (herdado)
            System.out.println();
        }

        // Contagem por habitat
        System.out.println("--- Habitats ---");
        for (AnimalZoo a : animais) {
            System.out.printf("  %-10s → %s%n", a.getNome(), a.getHabitat());
        }
    }
}

/**
 * CLASSE ABSTRATA: AnimalZoo
 * Um "animal genérico" não existe no mundo real → logo, é abstrato!
 */
abstract class AnimalZoo {
    protected String nome;
    protected int idade;

    public AnimalZoo(String nome, int idade) {
        this.nome = nome;
        this.idade = idade;
    }

    // ABSTRATOS: cada espécie DEVE implementar
    public abstract void comer();
    public abstract void emitirSom();
    public abstract String getEspecie();
    public abstract String getHabitat();

    // CONCRETO: todos os animais dormem da mesma forma
    public void dormir() {
        System.out.println("    💤 " + nome + " está dormindo... Zzz");
    }

    public String getNome() { return nome; }
    public int getIdade() { return idade; }
}

// Implementações concretas

class Leao extends AnimalZoo {
    private double pesoKg;

    public Leao(String nome, int idade, double peso) {
        super(nome, idade);
        this.pesoKg = peso;
    }

    @Override
    public void comer() {
        System.out.println("    🥩 " + nome + " come carne crua! (" + pesoKg + "kg de pura força)");
    }

    @Override
    public void emitirSom() {
        System.out.println("    🦁 " + nome + ": ROARRRRR!");
    }

    @Override
    public String getEspecie() { return "Leão"; }

    @Override
    public String getHabitat() { return "Savana"; }
}

class Pinguim extends AnimalZoo {
    private boolean nada;

    public Pinguim(String nome, int idade, boolean nada) {
        super(nome, idade);
        this.nada = nada;
    }

    @Override
    public void comer() {
        System.out.println("    🐟 " + nome + " come peixe fresco!");
    }

    @Override
    public void emitirSom() {
        System.out.println("    🐧 " + nome + ": Squaak squaak!");
    }

    @Override
    public String getEspecie() { return "Pinguim"; }

    @Override
    public String getHabitat() { return "Antártica (recinto refrigerado)"; }
}

class Papagaio extends AnimalZoo {
    private String[] frases;

    public Papagaio(String nome, int idade, String[] frases) {
        super(nome, idade);
        this.frases = frases;
    }

    @Override
    public void comer() {
        System.out.println("    🌰 " + nome + " come sementes e frutas!");
    }

    @Override
    public void emitirSom() {
        int idx = (int)(Math.random() * frases.length);
        System.out.println("    🦜 " + nome + " diz: \"" + frases[idx] + "\"");
    }

    @Override
    public String getEspecie() { return "Papagaio"; }

    @Override
    public String getHabitat() { return "Floresta Tropical"; }
}

class Cobra extends AnimalZoo {
    private boolean venenosa;

    public Cobra(String nome, int idade, boolean venenosa) {
        super(nome, idade);
        this.venenosa = venenosa;
    }

    @Override
    public void comer() {
        System.out.println("    🐭 " + nome + " engole presa inteira!" +
                (venenosa ? " (venenosa! ⚠️)" : ""));
    }

    @Override
    public void emitirSom() {
        System.out.println("    🐍 " + nome + ": Ssssssss!");
    }

    @Override
    public String getEspecie() { return "Cobra" + (venenosa ? " (venenosa)" : ""); }

    @Override
    public String getHabitat() { return "Terrário controlado"; }
}
