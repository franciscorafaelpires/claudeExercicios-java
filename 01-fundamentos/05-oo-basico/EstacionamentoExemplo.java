package poo.basico;

/**
 * EXEMPLO 5: Sistema de Estacionamento - Gerenciamento de Objetos
 * 
 * Este exemplo demonstra:
 * - Controle de estado de objetos
 * - Métodos de negócio complexos
 * - Validações e regras
 */
public class EstacionamentoExemplo {
    public static void main(String[] args) {
        System.out.println("=== Sistema de Estacionamento ===\n");

        // Criando estacionamento
        Estacionamento estacionamento = new Estacionamento("Estacione Fácil", 10);

        // Criando veículos
        Veiculo veiculo1 = new Veiculo("ABC-1234", "Honda Civic", "Prata");
        Veiculo veiculo2 = new Veiculo("XYZ-9876", "Toyota Corolla", "Preto");
        Veiculo veiculo3 = new Veiculo("DEF-5678", "Ford Fiesta", "Branco");

        // Entrando no estacionamento
        System.out.println("--- Entrada de Veículos ---");
        estacionamento.entrarVeiculo(veiculo1);
        estacionamento.entrarVeiculo(veiculo2);
        estacionamento.entrarVeiculo(veiculo3);

        // Listando veículos estacionados
        System.out.println("\n--- Veículos Estacionados ---");
        estacionamento.listarVeiculos();

        // Simulando tempo de permanência
        System.out.println("\n--- Simulando Permanência ---");
        try {
            Thread.sleep(100); // Simula passagem do tempo
        } catch (InterruptedException e) {}

        // Saída de veículo
        System.out.println("\n--- Saída de Veículo ---");
        double valorPago = estacionamento.sairVeiculo("ABC-1234");
        System.out.println("Valor pago: R$ " + valorPago);

        // Listando após saída
        System.out.println("\n--- Após Saída ---");
        estacionamento.listarVeiculos();

        // Exibindo faturamento
        System.out.println("\n--- Faturamento ---");
        System.out.println("Total faturado: R$ " + estacionamento.getFaturamentoTotal());
    }
}

// ===============================
// CLASSE: Veiculo
// ===============================
class Veiculo {
    private String placa;
    private String modelo;
    private String cor;

    public Veiculo(String placa, String modelo, String cor) {
        this.placa = placa;
        this.modelo = modelo;
        this.cor = cor;
    }

    public String getPlaca() {
        return placa;
    }

    public String getModelo() {
        return modelo;
    }

    public String getCor() {
        return cor;
    }

    public void exibirInfo() {
        System.out.println(placa + " - " + modelo + " (" + cor + ")");
    }
}

// ===============================
// CLASSE: Ticket
// ===============================
class Ticket {
    private Veiculo veiculo;
    private long horaEntrada;
    private long horaSaida;
    private boolean pago;

    public Ticket(Veiculo veiculo) {
        this.veiculo = veiculo;
        this.horaEntrada = System.currentTimeMillis();
        this.pago = false;
    }

    public void registrarSaida() {
        this.horaSaida = System.currentTimeMillis();
    }

    public long getTempoPermanencia() {
        if (horaSaida == 0) {
            return System.currentTimeMillis() - horaEntrada;
        }
        return horaSaida - horaEntrada;
    }

    public Veiculo getVeiculo() {
        return veiculo;
    }

    public long getHoraEntrada() {
        return horaEntrada;
    }

    public boolean isPago() {
        return pago;
    }

    public void setPago(boolean pago) {
        this.pago = pago;
    }
}

// ===============================
// CLASSE: Estacionamento
// ===============================
class Estacionamento {
    private String nome;
    private int capacidadeTotal;
    private Veiculo[] vagas;
    private Ticket[] tickets;
    private int quantidadeVeiculos;
    private double faturamentoTotal;
    private double valorPorHora;

    public Estacionamento(String nome, int capacidadeTotal) {
        this.nome = nome;
        this.capacidadeTotal = capacidadeTotal;
        this.vagas = new Veiculo[capacidadeTotal];
        this.tickets = new Ticket[capacidadeTotal];
        this.quantidadeVeiculos = 0;
        this.faturamentoTotal = 0;
        this.valorPorHora = 10.0; // R$ 10 por hora
    }

    public boolean entrarVeiculo(Veiculo veiculo) {
        if (quantidadeVeiculos < capacidadeTotal) {
            vagas[quantidadeVeiculos] = veiculo;
            tickets[quantidadeVeiculos] = new Ticket(veiculo);
            quantidadeVeiculos++;
            System.out.println(veiculo.getPlaca() + " entrou no estacionamento!");
            return true;
        } else {
            System.out.println("Estacionamento cheio!");
            return false;
        }
    }

    public double sairVeiculo(String placa) {
        int indice = encontrarVeiculo(placa);
        if (indice != -1) {
            Ticket ticket = tickets[indice];
            ticket.registrarSaida();

            // Calculando valor (simplificado: R$ 10 por hora)
            long tempoHoras = ticket.getTempoPermanencia() / (1000 * 60 * 60);
            if (tempoHoras < 1) {
                tempoHoras = 1; // Mínimo 1 hora
            }
            double valor = tempoHoras * valorPorHora;

            faturamentoTotal += valor;
            ticket.setPago(true);

            // Removendo veículo
            removerVeiculo(indice);

            System.out.println(placa + " saiu! Valor: R$ " + valor);
            return valor;
        } else {
            System.out.println("Veículo " + placa + " não encontrado!");
            return 0;
        }
    }

    private int encontrarVeiculo(String placa) {
        for (int i = 0; i < quantidadeVeiculos; i++) {
            if (vagas[i].getPlaca().equals(placa)) {
                return i;
            }
        }
        return -1;
    }

    private void removerVeiculo(int indice) {
        for (int i = indice; i < quantidadeVeiculos - 1; i++) {
            vagas[i] = vagas[i + 1];
            tickets[i] = tickets[i + 1];
        }
        vagas[quantidadeVeiculos - 1] = null;
        tickets[quantidadeVeiculos - 1] = null;
        quantidadeVeiculos--;
    }

    public void listarVeiculos() {
        System.out.println("=== " + nome + " ===");
        System.out.println("Vagas ocupadas: " + quantidadeVeiculos + "/" + capacidadeTotal);
        for (int i = 0; i < quantidadeVeiculos; i++) {
            System.out.println((i + 1) + ". ");
            vagas[i].exibirInfo();
        }
    }

    public double getFaturamentoTotal() {
        return faturamentoTotal;
    }

    public int getQuantidadeVeiculos() {
        return quantidadeVeiculos;
    }
}
