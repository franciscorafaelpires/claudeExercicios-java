package solid.srp;

import java.util.List;
import java.util.ArrayList;
import java.util.Date;

/**
 * EXEMPLO 5: Sistema de Biblioteca
 * 
 * VIOLAÇÃO DO SRP: A classe Library faz tudo:
 * 1. Gerencia livros e empréstimos
 * 2. Calcula multas por atraso
 * 3. Envia notificações de vencimento
 * 4. Gera estatísticas de uso
 * 5. Valida regras de empréstimo
 */
public class LibraryBefore {
    
    private List<String> books;
    private List<String> borrowedBooks;
    private String borrowerName;
    private Date borrowDate;
    private int loanDays;
    
    public LibraryBefore() {
        this.books = new ArrayList<>();
        this.borrowedBooks = new ArrayList<>();
        books.add("Java Effective");
        books.add("Clean Code");
        books.add("Design Patterns");
    }
    
    // Responsabilidade 1: Emprestar livro
    public void borrowBook(String bookName, String borrowerName, int loanDays) {
        if (books.contains(bookName)) {
            books.remove(bookName);
            borrowedBooks.add(bookName);
            this.borrowerName = borrowerName;
            this.loanDays = loanDays;
            this.borrowDate = new Date();
            System.out.println(bookName + " emprestado para " + borrowerName);
        }
    }
    
    // Responsabilidade 2: Calcular multa (deveria estar em outra classe)
    public double calculateFine() {
        long daysLate = (System.currentTimeMillis() - borrowDate.getTime()) / (1000 * 60 * 60 * 24);
        if (daysLate > loanDays) {
            return (daysLate - loanDays) * 2.50; // R$ 2,50 por dia de atraso
        }
        return 0;
    }
    
    // Responsabilidade 3: Enviar notificação (deveria estar em outra classe)
    public void sendDueNotification() {
        System.out.println("Enviando notificação para: " + borrowerName);
        System.out.println("Livro(s) vencendo em breve: " + String.join(", ", borrowedBooks));
    }
    
    // Responsabilidade 4: Gerar estatísticas (deveria estar em outra classe)
    public void generateStatistics() {
        System.out.println("=== ESTATÍSTICAS DA BIBLIOTECA ===");
        System.out.println("Total de livros: " + (books.size() + borrowedBooks.size()));
        System.out.println("Livros disponíveis: " + books.size());
        System.out.println("Livros emprestados: " + borrowedBooks.size());
        System.out.println("Multas pendentes: R$ " + calculateFine());
        System.out.println("============================");
    }
    
    // Responsabilidade 5: Validar empréstimo (deveria estar em outra classe)
    public boolean validateLoan() {
        if (borrowedBooks.size() >= 5) {
            System.out.println("Limite de empréstimos atingido!");
            return false;
        }
        if (calculateFine() > 50) {
            System.out.println("Multas pendentes excedem o limite!");
            return false;
        }
        return true;
    }
}
