public class BankTransferPayment extends Payment {
    private String accountNumber;
    private String bankName;

    public BankTransferPayment(double amount, String accountNumber, String bankName) {
        super(amount);
        this.accountNumber = accountNumber;
        this.bankName = bankName;
    }

    @Override
    public void processPayment() {
        System.out.println();
        System.out.println("Processing Bank Transfer of $" + amount + " from account " + accountNumber);
    }
}
