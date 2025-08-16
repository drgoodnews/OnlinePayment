public abstract class Payment {
    protected double amount;

    public Payment(double amount) {
        this.amount = amount;
    }

    public abstract void processPayment();

    public void generateReceipt() {
        System.out.println("Receipt: Payment of $" + amount + " processed.");
    }
}
