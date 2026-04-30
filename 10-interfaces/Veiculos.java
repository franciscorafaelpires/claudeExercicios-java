/**
 * Exercicio: Polimorfismo - Sistema de Veiculos
 *
 * CONCEITOS APRENDIDOS:
 * - Como usar polimorfismo com heranca
 * - O que e polimorfismo (muitas formas)
 * - Sobrescrita de metodos (@Override)
 * - Array polimorfico (array da classe pai com objetos das subclasses)
 *
 * O QUE E POLIMORFISMO?
 * Polimorfismo = "muitas formas"
 * Permite que a mesma chamada de metodo produza resultados diferentes
 * dependendo do tipo real do objeto.
 *
 * EXEMPLO DO MUNDO REAL:
 * - Todos os veiculos tem o metodo mover()
 * - Um Carro move-se diferente de uma Bicicleta
 * - Uma Moto move-se diferente de um Aviao
 * - Mas todos "se movem" - a interface e a mesma
 *
 * POLIMORFISMO EM Java:
 * - Criamos um array do tipo Veiculo
 * - Cada posicao pode guardar um Carro, Moto, Bicicleta...
 * - Quando chamamos veiculo.mover(), o Java sabe qual chamar
 *
 * INSTRUCOES:
 * 1. Compile: javac Veiculos.java
 * 2. Execute: java Veiculos
 */

// ================================================
// CLASSE BASE: Veiculo (superclasse)
// Todos os veiculos tem caracteristicas em comum
// ================================================
class Veiculo {
    protected String marca;
    protected String modelo;
    protected int ano;
    protected double velocidade;

    public Veiculo(String marca, String modelo, int ano) {
        this.marca = marca;
        this.modelo = modelo;
        this.ano = ano;
        this.velocidade = 0;
    }

    // ================================================
    // METODO PARA MOVER (sera sobrescrito)
    // ================================================
    public void mover() {
        System.out.println(marca + " " + modelo + " esta parado.");
    }

    // ================================================
    // METODO PARA PARAR
    // ================================================
    public void parar() {
        velocidade = 0;
        System.out.println(marca + " " + modelo + " parou.");
    }

    public String getMarca() { return marca; }
    public String getModelo() { return modelo; }
    public double getVelocidade() { return velocidade; }
}

// ================================================
// SUBCLASSE: Carro
// Carro HERDA de Veiculo
// ================================================
class Carro extends Veiculo {
    private int numPortas;
    private String tipoCombustivel;

    public Carro(String marca, String modelo, int ano, int numPortas, String tipoCombustivel) {
        super(marca, modelo, ano);
        this.numPortas = numPortas;
        this.tipoCombustivel = tipoCombustivel;
    }

    @Override
    public void mover() {
        velocidade = 80;
        System.out.println(marca + " " + modelo + " esta correndo na estrada a " +
            velocidade + " km/h!");
    }

    public void abrirPorta() {
        System.out.println("Porta do " + modelo + " aberta!");
    }

    @Override
    public String toString() {
        return "Carro " + marca + " " + modelo + " (" + numPortas + " portas, " +
            tipoCombustivel + ")";
    }
}

// ================================================
// SUBCLASSE: Moto
// Moto HERDA de Veiculo
// ================================================
class Moto extends Veiculo {
    private int cilindradas;

    public Moto(String marca, String modelo, int ano, int cilindradas) {
        super(marca, modelo, ano);
        this.cilindradas = cilindradas;
    }

    @Override
    public void mover() {
        velocidade = 100;
        System.out.println(marca + " " + modelo + " esta pilotando a " +
            velocidade + " km/h!");
    }

    public void empinar() {
        System.out.println("Moto empinou a roda!");
    }

    @Override
    public String toString() {
        return "Moto " + marca + " " + modelo + " (" + cilindradas + "cc)";
    }
}

// ================================================
// SUBCLASSE: Bicicleta
// Bicicleta HERDA de Veiculo
// ================================================
class Bicicleta extends Veiculo {
    private int numMarchas;
    private boolean temCesta;

