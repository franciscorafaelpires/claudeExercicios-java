/**
 * Exemplo: Termômetro Inteligente - Encapsulamento com conversão
 *
 * Conceitos ensinados:
 * - Armazenamento interno num formato, exposição em outro
 * - Getters que convertem dados (Celsius → Fahrenheit → Kelvin)
 * - Validação de limites físicos
 *
 * CENÁRIO: Um termômetro que armazena em Celsius
 * mas expõe em qualquer unidade.
 */
public class TermometroInteligente {
    public static void main(String[] args) {
        System.out.println("=== TERMÔMETRO INTELIGENTE ===\n");

        // Criando termômetro com temperatura em Celsius
        Termometro termo = new Termometro(25.0);

        System.out.println("--- Temperatura atual ---");
        System.out.printf("Celsius:    %.1f°C%n", termo.getCelsius());
        System.out.printf("Fahrenheit: %.1f°F%n", termo.getFahrenheit());
        System.out.printf("Kelvin:     %.1fK%n", termo.getKelvin());

        // Alterando temperatura
        System.out.println("\n--- Aquecendo para 100°C ---");
        termo.setCelsius(100.0);
        System.out.printf("Celsius:    %.1f°C%n", termo.getCelsius());
        System.out.printf("Fahrenheit: %.1f°F%n", termo.getFahrenheit());
        System.out.printf("Kelvin:     %.1fK%n", termo.getKelvin());

        // Definindo em Fahrenheit
        System.out.println("\n--- Definindo 32°F ---");
        termo.setFahrenheit(32.0);
        System.out.printf("Celsius:    %.1f°C (congelamento da água!)%n", termo.getCelsius());

        // Verificando limites
        System.out.println("\n--- Testando limites ---");
        System.out.println("Status: " + termo.getStatus());

        termo.setCelsius(40.0);
        System.out.println("40°C → Status: " + termo.getStatus());

        // Tentando temperatura impossível
        System.out.println("\n--- Tentando -300°C (abaixo do zero absoluto) ---");
        termo.setCelsius(-300.0);

        // Histórico
        System.out.println("\n--- Registrando leituras ---");
        RegistroTemperatura registro = new RegistroTemperatura("Sala de Servidores");
        registro.registrar(22.5);
        registro.registrar(23.1);
        registro.registrar(24.8);
        registro.registrar(28.3);
        registro.registrar(25.0);

        registro.exibirRelatorio();
    }
}

class Termometro {
    // Armazena SEMPRE em Celsius internamente
    private double temperaturaCelsius;

    // Limites: zero absoluto = -273.15°C
    private static final double ZERO_ABSOLUTO = -273.15;

    public Termometro(double celsius) {
        setTemperatura(celsius);
    }

    // Setter interno com validação
    private void setTemperatura(double celsius) {
        if (celsius < ZERO_ABSOLUTO) {
            System.out.println("  ✘ Impossível! Abaixo do zero absoluto (" + ZERO_ABSOLUTO + "°C).");
            return;
        }
        this.temperaturaCelsius = celsius;
    }

    // ===== SETTERS EM DIFERENTES UNIDADES =====

    public void setCelsius(double celsius) {
        setTemperatura(celsius);
    }

    public void setFahrenheit(double fahrenheit) {
        setTemperatura((fahrenheit - 32) * 5.0 / 9.0);
    }

    public void setKelvin(double kelvin) {
        setTemperatura(kelvin - 273.15);
    }

    // ===== GETTERS COM CONVERSÃO =====

    public double getCelsius() {
        return temperaturaCelsius;
    }

    public double getFahrenheit() {
        return (temperaturaCelsius * 9.0 / 5.0) + 32;
    }

    public double getKelvin() {
        return temperaturaCelsius + 273.15;
    }

    // Getter que retorna um STATUS baseado no valor
    public String getStatus() {
        if (temperaturaCelsius <= 0) return "❄️ CONGELANTE";
        if (temperaturaCelsius <= 15) return "🌬️ FRIO";
        if (temperaturaCelsius <= 25) return "😊 AGRADÁVEL";
        if (temperaturaCelsius <= 35) return "☀️ QUENTE";
        return "🔥 MUITO QUENTE";
    }
}

class RegistroTemperatura {
    private String local;
    private double[] leituras;
    private int total;

    public RegistroTemperatura(String local) {
        this.local = local;
        this.leituras = new double[100];
        this.total = 0;
    }

    public void registrar(double celsius) {
        if (total < 100) {
            leituras[total] = celsius;
            total++;
        }
    }

    public double getMedia() {
        if (total == 0) return 0;
        double soma = 0;
        for (int i = 0; i < total; i++) soma += leituras[i];
        return soma / total;
    }

    public double getMaxima() {
        if (total == 0) return 0;
        double max = leituras[0];
        for (int i = 1; i < total; i++) if (leituras[i] > max) max = leituras[i];
        return max;
    }

    public double getMinima() {
        if (total == 0) return 0;
        double min = leituras[0];
        for (int i = 1; i < total; i++) if (leituras[i] < min) min = leituras[i];
        return min;
    }

    public void exibirRelatorio() {
        System.out.println("══════════════════════════════════");
        System.out.println("  📊 Relatório: " + local);
        System.out.println("  Leituras: " + total);
        System.out.printf("  Mínima: %.1f°C%n", getMinima());
        System.out.printf("  Máxima: %.1f°C%n", getMaxima());
        System.out.printf("  Média:  %.1f°C%n", getMedia());
        System.out.println("══════════════════════════════════");
    }
}
