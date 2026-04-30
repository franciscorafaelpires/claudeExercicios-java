/**
 * Exercício 15: Collections - Gerenciador de Contatos
 * 
 * Objetivo: Praticar as principais coleções do Java (List, Set, Map).
 * 
 * Conceitos ensinados:
 * - ArrayList: lista dinâmica
 * - HashSet: conjunto sem duplicatas
 * - HashMap: pares chave-valor
 * - Iteração sobre coleções
 * - Ordenação com Comparable e Collections.sort()
 */

import java.util.*;

public class Contato implements Comparable<Contato> {
    private String nome;
    private String email;
    private String telefone;
    
    public Contato(String nome, String email, String telefone) {
        this.nome = nome;
        this.email = email;
        this.telefone = telefone;
    }
    
    // Getters e Setters
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getTelefone() { return telefone; }
    public void setTelefone(String telefone) { this.telefone = telefone; }
    
    // Para usar em HashSet, precisamos sobrescrever equals() e hashCode()
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Contato contato = (Contato) o;
        return Objects.equals(email, contato.email);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(email);
    }
    
    // Comparable para ordenação por nome
    @Override
    public int compareTo(Contato outro) {
        return this.nome.compareTo(outro.nome);
    }
    
    @Override
    public String toString() {
        return "Contato{nome='" + nome + "', email='" + email + "', telefone='" + telefone + "'}";
    }
}

class GerenciadorContatos {
    // List: mantém ordem de inserção e permite duplicatas
    private List<Contato> listaContatos;
    
    // Set: não permite duplicatas (usamos email como critério)
    private Set<Contato> contatosUnicos;
    
    // Map: associações chave-valor (CPF -> Contato)
    private Map<String, Contato> mapaContatos;
    
    public GerenciadorContatos() {
        listaContatos = new ArrayList<>();
        contatosUnicos = new HashSet<>();
        mapaContatos = new HashMap<>();
    }
    
    // Adicionar contato em todas as coleções
    public void adicionarContato(Contato contato) {
        listaContatos.add(contato);
        contatosUnicos.add(contato);
        // Usar email como chave
        mapaContatos.put(contato.getEmail(), contato);
    }
    
    // List: buscar por índice
    public Contato buscarPorIndice(int indice) {
        if (indice >= 0 && indice < listaContatos.size()) {
            return listaContatos.get(indice);
        }
        return null;
    }
    
    // Map: buscar por email (chave)
    public Contato buscarPorEmail(String email) {
        return mapaContatos.get(email);
    }
    
    // List: remover
    public boolean remover(Contato contato) {
        boolean removido = listaContatos.remove(contato);
        contatosUnicos.remove(contato);
        // Também remove do map usando o email como chave
        if (removido) {
            mapaContatos.remove(contato.getEmail());
        }
        return removido;
    }
    
    // List:iterar
    public void listarTodos() {
        System.out.println("=== Lista de Contatos (Ordem de Inserção) ===");
        for (Contato c : listaContatos) {
            System.out.println(c);
        }
    }
    
    // Set: listar sem duplicatas
    public void listarUnicos() {
        System.out.println("\n=== Contatos Únicos (sem duplicatas) ===");
        for (Contato c : contatosUnicos) {
            System.out.println(c);
        }
    }
    
    // List: ordenar
    public void ordenarPorNome() {
        Collections.sort(listaContatos);
        System.out.println("\n=== Contatos Ordenados por Nome ===");
        for (Contato c : listaContatos) {
            System.out.println(c);
        }
    }
    
    // List: tamanho
    public int getTotalContatos() {
        return listaContatos.size();
    }
}

class TesteCollections {
    public static void main(String[] args) {
        GerenciadorContatos gerenciador = new GerenciadorContatos();
        
        // Criando contatos
        Contato c1 = new Contato("Ana", "ana@email.com", "1111-1111");
        Contato c2 = new Contato("Bruno", "bruno@email.com", "2222-2222");
        Contato c3 = new Contato("Carlos", "carlos@email.com", "3333-3333");
        Contato c4 = new Contato("Ana", "ana@email.com", "4444-4444"); // Email repetido!
        Contato c5 = new Contato("Diana", "diana@email.com", "5555-5555");
        
        // Adicionando
        System.out.println("=== Adicionando Contatos ===");
        gerenciador.adicionarContato(c1);
        gerenciador.adicionarContato(c2);
        gerenciador.adicionarContato(c3);
        gerenciador.adicionarContato(c4); // Não será adicionado ao Set (email duplicado)
        gerenciador.adicionarContato(c5);
        
        System.out.println("Total de contatos (List): " + gerenciador.getTotalContatos());
        
        // Listando
        gerenciador.listarTodos();
        
        // Listando únicos
        gerenciador.listarUnicos();
        
        // Buscar por email (Map)
        System.out.println("\n=== Busca por Email (Map) ===");
        Contato encontrado = gerenciador.buscarPorEmail("bruno@email.com");
        System.out.println("Encontrado: " + encontrado);
        
        // Buscar por índice (List)
        System.out.println("\n=== Busca por Índice (List) ===");
        System.out.println("Índice 2: " + gerenciador.buscarPorIndice(2));
        
        // Ordenar
        gerenciador.ordenarPorNome();
        
        // Remover
        System.out.println("\n=== Removendo Contato ===");
        gerenciador.remover(c2);
        gerenciador.listarTodos();
    }
}