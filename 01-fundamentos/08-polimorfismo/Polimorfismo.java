/**
 * Polimorfismo em Java - Conceitos e Exemplos
 *
 * EXERCÍCIO PRÁTICO:
 * Modele um sistema de formas geométricas com polimorfismo.
 * Use um único array para processar diferentes formas!
 */
public class Polimorfismo {
    public static void main(String[] args) {
        System.out.println("=== POLIMORFISMO EM JAVA ===\n");

        // -------- EXEMPLO 1: Formas Geométricas --------
        System.out.println("--- Exemplo 1: Formas Geométricas ---");

        // Criando array de formas - todas tratadas como FormaGeometrica
        FormaGeometrica[] formas = new FormaGeometrica[5];
        formas[0] = new Circulo("Vermelho", 5.0);
        formas[1] = new Retangulo("Azul", 4.0, 6.0);
        formas[2] = new Triangulo("Verde", 3.0, 4.0);
        formas[3] = new Circulo("Amarelo", 3.0);
        formas[4] = new Quadrado("Roxo", 5.0);

        // POLIMORFISMO em ação!
        System.out.println("\n--- Calculando áreas de todas as formas ---");
        double areaTotal = 0;
        for (FormaGeometrica forma : formas) {
            System.out.println(forma);
            System.out.println("  Área: " + forma.calcularArea());
            System.out.println("  Perímetro: " + forma.calcularPerimetro());
            areaTotal += forma.calcularArea();
            System.out.println();
        }
        System.out.println("Área TOTAL: " + areaTotal);

        // -------- EXEMPLO 2: Sistema de Pagamento --------
        System.out.println("\n--- Exemplo 2: Sistema de Pagamento ---");

        Pagavel[] pagamentos = new Pagavel[4];
        pagamentos[0] = new Funcionario("João", 5000.0);
        pagamentos[0] = new Funcionario("Maria", 4500.0);
        pagamentos[1] = new Funcionario("Pedro", 4000.0);
        pagamentos[2] = new Fornecedor("TechCorp", 25000.0);
        pagamentos[3] = new ClienteVIP("Ana", 15000.0, 500.0);

        System.out.println("\n--- Processando todos os pagamentos ---");
        double totalPago = 0;
        for (Pagavel p : pagamentos) {
            System.out.println(">>> " + p.getDescricao() + " <<<");
            totalPago += p.calcularPagamento();
            System.out.println();
        }
        System.out.println("TOTAL A PAGAR: R$ " + totalPago);

        // -------- EXEMPLO 3: instanceOf --------
        System.out.println("\n--- Exemplo 3: instanceof ---");
        FormaGeometrica forma = new Circulo("Branco", 2.0);

        System.out.println("forma é Circulo? " + (forma instanceof Circulo));
        System.out.println("forma é FormaGeometrica? " + (forma instanceof FormaGeometrica));

        // Com Casting
        if (forma instanceof Circulo) {
            Circulo c = (Circulo) forma;
            System.out.println("Raio do círculo: " + c.getRaio());
        }

        // -------- EXEMPLO 4: Sobrecarga (Compile-time) --------
        System.out.println("\n--- Exemplo 4: Sobrecarga (Compile-time) ---");
        Calculadora calc = new Calculadora();

        // Mesmos métodos, parâmetros diferentes
        System.out.println("somar(2, 3) = " + calc.somar(2, 3));
        System.out.println("somar(2.5, 3.7) = " + calc.somar(2.5, 3.7));
        System.out.println("somar(1, 2, 3) = " + calc.somar(1, 2, 3));
        System.out.println("somar(\"Olá\", \" Mundo\") = " + calc.somar("Olá", " Mundo"));
    }
}

// ===============================
// CLASSE BASE: FormaGeometrica
// ===============================
class FormaGeometrica {
    protected String cor;

    public FormaGeometrica(String cor) {
        this.cor = cor;
    }

    public String getCor() {
        return cor;
    }

    // Métodos que serão sobrescritos
    public double calcularArea() {
        System.out.println("Calculando área genérica...");
        return 0;
    }

    public double calcularPerimetro() {
        return 0;
    }

    @Override
    public String toString() {
        return "Forma{cor='" + cor + "'}";
    }
}

