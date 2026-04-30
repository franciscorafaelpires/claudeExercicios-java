/**
 * Exercício 17: Lambda e Stream API
 * 
 * Objetivo: Praticar expressões lambda e Stream API do Java 8+.
 * 
 * Conceitos ensinados:
 * - Expressões lambda (sintaxe abreviada)
 * - Interfaces funcionais (Predicate, Function, Consumer)
 * - Stream API: map, filter, reduce, collect
 * - Method references
 * - Optional
 */

import java.util.*;
import java.util.stream.*;

public class Produto {
    private String nome;
    private double preco;
    private String categoria;
    private boolean disponivel;
    
    public Produto(String nome, double preco, String categoria, boolean disponivel) {
        this.nome = nome;
        this.preco = preco;
        this.categoria = categoria;
        this.disponivel = disponivel;
    }
    
    public String getNome() { return nome; }
    public double getPreco() { return preco; }
    public String getCategoria() { return categoria; }
    public boolean isDisponivel() { return disponivel; }
    
    @Override
    public String toString() {
        return String.format("Produto{nome='%s', preco=%.2f, categoria='%s', disponivel=%s}",
            nome, preco, categoria, disponivel);
    }
}

class OperacoesLambda {
    // Exemplo de method reference
    public static void imprimir(String texto) {
        System.out.println(texto);
    }
    
    // Filtrar produtos por categoria
    public static List<Produto> filtrarPorCategoria(List<Produto> produtos, String categoria) {
        return produtos.stream()
            .filter(p -> p.getCategoria().equals(categoria))
            .collect(Collectors.toList());
    }
    
    // Filtrar produtos por preço máximo
    public static List<Produto> filtrarPorPrecoMaximo(List<Produto> produtos, double precoMax) {
        return produtos.stream()
            .filter(p -> p.getPreco() <= precoMax)
            .collect(Collectors.toList());
    }
    
    // Calcular preço médio
    public static double calcularPrecoMedio(List<Produto> produtos) {
        return produtos.stream()
            .mapToDouble(Produto::getPreco)
            .average()
            .orElse(0.0);
    }
    
    // Converter nomes para maiúsculas
    public static List<String> getNomesMaiusculos(List<Produto> produtos) {
        return produtos.stream()
            .map(Produto::getNome)
            .map(String::toUpperCase)
            .collect(Collectors.toList());
    }
    
    // Aplicar desconto com Function
    public static List<Produto> aplicarDesconto(List<Produto> produtos, double percentual) {
        return produtos.stream()
            .map(p -> new Produto(
                p.getNome(),
                p.getPreco() * (1 - percentual/100),
                p.getCategoria(),
                p.isDisponivel()
            ))
            .collect(Collectors.toList());
    }
    
    // Agrupar por categoria
    public static Map<String, List<Produto>> agruparPorCategoria(List<Produto> produtos) {
        return produtos.stream()
            .collect(Collectors.groupingBy(Produto::getCategoria));
    }
    
    // Somar preços (reduce)
    public static double somarPrecos(List<Produto> produtos) {
        return produtos.stream()
            .map(Produto::getPreco)
            .reduce(0.0, Double::sum);
    }
    
    // Optional - encontrar produto
    public static Optional<Produto> encontrarProduto(List<Produto> produtos, String nome) {
        return produtos.stream()
            .filter(p -> p.getNome().equalsIgnoreCase(nome))
            .findFirst();
    }
    
    // Contar produtos disponíveis
    public static long contarDisponiveis(List<Produto> produtos) {
        return produtos.stream()
            .filter(Produto::isDisponivel)
            .count();
    }
}

class TesteLambdaStreams {
    public static void main(String[] args) {
        // Criar lista de produtos
        List<Produto> produtos = Arrays.asList(
            new Produto("Notebook", 2500.00, "Eletrônicos", true),
            new Produto("Mouse", 89.90, "Eletrônicos", true),
            new Produto("Teclado", 150.00, "Eletrônicos", false),
            new Produto("Cadeira", 450.00, "Móveis", true),
            new Produto("Mesa", 800.00, "Móveis", true),
            new Produto("Monitor", 1200.00, "Eletrônicos", true),
            new Produto("Caneta", 5.00, "Papelaria", true),
            new Produto("Caderno", 25.00, "Papelaria", false)
        );
        
        System.out.println("=== Demonstrando Lambda e Streams ===\n");
        
        // 1. Filtrar por categoria
        System.out.println("--- Produtos de Eletrônicos ---");
        OperacoesLambda.filtrarPorCategoria(produtos, "Eletrônicos")
            .forEach(System.out::println);
        
        // 2. Filtrar por preço
        System.out.println("\n--- Produtos até R$ 200 ---");
        OperacoesLambda.filtrarPorPrecoMaximo(produtos, 200)
            .forEach(System.out::println);
        
        // 3. Preço médio
        System.out.println("\n--- Preço Médio ---");
        System.out.printf("Preço médio: R$ %.2f%n", OperacoesLambda.calcularPrecoMedio(produtos));
        
        // 4. Nomes em maiúsculas
        System.out.println("\n--- Nomes em Maiúsculas ---");
        OperacoesLambda.getNomesMaiusculos(produtos)
            .forEach(System.out::println);
        
        // 5. Aplicar desconto de 10%
        System.out.println("\n--- Com Desconto de 10% ---");
        OperacoesLambda.aplicarDesconto(produtos, 10)
            .forEach(System.out::println);
        
        // 6. Agrupar por categoria
        System.out.println("\n--- Agrupados por Categoria ---");
        OperacoesLambda.agruparPorCategoria(produtos)
            .forEach((cat, prods) -> {
                System.out.println(cat + ": " + prods.size() + " produtos");
            });
        
        // 7. Somar preços
        System.out.println("\n--- Soma Total ---");
        System.out.printf("Total: R$ %.2f%n", OperacoesLambda.somarPrecos(produtos));
        
        // 8. Optional - encontrar produto
        System.out.println("\n--- Buscar Produto ---");
        OperacoesLambda.encontrarProduto(produtos, "Mouse")
            .ifPresentOrElse(
                p -> System.out.println("Encontrado: " + p),
                () -> System.out.println("Produto não encontrado")
            );
        
        // Produto não existente
        OperacoesLambda.encontrarProduto(produtos, "Iphone")
            .ifPresentOrElse(
                p -> System.out.println("Encontrado: " + p),
                () -> System.out.println("Produto não encontrado")
            );
        
        // 9. Contar disponíveis
        System.out.println("\n--- Produtos Disponíveis ---");
        System.out.println("Total disponíveis: " + OperacoesLambda.contarDisponiveis(produtos));
        
        // 10. Demonstração de lambda com predicate
        System.out.println("\n--- Lambda com Predicate ---");
        Predicate<Produto> precoAlto = p -> p.getPreco() > 500;
        Predicate<Produto> disponivel = Produto::isDisponivel;
        
        produtos.stream()
            .filter(precoAlto.and(disponivel))
            .forEach(System.out::println);
    }
}