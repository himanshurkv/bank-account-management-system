import java.util.Scanner;

/**
 * Starts the program and shows the console menu.
 * Main only talks to the user - the real work is done by Bank and the account classes.
 */
public class Main {

    private static Scanner scanner = new Scanner(System.in);
    private static Bank bank = new Bank();

    public static void main(String[] args) {
        boolean running = true;
        while (running) {
            System.out.println("\n===== BANK ACCOUNT MANAGEMENT =====");
            System.out.println("1. Open new account");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Check balance");
            System.out.println("0. Exit");
            int choice = readInt("Choose an option: ");

            switch (choice) {
                case 1: openAccount(); break;
                case 2: deposit(); break;
                case 3: withdraw(); break;
                case 4: checkBalance(); break;
                case 0:
                    running = false;
                    System.out.println("Goodbye!");
                    break;
                default:
                    System.out.println("Invalid option, please try again.");
            }
        }
    }

    private static void openAccount() {
        System.out.print("Owner name: ");
        String name = scanner.nextLine().trim();
        System.out.print("Account type (S = Savings, C = Current): ");
        String type = scanner.nextLine().trim().toUpperCase();
        double amount = readDouble("Starting deposit: ");

        if (type.equals("S") && amount < SavingsAccount.MINIMUM_BALANCE) {
            System.out.println("A Savings account needs at least " + SavingsAccount.MINIMUM_BALANCE + " to open.");
            return;
        }
        if (amount < 0) {
            System.out.println("Starting deposit cannot be negative.");
            return;
        }

        BankAccount account = bank.openAccount(name, type, amount);
        if (account == null) {
            System.out.println("Account type must be S or C.");
        } else {
            System.out.println("Account opened. Account number: " + account.getAccountNumber());
        }
    }

    private static void deposit() {
        BankAccount account = askForAccount();
        if (account == null) {
            return;
        }
        double amount = readDouble("Amount to deposit: ");
        if (account.deposit(amount)) {
            System.out.println("Deposit successful. New balance: " + account.getBalance());
        } else {
            System.out.println("Deposit must be greater than 0.");
        }
    }

    private static void withdraw() {
        BankAccount account = askForAccount();
        if (account == null) {
            return;
        }
        double amount = readDouble("Amount to withdraw: ");
        // Polymorphism: Java runs SavingsAccount's or CurrentAccount's withdraw()
        // depending on what kind of account this really is
        if (account.withdraw(amount)) {
            System.out.println("Withdrawal successful. New balance: " + account.getBalance());
        } else {
            System.out.println("Withdrawal not allowed for this " + account.getAccountType() + " account.");
        }
    }

    private static void checkBalance() {
        BankAccount account = askForAccount();
        if (account != null) {
            account.displayInfo();
        }
    }

    // Asks for an account number and returns the account (or null if not found)
    private static BankAccount askForAccount() {
        int number = readInt("Account number: ");
        BankAccount account = bank.findAccount(number);
        if (account == null) {
            System.out.println("Account not found.");
        }
        return account;
    }

    // Keeps asking until the user types a whole number
    private static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a whole number.");
            }
        }
    }

    // Keeps asking until the user types a number (decimals allowed)
    private static double readDouble(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return Double.parseDouble(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a number, for example 100 or 25.50");
            }
        }
    }
}
