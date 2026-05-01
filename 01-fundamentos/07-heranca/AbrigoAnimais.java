/**
 * Exemplo: Pets e Adoção - Herança com instanceof e casting
 *
 * Conceitos ensinados:
 * - instanceof para verificar tipo em tempo de execução
 * - Casting (downcast) seguro
 * - Por que nem sempre podemos acessar métodos da subclasse
 *
 * CENÁRIO: Abrigo de animais que precisa tratar diferentes espécies.
 */
public class AbrigoAnimais {
    public static void main(String[] args) {
        System.out.println("=== ABRIGO DE ANIMAIS ===\n");

        // Array de animais (todos tratados como AnimalAbrigo)
        AnimalAbrigo[] abrigo = new AnimalAbrigo[5];
        abrigo[0] = new CachorroAbrigo("Rex", 3, "Labrador");
        abrigo[1] = new GatoAbrigo("Mia", 2, true);
        abrigo[2] = new CachorroAbrigo("Thor", 5, "Pastor Alemão");
        abrigo[3] = new PassaroAbrigo("Blu", 1, "Arara", true);
        abrigo[4] = new GatoAbrigo("Garfield", 4, false);

        // Listando todos
        System.out.println("--- Animais no Abrigo ---\n");
        for (AnimalAbrigo a : abrigo) {
            a.exibirInfo();
            a.fazerSom();
            System.out.println();
        }

        // Usando instanceof para tratar cada tipo
        System.out.println("--- Tratamento Específico com instanceof ---\n");
        for (AnimalAbrigo a : abrigo) {
            System.out.print("  " + a.getNome() + " é ");

            if (a instanceof CachorroAbrigo) {
                System.out.println("um CACHORRO!");
                CachorroAbrigo c = (CachorroAbrigo) a;  // Downcast
                c.passear();  // Só cachorro tem esse método
            } else if (a instanceof GatoAbrigo) {
                System.out.println("um GATO!");
                GatoAbrigo g = (GatoAbrigo) a;
                g.arranhar();
            } else if (a instanceof PassaroAbrigo) {
                System.out.println("um PÁSSARO!");
                PassaroAbrigo p = (PassaroAbrigo) a;
                if (p.sabeFalar()) {
                    p.falar();
                }
            }
        }

        // Contando por tipo
        System.out.println("\n--- Contagem por Tipo ---");
        int cachorros = 0, gatos = 0, passaros = 0;
        for (AnimalAbrigo a : abrigo) {
            if (a instanceof CachorroAbrigo) cachorros++;
            else if (a instanceof GatoAbrigo) gatos++;
            else if (a instanceof PassaroAbrigo) passaros++;
        }
        System.out.println("  🐕 Cachorros: " + cachorros);
        System.out.println("  🐈 Gatos: " + gatos);
        System.out.println("  🐦 Pássaros: " + passaros);

        // Adoção
        System.out.println("\n--- Processo de Adoção ---");
        abrigo[0].adotar("Maria Silva");
        abrigo[0].adotar("João");  // Já adotado!
    }
}

class AnimalAbrigo {
    protected String nome;
    protected int idade;
    protected boolean adotado;

    public AnimalAbrigo(String nome, int idade) {
        this.nome = nome;
        this.idade = idade;
        this.adotado = false;
    }

    public void fazerSom() {
        System.out.println("  ...");
    }

    public void exibirInfo() {
        System.out.println("  " + nome + " (" + idade + " anos)" +
                (adotado ? " [ADOTADO]" : " [DISPONÍVEL]"));
    }

    public void adotar(String nomeAdotante) {
        if (adotado) {
            System.out.println("  ✘ " + nome + " já foi adotado!");
        } else {
            adotado = true;
            System.out.println("  🏠 " + nome + " foi adotado por " + nomeAdotante + "! ❤️");
        }
    }

    public String getNome() { return nome; }
}

class CachorroAbrigo extends AnimalAbrigo {
    private String raca;

    public CachorroAbrigo(String nome, int idade, String raca) {
        super(nome, idade);
        this.raca = raca;
    }

    @Override
    public void fazerSom() {
        System.out.println("  🐕 " + nome + ": Au au au!");
    }

    // Método exclusivo de Cachorro
    public void passear() {
        System.out.println("    🦮 " + nome + " saiu para passear!");
    }
}

class GatoAbrigo extends AnimalAbrigo {
    private boolean domesticado;

    public GatoAbrigo(String nome, int idade, boolean domesticado) {
        super(nome, idade);
        this.domesticado = domesticado;
    }

    @Override
    public void fazerSom() {
        System.out.println("  🐈 " + nome + ": Miaaaaau!");
    }

    public void arranhar() {
        System.out.println("    🐾 " + nome + " arranhou o sofá!");
    }
}

class PassaroAbrigo extends AnimalAbrigo {
    private String especie;
    private boolean fala;

    public PassaroAbrigo(String nome, int idade, String especie, boolean fala) {
        super(nome, idade);
        this.especie = especie;
        this.fala = fala;
    }

    @Override
    public void fazerSom() {
        System.out.println("  🐦 " + nome + ": Piuuuu piuuu!");
    }

    public boolean sabeFalar() { return fala; }

    public void falar() {
        System.out.println("    🗣️ " + nome + " diz: \"Olá! Quero biscoito!\"");
    }
}
