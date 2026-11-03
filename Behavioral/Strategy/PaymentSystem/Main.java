public class Main {
    public static void main(String[] args) {
        PaymentService paymentService = new PaymentService(new PaypalPaymentStrategy());
        paymentService.makePayment(100);
    }
}
