import java.util.List;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        List<Payment> payments = new ArrayList<>();
        payments.add(new CreditCardPayment(150.0, "1234-5678-9012-3456", "123", "12/25"));
        payments.add(new PayPalPayment(75.0, "user@example.com", "securePass"));
        payments.add(new BankTransferPayment(200.0, "987654321", "Global Bank"));

        PaymentProcessor processor = new PaymentProcessor(payments);
        processor.processAll();

        System.out.println("\n--- Manual Refund Example ---");

        // Explicitly use RefundablePayment
        RefundablePayment refundable = new PayPalPayment(50.0, "refund@example.com", "myPass123");
        refundable.processPayment();   // normal processing
        refundable.generateReceipt();  // receipt
        refundable.refund();           // manual refund
    }
}
