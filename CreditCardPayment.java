public class CreditCardPayment extends RefundablePayment implements SecureTransaction{
    private String cardNumber;
    private String cvv;
    private String expiryDate;

    public CreditCardPayment(double amount, String cardNumber, String cvv, String expiryDate) {
        super(amount);
        this.cardNumber = cardNumber;
        this.cvv = cvv;
        this.expiryDate = expiryDate;
    }

    @Override
    public boolean authenticateUser() {
        System.out.println();
        System.out.println("Authenticating Credit Card holder...");
        return true; // Assume success
    }

    @Override
    public boolean validateTransaction() {
        System.out.println("Validating Credit Card details...");
        return true; // Assume success
    }

    @Override
    public void processPayment() {
        System.out.println("Processing Credit Card payment of $" + amount);
    }

    @Override
    public void refund() {
        System.out.println("Refunding Credit Card payment of $" + amount);
    }
}
