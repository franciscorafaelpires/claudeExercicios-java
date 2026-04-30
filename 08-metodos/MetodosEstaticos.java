/**
 * Exercício: Métodos Estáticos vs Instância
 *
 * CONCEITOS APRENDIDOS:
 * - Diferença entre métodos estáticos e de instância
 * - Quando usar cada um
 * - Variáveis estáticas (class variables)
 * - Padrão Singleton
 *
 * MÉTODO ESTÁTICO:
 * - Pertence à CLASSE, não ao objeto
 * - Pode ser chamado sem criar objeto
 * - Não tem acesso a variáveis de instância
 *
 * MÉTODO DE INSTÂNCIA:
 * - Pertence ao OBJETO, não à classe
 * - Só pode ser chamado com um objeto
 * - Tem acesso a todas as variáveis (estáticas e instância)
 *
 * INSTRUCOES:
 * 1. Compile: javac MetodosEstaticos.java
 * 2. Execute: java MetodosEstaticos
 */

public class MetodosEstaticos {
    public static void main(String[] args) {
        System.out.println("=== Métodos Estáticos vs Instância ===\n");

        // ================================================
        // CHAMANDO MÉTODOS ESTÁTICOS
        // ================================================
        System.out.println("--- Métodos Estáticos ---");
        System.out.println("Pi: " + CalculadoraEstatica.PI);
        System.out.println("2^3 = " + CalculadoraEstatica.potencia(2, 3));
        System.out.println("É par? " + CalculadoraEstatica.ehPar(10));

        // ================================================
        // CHAMANDO MÉTODOS DE INSTÂNCIA
        // ================================================
        System.out.println("\n--- Métodos de Instância ---");
        Carrinho c1 = new Carrinho();
        c1.adicionar("Camisa", 59.90);
        c1.adicionar("Calça", 89.90);
        c1.imprimirResumo();

        Carrinho c2 = new Carrinho();
        c2.adicionar("Tênis", 199.90);
        c2.imprimirResumo();

        // ================================================
        // CONTADOR DE INSTÂNCIAS (ESTÁTICO)
        // ================================================
        System.out.println("\n--- Contador de Instâncias ---");
        System.out.println("Total de carrinhos criados: " + Carrinho.getTotalCarrinhos());

        // ================================================
        // SINGLETON
        // ================================================
        System.out.println("\n--- Padrão Singleton ---");
        Config config1 = Config.getInstancia();
        Config config2 = Config.getInstancia();
        System.out.println("Mesma instância? " + (config1 == config2));
    }
}

// ================================================
// CLASSE COM MÉTODOS ESTÁTICOS
// ================================================
class CalculadoraEstatica {
    public static final double PI = 3.14159;

    public static int potencia(int base, int exp) {
        int resultado = 1;
        for (int i = 0; i < exp; i++) {
            resultado *= base;
        }
        return resultado;
    }

    public static boolean ehPar(int numero) {
        return numero % 2 == 0;
    }

    public static boolean ehImpar(int numero) {
        return !ehPar(numero);
    }
}

// ================================================
// CLASSE COM MÉTODOS DE INSTÂNCIA
// ================================================
class Carrinho {
    private String[] itens;
    private double[] precos;
    private int quantidade;
    private static int totalCarrinhos = 0;

    public Carrinho() {
        this.itens = new String[100];
        this.precos = new double[100];
        this.quantidade = 0;
        totalCarrinhos++;
    }

    public void adicionar(String item, double preco) {
        if (quantidade < 100) {
            itens[quantidade] = item;
            precos[quantidade] = preco;
            quantidade++;
            System.out.println("Adicionado: " + item + " - R$ " + preco);
        }
    }

    public void remover(String item) {
        for (int i = 0; i < quantidade; i++) {
            if (itens[i].equals(item)) {
                System.out.println("Removido: " + item);
                for (int j = i; j < quantidade - 1; j++) {
                    itens[j] = itens[j + 1];
                    precos[j] = precos[j + 1];
                }
                quantidade--;
                return;
            }
        }
    }

    public double getTotal() {
        double total = 0;
        for (int i = 0; i < quantidade; i++) {
            total += precos[i];
        }
        return total;
    }

    public void imprimirResumo() {
        System.out.println("\n--- Carrinho (" + quantidade + " itens) ---");
        for (int i = 0; i < quantidade; i++) {
            System.out.println("  " + itens[i] + ": R$ " + precos[i]);
        }
        System.out.println("  TOTAL: R$ " + getTotal());
    }

    public static int getTotalCarrinhos() {
        return totalCarrinhos;
    }
}

// ================================================
// SINGLETON - uma única instância
// ================================================
class Config {
    private static Config instancia;
    private String nomeAplicacao = "MinhaApp";
    private String versao = "1.0.0";

    private Config() {
        System.out.println("Configuração criada!");
    }

    public static Config getInstancia() {
        if (instancia == null) {
            instancia = new Config();
        }
        return instancia;
    }

    public String getInfo() {
        return nomeAplicacao + " v" + versao;
    }
}

/**
 * SAÍDA ESPERADA:
 * === Métodos Estáticos vs Instância ===
 *
 * --- Métodos Estáticos ---
 * Pi: 3.14159
 * 2^3 = 8
 * É par? true
 *
 * --- Métodos de Instância ---
 * Adicionado: Camisa - R$ 59.9
 * Adicionado: Calça - R$ 89.9
 * Adicionado: Tênis - R$ 199.9
 *
 * --- Carrinho (2 itens) ---
 *   Camisa: R$ 59.9
 *   Calça: R$ 89.9
 *   TOTAL: R$ 149.8
 *
 * --- Carrinho (1 itens) ---
 *   Tênis: R$ 199.9
 *   TOTAL: R$ 199.9
 *
 * --- Contador de Instâncias ---
 * Total de carrinhos criados: 2
 *
 * --- Padrão Singleton ---
 * Configuração criada!
 * Mesma instância? true
 */
