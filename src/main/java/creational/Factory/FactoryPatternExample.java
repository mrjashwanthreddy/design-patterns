package creational.Factory;

enum PaymentMethod {
    CREDIT_CARD, PAYPAL;
}

// product class
interface Payment {
    void processPayment();
}

// Implementation of product class - concrete product classes
class CreditCardPayment implements Payment {
    @Override
    public void processPayment() {
        System.out.println(" Processing credit card payment ");
    }
}

class PaypalPayment implements Payment {
    @Override
    public void processPayment() {
        System.out.println(" Processing paypal payment ");
    }
}

// factory method
class PaymentFactory {
    public static Payment createPayment(PaymentMethod paymentMethod) {
        if (paymentMethod == PaymentMethod.CREDIT_CARD) {
            return new CreditCardPayment();
        } else {
            return new PaypalPayment();
        }
    }
}

public class FactoryPatternExample {
    public static void main(String[] args) {
        // Using the factory to create Credit Card and PayPal payments
        Payment payment = PaymentFactory.createPayment(PaymentMethod.CREDIT_CARD);
        payment.processPayment();
        payment = PaymentFactory.createPayment(PaymentMethod.PAYPAL);
        payment.processPayment();
    }
}
