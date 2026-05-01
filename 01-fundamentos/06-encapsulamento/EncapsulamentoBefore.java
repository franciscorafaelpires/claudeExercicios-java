package poo.basico;

/**
 * EXEMPLO BEFORE: Encapsulamento Simplificado
 *
 * Demonstra um código que expõe dados do objeto sem validação.
 */
public class EncapsulamentoBefore {
    // Atributos públicos expostos (não recomendado)
    public double saldo;

    public EncapsulamentoBefore(double saldoInicial) {
        saldo = saldoInicial;
    }

    public void depositar(double valor) {
        saldo += valor; // Nenhum check!
    }

    public boolean sacar(double valor) {
        saldo -= valor; // Nenhum check!
        return true;
    }
}

class DemoEncapsulamentoBefore {
    public static void main(String[] args) {
        EncapsulamentoBefore c = new EncapsulamentoBefore(1000);
        System.out.println("Saldo inicial: " + c.saldo);
        c.depositar(-200); // Negativo permitido!
        System.out.println("Saldo após depósito negativo: " + c.saldo);
        c.sacar(5000); // Saldo negativo permitido!
        System.out.println("Saldo após saque alto: " + c.saldo);
    }
}
