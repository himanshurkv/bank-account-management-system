/**
 * CurrentAccount IS-A BankAccount (an everyday account).
 * Rule: the balance can go below 0, but only down to the overdraft limit.
 */
public class CurrentAccount extends BankAccount {

    public static final double OVERDRAFT_LIMIT = 500.0;

    public CurrentAccount(String ownerName, double balance) {
        super(ownerName, balance);
    }

    // Overriding: Current accounts may go down to -500
    @Override
    public boolean withdraw(double amount) {
        if (amount <= 0) {
            return false;
        }
        if (getBalance() - amount < -OVERDRAFT_LIMIT) {
            return false;
        }
        setBalance(getBalance() - amount);
        return true;
    }

    @Override
    public String getAccountType() {
        return "Current";
    }
}
