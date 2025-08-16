public interface SecureTransaction {
    boolean authenticateUser();
    boolean validateTransaction();
}
