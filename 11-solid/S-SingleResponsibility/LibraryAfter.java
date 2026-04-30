package solid.srp;

import java.util.List;
import java.util.ArrayList;
import java.util.Date;

/**
 * EXEMPLO 5: Sistema de Biblioteca - APLICANDO SRP
 * 
 * SOLUÇÃO: Cada classe tem uma única responsabilidade bem definida
 */

// Classe 1: Modelo de dados da biblioteca
class Library {
    private List<String> books;
    private List<String> borrowedBooks;
    
    public Library() {
        this.books = new ArrayList<>();
        this.borrowedBooks = new ArrayList<>();
        books.add("Java Effective");
        books.add("Clean Code");
        books.add("Design Patterns");
    }
    
    public boolean hasBook(String bookName) {
        return books.contains(bookName);
    }
    
    public void removeBook(String bookName) {
        books.remove(bookName);
    }
    
    public void addBorrowedBook(String bookName) {
        borrowedBooks.add(bookName);
    }
    
    public List<String> getBooks() { return books; }
    public List<String> getBorrowedBooks() { return borrowedBooks; }
    public int getTotalBooks() { return books.size() + borrowedBooks.size(); }
}

// Classe 2: Registro de Empréstimo (única responsabilidade)
class LoanRecord {
    private String borrowerName;
    private Date borrowDate;
    private int loanDays;
    private List<String> borrowedBooks;
    
    public LoanRecord(String borrowerName, int loanDays) {
        this.borrowerName = borrowerName;
        this.loanDays = loanDays;
        this.borrowDate = new Date();
        this.borrowedBooks = new ArrayList<>();
    }
    
    public void addBook(String bookName) {
        borrowedBooks.add(bookName);
    }
    
    public String getBorrowerName() { return borrowerName; }
    public Date getBorrowDate() { return borrowDate; }
    public int getLoanDays() { return loanDays; }
    public List<String> getBorrowedBooks() { return borrowedBooks; }
}

// Classe 3: Calculadora de Multas (única responsabilidade)
class FineCalculator {
    public double calculate(LoanRecord loan) {
        long daysLate = (System.currentTimeMillis() - loan.getBorrowDate().getTime()) / (1000 * 60 * 60 * 24);
        if (daysLate > loan.getLoanDays()) {
            return (daysLate - loan.getLoanDays()) * 2.50;
        }
        return 0;
    }
}

// Classe 4: Serviço de Notificação (única responsabilidade)
class NotificationService {
    public void sendDueNotification(LoanRecord loan) {
        System.out.println("Enviando notificação para: " + loan.getBorrowerName());
        System.out.println("Livro(s) vencendo em breve: " + String.join(", ", loan.getBorrowedBooks()));
    }
}

// Classe 5: Gerador de Estatísticas (única responsabilidade)
class StatisticsGenerator {
    private FineCalculator fineCalculator;
    
    public StatisticsGenerator(FineCalculator fineCalculator) {
        this.fineCalculator = fineCalculator;
    }
    
    public void generate(Library library, LoanRecord loan) {
        System.out.println("=== ESTATÍSTICAS DA BIBLIOTECA ===");
        System.out.println("Total de livros: " + library.getTotalBooks());
        System.out.println("Livros disponíveis: " + library.getBooks().size());
        System.out.println("Livros emprestados: " + library.getBorrowedBooks().size());
        System.out.println("Multas pendentes: R$ " + fineCalculator.calculate(loan));
        System.out.println("============================");
    }
}

// Classe 6: Validador de Empréstimos (única responsabilidade)
class LoanValidator {
    private FineCalculator fineCalculator;
    
    public LoanValidator(FineCalculator fineCalculator) {
        this.fineCalculator = fineCalculator;
    }
    
    public boolean validate(LoanRecord loan) {
        if (loan.getBorrowedBooks().size() >= 5) {
            System.out.println("Limite de empréstimos atingido!");
            return false;
        }
        if (fineCalculator.calculate(loan) > 50) {
            System.out.println("Multas pendentes excedem o limite!");
            return false;
        }
        return true;
    }
}

// Classe principal orquestrando tudo
public class LibraryAfter {
    public static void main(String[] args) {
        // Criando biblioteca e registro de empréstimo
        Library library = new Library();
        LoanRecord loan = new LoanRecord("Maria Santos", 7);
        
        // Validando e realizando empréstimo
        String bookName = "Java Effective";
        if (library.hasBook(bookName)) {
            library.removeBook(bookName);
            library.addBorrowedBook(bookName);
            loan.addBook(bookName);
            System.out.println(bookName + " emprestado para " + loan.getBorrowerName());
        }
        
        // Calculadora e validador
        FineCalculator fineCalculator = new FineCalculator();
        LoanValidator loanValidator = new LoanValidator(fineCalculator);
        loanValidator.validate(loan);
        
        // Notificando
        NotificationService notificationService = new NotificationService();
        notificationService.sendDueNotification(loan);
        
        // Gerando estatísticas
        StatisticsGenerator statsGenerator = new StatisticsGenerator(fineCalculator);
        statsGenerator.generate(library, loan);
        
        System.out.println("\nOperação concluída!");
    }
}
