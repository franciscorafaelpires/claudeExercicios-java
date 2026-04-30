package solid.ocp;

interface PaymentMethod {
    void process();
}

class CreditCardPayment implements PaymentMethod {
    public void process() {
        System.out.println("Processing credit card payment...");
    }
}

class PayPalPayment implements PaymentMethod {
    public void process() {
        System.out.println("Processing PayPal payment...");
    }
}

class PaymentProcessor {
    public void process(PaymentMethod method) {
        method.process();
    }
}

public class PaymentAfter {
    public static void main(String[] args) {
        PaymentProcessor processor = new PaymentProcessor();
        processor.process(new CreditCardPayment());
        processor.process(new PayPalPayment());
    }
}
