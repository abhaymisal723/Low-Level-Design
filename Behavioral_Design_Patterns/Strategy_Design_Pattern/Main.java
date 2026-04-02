public class Main {
    public static void main(String[] args) {
        PaymentProcessor paymentProcessor = new PaymentProcessor(new CreditCardPayment());
        paymentProcessor.processPayment();
        paymentProcessor.setPaymentStrategy(new PayPalPayment());
        paymentProcessor.processPayment();
        paymentProcessor.setPaymentStrategy(new BankTransferPayment());
        paymentProcessor.processPayment();
    }
}