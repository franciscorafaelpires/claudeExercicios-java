/**
 * Exemplo: Formas Geométricas - Classe Abstrata Clássica
 *
 * Conceitos ensinados:
 * - abstract class: não pode ser instanciada
 * - abstract method: deve ser implementado pela subclasse
 * - Métodos concretos em classe abstrata (código compartilhado)
 * - Construtores em classes abstratas
 *
 * CENÁRIO: Formas geométricas com cálculo de área e perímetro.
 * REGRA: "Forma" genérica não faz sentido, então é abstrata!
 */
public class FormasAbstratas {
    public static void main(String[] args) {
        System.out.println("=== FORMAS GEOMÉTRICAS - CLASSES ABSTRATAS ===\n");

        // NOTA: Não podemos fazer new Forma()! Ela é abstrata.
        // Forma f = new Forma("teste");  // ERRO DE COMPILAÇÃO!

        // Mas podemos criar subclasses concretas:
        CirculoAbs circulo = new CirculoAbs("Vermelho", 5.0);
        RetanguloAbs retangulo = new RetanguloAbs("Azul", 4.0, 6.0);
        TrianguloAbs triangulo = new TrianguloAbs("Verde", 3.0, 4.0, 5.0);

        // Usando polimorfismo com a classe abstrata
        Forma[] formas = { circulo, retangulo, triangulo };

        System.out.println("--- Relatório de Formas ---\n");
        for (Forma f : formas) {
            f.exibirInfo();     // Método CONCRETO herdado (mesmo para todos)
            System.out.println();
        }

        // Comparação de áreas
        System.out.println("--- Comparação ---");
        Forma maior = formas[0];
        for (Forma f : formas) {
            if (f.calcularArea() > maior.calcularArea()) {
                maior = f;
            }
        }
        System.out.printf("Maior forma: %s (Área: %.2f)%n", maior.getNome(), maior.calcularArea());
    }
}

/**
 * CLASSE ABSTRATA: Forma
 * - Não pode ser instanciada (new Forma() → ERRO!)
 * - Define métodos abstratos que filhas DEVEM implementar
 * - Pode ter métodos concretos (com corpo) compartilhados
 * - Pode ter construtor (chamado via super())
 */
abstract class Forma {
    protected String cor;

    // Construtor: Classes abstratas podem ter!
    // É chamado pelas subclasses via super()
    public Forma(String cor) {
        this.cor = cor;
    }

    // ===== MÉTODOS ABSTRATOS =====
    // Não tem corpo! As subclasses DEVEM implementar.
    public abstract double calcularArea();
    public abstract double calcularPerimetro();
    public abstract String getNome();

    // ===== MÉTODOS CONCRETOS =====
    // Tem corpo! Todas as subclasses herdam este código pronto.
    public void exibirInfo() {
        System.out.println("  ┌── " + getNome() + " ──");
        System.out.println("  │ Cor: " + cor);
        System.out.printf("  │ Área: %.2f%n", calcularArea());
        System.out.printf("  │ Perímetro: %.2f%n", calcularPerimetro());
        System.out.println("  └───────────────");
    }

    public String getCor() { return cor; }
}

// ===== SUBCLASSES CONCRETAS =====
// DEVEM implementar todos os métodos abstratos!

class CirculoAbs extends Forma {
    private double raio;

    public CirculoAbs(String cor, double raio) {
        super(cor);  // Chama construtor da classe abstrata
        this.raio = raio;
    }

    @Override
    public double calcularArea() {
        return Math.PI * raio * raio;
    }

    @Override
    public double calcularPerimetro() {
        return 2 * Math.PI * raio;
    }

    @Override
    public String getNome() {
        return "Círculo (raio=" + raio + ")";
    }
}

class RetanguloAbs extends Forma {
    private double largura;
    private double altura;

    public RetanguloAbs(String cor, double largura, double altura) {
        super(cor);
        this.largura = largura;
        this.altura = altura;
    }

    @Override
    public double calcularArea() {
        return largura * altura;
    }

    @Override
    public double calcularPerimetro() {
        return 2 * (largura + altura);
    }

    @Override
    public String getNome() {
        return "Retângulo (" + largura + "x" + altura + ")";
    }
}

class TrianguloAbs extends Forma {
    private double ladoA, ladoB, ladoC;

    public TrianguloAbs(String cor, double a, double b, double c) {
        super(cor);
        this.ladoA = a;
        this.ladoB = b;
        this.ladoC = c;
    }

    @Override
    public double calcularArea() {
        // Fórmula de Heron
        double s = (ladoA + ladoB + ladoC) / 2;
        return Math.sqrt(s * (s - ladoA) * (s - ladoB) * (s - ladoC));
    }

    @Override
    public double calcularPerimetro() {
        return ladoA + ladoB + ladoC;
    }

    @Override
    public String getNome() {
        return "Triângulo (" + ladoA + ", " + ladoB + ", " + ladoC + ")";
    }
}
