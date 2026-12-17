import java.util.ArrayList;

/**
 * The Bank HAS-A list of accounts.
 * It opens accounts and finds them by their account number.
 */
public class Bank {

    // One list holds BOTH Savings and Current accounts (polymorphism)
    private ArrayList<BankAccount> accounts;

    public Bank() {
        accounts = new ArrayList<>();
    }

    // Creates the right type of account and adds it to the list.
    // Returns null if the type is not S or C.
    public BankAccount openAccount(String ownerName, String type, double startingBalance) {
        BankAccount account;
        if (type.equals("S")) {
            account = new SavingsAccount(ownerName, startingBalance);
        } else if (type.equals("C")) {
            account = new CurrentAccount(ownerName, startingBalance);
        } else {
            return null;
        }
        accounts.add(account);
        return account;
    }

    // Returns the account with this number, or null if it does not exist
    public BankAccount findAccount(int accountNumber) {
        for (BankAccount account : accounts) {
            if (account.getAccountNumber() == accountNumber) {
                return account;
            }
        }
        return null;
    }
}
