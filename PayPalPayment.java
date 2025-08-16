public class PayPalPayment extends RefundablePayment implements SecureTransaction{
    private String email;
    private String password;

    public PayPalPayment(double amount, String email, String password) {
        super(amount);
        this.email = email;
        this.password = password;
    }

    @Override
    public boolean authenticateUser() {
        System.out.println();
        System.out.println("Authenticating PayPal user...");
        return true; // Assume success
    }

    @Override
    public boolean validateTransaction() {
        System.out.println("Validating PayPal account...");
        return true; // Assume success
    }

    @Override
    public void processPayment() {
        System.out.println("Processing PayPal payment of $" + amount);
    }

    @Override
    public void refund() {
        System.out.println("Refunding PayPal payment of $" + amount);
    }
}
