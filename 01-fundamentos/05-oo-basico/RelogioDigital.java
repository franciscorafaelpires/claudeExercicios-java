/**
 * Exemplo: Relógio Digital - Estado interno e métodos de negócio
 *
 * Conceitos ensinados:
 * - Estado interno do objeto (atributos mudam ao longo do tempo)
 * - Métodos que alteram o estado
 * - Lógica de negócio dentro dos métodos
 * - Método toString() para representação textual
 *
 * CENÁRIO: Um relógio digital que avança segundos, minutos e horas.
 */
public class RelogioDigital {
    public static void main(String[] args) {
        System.out.println("=== RELÓGIO DIGITAL ===\n");

        // Criando relógio perto da virada do dia
        Relogio relogio = new Relogio(23, 58, 55);
        System.out.println("Hora inicial: " + relogio);

        // Avançando segundo a segundo - veja a virada!
        System.out.println("\n--- Avançando segundos ---");
        for (int i = 0; i < 10; i++) {
            relogio.avancarSegundo();
            System.out.println("  " + relogio);
        }

        // Comparando horários
        System.out.println("\n--- Comparando horários ---");
        Relogio r1 = new Relogio(14, 30, 0);
        Relogio r2 = new Relogio(9, 15, 0);
        System.out.println(r1 + " é depois de " + r2 + "? " + r1.ehDepoisDe(r2));

        // Diferença entre horários
        int diff = r1.diferencaEmSegundos(r2);
        System.out.println("Diferença: " + (diff / 3600) + "h " + ((diff % 3600) / 60) + "min");
    }
}

class Relogio {
    private int hora;
    private int minuto;
    private int segundo;

    public Relogio(int hora, int minuto, int segundo) {
        this.hora = (hora >= 0 && hora <= 23) ? hora : 0;
        this.minuto = (minuto >= 0 && minuto <= 59) ? minuto : 0;
        this.segundo = (segundo >= 0 && segundo <= 59) ? segundo : 0;
    }

    public void avancarSegundo() {
        segundo++;
        if (segundo >= 60) { segundo = 0; minuto++; }
        if (minuto >= 60) { minuto = 0; hora++; }
        if (hora >= 24) { hora = 0; }
    }

    public int toSegundos() {
        return hora * 3600 + minuto * 60 + segundo;
    }

    public boolean ehDepoisDe(Relogio outro) {
        return this.toSegundos() > outro.toSegundos();
    }

    public int diferencaEmSegundos(Relogio outro) {
        return Math.abs(this.toSegundos() - outro.toSegundos());
    }

    public String toString() {
        return String.format("%02d:%02d:%02d", hora, minuto, segundo);
    }
}
