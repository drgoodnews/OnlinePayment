public abstract class RefundablePayment extends Payment {
    public RefundablePayment(double amount) {
        super(amount);
    }

    public abstract void refund();

}
