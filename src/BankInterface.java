public interface BankInterface {
    String fetchBalance( String password);
    double addMoney( double amount);
    String withdraw( String password , double amount);
    String changePassword( String oldPassword , String newPassword);
    double calculateIntrest( double years);
}
