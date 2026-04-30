package solid.ocp;

class PaymentProcessor {
    public void processPayment(String type) {
        // VIOLATION: If a new payment method is added, this class must be modified
        if (type.equalsIgnoreCase("CreditCard")) {
            System.out.println("Processing credit card payment...");
        } else if (type.equalsIgnoreCase("PayPal")) {
            System.out.println("Processing PayPal payment...");
        }
    }
}

public class PaymentBefore {
    public static void main(String[] args) {
        PaymentProcessor processor = new PaymentProcessor();
        processor.processPayment("CreditCard");
    }
}
