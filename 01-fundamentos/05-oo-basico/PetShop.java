/**
 * Exemplo: Pet Shop - Objetos interagindo entre si
 *
 * Conceitos ensinados:
 * - Objetos como parâmetros de métodos
 * - Objetos como retorno de métodos
 * - Interação entre objetos (um objeto usa outro)
 * - Arrays de objetos
 *
 * CENÁRIO: Um pet shop onde animais pertencem a donos,
 * e a clínica registra consultas.
 */
public class PetShop {
    public static void main(String[] args) {
        System.out.println("=== PET SHOP - Objetos Interagindo ===\n");

        // -------- CRIANDO DONOS --------
        System.out.println("--- Registrando Donos ---");
        Dono dono1 = new Dono("Ana", "(11) 99999-1111");
        Dono dono2 = new Dono("Bruno", "(21) 88888-2222");

        // -------- CRIANDO PETS --------
        System.out.println("\n--- Registrando Pets ---");
        Pet pet1 = new Pet("Rex", "Cachorro", 3, dono1);      // Pet recebe dono como parâmetro!
        Pet pet2 = new Pet("Mia", "Gata", 2, dono1);          // Ana tem 2 pets
        Pet pet3 = new Pet("Thor", "Cachorro", 5, dono2);

        pet1.exibirFicha();
        pet2.exibirFicha();
        pet3.exibirFicha();

        // -------- CLÍNICA VETERINÁRIA --------
        System.out.println("\n--- Consultas Veterinárias ---");
        ClinicaVet clinica = new ClinicaVet("PetSaúde");

        clinica.registrarConsulta(pet1, "Vacinação anual");
        clinica.registrarConsulta(pet3, "Exame de sangue");
        clinica.registrarConsulta(pet2, "Castração");
        clinica.registrarConsulta(pet1, "Retorno - vacina");

        // -------- RELATÓRIO --------
        System.out.println("\n--- Relatório da Clínica ---");
        clinica.exibirRelatorio();

        // -------- BUSCANDO CONSULTAS POR PET --------
        System.out.println("\n--- Consultas do Rex ---");
        int consultasRex = clinica.contarConsultas(pet1);
        System.out.println(pet1.getNome() + " teve " + consultasRex + " consulta(s).");

        // -------- COMPARANDO PETS --------
        System.out.println("\n--- Comparação de Pets ---");
        System.out.println(pet1.getNome() + " é mais velho que " + pet2.getNome() + "? "
                + pet1.maisVelhoQue(pet2));
    }
}

/**
 * CLASSE DONO - O proprietário do animal
 */
class Dono {
    String nome;
    String telefone;

    public Dono(String nome, String telefone) {
        this.nome = nome;
        this.telefone = telefone;
    }

    public String getNome() { return nome; }
    public String getTelefone() { return telefone; }

    public String toString() {
        return nome + " (" + telefone + ")";
    }
}

/**
 * CLASSE PET - O animal do pet shop
 * Demonstra COMPOSIÇÃO: Pet TEM UM Dono (objeto dentro de objeto)
 */
class Pet {
    String nome;
    String especie;
    int idade;
    Dono dono;  // <--- Objeto Dono como atributo! Isso é COMPOSIÇÃO.

    // Construtor recebe um objeto Dono como parâmetro
    public Pet(String nome, String especie, int idade, Dono dono) {
        this.nome = nome;
        this.especie = especie;
        this.idade = idade;
        this.dono = dono;
    }

    public void exibirFicha() {
        System.out.println("┌─────────────────────────────────┐");
        System.out.println("  🐾 " + nome);
        System.out.println("  Espécie: " + especie);
        System.out.println("  Idade: " + idade + " anos");
        System.out.println("  Dono: " + dono);  // Chama dono.toString() automaticamente!
        System.out.println("└─────────────────────────────────┘");
    }

    // Método que recebe outro Pet como parâmetro
    public boolean maisVelhoQue(Pet outroPet) {
        return this.idade > outroPet.idade;
    }

    // Getters
    public String getNome() { return nome; }
    public String getEspecie() { return especie; }
    public int getIdade() { return idade; }
    public Dono getDono() { return dono; }
}

/**
 * CLASSE CLÍNICA VETERINÁRIA
 * Registra consultas usando arrays de objetos.
 */
class ClinicaVet {
    String nomeClinica;
    Pet[] petsAtendidos;
    String[] descricoes;
    int totalConsultas;

    public ClinicaVet(String nomeClinica) {
        this.nomeClinica = nomeClinica;
        this.petsAtendidos = new Pet[50];
        this.descricoes = new String[50];
        this.totalConsultas = 0;
    }

    // Método recebe um Pet como parâmetro
    public void registrarConsulta(Pet pet, String descricao) {
        petsAtendidos[totalConsultas] = pet;
        descricoes[totalConsultas] = descricao;
        totalConsultas++;
        System.out.println("  ✔ Consulta registrada: " + pet.getNome()
                + " - " + descricao);
    }

    // Contar consultas de um pet específico
    public int contarConsultas(Pet pet) {
        int count = 0;
        for (int i = 0; i < totalConsultas; i++) {
            // Comparando objetos: mesmo nome = mesmo pet
            if (petsAtendidos[i].getNome().equals(pet.getNome())) {
                count++;
            }
        }
        return count;
    }

    // Relatório geral
    public void exibirRelatorio() {
        System.out.println("════════════════════════════════════");
        System.out.println("  Clínica: " + nomeClinica);
        System.out.println("  Total de consultas: " + totalConsultas);
        System.out.println("════════════════════════════════════");
        for (int i = 0; i < totalConsultas; i++) {
            System.out.printf("  %d. %-10s | %-25s | Dono: %s%n",
                    (i + 1),
                    petsAtendidos[i].getNome(),
                    descricoes[i],
                    petsAtendidos[i].getDono().getNome());
        }
    }
}
