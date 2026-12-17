/**
 * BankAccount is ABSTRACT: the bank never opens a plain "BankAccount",
 * only a SavingsAccount or a CurrentAccount.
 * It holds what ALL accounts have in common: number, owner and balance.
 */
public abstract class BankAccount {

    // static: ONE counter shared by all accounts, so every account gets a new number
    private static int nextAccountNumber = 1001;

    // private fields = encapsulation (only changed through the methods below)
    private int accountNumber;
    private String ownerName;
    private double balance;

    public BankAccount(String ownerName, double balance) {
        this.accountNumber = nextAccountNumber;
        nextAccountNumber++;
        this.ownerName = ownerName;
        this.balance = balance;
    }

    public int getAccountNumber() {
        return accountNumber;
    }

    public String getOwnerName() {
        return ownerName;
    }

    // Check balance
    public double getBalance() {
        return balance;
    }

    // protected: only subclasses can change the balance directly
    protected void setBalance(double balance) {
        this.balance = balance;
    }

    // Deposit works the same for every account type
    public boolean deposit(double amount) {
        if (amount <= 0) {
            return false;
        }
        balance += amount;
        return true;
    }

    // ABSTRACT methods: no body here - every subclass MUST write its own version.
    // Each account type has its own withdrawal rule.
    public abstract boolean withdraw(double amount);

    public abstract String getAccountType();

    public void displayInfo() {
        System.out.println("Account " + accountNumber + " | " + getAccountType()
                + " | Owner: " + ownerName + " | Balance: " + balance);
    }
}
