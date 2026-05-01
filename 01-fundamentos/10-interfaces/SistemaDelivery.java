/**
 * Exemplo: Sistema de Delivery - Interface como tipo
 *
 * Conceitos ensinados:
 * - Usar interface como TIPO de variável/parâmetro (desacoplamento)
 * - Diferentes classes implementando a mesma interface
 * - Interface como "plugue universal"
 *
 * CENÁRIO: Sistema de entregas com diferentes transportadores.
 */
public class SistemaDelivery {
    public static void main(String[] args) {
        System.out.println("=== SISTEMA DE DELIVERY ===\n");

        // Criando entregadores (todos implementam Entregavel)
        EntregavelDelivery motoboy = new MotoboyDelivery("Carlos", "CG 160");
        EntregavelDelivery drone = new DroneDelivery("Drone-X1", 2.0);
        EntregavelDelivery bicicleta = new BicicletaDelivery("Ana");

        // INTERFACE COMO TIPO: Array de EntregavelDelivery aceita QUALQUER implementação
        EntregavelDelivery[] entregadores = { motoboy, drone, bicicleta };

        // Pedidos
        String[][] pedidos = {
            {"Pizza Margherita", "Rua A, 123"},
            {"Sushi Combo", "Av. B, 456"},
            {"Hambúrguer", "Rua C, 789"}
        };

        // Distribuindo pedidos entre entregadores
        System.out.println("--- Processando Pedidos ---\n");
        for (int i = 0; i < pedidos.length; i++) {
            EntregavelDelivery entregador = entregadores[i % entregadores.length];
            processarPedido(entregador, pedidos[i][0], pedidos[i][1]);
            System.out.println();
        }

        // Rastreamento
        System.out.println("--- Rastreamento ---\n");
        for (EntregavelDelivery e : entregadores) {
            String status = e.rastrear();
            System.out.println("  " + status);
        }

        // Tempo estimado
        System.out.println("\n--- Estimativa para 5km ---");
        for (EntregavelDelivery e : entregadores) {
            System.out.printf("  %-20s → %d minutos%n",
                    e.getNomeEntregador(), e.tempoEstimado(5.0));
        }
    }

    // Método que recebe INTERFACE como parâmetro
    // Funciona com motoboy, drone, bicicleta... qualquer um!
    static void processarPedido(EntregavelDelivery entregador, String pedido, String endereco) {
        System.out.println("  📦 Pedido: " + pedido);
        System.out.println("  📍 Endereço: " + endereco);
        entregador.entregarPedido(pedido, endereco);
    }
}

// INTERFACE
interface EntregavelDelivery {
    void entregarPedido(String pedido, String endereco);
    String rastrear();
    int tempoEstimado(double distanciaKm);
    String getNomeEntregador();
}

// IMPLEMENTAÇÕES

class MotoboyDelivery implements EntregavelDelivery {
    private String nome;
    private String moto;

    public MotoboyDelivery(String nome, String moto) {
        this.nome = nome;
        this.moto = moto;
    }

    @Override
    public void entregarPedido(String pedido, String endereco) {
        System.out.println("  🏍️ " + nome + " saiu na " + moto + " com " + pedido);
    }

    @Override
    public String rastrear() {
        return "🏍️ " + nome + ": Em trânsito (velocidade média)";
    }

    @Override
    public int tempoEstimado(double distanciaKm) {
        return (int)(distanciaKm * 2);  // 2 min por km
    }

    @Override
    public String getNomeEntregador() { return "Motoboy " + nome; }
}

class DroneDelivery implements EntregavelDelivery {
    private String modelo;
    private double capacidadeKg;

    public DroneDelivery(String modelo, double capacidade) {
        this.modelo = modelo;
        this.capacidadeKg = capacidade;
    }

    @Override
    public void entregarPedido(String pedido, String endereco) {
        System.out.println("  🚁 " + modelo + " decolou com " + pedido + " (max " + capacidadeKg + "kg)");
    }

    @Override
    public String rastrear() {
        return "🚁 " + modelo + ": Voando a 50m de altitude";
    }

    @Override
    public int tempoEstimado(double distanciaKm) {
        return (int)(distanciaKm * 1);  // 1 min por km (mais rápido!)
    }

    @Override
    public String getNomeEntregador() { return "Drone " + modelo; }
}

class BicicletaDelivery implements EntregavelDelivery {
    private String ciclista;

    public BicicletaDelivery(String ciclista) {
        this.ciclista = ciclista;
    }

    @Override
    public void entregarPedido(String pedido, String endereco) {
        System.out.println("  🚲 " + ciclista + " pedalando com " + pedido);
    }

    @Override
    public String rastrear() {
        return "🚲 " + ciclista + ": Pedalando (ecológico!)";
    }

    @Override
    public int tempoEstimado(double distanciaKm) {
        return (int)(distanciaKm * 4);  // 4 min por km (mais lento)
    }

    @Override
    public String getNomeEntregador() { return "Ciclista " + ciclista; }
}
