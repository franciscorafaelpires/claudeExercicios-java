/**
 * Exemplo: Sistema de Veículos - Herança clássica
 *
 * Conceitos ensinados:
 * - extends para criar hierarquia
 * - super() para chamar construtor do pai
 * - @Override para sobrescrever métodos
 * - protected para acesso em subclasses
 *
 * CENÁRIO: Concessionária com diferentes tipos de veículos.
 */
public class SistemaVeiculos {
    public static void main(String[] args) {
        System.out.println("=== SISTEMA DE VEÍCULOS ===\n");

        // Criando veículos
        Carro carro = new Carro("Toyota", "Corolla", 2024, 4);
        Moto moto = new Moto("Honda", "CB 500", 2023, 500);
        Caminhao caminhao = new Caminhao("Volvo", "FH 540", 2022, 30.0);

        // Exibindo dados (cada um tem sua versão)
        System.out.println("--- Fichas dos Veículos ---\n");
        carro.exibirFicha();
        System.out.println();
        moto.exibirFicha();
        System.out.println();
        caminhao.exibirFicha();

        // Polimorfismo: tratando todos como Veiculo
        System.out.println("\n--- Todos acelerando (polimorfismo) ---");
        Veiculo[] frota = { carro, moto, caminhao };
        for (Veiculo v : frota) {
            v.acelerar();   // Cada um acelera de forma diferente!
            v.buzinar();    // Cada um buzina diferente!
            System.out.println();
        }

        // Calculando IPVA
        System.out.println("--- Cálculo de IPVA ---");
        for (Veiculo v : frota) {
            System.out.printf("  %s %s: R$ %.2f%n",
                    v.getMarca(), v.getModelo(), v.calcularIPVA());
        }
    }
}

// Classe base: Veiculo
class Veiculo {
    protected String marca;
    protected String modelo;
    protected int ano;
    protected double valorBase;

    public Veiculo(String marca, String modelo, int ano) {
        this.marca = marca;
        this.modelo = modelo;
        this.ano = ano;
        this.valorBase = 50000.0;
    }

    public void acelerar() {
        System.out.println(marca + " " + modelo + " está acelerando...");
    }

    public void buzinar() {
        System.out.println("BIIIIP!");
    }

    public void exibirFicha() {
        System.out.println("  Marca: " + marca);
        System.out.println("  Modelo: " + modelo);
        System.out.println("  Ano: " + ano);
    }

    public double calcularIPVA() {
        return valorBase * 0.04;  // 4% genérico
    }

    public String getMarca() { return marca; }
    public String getModelo() { return modelo; }
}

// Subclasse: Carro
class Carro extends Veiculo {
    private int numPortas;

    public Carro(String marca, String modelo, int ano, int numPortas) {
        super(marca, modelo, ano);        // Chama construtor do pai
        this.numPortas = numPortas;
        this.valorBase = 90000.0;
    }

    @Override
    public void acelerar() {
        System.out.println("🚗 " + marca + " " + modelo + " acelerando suavemente...");
    }

    @Override
    public void exibirFicha() {
        super.exibirFicha();              // Chama o método do pai
        System.out.println("  Portas: " + numPortas);
        System.out.println("  Tipo: Carro");
    }

    @Override
    public double calcularIPVA() {
        return valorBase * 0.04;  // 4% para carros
    }
}

// Subclasse: Moto
class Moto extends Veiculo {
    private int cilindradas;

    public Moto(String marca, String modelo, int ano, int cilindradas) {
        super(marca, modelo, ano);
        this.cilindradas = cilindradas;
        this.valorBase = 25000.0;
    }

    @Override
    public void acelerar() {
        System.out.println("🏍️ " + marca + " " + modelo + " acelerando rápido! (" + cilindradas + "cc)");
    }

    @Override
    public void buzinar() {
        System.out.println("BIP BIP!");  // Moto tem buzina diferente
    }

    @Override
    public void exibirFicha() {
        super.exibirFicha();
        System.out.println("  Cilindradas: " + cilindradas + "cc");
        System.out.println("  Tipo: Moto");
    }

    @Override
    public double calcularIPVA() {
        return valorBase * 0.02;  // 2% para motos
    }
}

// Subclasse: Caminhão
class Caminhao extends Veiculo {
    private double capacidadeToneladas;

    public Caminhao(String marca, String modelo, int ano, double capacidade) {
        super(marca, modelo, ano);
        this.capacidadeToneladas = capacidade;
        this.valorBase = 350000.0;
    }

    @Override
    public void acelerar() {
        System.out.println("🚛 " + marca + " " + modelo + " acelerando pesadamente...");
    }

    @Override
    public void buzinar() {
        System.out.println("FOOOOONNN!");  // Buzina de caminhão!
    }

    @Override
    public void exibirFicha() {
        super.exibirFicha();
        System.out.println("  Capacidade: " + capacidadeToneladas + " toneladas");
        System.out.println("  Tipo: Caminhão");
    }

    @Override
    public double calcularIPVA() {
        return valorBase * 0.01;  // 1% para caminhões
    }
}
