/**
 * SavingsAccount IS-A BankAccount.
 * Rule: the balance must never go below the minimum balance.
 */
public class SavingsAccount extends BankAccount {

    // final = constant, cannot be changed
    public static final double MINIMUM_BALANCE = 100.0;

    public SavingsAccount(String ownerName, double balance) {
        super(ownerName, balance); // calls the BankAccount constructor
    }

    // Overriding: Savings accounts must always keep at least 100
    @Override
    public boolean withdraw(double amount) {
        if (amount <= 0) {
            return false;
        }
        if (getBalance() - amount < MINIMUM_BALANCE) {
            return false;
        }
        setBalance(getBalance() - amount);
        return true;
    }

    @Override
    public String getAccountType() {
        return "Savings";
    }
}
