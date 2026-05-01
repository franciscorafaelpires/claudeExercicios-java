/**
 * Exemplo: Múltiplas Interfaces - Uma classe, vários contratos
 *
 * Conceitos ensinados:
 * - Uma classe pode implementar VÁRIAS interfaces
 * - Diferença para herança (Java só permite UMA superclasse)
 * - Combinação de capacidades via interfaces
 *
 * CENÁRIO: Smartphone que é Telefone + Câmera + GPS + Reprodutor de Música.
 */
public class MultiplasInterfaces {
    public static void main(String[] args) {
        System.out.println("=== MÚLTIPLAS INTERFACES ===\n");

        // Smartphone implementa 4 interfaces!
        Smartphone phone = new Smartphone("iPhone 15", "Apple");

        // Usando como Telefone
        System.out.println("--- Como Telefone ---");
        Telefonavel tel = phone;  // Visto APENAS como telefone
        tel.ligar("(11) 99999-0000");
        tel.desligar();

        // Usando como Câmera
        System.out.println("\n--- Como Câmera ---");
        Fotografavel cam = phone;
        cam.tirarFoto();
        cam.gravarVideo(30);

        // Usando como GPS
        System.out.println("\n--- Como GPS ---");
        Navegavel gps = phone;
        gps.navegar(-23.5505, -46.6333);

        // Usando como Player
        System.out.println("\n--- Como Player ---");
        Reproduzivel player = phone;
        player.reproduzir("Bohemian Rhapsody");
        player.pausar();

        // Todas as funcionalidades juntas
        System.out.println("\n--- Usando TODAS as funções ---");
        phone.ligar("(21) 88888-1111");
        phone.desligar();
        phone.tirarFoto();
        phone.navegar(-22.9068, -43.1729);
        phone.reproduzir("Imagine");

        // Tablet implementa 3 das 4 interfaces (sem Telefonavel)
        System.out.println("\n\n--- Tablet (sem telefone) ---");
        Tablet tablet = new Tablet("iPad", "Apple");
        // tablet.ligar("123");  // ERRO! Tablet não é Telefonavel
        tablet.tirarFoto();     // OK! Tablet é Fotografavel
        tablet.navegar(-23.5505, -46.6333);  // OK!
        tablet.reproduzir("Podcast Java");     // OK!

        // Verificando capacidades
        System.out.println("\n--- Verificando capacidades ---");
        verificarCapacidades("Smartphone", phone);
        verificarCapacidades("Tablet", tablet);
    }

    static void verificarCapacidades(String nome, Object obj) {
        System.out.println("\n  " + nome + ":");
        System.out.println("    Telefone? " + (obj instanceof Telefonavel ? "✅" : "❌"));
        System.out.println("    Câmera?   " + (obj instanceof Fotografavel ? "✅" : "❌"));
        System.out.println("    GPS?      " + (obj instanceof Navegavel ? "✅" : "❌"));
        System.out.println("    Player?   " + (obj instanceof Reproduzivel ? "✅" : "❌"));
    }
}

// ===== INTERFACES =====

interface Telefonavel {
    void ligar(String numero);
    void desligar();
}

interface Fotografavel {
    void tirarFoto();
    void gravarVideo(int segundos);
}

interface Navegavel {
    void navegar(double latitude, double longitude);
}

interface Reproduzivel {
    void reproduzir(String titulo);
    void pausar();
}

// ===== SMARTPHONE: implementa TODAS as 4 interfaces =====
class Smartphone implements Telefonavel, Fotografavel, Navegavel, Reproduzivel {
    private String modelo;
    private String marca;

    public Smartphone(String modelo, String marca) {
        this.modelo = modelo;
        this.marca = marca;
    }

    // Telefonavel
    @Override
    public void ligar(String numero) {
        System.out.println("  📞 " + modelo + " ligando para " + numero + "...");
    }

    @Override
    public void desligar() {
        System.out.println("  📴 Chamada encerrada.");
    }

    // Fotografavel
    @Override
    public void tirarFoto() {
        System.out.println("  📸 " + modelo + ": Foto tirada! (48MP)");
    }

    @Override
    public void gravarVideo(int segundos) {
        System.out.println("  🎥 Gravando vídeo por " + segundos + "s em 4K...");
    }

    // Navegavel
    @Override
    public void navegar(double lat, double lng) {
        System.out.printf("  🗺️ Navegando para (%.4f, %.4f)...%n", lat, lng);
    }

    // Reproduzivel
    @Override
    public void reproduzir(String titulo) {
        System.out.println("  🎵 Tocando: " + titulo);
    }

    @Override
    public void pausar() {
        System.out.println("  ⏸️ Pausado.");
    }
}

// ===== TABLET: implementa 3 interfaces (sem Telefonavel) =====
class Tablet implements Fotografavel, Navegavel, Reproduzivel {
    private String modelo;
    private String marca;

    public Tablet(String modelo, String marca) {
        this.modelo = modelo;
        this.marca = marca;
    }

    @Override
    public void tirarFoto() {
        System.out.println("  📸 " + modelo + ": Foto tirada! (12MP)");
    }

    @Override
    public void gravarVideo(int segundos) {
        System.out.println("  🎥 Gravando vídeo por " + segundos + "s...");
    }

    @Override
    public void navegar(double lat, double lng) {
        System.out.printf("  🗺️ Navegando para (%.4f, %.4f)...%n", lat, lng);
    }

    @Override
    public void reproduzir(String titulo) {
        System.out.println("  🎵 Tocando: " + titulo);
    }

    @Override
    public void pausar() {
        System.out.println("  ⏸️ Pausado.");
    }
}
