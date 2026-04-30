import java.util.Scanner;

public class ExpandirAbreviacoes {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("Digite string comprimida (ex: a3b2c1):");
        System.out.print("Input: ");
        String comprimida = scanner.nextLine();
        
        String expandida = expandir(comprimida);
        
        System.out.println("\nComprimida: " + comprimida);
        System.out.println("Expandida: " + expandida);
        
        scanner.close();
    }
    
    public static String expandir(String comprimida) {
        StringBuilder resultado = new StringBuilder();
        
        for (int i = 0; i < comprimida.length(); i++) {
            char c = comprimida.charAt(i);
            
            if (Character.isLetter(c)) {
                // Próximo caractere deve ser número
                if (i + 1 < comprimida.length() && Character.isDigit(comprimida.charAt(i + 1))) {
                    int quantidade = Character.getNumericValue(comprimida.charAt(i + 1));
                    
                    // Repete o caractere
                    for (int j = 0; j < quantidade; j++) {
                        resultado.append(c);
                    }
                    
                    i++; // Pula o número
                } else {
                    resultado.append(c);
                }
            }
        }
        
        return resultado.toString();
    }
}