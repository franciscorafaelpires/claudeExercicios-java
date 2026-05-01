/**
 * Exemplo: Dispositivos IoT - Classe abstrata com estado compartilhado
 *
 * Conceitos ensinados:
 * - Classe abstrata com atributos e lógica compartilhada
 * - Métodos concretos protegidos auxiliando os abstratos
 * - Uso prático de abstract com cenário moderno
 *
 * CENÁRIO: Dispositivos inteligentes (lâmpada, sensor, câmera).
 */
public class DispositivosIoT {
    public static void main(String[] args) {
        System.out.println("=== DISPOSITIVOS IoT ===\n");

        // Criando dispositivos
        Dispositivo[] casa = {
            new LampadaInteligente("Sala", "Branco Quente"),
            new SensorTemperatura("Quarto", 22.5, 30.0),
            new CameraSeguranca("Entrada", 1080),
            new LampadaInteligente("Cozinha", "Branco Frio"),
            new SensorTemperatura("Garagem", 18.0, 35.0)
        };

        // Ligando todos
        System.out.println("--- Ligando dispositivos ---\n");
        for (Dispositivo d : casa) {
            d.ligar();
        }

        // Status de todos
        System.out.println("\n--- Status dos Dispositivos ---\n");
        for (Dispositivo d : casa) {
            d.exibirStatus();
            System.out.println();
        }

        // Leitura de dados
        System.out.println("--- Leituras ---\n");
        for (Dispositivo d : casa) {
            System.out.println("  " + d.getNome() + ": " + d.lerDados());
        }

        // Desligando um
        System.out.println("\n--- Desligando câmera ---");
        casa[2].desligar();
        casa[2].exibirStatus();
    }
}

/**
 * CLASSE ABSTRATA: Dispositivo
 * Todo dispositivo tem: nome, local, on/off.
 * Mas cada tipo lê dados e se comporta de forma diferente.
 */
abstract class Dispositivo {
    protected String local;
    protected boolean ligado;
    private String id;

    public Dispositivo(String local) {
        this.local = local;
        this.ligado = false;
        this.id = "IOT-" + (int)(Math.random() * 99999);
    }

    // Métodos CONCRETOS: comportamento padrão para todos
    public void ligar() {
        ligado = true;
        System.out.println("  ✅ " + getNome() + " ligado!");
    }

    public void desligar() {
        ligado = false;
        System.out.println("  ⭕ " + getNome() + " desligado.");
    }

    public void exibirStatus() {
        System.out.println("  [" + (ligado ? "🟢 ON" : "🔴 OFF") + "] " + getNome());
        System.out.println("    ID: " + id);
        System.out.println("    Local: " + local);
    }

    // Métodos ABSTRATOS: cada dispositivo implementa
    public abstract String getNome();
    public abstract String lerDados();
}

class LampadaInteligente extends Dispositivo {
    private String corLuz;
    private int brilho; // 0 a 100

    public LampadaInteligente(String local, String corLuz) {
        super(local);
        this.corLuz = corLuz;
        this.brilho = 100;
    }

    @Override
    public String getNome() {
        return "💡 Lâmpada - " + local;
    }

    @Override
    public String lerDados() {
        if (!ligado) return "Desligada";
        return "Cor: " + corLuz + " | Brilho: " + brilho + "%";
    }

    public void ajustarBrilho(int percentual) {
        this.brilho = Math.max(0, Math.min(100, percentual));
    }
}

class SensorTemperatura extends Dispositivo {
    private double temperaturaAtual;
    private double limite;

    public SensorTemperatura(String local, double tempInicial, double limite) {
        super(local);
        this.temperaturaAtual = tempInicial;
        this.limite = limite;
    }

    @Override
    public String getNome() {
        return "🌡️ Sensor - " + local;
    }

    @Override
    public String lerDados() {
        if (!ligado) return "Desligado";
        String alerta = temperaturaAtual > limite ? " ⚠️ ALERTA!" : " ✅ Normal";
        return String.format("%.1f°C (limite: %.1f°C)%s", temperaturaAtual, limite, alerta);
    }
}

class CameraSeguranca extends Dispositivo {
    private int resolucao;

    public CameraSeguranca(String local, int resolucao) {
        super(local);
        this.resolucao = resolucao;
    }

    @Override
    public String getNome() {
        return "📹 Câmera - " + local;
    }

    @Override
    public String lerDados() {
        if (!ligado) return "Desligada";
        return "Gravando em " + resolucao + "p | Stream ativo";
    }
}