    public Bicicleta(String marca, String modelo, int ano, int numMarchas, boolean temCesta) {
        super(marca, modelo, ano);
        this.numMarchas = numMarchas;
        this.temCesta = temCesta;
    }

    @Override
    public void mover() {
        velocidade = 25;
        System.out.println(marca + " " + modelo + " esta pedalando suavemente a " +
            velocidade + " km/h!");
    }

    public String toString() {
        return "Bicicleta " + marca + " " + modelo + " (" + numMarchas +
            " marchas, " + (temCesta ? "com cesta" : "sem cesta") + ")";
    }
}

// ================================================
// SUBCLASSE: Onibus
// Onibus HERDA de Veiculo
// ================================================
class Onibus extends Veiculo {
    private int capacidadePassageiros;

    public Onibus(String marca, String modelo, int ano, int capacidadePassageiros) {
        super(marca, modelo, ano);
        this.capacidadePassageiros = capacidadePassageiros;
    }

    @Override
    public void mover() {
        velocidade = 60;
        System.out.println(marca + " " + modelo + " esta transportsando " +
            capacidadePassageiros + " passageiros a " + velocidade + " km/h!");
    }

    public void abrirPortas() {
        System.out.println("Portas do onibus abertas para entrada de passageiros!");
    }

    @Override
    public String toString() {
        return "Onibus " + marca + " " + modelo + " (" + capacidadePassageiros + " lugares)";
    }
}

// ================================================
// CLASSE DE TESTE
// ================================================
class TesteVeiculos {
    public static void main(String[] args) {
        System.out.println("=== Sistema de Veiculos - Polimorfismo ===\n");

        // ================================================
        // CRIANDO DIFERENTES TIPOS DE VEICULOS
        // ================================================
        Carro carro = new Carro("Toyota", "Corolla", 2023, 4, "Gasolina");
        Moto moto = new Moto("Honda", "Biz", 2022, 125);
        Bicicleta bike = new Bicicleta("Caloi", "Elite", 2023, 21, true);
        Onibus onibus = new Onibus("Mercedes", "O500", 2022, 42);

        // ================================================
        // POLIMORFISMO: Array de Veiculo
        // Referencia do tipo Veiculo pode guardar qualquer subclasse
        // ================================================
        System.out.println("--- Polimorfismo em Action ---");
        System.out.println("Cada veiculo se move de forma diferente!\n");

        Veiculo[] veiculos = new Veiculo[4];
        veiculos[0] = carro;     // Polimorfismo: Veiculo referencia um Carro
        veiculos[1] = moto;      // Polimorfismo: Veiculo referencia uma Moto
        veiculos[2] = bike;      // Polimorfismo: Veiculo referencia uma Bicicleta
        veiculos[3] = onibus;    // Polimorfismo: Veiculo referencia um Onibus

        // ================================================
        // Fazendo todos os veiculos se moverem
        // O Java sabe qual metodo chamar para cada um!
        // ================================================
        for (int i = 0; i < veiculos.length; i++) {
            System.out.print((i + 1) + ". ");
            veiculos[i].mover();
        }

        // ================================================
        // Parando todos os veiculos
        // ================================================
        System.out.println("\n--- Parando todos os veiculos ---");
        for (Veiculo v : veiculos) {
            v.parar();
        }

        // ================================================
        // Informacoes de cada veiculo
        // ================================================
        System.out.println("\n--- Informacoes ---");
        System.out.println(carro);
        System.out.println(moto);
        System.out.println(bike);
        System.out.println(onibus);

        // ================================================
        // Metodos ESPECIFICOS de cada tipo
        // Aqui precisamos do cast para chamar metodos especificos
        // ================================================
        System.out.println("\n--- Metodos Especificos ---");
        System.out.print("Carro: ");
        ((Carro) veiculos[0]).abrirPorta();

        System.out.print("Moto: ");
        ((Moto) veiculos[1]).empinar();

        System.out.print("Onibus: ");
        ((Onibus) veiculos[3]).abrirPortas();
    }
}
