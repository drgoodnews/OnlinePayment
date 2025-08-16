import java.util.List;

public class PaymentProcessor {
    private List<Payment> payments;

    public PaymentProcessor(List<Payment> payments) {
        this.payments = payments;
    }

    public void processAll() {
        for (Payment payment : payments) {
            if (payment instanceof SecureTransaction securePayment) {
                if (securePayment.authenticateUser() && securePayment.validateTransaction()) {
                    payment.processPayment();
                } else {
                    System.out.println("Payment" +  payment.getClass().getName() + " failed security checks!");
                    continue;
                }
            } else {
                payment.processPayment();
            }

            payment.generateReceipt();

            if (payment instanceof RefundablePayment refundable) {
                refundable.refund();
            }
        }
    }
}
