/**
 * Exemplo: Transporte Urbano - Polimorfismo com método genérico
 *
 * Conceitos ensinados:
 * - Métodos que recebem tipo base como parâmetro
 * - Polimorfismo permite processar subclasses sem conhecê-las
 * - Extensibilidade: adicionar novo tipo sem mudar código existente
 *
 * CENÁRIO: Sistema de transporte com cálculo de tarifa por tipo de veículo.
 */
public class TransporteUrbano {
    public static void main(String[] args) {
        System.out.println("=== TRANSPORTE URBANO ===\n");

        // Criando transportes
        Transporte[] frota = {
            new Onibus("Linha 101", 4.40, 40),
            new Metro("Linha Vermelha", 4.40, 1200),
            new Taxi("João - TX-1234", 0, 0),
            new Uber("Ana - Uber Black", 0, 0),
            new Bicicleta("Estação Centro", 1.50)
        };

        // Simulando viagem de 10km e 25 minutos
        double distancia = 10.0;
        int tempo = 25;

        System.out.println("--- Comparação de tarifas ---");
        System.out.printf("  Viagem: %.1f km, %d minutos%n%n", distancia, tempo);

        for (Transporte t : frota) {
            // POLIMORFISMO: calcularTarifa funciona diferente para cada tipo!
            double tarifa = t.calcularTarifa(distancia, tempo);
            System.out.printf("  %-30s → R$ %6.2f%n", t.getNome(), tarifa);
        }

        // Recomendação
        System.out.println("\n--- Recomendando mais barato ---");
        Transporte maisBarato = recomendarMaisBarato(frota, distancia, tempo);
        System.out.printf("  🏆 Melhor opção: %s (R$ %.2f)%n",
                maisBarato.getNome(), maisBarato.calcularTarifa(distancia, tempo));
    }

    // Método que recebe o tipo BASE: funciona com qualquer subtipo
    static Transporte recomendarMaisBarato(Transporte[] opcoes, double km, int min) {
        Transporte melhor = opcoes[0];
        for (int i = 1; i < opcoes.length; i++) {
            if (opcoes[i].calcularTarifa(km, min) < melhor.calcularTarifa(km, min)) {
                melhor = opcoes[i];
            }
        }
        return melhor;
    }
}

class Transporte {
    protected String nome;

    public Transporte(String nome) {
        this.nome = nome;
    }

    public double calcularTarifa(double distanciaKm, int tempoMinutos) {
        return 0;
    }

    public String getNome() { return nome; }
}

class Onibus extends Transporte {
    private double tarifaFixa;
    private int capacidade;

    public Onibus(String nome, double tarifa, int capacidade) {
        super(nome);
        this.tarifaFixa = tarifa;
        this.capacidade = capacidade;
    }

    @Override
    public double calcularTarifa(double distanciaKm, int tempoMinutos) {
        return tarifaFixa;  // Ônibus: tarifa fixa
    }
}

class Metro extends Transporte {
    private double tarifaFixa;
    private int capacidade;

    public Metro(String nome, double tarifa, int capacidade) {
        super(nome);
        this.tarifaFixa = tarifa;
        this.capacidade = capacidade;
    }

    @Override
    public double calcularTarifa(double distanciaKm, int tempoMinutos) {
        return tarifaFixa;  // Metrô: tarifa fixa
    }
}

class Taxi extends Transporte {
    private static final double BANDEIRADA = 5.50;
    private static final double POR_KM = 2.75;

    public Taxi(String nome, double a, double b) {
        super(nome);
    }

    @Override
    public double calcularTarifa(double distanciaKm, int tempoMinutos) {
        return BANDEIRADA + (distanciaKm * POR_KM);  // Bandeirada + por km
    }
}

class Uber extends Transporte {
    private static final double BASE = 3.00;
    private static final double POR_KM = 1.50;
    private static final double POR_MIN = 0.25;

    public Uber(String nome, double a, double b) {
        super(nome);
    }

    @Override
    public double calcularTarifa(double distanciaKm, int tempoMinutos) {
        return BASE + (distanciaKm * POR_KM) + (tempoMinutos * POR_MIN);
    }
}

class Bicicleta extends Transporte {
    private double precoPorHora;

    public Bicicleta(String nome, double precoPorHora) {
        super(nome);
        this.precoPorHora = precoPorHora;
    }

    @Override
    public double calcularTarifa(double distanciaKm, int tempoMinutos) {
        double horas = Math.ceil(tempoMinutos / 60.0);
        return horas * precoPorHora;  // Cobrado por hora
    }
}