// ===============================
// CLASSE FILHA: Circulo
// ===============================
class Circulo extends FormaGeometrica {
    private double raio;

    public Circulo(String cor, double raio) {
        super(cor);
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

    public double getRaio() {
        return raio;
    }

    @Override
    public String toString() {
        return "Circulo{cor='" + cor + "', raio=" + raio + "}";
    }
}

// ===============================
// CLASSE FILHA: Retangulo
// ===============================
class Retangulo extends FormaGeometrica {
    private double largura;
    private double altura;

    public Retangulo(String cor, double largura, double altura) {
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

    public double getLargura() { return largura; }
    public double getAltura() { return altura; }

    @Override
    public String toString() {
        return "Retangulo{cor='" + cor + "', largura=" + largura + ", altura=" + altura + "}";
    }
}

// ===============================
// CLASSE FILHA: Triangulo
// ===============================
class Triangulo extends FormaGeometrica {
    private double base;
    private double altura;

    public Triangulo(String cor, double base, double altura) {
        super(cor);
        this.base = base;
        this.altura = altura;
    }

    @Override
    public double calcularArea() {
        return (base * altura) / 2;
    }

    @Override
    public double calcularPerimetro() {
        return base * 3;  // Triângulo equilátero
    }

    @Override
    public String toString() {
        return "Triangulo{cor='" + cor + "', base=" + base + ", altura=" + altura + "}";
    }
}

// ===============================
// CLASSE FILHA: Quadrado
// ===============================
class Quadrado extends Retangulo {
    public Quadrado(String cor, double lado) {
        super(cor, lado, lado);  // Quadrado = Retangulo com lados iguais
    }

    @Override
    public String toString() {
        return "Quadrado{cor='" + cor + "', lado=" + getLargura() + "}";
    }
}

// ===============================
// INTERFACE: Pagavel
// ===============================
interface Pagavel {
    double calcularPagamento();
    String getDescricao();
}

// ===============================
// CLASSE: Funcionario (implementa Pagavel)
// ===============================
class Funcionario implements Pagavel {
    private String nome;
    private double salario;

    public Funcionario(String nome, double salario) {
        this.nome = nome;
        this.salario = salario;
    }

    @Override
    public double calcularPagamento() {
        System.out.println("Pagando salário de R$ " + salario + " para " + nome);
        return salario;
    }

    @Override
    public String getDescricao() {
        return "Funcionário: " + nome;
    }
}

// ===============================
// CLASSE: Fornecedor (implementa Pagavel)
// ===============================
class Fornecedor implements Pagavel {
    private String empresa;
    private double valorFatura;

    public Fornecedor(String empresa, double valorFatura) {
        this.empresa = empresa;
        this.valorFatura = valorFatura;
    }

    @Override
    public double calcularPagamento() {
        System.out.println("Pagando fatura de R$ " + valorFatura + " para " + empresa);
        return valorFatura;
    }

    @Override
    public String getDescricao() {
        return "Fornecedor: " + empresa;
    }
}

// ===============================
// CLASSE: ClienteVIP (implementa Pagavel)
// ===============================
class ClienteVIP implements Pagavel {
    private String nome;
    private double divida;
    private double desconto;

    public ClienteVIP(String nome, double divida, double desconto) {
        this.nome = nome;
        this.divida = divida;
        this.desconto = desconto;
    }

    @Override
    public double calcularPagamento() {
        double valorFinal = divida - desconto;
        System.out.println("Cliente " + nome + " pagar R$ " + valorFinal +
                          " (dívida R$ " + divida + " - desconto R$ " + desconto + ")");
        return valorFinal;
    }

    @Override
    public String getDescricao() {
        return "Cliente VIP: " + nome;
    }
}

// ===============================
// CLASSE: Calculadora (Sobrecarga)
// ===============================
class Calculadora {
    // Sobrecarga: mesmo nome, parâmetros diferentes

    public int somar(int a, int b) {
        System.out.println("somar(int, int)");
        return a + b;
    }

    public double somar(double a, double b) {
        System.out.println("somar(double, double)");
        return a + b;
    }

    public int somar(int a, int b, int c) {
        System.out.println("somar(int, int, int)");
        return a + b + c;
    }

    public String somar(String a, String b) {
        System.out.println("somar(String, String)");
        return a + b;
    }
}
